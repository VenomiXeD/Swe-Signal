package venomized.mods.extendedsignals.core.block.entity.railway;

import com.simibubi.create.api.contraption.transformable.TransformableBlockEntity;
import com.simibubi.create.content.contraptions.StructureTransform;
import com.simibubi.create.content.trains.graph.EdgePointType;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.IEdgePointBlockEntity;
import venomized.mods.extendedsignals.core.block.entity.ISignalItemInteractable;

import java.util.List;

public abstract class BlockEntityTrackEdgePoint<T extends TrackEdgePoint> extends SmartBlockEntity implements IEdgePointBlockEntity<T>, TransformableBlockEntity {
    private final EdgePointType<T> edgePointType;
    private TrackTargetingBehaviour<T> trackEdgePoint;

    public BlockEntityTrackEdgePoint(BlockEntityType<?> type, BlockPos pos, BlockState state, EdgePointType<T> edgePointType) {
        super(type, pos, state);
        this.edgePointType = edgePointType;
    }

    /**
     * @param behaviours
     */
    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        behaviours.add(trackEdgePoint = new TrackTargetingBehaviour<>(this, edgePointType));
    }

    /**
     * @return
     */
    @Override
    public TrackTargetingBehaviour<T> getTrackTargetingBehavior() {
        return trackEdgePoint;
    }

    /**
     * @param blockEntity
     * @param transform
     */
    @Override
    public void transform(BlockEntity blockEntity, StructureTransform transform) {
        trackEdgePoint.transform(blockEntity, transform);
    }
}
