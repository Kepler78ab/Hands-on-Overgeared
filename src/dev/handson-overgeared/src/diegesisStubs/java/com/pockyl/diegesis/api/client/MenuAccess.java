package com.pockyl.diegesis.api.client;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;

/** compileOnly stub — runtime provided by Diegesis mod */
public interface MenuAccess {
    AbstractContainerMenu handle();

    int ticksOpen();

    void click(int menuSlot, int button, ContainerInput type);

    void quickMoveFromInventory(int inventorySlot);

    void pressButton(int id);
}
