package com.handsonovergeared.handsonovergeared.mixin.client;

import com.handsonovergeared.handsonovergeared.station.AnvilOpenLogic;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

/**
 * 2026-12-14 cursor edit: 一处拦截 OG Menus.openMenu——锻造砧 + 持锤则不开任何 GUI
 */
@Mixin(targets = "net.stirdrem.overgeared.platform.Menus", remap = false)
public class OgMenusAnvilMixin {
    @Inject(
            method = "openMenu(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/MenuProvider;Ljava/util/function/Consumer;)V",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private static void handson$blockHammerAnvilGui(
            Player player,
            MenuProvider provider,
            Consumer<?> extraData,
            CallbackInfo ci
    ) {
        if (!AnvilOpenLogic.isSmithingAnvilProvider(provider)) {
            return;
        }
        if (AnvilOpenLogic.allowAnvilMenuOpen(player)) {
            return;
        }
        // 持锤：吞掉开 GUI，蹲下锻造/敲击仍走 useItemOn / ModItemInteractEvents
        ci.cancel();
    }
}
