package com.handsonovergeared.handsonovergeared.station;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import com.pockyl.diegesis.api.Diegesis;
import com.pockyl.diegesis.api.client.DiegesisClient;
import com.pockyl.diegesis.api.state.StationSchema;
import com.pockyl.diegesis.api.station.MenuBinding;
import com.pockyl.diegesis.api.station.StationType;
import net.minecraft.resources.Identifier;

/**
 * 2026-12-14 cursor edit: drafting_table → Diegesis MENU 站（挂 OG blueprint_workbench）
 * 菜单槽（TE 在前）：0 空蓝图入，1 出
 */
public final class DraftingTableStations {
    public static final String INPUT = "input";
    public static final String RESULT = "result";

    public static final Identifier STATION_ID = Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "drafting_table");
    public static final Identifier DRAFTING_TABLE_BLOCK = Identifier.fromNamespaceAndPath("overgeared", "drafting_table");
    public static final Identifier BLUEPRINT_MENU = Identifier.fromNamespaceAndPath("overgeared", "blueprint_workbench");

    private DraftingTableStations() {
    }

    /** 仅客户端调用（MENU 权威站）。 */
    public static void registerClient() {
        Diegesis.station(STATION_ID)
                .block(() -> StationDiagnostics.requireBlock(DRAFTING_TABLE_BLOCK))
                .orientation(StationType.Orientation.PLAYER)
                .reach(4.5)
                .schema(StationSchema.builder()
                        .slots(INPUT, 1)
                        .output(RESULT)
                        .build())
                .menu(MenuBinding.named(BLUEPRINT_MENU)
                        .slots(INPUT, 0, 1)
                        .output(RESULT, 1)
                        .build())
                .scene(Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "drafting_table"))
                .register();

        DiegesisClient.registerBehavior(STATION_ID, view -> new DraftingTableBehavior());
        HandsOnOvergearedMod.LOGGER.info("Registered drafting_table Diegesis station (menu={})", BLUEPRINT_MENU);
    }
}
