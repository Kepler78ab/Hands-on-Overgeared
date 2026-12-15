package com.handsonovergeared.handsonovergeared.station;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import com.pockyl.diegesis.api.Diegesis;
import com.pockyl.diegesis.api.client.DiegesisClient;
import com.pockyl.diegesis.api.state.StationSchema;
import com.pockyl.diegesis.api.station.MenuBinding;
import com.pockyl.diegesis.api.station.StationType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;

/**
 * 2026-12-15 cursor edit: 原版制箭台 → Diegesis MENU；槽 0 tip / 1 shaft / 2 feather / 3 potion / 4 out
 */
public final class FletchingStationStations {
    public static final String TIP = "tip";
    public static final String SHAFT = "shaft";
    public static final String FEATHER = "feather";
    public static final String POTION = "potion";
    public static final String RESULT = "result";

    public static final Identifier STATION_ID =
            Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "fletching_table");
    private static final Identifier MENU =
            Identifier.fromNamespaceAndPath("overgeared", "fletching_station");

    private FletchingStationStations() {
    }

    public static void registerClient() {
        // 原版方块直接 blocks()，进 Diegesis BY_BLOCK；勿用 late（OG 抢点击时 afterUse claimed 易晚于 OpenScreen）
        Diegesis.station(STATION_ID)
                .blocks(Blocks.FLETCHING_TABLE)
                .orientation(StationType.Orientation.PLAYER)
                .reach(4.5)
                .schema(StationSchema.builder()
                        .slots(TIP, 1)
                        .slots(SHAFT, 1)
                        .slots(FEATHER, 1)
                        .slots(POTION, 1)
                        .output(RESULT)
                        .build())
                .menu(MenuBinding.named(MENU)
                        .slots(TIP, 0, 1)
                        .slots(SHAFT, 1, 1)
                        .slots(FEATHER, 2, 1)
                        .slots(POTION, 3, 1)
                        .output(RESULT, 4)
                        .build())
                .scene(Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "fletching_table"))
                .register();

        DiegesisClient.registerBehavior(STATION_ID, view -> new FletchingStationBehavior());
        HandsOnOvergearedMod.LOGGER.info("Registered fletching_table Diegesis station (menu={})", MENU);
    }
}
