package venomized.mods.extendedsignals.core.block.entity.railway;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.ISignalItemInteractable;
import venomized.mods.extendedsignals.core.create.tracks.points.CoreEdgePoints;
import venomized.mods.extendedsignals.core.create.tracks.points.SpeedModifier;

import java.util.List;

public class BlockEntityEdgePointSpeedModifier extends BlockEntityTrackEdgePoint<SpeedModifier> implements ISignalItemInteractable {
    public BlockEntityEdgePointSpeedModifier(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, CoreEdgePoints.SPEED_MODIFIER);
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
