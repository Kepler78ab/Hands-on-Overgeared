package com.pockyl.diegesis.api.client;

import com.pockyl.diegesis.api.event.SceneEvent;
import com.pockyl.diegesis.api.state.StationState;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/** compileOnly stub — runtime provided by Diegesis mod */
public interface StationBehavior {
    default void onSceneReady(StationView view) {
    }

    default void onOpen(StationView view) {
    }

    default void onClose(StationView view) {
    }

    default void tick(StationView view) {
    }

    default boolean holdsBlock(StationView view) {
        return false;
    }

    default void frame(StationView view, float deltaSeconds) {
    }

    default void onStateChanged(StationView view, StationState.Changes changes) {
    }

    default void onEvent(StationView view, SceneEvent event) {
    }

    default boolean onItemClick(StationView view, String node, ItemStack stack, int button, boolean shift) {
        return false;
    }

    default boolean onHandGrip(StationView view, net.minecraft.world.InteractionHand hand, String node) {
        return false;
    }

    default boolean wantsHand(StationView view, net.minecraft.world.InteractionHand hand) {
        return false;
    }

    default boolean onHandLetGo(StationView view, net.minecraft.world.InteractionHand hand, ItemStack stack) {
        return false;
    }

    default boolean onScroll(StationView view, String node, double amount) {
        return false;
    }

    default boolean onKey(StationView view, int keyCode, int scanCode, int modifiers) {
        return false;
    }

    default boolean onChar(StationView view, char character, int modifiers) {
        return false;
    }

    default boolean onInventoryShiftClick(StationView view, int slot, ItemStack stack) {
        return false;
    }

    default void onEffect(StationView view, Identifier effect, String node, CompoundTag data) {
    }

    default void onMenuOpened(StationView view) {
    }

    default void onMenuRefused(StationView view, MenuRefusal why) {
    }

    @FunctionalInterface
    interface Factory {
        StationBehavior create(StationView view);
    }
}
