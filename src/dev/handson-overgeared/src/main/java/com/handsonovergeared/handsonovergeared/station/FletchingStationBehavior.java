package com.handsonovergeared.handsonovergeared.station;

import com.pockyl.diegesis.api.client.MenuRefusal;
import com.pockyl.diegesis.api.client.StationBehavior;
import com.pockyl.diegesis.api.client.StationView;

/**
 * 2026-12-15 cursor edit: 制箭台 Hands-On 仅放置；合成走 OG FletchingStationMenu
 */
public final class FletchingStationBehavior implements StationBehavior {
    @Override
    public void onSceneReady(StationView view) {
        view.setInventoryFilter(stack -> !stack.isEmpty());
    }

    @Override
    public void onMenuRefused(StationView view, MenuRefusal why) {
        StationDiagnostics.logMenuRefused(view, why);
    }
}
