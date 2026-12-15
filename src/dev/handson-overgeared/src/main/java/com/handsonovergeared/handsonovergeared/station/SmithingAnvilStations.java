package com.handsonovergeared.handsonovergeared.station;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import com.pockyl.diegesis.api.Diegesis;
import com.pockyl.diegesis.api.client.DiegesisClient;
import com.pockyl.diegesis.api.state.StationSchema;
import com.pockyl.diegesis.api.station.MenuBinding;
import com.pockyl.diegesis.api.station.StationType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

/**
 * 2026-12-14 cursor edit: 兼容 OG 1.7.0 改名——石/铁新旧 ID + smithing_anvil 标签；
 * late 解析失败回 null，避免 AIR/空列表被永久缓存（jar+外置 OG 常见）
 */
public final class SmithingAnvilStations {
    public static final String HAMMER = "hammer_slot";
    public static final String GRID = "grid";
    public static final String RESULT = "result";
    public static final String BLUEPRINT = "blueprint";

    private static final Identifier MENU = AnvilOpenLogic.SMITHING_ANVIL_MENU;
    private static final TagKey<Block> SMITHING_ANVIL_TAG =
            TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("overgeared", "smithing_anvil"));

    /** 1.7.0+ 正式 id + 更早 alias */
    private static final Identifier[] STONE_IDS = {
            Identifier.fromNamespaceAndPath("overgeared", "stone_smithing_anvil"),
            Identifier.fromNamespaceAndPath("overgeared", "stone_anvil")
    };
    private static final Identifier[] IRON_IDS = {
            Identifier.fromNamespaceAndPath("overgeared", "iron_smithing_anvil"),
            Identifier.fromNamespaceAndPath("overgeared", "smithing_anvil"),
            Identifier.fromNamespaceAndPath("overgeared", "tier_a_smithing_anvil"),
            Identifier.fromNamespaceAndPath("overgeared", "tier_b_smithing_anvil")
    };

    public static final Identifier STONE_STATION =
            Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "stone_smithing_anvil");
    public static final Identifier IRON_STATION =
            Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "iron_smithing_anvil");

    private SmithingAnvilStations() {
    }

    public static void registerClient() {
        registerStone();
        registerIron();
        HandsOnOvergearedMod.LOGGER.info(
                "Registered smithing anvil Diegesis stations (menu={}, stoneIds={}, ironIds={})",
                MENU, STONE_IDS.length, IRON_IDS.length);
    }

    private static void registerStone() {
        // 无蓝图：0 锤 / 1–9 网格 / 10 出
        Diegesis.station(STONE_STATION)
                .blocks(() -> StationDiagnostics.resolveBlocksOrNull(STONE_IDS))
                .tag(SMITHING_ANVIL_TAG)
                .when(state -> StationDiagnostics.isStoneSmithingAnvil(state.getBlock()))
                .orientation(StationType.Orientation.PLAYER)
                .reach(4.5)
                .openWhen(AnvilOpenLogic::shouldOpenStation)
                .schema(StationSchema.builder()
                        .slots(HAMMER, 1)
                        .slots(GRID, 9)
                        .output(RESULT)
                        .build())
                .menu(MenuBinding.named(MENU)
                        .slots(HAMMER, 0, 1)
                        .slots(GRID, 1, 9)
                        .output(RESULT, 10)
                        .build())
                .scene(Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "stone_smithing_anvil"))
                .register();
        DiegesisClient.registerBehavior(STONE_STATION, view -> new SmithingAnvilBehavior(false));
    }

    private static void registerIron() {
        // 有蓝图：0 锤 / 1 蓝图 / 2–10 网格 / 11 出（iron / 旧 smithing_anvil / tier_a|b）
        Diegesis.station(IRON_STATION)
                .blocks(() -> StationDiagnostics.resolveBlocksOrNull(IRON_IDS))
                .tag(SMITHING_ANVIL_TAG)
                .when(state -> StationDiagnostics.isBlueprintSmithingAnvil(state.getBlock()))
                .orientation(StationType.Orientation.PLAYER)
                .reach(4.5)
                .openWhen(AnvilOpenLogic::shouldOpenStation)
                .schema(StationSchema.builder()
                        .slots(HAMMER, 1)
                        .slots(BLUEPRINT, 1)
                        .slots(GRID, 9)
                        .output(RESULT)
                        .build())
                .menu(MenuBinding.named(MENU)
                        .slots(HAMMER, 0, 1)
                        .slots(BLUEPRINT, 1, 1)
                        .slots(GRID, 2, 9)
                        .output(RESULT, 11)
                        .build())
                .scene(Identifier.fromNamespaceAndPath(HandsOnOvergearedMod.MOD_ID, "iron_smithing_anvil"))
                .register();
        DiegesisClient.registerBehavior(IRON_STATION, view -> new SmithingAnvilBehavior(true));
    }
}
