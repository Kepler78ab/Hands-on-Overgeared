package com.handsonovergeared.handsonovergeared.client;

import net.minecraft.world.inventory.AbstractContainerMenu;

/**
 * 2026-12-14 cursor edit: Fabric Extended 开屏先建好菜单，供 Diegesis MenuSession 认领时跳过 MenuType.create
 */
public final class ExtendedMenuClaim {
    private static final ThreadLocal<AbstractContainerMenu> PREBUILT = new ThreadLocal<>();

    private ExtendedMenuClaim() {
    }

    public static void set(AbstractContainerMenu menu) {
        PREBUILT.set(menu);
    }

    public static AbstractContainerMenu peek() {
        return PREBUILT.get();
    }

    public static void clear() {
        PREBUILT.remove();
    }
}
