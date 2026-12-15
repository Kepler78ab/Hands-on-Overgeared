package com.handsonovergeared.handsonovergeared.mixin.client;

import com.handsonovergeared.handsonovergeared.client.ExtendedMenuClaim;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * 2026-12-14 cursor edit: ExtendedMenuType.create(id, inv) 会抛；认领时改用 Fabric 侧已建好的菜单
 */
@Mixin(targets = "com.pockyl.diegesis.impl.client.menu.MenuSession")
public class MenuSessionCreateMixin {
    @Redirect(
            method = "onOpenScreen",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/inventory/MenuType;create(ILnet/minecraft/world/entity/player/Inventory;)Lnet/minecraft/world/inventory/AbstractContainerMenu;"
            )
    )
    private AbstractContainerMenu handson$usePrebuiltOrCreate(MenuType<?> type, int containerId, Inventory inventory) {
        AbstractContainerMenu prebuilt = ExtendedMenuClaim.peek();
        if (prebuilt != null) {
            return prebuilt;
        }
        return type.create(containerId, inventory);
    }
}
