package com.pockyl.diegesis.api.state;

/** compileOnly stub — runtime provided by Diegesis mod */
public record SlotRef(String group, int index) {
    public static SlotRef of(String group, int index) {
        return new SlotRef(group, index);
    }
}
