package venomized.mods.extendedsignals.core.block.entity.railway;

import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.IEdgePointBlockEntity;
import venomized.mods.extendedsignals.core.block.entity.dynamic.PointModifierProperties;
import venomized.mods.extendedsignals.core.block.entity.dynamic.TextProperty;
import venomized.mods.extendedsignals.core.create.tracks.points.CoreEdgePoints;
import venomized.mods.extendedsignals.core.create.tracks.points.PathIdentifierEdgePoint;

import java.nio.file.Path;
import java.util.List;

public class BlockEntityPathIdentifier extends BlockEntityTrackEdgePoint<PathIdentifierEdgePoint> {
    private TrackTargetingBehaviour<PathIdentifierEdgePoint> edgePoint;

    public BlockEntityPathIdentifier(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, CoreEdgePoints.PATH_IDENTIFIER);
    }

    /**
     * @param behaviours
     */
    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        behaviours.add(edgePoint = new TrackTargetingBehaviour<>(this, CoreEdgePoints.PATH_IDENTIFIER));
    }

    /**
     * @return
     */
    @Override
    public TrackTargetingBehaviour<PathIdentifierEdgePoint> getTrackTargetingBehavior() {
        return edgePoint;
    }
}
