package com.pockyl.diegesis.api.station;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import com.pockyl.diegesis.api.state.StationState;

import java.util.Collection;
import java.util.Optional;

/** compileOnly stub — runtime provided by Diegesis mod */
public interface StationContext {
    StationType type();

    Level level();

    BlockPos pos();

    StationState state();

    Collection<? extends Player> users();

    default Optional<net.minecraft.world.InteractionHand> heldHand() {
        return Optional.empty();
    }

    default ItemStack heldStack() {
        return ItemStack.EMPTY;
    }

    default boolean isClientSide() {
        return level().isClientSide();
    }
}
