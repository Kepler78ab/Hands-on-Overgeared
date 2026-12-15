package com.handsonovergeared.handsonovergeared.client;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import com.handsonovergeared.handsonovergeared.station.AlloySmelterStations;
import com.handsonovergeared.handsonovergeared.station.CastingFurnaceStations;
import com.handsonovergeared.handsonovergeared.station.DraftingTableStations;
import com.handsonovergeared.handsonovergeared.station.FletchingStationStations;
import com.handsonovergeared.handsonovergeared.station.SmithingAnvilStations;
import net.fabricmc.api.ClientModInitializer;

/**
 * 2026-12-15 cursor edit: 客户端入口——含制箭台 HO；无服务端配方/敲石/锤击旁路
 */
public final class HandsOnOvergearedClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DraftingTableStations.registerClient();
        SmithingAnvilStations.registerClient();
        AlloySmelterStations.registerClient();
        CastingFurnaceStations.registerClient();
        FletchingStationStations.registerClient();
        HandsOnOvergearedMod.LOGGER.info("Hands-On Overgeared client ready (UI only)");
    }
}
