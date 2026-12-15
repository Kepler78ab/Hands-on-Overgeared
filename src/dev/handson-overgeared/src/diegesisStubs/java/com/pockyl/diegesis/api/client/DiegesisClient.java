package com.pockyl.diegesis.api.client;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;

import java.util.Optional;

/** compileOnly stub — runtime provided by Diegesis mod */
public final class DiegesisClient {
    private DiegesisClient() {
    }

    public static void registerBehavior(Identifier station, StationBehavior.Factory factory) {
    }

    public static boolean isFocused() {
        return false;
    }

    public static boolean isSceneDrawn(BlockPos pos) {
        return false;
    }

    public static Optional<StationView> focusedStation() {
        return Optional.empty();
    }

    public static Optional<StationView> station(BlockPos pos) {
        return Optional.empty();
    }
}
