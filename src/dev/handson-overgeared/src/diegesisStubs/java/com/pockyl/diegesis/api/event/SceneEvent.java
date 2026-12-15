package com.pockyl.diegesis.api.event;

/** compileOnly stub — runtime provided by Diegesis mod */
public sealed interface SceneEvent {
    record Hover(String node) implements SceneEvent {
    }

    record Click(String node, int button) implements SceneEvent {
    }
}
