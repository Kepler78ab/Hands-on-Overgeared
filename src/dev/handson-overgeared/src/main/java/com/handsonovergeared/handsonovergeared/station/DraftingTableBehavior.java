package com.handsonovergeared.handsonovergeared.station;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import com.handsonovergeared.handsonovergeared.client.ToolTypePickerHud;
import com.pockyl.diegesis.api.client.MenuAccess;
import com.pockyl.diegesis.api.client.MenuRefusal;
import com.pockyl.diegesis.api.client.StationBehavior;
import com.pockyl.diegesis.api.client.StationView;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * 2026-12-14 cursor edit: 滚轮选类型并用 OG SelectToolType 填输出预览；
 * 从输出格取出即完成合成（原版 createBlueprint）；无空格确认、无叠放 mixin
 */
public final class DraftingTableBehavior implements StationBehavior {
    private static final Identifier EMPTY_BLUEPRINT = Identifier.fromNamespaceAndPath("overgeared", "empty_blueprint");
    private static final Identifier BLUEPRINT = Identifier.fromNamespaceAndPath("overgeared", "blueprint");

    private final List<String> toolTypeIds = new ArrayList<>();
    private int selectedIndex;
    private final ToolTypePickerHud pickerHud = new ToolTypePickerHud(() -> toolTypeIds, () -> selectedIndex);
    private boolean typesLoaded;
    private boolean hudShown;
    private boolean menuReady;

    @Override
    public void onSceneReady(StationView view) {
        Item empty = BuiltInRegistries.ITEM.getValue(EMPTY_BLUEPRINT);
        view.setInventoryFilter(stack -> {
            if (stack.isEmpty()) {
                return false;
            }
            if (empty == null || empty == Items.AIR) {
                return true;
            }
            return stack.is(empty);
        });
    }

    @Override
    public void onMenuOpened(StationView view) {
        menuReady = true;
        ensureTypes();
        showHud(view);
        previewIntoOutput(view);
    }

    @Override
    public void onMenuRefused(StationView view, MenuRefusal why) {
        menuReady = false;
        hideHud(view);
        StationDiagnostics.logMenuRefused(view, why);
    }

    @Override
    public void onClose(StationView view) {
        menuReady = false;
        hideHud(view);
    }

    @Override
    public void frame(StationView view, float deltaSeconds) {
        if (menuReady && !hudShown) {
            showHud(view);
        }
    }

    @Override
    public boolean onScroll(StationView view, String node, double amount) {
        if (!menuReady) {
            return false;
        }
        ensureTypes();
        if (toolTypeIds.isEmpty()) {
            return true;
        }
        if (amount > 0) {
            selectedIndex = (selectedIndex - 1 + toolTypeIds.size()) % toolTypeIds.size();
        } else if (amount < 0) {
            selectedIndex = (selectedIndex + 1) % toolTypeIds.size();
        }
        previewIntoOutput(view);
        return true;
    }

    /**
     * 输出为空且有空蓝图 → 发 OG 包写入对应蓝图（预览即产物）；
     * 输出已有异类型 → 提示先取走；同类型则只更新 HUD。
     */
    private void previewIntoOutput(StationView view) {
        ensureTypes();
        if (toolTypeIds.isEmpty()) {
            return;
        }
        MenuAccess menu = view.menu();
        if (menu == null || menu.handle() == null) {
            return;
        }
        AbstractContainerMenu handle = menu.handle();
        if (handle.getSlot(0).getItem().isEmpty()) {
            return;
        }
        ItemStack out = handle.getSlot(1).getItem();
        String want = toolTypeIds.get(selectedIndex);
        if (!out.isEmpty()) {
            if (!toolTypeMatches(out, want)) {
                tip("message.handson_overgeared.drafting_take_first");
            }
            return;
        }
        if (sendSelectToolType(want, handle.containerId)) {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null) {
                player.playSound(SoundEvents.UI_STONECUTTER_SELECT_RECIPE, 1.0F, 1.0F);
            }
        }
    }

    private boolean toolTypeMatches(ItemStack output, String toolTypeId) {
        Item blueprint = BuiltInRegistries.ITEM.getValue(BLUEPRINT);
        if (blueprint == null || blueprint == Items.AIR || !output.is(blueprint)) {
            return false;
        }
        try {
            Class<?> modComponents = Class.forName("net.stirdrem.overgeared.components.ModComponents");
            Object holder = modComponents.getField("BLUEPRINT_DATA").get(null);
            Object type = holder.getClass().getMethod("get").invoke(holder);
            @SuppressWarnings("unchecked")
            Object data = output.get((net.minecraft.core.component.DataComponentType<Object>) type);
            if (data == null) {
                return false;
            }
            String existing = (String) data.getClass().getMethod("toolType").invoke(data);
            return toolTypeId.equals(existing);
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }

    private void ensureTypes() {
        if (typesLoaded) {
            return;
        }
        typesLoaded = true;
        toolTypeIds.clear();
        try {
            Class<?> registry = Class.forName("net.stirdrem.overgeared.item.ToolTypeRegistry");
            Method getTypes = registry.getMethod("getRegisteredTypes");
            @SuppressWarnings("unchecked")
            List<Object> types = (List<Object>) getTypes.invoke(null);
            Method getId = Class.forName("net.stirdrem.overgeared.item.ToolType").getMethod("getId");
            for (Object type : types) {
                toolTypeIds.add((String) getId.invoke(type));
            }
        } catch (ReflectiveOperationException e) {
            HandsOnOvergearedMod.LOGGER.warn("Failed to load OG tool types: {}", e.toString());
        }
        selectedIndex = 0;
    }

    private void showHud(StationView view) {
        if (!hudShown) {
            view.showOverlay(pickerHud);
            hudShown = true;
        }
    }

    private void hideHud(StationView view) {
        if (hudShown) {
            view.showOverlay(null);
            hudShown = false;
        }
    }

    private static void tip(String key) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            player.sendOverlayMessage(Component.translatable(key));
        }
    }

    private static boolean sendSelectToolType(String toolTypeId, int containerId) {
        try {
            Class<?> pktClass = Class.forName("net.stirdrem.overgeared.networking.packet.SelectToolTypeC2SPacket");
            Constructor<?> ctor = pktClass.getConstructor(String.class, int.class);
            Object payload = ctor.newInstance(toolTypeId, containerId);
            ClientPlayNetworking.send((CustomPacketPayload) payload);
            return true;
        } catch (ReflectiveOperationException e) {
            HandsOnOvergearedMod.LOGGER.warn("Failed to send SelectToolTypeC2S: {}", e.toString());
            return false;
        }
    }
}
