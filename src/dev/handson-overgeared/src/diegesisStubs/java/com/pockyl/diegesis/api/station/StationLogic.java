package com.pockyl.diegesis.api.station;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import com.pockyl.diegesis.api.state.SlotRef;

/** compileOnly stub — runtime provided by Diegesis mod */
public interface StationLogic {
    default void onOpen(StationContext station, Player player) {
    }

    default void onClose(StationContext station, Player player) {
    }

    default boolean mayPlace(StationContext station, Player player, SlotRef slot, ItemStack stack) {
        return true;
    }

    default boolean mayTake(StationContext station, Player player, SlotRef slot) {
        return true;
    }

    default void updateOutputs(StationContext station) {
    }

    default ItemStack takeOutput(StationContext station, Player player, String output) {
        return ItemStack.EMPTY;
    }

    default void onCustomAction(StationContext station, Player player, String action, CompoundTag data) {
    }

    default void tick(StationContext station) {
    }

    @FunctionalInterface
    interface Factory {
        StationLogic create(StationContext station);
    }
}
