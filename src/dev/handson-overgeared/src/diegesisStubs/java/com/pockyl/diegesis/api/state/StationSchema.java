package com.pockyl.diegesis.api.state;

/** compileOnly stub — runtime provided by Diegesis mod */
public final class StationSchema {
    private StationSchema() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        public Builder slots(String name, int count) {
            return this;
        }

        public Builder output(String name) {
            return this;
        }

        public StationSchema build() {
            return new StationSchema();
        }
    }
}
