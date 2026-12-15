package com.pockyl.diegesis.api;

import com.pockyl.diegesis.api.station.StationType;
import net.minecraft.resources.Identifier;

/** compileOnly stub — runtime provided by Diegesis mod */
public final class Diegesis {
    public static final String MOD_ID = "diegesis";

    private Diegesis() {
    }

    public static StationType.Builder station(Identifier id) {
        return StationType.builder(id);
    }

    public static StationType register(StationType type) {
        return type;
    }
}
