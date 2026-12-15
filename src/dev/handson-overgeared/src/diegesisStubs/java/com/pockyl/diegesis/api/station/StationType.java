package com.pockyl.diegesis.api.station;

import com.pockyl.diegesis.api.state.StationSchema;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Collection;
import java.util.function.Predicate;
import java.util.function.Supplier;

/** compileOnly stub — runtime provided by Diegesis mod */
public final class StationType {
    private StationType() {
    }

    public static Builder builder(Identifier id) {
        return new Builder(id);
    }

    public enum Orientation {
        AUTO, BLOCK, PLAYER, FIXED, BLOCK_OPPOSITE, PLAYER_FREE
    }

    @FunctionalInterface
    public interface OpenCondition {
        boolean test(Player player, BlockPos pos, BlockState state);
    }

    @FunctionalInterface
    public interface HeldOpenCondition {
        HeldOpenCondition DEFAULT = (player, hand, stack) -> !player.isSecondaryUseActive();

        boolean test(Player player, InteractionHand hand, ItemStack stack);
    }

    public static final class Builder {
        public Builder(Identifier id) {
        }

        public Builder blocks(Block... values) {
            return this;
        }

        public Builder block(Supplier<? extends Block> value) {
            return this;
        }

        public Builder blocks(Supplier<? extends Collection<? extends Block>> values) {
            return this;
        }

        public Builder tag(TagKey<Block> tag) {
            return this;
        }

        public Builder when(Predicate<BlockState> value) {
            return this;
        }

        public Builder heldItems(Item... values) {
            return this;
        }

        public Builder heldItem(Supplier<? extends Item> value) {
            return this;
        }

        public Builder heldTag(TagKey<Item> tag) {
            return this;
        }

        public Builder whenHeld(Predicate<ItemStack> value) {
            return this;
        }

        public Builder openWhenHeld(HeldOpenCondition value) {
            return this;
        }

        public Builder menu(MenuBinding binding) {
            return this;
        }

        public Builder schema(StationSchema value) {
            return this;
        }

        public Builder scene(Identifier value) {
            return this;
        }

        public Builder logic(StationLogic.Factory value) {
            return this;
        }

        public Builder openWhen(OpenCondition value) {
            return this;
        }

        public Builder orientation(Orientation value) {
            return this;
        }

        public Builder reach(double blocks) {
            return this;
        }

        public Builder hidesBlock() {
            return this;
        }

        public Builder leaveWhenHurt() {
            return this;
        }

        public StationType register() {
            return new StationType();
        }
    }
}
