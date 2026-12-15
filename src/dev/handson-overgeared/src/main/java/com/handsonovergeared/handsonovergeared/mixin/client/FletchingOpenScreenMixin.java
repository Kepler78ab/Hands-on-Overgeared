package com.handsonovergeared.handsonovergeared.mixin.client;

import com.handsonovergeared.handsonovergeared.station.FletchingClaimLogic;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 2026-12-15 cursor edit: OpenScreen 到达时再补一次 claimed，兜底 SP 竞态
 */
@Mixin(ClientPacketListener.class)
public class FletchingOpenScreenMixin {
    @Inject(method = "handleOpenScreen", at = @At("HEAD"))
    private void handson$preclaimBeforeDiegesis(ClientboundOpenScreenPacket packet, CallbackInfo ci) {
        if (!FletchingClaimLogic.isFletchingMenu(packet.getType())) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        FletchingClaimLogic.preclaimLooking(player);
    }
}
