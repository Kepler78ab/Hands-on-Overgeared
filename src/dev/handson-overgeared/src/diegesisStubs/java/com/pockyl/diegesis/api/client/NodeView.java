package com.pockyl.diegesis.api.client;

/** compileOnly stub — runtime provided by Diegesis mod */
public interface NodeView {
    void setVisible(boolean visible);

    void moveTo(float x, float y, float z, float seconds);

    void hopTo(float x, float y, float z, float height, float seconds);

    void rotateTo(float x, float y, float z, float seconds);
}
