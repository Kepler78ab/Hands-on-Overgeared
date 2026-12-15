package com.handsonovergeared.handsonovergeared.mixin.client;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import com.handsonovergeared.handsonovergeared.client.ExtendedMenuClaim;
import com.handsonovergeared.handsonovergeared.station.AnvilOpenLogic;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.fabricmc.fabric.impl.menu.Networking;
import net.fabricmc.fabric.impl.menu.client.ClientNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Method;

/**
 * 2026-12-14 cursor edit: 远程服 GUI 唯一入口——fabric open_screen；
 * 持锤砧菜单直接关包并 cancel；非锤仍认领给 Diegesis。
 */
@Mixin(ClientNetworking.class)
public class FabricClientNetworkingMixin {
    @Inject(method = "openScreen", at = @At("HEAD"), cancellable = true)
    @SuppressWarnings({"rawtypes", "unchecked"})
    private void handson$claimExtended(Networking.OpenScreenPayload payload, CallbackInfo ci) {
        Identifier typeId = payload.identifier();
        MenuType<?> type = BuiltInRegistries.MENU.getValue(typeId);
        if (type == null || payload.data() == null || !(type instanceof ExtendedMenuType extended)) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        LocalPlayer player = client.player;
        if (player == null) {
            return;
        }

        // 纯客户端也能拦住远程服开的砧 GUI：持锤 → 关容器、不出屏
        if (AnvilOpenLogic.isSmithingAnvilMenu(typeId) && !AnvilOpenLogic.allowAnvilMenuOpen(player)) {
            player.connection.send(new ServerboundContainerClosePacket(payload.containerId()));
            HandsOnOvergearedMod.LOGGER.info("Rejected smithing anvil GUI while holding hammer (containerId={})",
                    payload.containerId());
            ci.cancel();
            return;
        }

        AbstractContainerMenu menu = extended.create(payload.containerId(), player.getInventory(), payload.data());
        ExtendedMenuClaim.set(menu);
        boolean taken;
        try {
            taken = diegesisOnOpenScreen(type, payload.containerId());
        } finally {
            ExtendedMenuClaim.clear();
        }
        if (taken) {
            HandsOnOvergearedMod.LOGGER.info("Claimed Fabric extended menu {} as Diegesis station menu", typeId);
            ci.cancel();
        }
    }

    private static boolean diegesisOnOpenScreen(MenuType<?> type, int containerId) {
        try {
            Class<?> sessionClass = Class.forName("com.pockyl.diegesis.impl.client.menu.MenuSession");
            Object session = sessionClass.getMethod("get").invoke(null);
            Method onOpen = sessionClass.getMethod("onOpenScreen", MenuType.class, int.class);
            return Boolean.TRUE.equals(onOpen.invoke(session, type, containerId));
        } catch (ReflectiveOperationException e) {
            HandsOnOvergearedMod.LOGGER.warn("Diegesis MenuSession.onOpenScreen failed: {}", e.toString());
            return false;
        }
    }
}
