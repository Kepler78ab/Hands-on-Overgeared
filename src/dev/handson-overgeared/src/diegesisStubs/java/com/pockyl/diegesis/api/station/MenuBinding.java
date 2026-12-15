package com.pockyl.diegesis.api.station;

import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;

/** compileOnly stub — runtime provided by Diegesis mod */
public final class MenuBinding {
    private MenuBinding() {
    }

    public static Builder of(MenuType<?>... accepted) {
        return new Builder();
    }

    public static Builder named(Identifier... names) {
        return new Builder();
    }

    public static final class Builder {
        public Builder alsoAccepts(Identifier... names) {
            return this;
        }

        public Builder slots(String group, int firstMenuSlot, int count) {
            return this;
        }

        public Builder output(String name, int menuSlot) {
            return this;
        }

        public MenuBinding build() {
            return new MenuBinding();
        }
    }
}
