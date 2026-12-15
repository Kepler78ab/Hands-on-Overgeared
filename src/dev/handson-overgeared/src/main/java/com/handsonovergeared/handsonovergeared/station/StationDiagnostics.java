package com.handsonovergeared.handsonovergeared.station;

import com.handsonovergeared.handsonovergeared.HandsOnOvergearedMod;
import com.pockyl.diegesis.api.client.MenuRefusal;
import com.pockyl.diegesis.api.client.StationView;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 2026-12-14 cursor edit: late 绑定勿回 AIR（会被 Diegesis 永久缓存）；未就绪回 null 重试
 */
public final class StationDiagnostics {
    private StationDiagnostics() {
    }

    public static Block requireBlock(Identifier id) {
        Block block = BuiltInRegistries.BLOCK.getValue(id);
        if (block == null || block == Blocks.AIR) {
            HandsOnOvergearedMod.LOGGER.error(
                    "Diegesis station block {} unresolved (got AIR). MENU claim will fail until Overgeared is present.",
                    id);
            return Blocks.AIR;
        }
        HandsOnOvergearedMod.LOGGER.info("Diegesis station block {} -> {}", id, BuiltInRegistries.BLOCK.getKey(block));
        return block;
    }

    /**
     * Diegesis {@code blocks(Supplier)}：找到任意候选则缓存；全无则 {@code null}（未就绪，下次再问）。
     * 切勿返回空列表——空列表会被当成最终答案永久缓存。
     */
    public static Collection<Block> resolveBlocksOrNull(Identifier... ids) {
        List<Block> found = new ArrayList<>(ids.length);
        for (Identifier id : ids) {
            Block block = BuiltInRegistries.BLOCK.getValue(id);
            if (block != null && block != Blocks.AIR) {
                found.add(block);
                HandsOnOvergearedMod.LOGGER.info(
                        "Diegesis station block {} -> {}", id, BuiltInRegistries.BLOCK.getKey(block));
            }
        }
        if (found.isEmpty()) {
            return null;
        }
        return found;
    }

    public static boolean isStoneSmithingAnvil(Block block) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        if (id == null || !"overgeared".equals(id.getNamespace())) {
            return false;
        }
        String path = id.getPath();
        // 1.7.0+ stone_smithing_anvil；更早 / alias：stone_anvil
        return "stone_smithing_anvil".equals(path) || "stone_anvil".equals(path);
    }

    public static boolean isBlueprintSmithingAnvil(Block block) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        if (id == null || !"overgeared".equals(id.getNamespace())) {
            return false;
        }
        String path = id.getPath();
        if (isStoneSmithingAnvil(block)) {
            return false;
        }
        // iron / 旧 smithing_anvil / tier_a|b_smithing_anvil
        return "iron_smithing_anvil".equals(path)
                || "smithing_anvil".equals(path)
                || path.endsWith("_smithing_anvil");
    }

    public static void logMenuRefused(StationView view, MenuRefusal why) {
        HandsOnOvergearedMod.LOGGER.warn(
                "Diegesis MENU refused at {} station={}: {} (vanilla GUI may show)",
                view.pos().toShortString(),
                view.type() != null ? view.type().toString() : "?",
                why);
    }
}
