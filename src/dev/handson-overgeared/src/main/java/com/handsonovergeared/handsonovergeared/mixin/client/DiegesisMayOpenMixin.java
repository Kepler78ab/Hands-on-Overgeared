package com.handsonovergeared.handsonovergeared.mixin.client;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * 2026-12-14 cursor edit: 蹲下+右键等同普通右键进站——旁路 Diegesis「蹲着拿东西不开菜单」；
 * 字节码里 isSecondaryUseActive 挂在 Player 上，不是 LocalPlayer
 */
@Mixin(targets = "com.pockyl.diegesis.impl.client.DiegesisClientRuntime")
public class DiegesisMayOpenMixin {
    @Redirect(
            method = "mayOpen",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;isSecondaryUseActive()Z"
            ),
            require = 0
    )
    private static boolean handson$sneakOpensStation(Player player) {
        return false;
    }
}
