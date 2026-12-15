package com.handsonovergeared.handsonovergeared.station;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.lang.reflect.Method;

/**
 * 2026-12-15 cursor edit: OG 在 UseBlockCallback 抢先开制箭菜单，Diegesis afterUse 认领可能晚于 OpenScreen；
 * 在右键 HEAD / 开屏前预 claimed，走 Diegesis openClaimed 路径
 */
public final class FletchingClaimLogic {
    public static final Identifier MENU_ID =
            Identifier.fromNamespaceAndPath("overgeared", "fletching_station");

    private FletchingClaimLogic() {
    }

    public static boolean isFletchingMenu(MenuType<?> type) {
        return type != null && MENU_ID.equals(BuiltInRegistries.MENU.getKey(type));
    }

    public static boolean isFletchingTable(BlockState state) {
        return state != null && state.is(Blocks.FLETCHING_TABLE);
    }

    /** 对准制箭台时预认领，供随后 OpenScreen 被 Diegesis 吃掉 */
    public static void preclaimAt(LocalPlayer player, BlockPos pos) {
        if (player == null || pos == null) {
            return;
        }
        BlockState state = player.level().getBlockState(pos);
        if (!isFletchingTable(state)) {
            return;
        }
        Object stationType = findStationType(state);
        if (stationType == null) {
            HandsOnOvergearedMod.LOGGER.debug("Fletching preclaim: no Diegesis station for {}", pos.toShortString());
            return;
        }
        if (menuClaimed(stationType, pos.immutable())) {
            HandsOnOvergearedMod.LOGGER.info("Fletching preclaim at {}", pos.toShortString());
        }
    }

    public static void preclaimLooking(LocalPlayer player) {
        if (player == null) {
            return;
        }
        HitResult hit = player.pick(player.blockInteractionRange(), 0.0F, false);
        if (!(hit instanceof BlockHitResult blockHit) || hit.getType() != HitResult.Type.BLOCK) {
            return;
        }
        preclaimAt(player, blockHit.getBlockPos());
    }

    private static Object findStationType(BlockState state) {
        try {
            Class<?> registry = Class.forName("com.pockyl.diegesis.impl.StationRegistry");
            Method find = registry.getMethod("find", BlockState.class);
            Object optional = find.invoke(null, state);
            Method isPresent = optional.getClass().getMethod("isPresent");
            if (!Boolean.TRUE.equals(isPresent.invoke(optional))) {
                return null;
            }
            Method get = optional.getClass().getMethod("get");
            return get.invoke(optional);
        } catch (ReflectiveOperationException e) {
            HandsOnOvergearedMod.LOGGER.warn("StationRegistry.find failed: {}", e.toString());
            return null;
        }
    }

    private static boolean menuClaimed(Object stationType, BlockPos pos) {
        try {
            Class<?> sessionClass = Class.forName("com.pockyl.diegesis.impl.client.menu.MenuSession");
            Object session = sessionClass.getMethod("get").invoke(null);
            Class<?> typeClass = Class.forName("com.pockyl.diegesis.api.station.StationType");
            Method claimed = sessionClass.getMethod("claimed", typeClass, BlockPos.class);
            claimed.invoke(session, stationType, pos);
            return true;
        } catch (ReflectiveOperationException e) {
            HandsOnOvergearedMod.LOGGER.warn("MenuSession.claimed failed: {}", e.toString());
            return false;
        }
    }
}
