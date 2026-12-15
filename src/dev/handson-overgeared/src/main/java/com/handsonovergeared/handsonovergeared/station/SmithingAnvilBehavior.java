package com.handsonovergeared.handsonovergeared.station;

import com.pockyl.diegesis.api.client.MenuRefusal;
import com.pockyl.diegesis.api.client.StationBehavior;
import com.pockyl.diegesis.api.client.StationView;

/**
 * 2026-12-14 cursor edit: 锻造砧 Hands-On 仅放置；敲击/小游戏回 OG 世界锤逻辑
 */
public final class SmithingAnvilBehavior implements StationBehavior {
    private final boolean hasBlueprint;

    public SmithingAnvilBehavior(boolean hasBlueprint) {
        this.hasBlueprint = hasBlueprint;
    }

    @Override
    public void onSceneReady(StationView view) {
        view.setInventoryFilter(stack -> !stack.isEmpty());
    }

    @Override
    public void onMenuRefused(StationView view, MenuRefusal why) {
        StationDiagnostics.logMenuRefused(view, why);
    }

    /** 铁砧有蓝图槽；石砧无——供调试/扩展读取 */
    public boolean hasBlueprint() {
        return hasBlueprint;
    }
}
