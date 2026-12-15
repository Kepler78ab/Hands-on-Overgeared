package com.handsonovergeared.handsonovergeared.station;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import com.pockyl.diegesis.api.Diegesis;
import com.pockyl.diegesis.api.client.DiegesisClient;
import com.pockyl.diegesis.api.state.StationSchema;
import com.pockyl.diegesis.api.station.MenuBinding;
import com.pockyl.diegesis.api.station.StationType;
import net.minecraft.resources.Identifier;

/**
 * 2026-12-14 cursor edit: 普通+下界合金炉——高炉舱门/贴图占位；FACING 背面用 BLOCK_OPPOSITE
 */
public final class AlloySmelterStations {
    public static final String INPUTS = "inputs";
    public static final String FUEL = "fuel";
    public static final String RESULT = "result";

    public static final Identifier ALLOY_STATION =
            Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "alloy_furnace");
    public static final Identifier NETHER_STATION =
            Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "nether_alloy_furnace");

    /** @deprecated 用 {@link #ALLOY_STATION} */
    @Deprecated
    public static final Identifier STATION_ID = ALLOY_STATION;

    private static final Identifier ALLOY_BLOCK = Identifier.fromNamespaceAndPath("overgeared", "alloy_furnace");
    private static final Identifier NETHER_BLOCK = Identifier.fromNamespaceAndPath("overgeared", "nether_alloy_furnace");
    private static final Identifier ALLOY_MENU = Identifier.fromNamespaceAndPath("overgeared", "alloy_smelter_menu");
    private static final Identifier NETHER_MENU = Identifier.fromNamespaceAndPath("overgeared", "nether_alloy_smelter_menu");

    private AlloySmelterStations() {
    }

    public static void registerClient() {
        registerAlloy();
        registerNether();
        HandsOnOvergearedMod.LOGGER.info("Registered alloy + nether alloy furnace Diegesis stations");
    }

    private static void registerAlloy() {
        Diegesis.station(ALLOY_STATION)
                .block(() -> StationDiagnostics.requireBlock(ALLOY_BLOCK))
                .orientation(StationType.Orientation.BLOCK_OPPOSITE)
                .reach(4.5)
                .hidesBlock()
                .schema(StationSchema.builder()
                        .slots(INPUTS, 4)
                        .slots(FUEL, 1)
                        .output(RESULT)
                        .build())
                .menu(MenuBinding.named(ALLOY_MENU)
                        .slots(INPUTS, 36, 4)
                        .slots(FUEL, 40, 1)
                        .output(RESULT, 41)
                        .build())
                .scene(Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "alloy_furnace"))
                .register();
        DiegesisClient.registerBehavior(ALLOY_STATION, view -> new AlloySmelterBehavior());
    }

    private static void registerNether() {
        // 玩家 0–35；TE 36–44 九入 / 45 燃料 / 46 出
        Diegesis.station(NETHER_STATION)
                .block(() -> StationDiagnostics.requireBlock(NETHER_BLOCK))
                .orientation(StationType.Orientation.BLOCK_OPPOSITE)
                .reach(4.5)
                .hidesBlock()
                .schema(StationSchema.builder()
                        .slots(INPUTS, 9)
                        .slots(FUEL, 1)
                        .output(RESULT)
                        .build())
                .menu(MenuBinding.named(NETHER_MENU)
                        .slots(INPUTS, 36, 9)
                        .slots(FUEL, 45, 1)
                        .output(RESULT, 46)
                        .build())
                .scene(Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "nether_alloy_furnace"))
                .register();
        DiegesisClient.registerBehavior(NETHER_STATION, view -> new AlloySmelterBehavior());
    }
}
