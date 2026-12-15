package com.pockyl.diegesis.api.client;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import com.pockyl.diegesis.api.state.StationState;
import com.pockyl.diegesis.api.station.StationType;

import java.util.Optional;
import java.util.function.Predicate;

/** compileOnly stub — runtime provided by Diegesis mod */
public interface StationView {
    StationType type();

    MenuAccess menu();

    BlockPos pos();

    Level level();

    StationState state();

    boolean isInUse();

    default boolean isBlockHidden() {
        return false;
    }

    void sendAction(String action, CompoundTag data);

    void setInventoryFilter(Predicate<ItemStack> filter);

    default Optional<net.minecraft.world.InteractionHand> heldHand() {
        return Optional.empty();
    }

    default ItemStack heldStack() {
        return ItemStack.EMPTY;
    }

    Optional<NodeView> node(String id);

    void playSound(SoundEvent sound, String node, float volume, float pitch);

    void showOverlay(ScreenOverlay overlay);

    default void spawnParticles(Identifier particle, String node, int count, int color) {
    }
}
