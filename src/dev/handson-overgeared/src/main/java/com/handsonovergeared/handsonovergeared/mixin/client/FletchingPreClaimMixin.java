package com.handsonovergeared.handsonovergeared.mixin.client;

import com.handsonovergeared.handsonovergeared.station.FletchingClaimLogic;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 2026-12-15 cursor edit: 右键制箭台 HEAD 预 claimed——赶在 OG 取消 UseBlock、OpenScreen 到达之前
 */
@Mixin(value = MultiPlayerGameMode.class, priority = 2000)
public class FletchingPreClaimMixin {
    @Inject(method = "useItemOn", at = @At("HEAD"))
    private void handson$preclaimFletching(
            LocalPlayer player,
            InteractionHand hand,
            BlockHitResult hit,
            CallbackInfoReturnable<?> cir
    ) {
        if (hand != InteractionHand.MAIN_HAND || player == null || hit == null) {
            return;
        }
        FletchingClaimLogic.preclaimAt(player, hit.getBlockPos());
    }
}
