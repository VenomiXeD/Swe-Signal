package venomized.mods.extendedsignals.core.block.entity.railway;

import com.simibubi.create.content.trains.graph.EdgePointType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.ISignalItemInteractable;
import venomized.mods.extendedsignals.core.trains.tracks.points.CoreEdgePoints;
import venomized.mods.extendedsignals.core.trains.tracks.points.SpeedModifier;

public class BlockEntityEdgePointSpeedModifier extends BlockEntityTrackEdgePoint<SpeedModifier> implements ISignalItemInteractable {
    public BlockEntityEdgePointSpeedModifier(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    /**
     * @return
     */
    @Override
    public EdgePointType<SpeedModifier> getEdgePointType() {
        return CoreEdgePoints.SPEED_MODIFIER;
    }

    /**
     * @return
     */
    @Override
    public boolean isSource() {
        return false;
    }

    /**
     * @return
     */
    @Override
    public boolean isReader() {
        return false;
    }

    /**
     * @param mode
     * @param context
     * @return
     */
    @Override
    public InteractionResult onSignalToolInteract(SignalTunerMode mode, UseOnContext context) {
        if (mode != SignalTunerMode.CONFIGURE)
            return ISignalItemInteractable.super.onSignalToolInteract(mode, context);

        return InteractionResult.sidedSuccess(context.getLevel().isClientSide());
    }
}
