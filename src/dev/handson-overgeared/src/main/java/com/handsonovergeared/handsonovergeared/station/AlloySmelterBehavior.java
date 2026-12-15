package com.handsonovergeared.handsonovergeared.station;

import com.pockyl.diegesis.api.client.MenuAccess;
import com.pockyl.diegesis.api.client.MenuRefusal;
import com.pockyl.diegesis.api.client.NodeView;
import com.pockyl.diegesis.api.client.StationBehavior;
import com.pockyl.diegesis.api.client.StationView;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.lang.reflect.Method;
import java.util.Optional;

/**
 * 2026-12-14 cursor edit: 合金炉——舱门开合 + LIT 换 body；热键栏高亮非空堆
 */
public final class AlloySmelterBehavior implements StationBehavior {
    private static final float DOOR_SECONDS = 0.35F;
    private static final float HATCH_OPEN_X = -95.0F;

    private float doors;
    private boolean opening;
    private Boolean lit;

    @Override
    public void onSceneReady(StationView view) {
        view.setInventoryFilter(stack -> !stack.isEmpty());
    }

    @Override
    public void onMenuRefused(StationView view, MenuRefusal why) {
        StationDiagnostics.logMenuRefused(view, why);
    }

    @Override
    public void onOpen(StationView view) {
        opening = true;
        view.playSound(SoundEvents.IRON_TRAPDOOR_OPEN, "body", 0.25F, 0.9F);
    }

    @Override
    public void onClose(StationView view) {
        opening = false;
        view.playSound(SoundEvents.IRON_TRAPDOOR_CLOSE, "body", 0.25F, 0.85F);
    }

    @Override
    public boolean holdsBlock(StationView view) {
        return !view.isInUse() && doors > 0.0F;
    }

    @Override
    public void frame(StationView view, float deltaSeconds) {
        boolean shown = view.isBlockHidden();
        boolean burning = isLit(view);
        lit = burning;
        node(view, "body").ifPresent(off -> off.setVisible(shown && !burning));
        node(view, "body_on").ifPresent(on -> on.setVisible(shown && burning));

        doors = Mth.clamp(doors + (opening ? deltaSeconds : -deltaSeconds) / DOOR_SECONDS, 0.0F, 1.0F);
        float eased = doors * doors * (3.0F - 2.0F * doors);
        node(view, "hatch").ifPresent(hatch -> {
            hatch.setVisible(shown);
            hatch.rotateTo(HATCH_OPEN_X * eased, 0.0F, 0.0F, 0.0F);
        });
    }

    private static boolean isLit(StationView view) {
        MenuAccess menu = view.menu();
        if (menu != null && menu.handle() != null) {
            AbstractContainerMenu handle = menu.handle();
            // 合金炉 isLit；铸造炉 isBurning；失败再读方块 LIT
            for (String name : new String[]{"isLit", "isBurning"}) {
                try {
                    Method m = handle.getClass().getMethod(name);
                    Object value = m.invoke(handle);
                    if (value instanceof Boolean b) {
                        return b;
                    }
                } catch (ReflectiveOperationException ignored) {
                }
            }
        }
        BlockState state = view.level().getBlockState(view.pos());
        return state.hasProperty(BlockStateProperties.LIT) && state.getValue(BlockStateProperties.LIT);
    }

    private static Optional<NodeView> node(StationView view, String id) {
        return view.node(id);
    }
}
