package com.pockyl.diegesis.api.state;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

/** compileOnly stub — runtime provided by Diegesis mod */
public final class StationState {
    private StationState() {
    }

    public ItemStack getOutput(String name) {
        return ItemStack.EMPTY;
    }

    public void setOutput(String name, ItemStack stack) {
    }

    public CompoundTag data() {
        return new CompoundTag();
    }

    public void setData(CompoundTag value) {
    }

    public ItemStack getItem(SlotRef ref) {
        return ItemStack.EMPTY;
    }

    public void setItem(SlotRef ref, ItemStack stack) {
    }

    public static final class Changes {
        private Changes() {
        }
    }
}
