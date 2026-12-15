package com.pockyl.diegesis.api.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;

/** compileOnly stub — runtime provided by Diegesis mod */
public interface ScreenOverlay {
    void render(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick);

    default boolean mouseClicked(double mouseX, double mouseY, int button) {
        return true;
    }

    default void mouseScrolled(double mouseX, double mouseY, double amount) {
    }

    default void onClosed() {
    }

    default boolean beside() {
        return false;
    }

    default boolean contains(double mouseX, double mouseY) {
        return true;
    }
}
