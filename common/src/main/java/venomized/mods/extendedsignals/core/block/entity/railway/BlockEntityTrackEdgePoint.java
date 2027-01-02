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

import java.util.List;

public abstract class BlockEntityTrackEdgePoint<T extends TrackEdgePoint> extends SmartBlockEntity implements IEdgePointBlockEntity<T>, TransformableBlockEntity {
    private TrackTargetingBehaviour<T> trackEdgePoint;

    public BlockEntityTrackEdgePoint(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    /**
     * @param behaviours
     */
    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        behaviours.add(trackEdgePoint = new TrackTargetingBehaviour<>(this, getEdgePointType()));
    }

    abstract public EdgePointType<T> getEdgePointType();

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
