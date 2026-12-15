package com.handsonovergeared.handsonovergeared.mixin.client;

import com.handsonovergeared.handsonovergeared.client.AnvilStationRenderers;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 2026-12-14 cursor edit: 对齐 HOV StationRenderers——场景占用砧位时 tryExtract 返回 null，BER 不画
 */
@Mixin(BlockEntityRenderDispatcher.class)
public class AnvilBerSuppressMixin {
    @Inject(
            method = "tryExtractRenderState(Lnet/minecraft/world/level/block/entity/BlockEntity;FLnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;Z)Lnet/minecraft/client/renderer/blockentity/state/BlockEntityRenderState;",
            at = @At("HEAD"),
            cancellable = true
    )
    private void handson$suppressAnvilBer(
            BlockEntity blockEntity,
            float partialTicks,
            ModelFeatureRenderer.CrumblingOverlay breakProgress,
            boolean isGloballyRendered,
            CallbackInfoReturnable<BlockEntityRenderState> cir
    ) {
        if (AnvilStationRenderers.suppressBer(blockEntity)) {
            cir.setReturnValue(null);
        }
    }
}
