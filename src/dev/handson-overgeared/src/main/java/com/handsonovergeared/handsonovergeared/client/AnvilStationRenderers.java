package com.handsonovergeared.handsonovergeared.client;

import com.pockyl.diegesis.api.client.DiegesisClient;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * 2026-12-14 cursor edit: Hands-On 占用砧时禁 BER——isSceneDrawn / Focus / 已开菜单 任一成立即屏蔽
 */
public final class AnvilStationRenderers {
    private AnvilStationRenderers() {
    }

    public static boolean suppressBer(BlockEntity blockEntity) {
        if (blockEntity == null || !isSmithingAnvil(blockEntity)) {
            return false;
        }
        return suppressAt(blockEntity.getBlockPos());
    }

    public static boolean suppressAt(BlockPos pos) {
        if (pos == null) {
            return false;
        }
        if (DiegesisClient.isSceneDrawn(pos)) {
            return true;
        }
        if (DiegesisClient.focusedStation().map(view -> pos.equals(view.pos())).orElse(false)) {
            return true;
        }
        return DiegesisClient.station(pos)
                .map(view -> view.menu() != null || view.isInUse())
                .orElse(false);
    }

    private static boolean isSmithingAnvil(BlockEntity blockEntity) {
        String className = blockEntity.getClass().getName();
        if (className.contains("SmithingAnvil")) {
            return true;
        }
        Identifier id = BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(blockEntity.getType());
        return id != null && "overgeared".equals(id.getNamespace()) && id.getPath().contains("smithing_anvil");
    }
}
