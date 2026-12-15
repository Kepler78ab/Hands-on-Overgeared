package com.handsonovergeared.handsonovergeared.station;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import com.pockyl.diegesis.api.Diegesis;
import com.pockyl.diegesis.api.client.DiegesisClient;
import com.pockyl.diegesis.api.state.StationSchema;
import com.pockyl.diegesis.api.station.MenuBinding;
import com.pockyl.diegesis.api.station.StationType;
import net.minecraft.resources.Identifier;

/**
 * 2026-12-14 cursor edit: 铸造炉——复用高炉舱门；菜单 TE 槽在前 0入/1燃/2出/3模具
 */
public final class CastingFurnaceStations {
    public static final String INPUT = "input";
    public static final String CAST = "cast";
    public static final String FUEL = "fuel";
    public static final String RESULT = "result";

    public static final Identifier STATION_ID =
            Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "casting_furnace");

    private static final Identifier BLOCK = Identifier.fromNamespaceAndPath("overgeared", "casting_furnace");
    private static final Identifier MENU = Identifier.fromNamespaceAndPath("overgeared", "casting_smelter_menu");

    private CastingFurnaceStations() {
    }

    public static void registerClient() {
        Diegesis.station(STATION_ID)
                .block(() -> StationDiagnostics.requireBlock(BLOCK))
                .orientation(StationType.Orientation.BLOCK_OPPOSITE)
                .reach(4.5)
                .hidesBlock()
                .schema(StationSchema.builder()
                        .slots(INPUT, 1)
                        .slots(CAST, 1)
                        .slots(FUEL, 1)
                        .output(RESULT)
                        .build())
                .menu(MenuBinding.named(MENU)
                        .slots(INPUT, 0, 1)
                        .slots(FUEL, 1, 1)
                        .output(RESULT, 2)
                        .slots(CAST, 3, 1)
                        .build())
                .scene(Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "casting_furnace"))
                .register();
        // 与合金炉共用舱门 / LIT 行为
        DiegesisClient.registerBehavior(STATION_ID, view -> new AlloySmelterBehavior());
        HandsOnOvergearedMod.LOGGER.info("Registered casting furnace Diegesis station");
    }
}
