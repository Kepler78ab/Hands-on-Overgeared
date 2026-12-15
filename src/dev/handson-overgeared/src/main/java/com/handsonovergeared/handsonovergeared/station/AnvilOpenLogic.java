package com.handsonovergeared.handsonovergeared.station;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 2026-12-14 cursor edit: 砧开 GUI 唯一判定——非锤才允许；持锤一律关（含远程服 open_screen）
 */
public final class AnvilOpenLogic {
    public static final Identifier SMITHING_ANVIL_MENU =
            Identifier.fromNamespaceAndPath("overgeared", "smithing_anvil_menu");

    private static final TagKey<Item> SMITHING_HAMMERS =
            TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("overgeared", "smithing_hammers"));

    private AnvilOpenLogic() {
    }

    public static boolean holdingHammer(Player player) {
        return player.getMainHandItem().is(SMITHING_HAMMERS)
                || player.getOffhandItem().is(SMITHING_HAMMERS);
    }

    /**
     * Diegesis {@code openWhen} 与客户端 {@code openScreen} 拦截共用：
     * 非锤才开菜单（HO 认领）；持锤交给 OG 敲击/小游戏。
     */
    public static boolean shouldOpenStation(Player player, BlockPos pos, BlockState state) {
        return allowAnvilMenuOpen(player);
    }

    public static boolean allowAnvilMenuOpen(Player player) {
        return !holdingHammer(player);
    }

    public static boolean isSmithingAnvilMenu(Identifier typeId) {
        return SMITHING_ANVIL_MENU.equals(typeId);
    }

    /** MenuProvider / BE 是否为 OG 锻造砧（单机 Menus.openMenu 旁路用） */
    public static boolean isSmithingAnvilProvider(Object provider) {
        if (provider == null) {
            return false;
        }
        String name = provider.getClass().getName();
        return name.contains("SmithingAnvil") || name.contains("AbstractSmithingAnvil");
    }
}
