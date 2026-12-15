package com.handsonovergeared.handsonovergeared.mixin.client;

import com.handsonovergeared.handsonovergeared.client.AnvilStationRenderers;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 2026-12-14 cursor edit: 直接掐掉 OG 砧 BER 的 submit——双保险，避免 tryExtract 路径未命中
 */
@Mixin(targets = "net.stirdrem.overgeared.block.entity.renderer.SmithingAnvilBlockEntityRenderer")
public class SmithingAnvilBerMixin {
    // 2026-12-14 cursor edit: @Coerce 对齐 OG $State 描述符，避免 Object 注入崩溃
    @Inject(method = "submit", at = @At("HEAD"), cancellable = true)
    private void handson$skipSubmit(
            @Coerce Object state,
            PoseStack poseStack,
            SubmitNodeCollector collector,
            CameraRenderState camera,
            CallbackInfo ci
    ) {
        if (state instanceof BlockEntityRenderState bers
                && AnvilStationRenderers.suppressAt(bers.blockPos)) {
            ci.cancel();
        }
    }
}
