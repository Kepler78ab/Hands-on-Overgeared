package com.handsonovergeared.handsonovergeared.client;

import com.pockyl.diegesis.api.client.ScreenOverlay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

/**
 * 2026-12-14 cursor edit: 蓝图台 ToolType HUD——邻项+当前；滚轮改选，空格确认
 */
public final class ToolTypePickerHud implements ScreenOverlay {
    private final Supplier<List<String>> types;
    private final IntSupplier selected;

    public ToolTypePickerHud(Supplier<List<String>> types, IntSupplier selected) {
        this.types = types;
        this.selected = selected;
    }

    @Override
    public boolean beside() {
        return true;
    }

    @Override
    public boolean contains(double mouseX, double mouseY) {
        return false;
    }

    @Override
    public void render(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        List<String> list = types.get();
        if (list == null || list.isEmpty()) {
            String empty = Component.translatable("tooltip.overgeared.no_tools_available").getString();
            graphics.centeredText(Minecraft.getInstance().font, empty, graphics.guiWidth() / 2, 20, 0xFFFF6666);
            return;
        }
        int i = Math.floorMod(selected.getAsInt(), list.size());
        String prev = list.get(Math.floorMod(i - 1, list.size()));
        String cur = list.get(i);
        String next = list.get(Math.floorMod(i + 1, list.size()));
        int cx = graphics.guiWidth() / 2;
        var font = Minecraft.getInstance().font;
        graphics.centeredText(font, "▲ " + prev, cx, 14, 0xFFAAAAAA);
        graphics.centeredText(font,
                Component.translatable("message.handson_overgeared.drafting_tool", cur).getString(),
                cx, 28, 0xFFE8C96A);
        graphics.centeredText(font, "▼ " + next, cx, 42, 0xFFAAAAAA);
        graphics.centeredText(font,
                Component.translatable("message.handson_overgeared.drafting_confirm").getString(),
                cx, 58, 0xFFCCCCCC);
    }
}
