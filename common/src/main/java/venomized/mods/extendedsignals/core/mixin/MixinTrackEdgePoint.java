package venomized.mods.extendedsignals.core.mixin;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import org.spongepowered.asm.mixin.Mixin;
import venomized.mods.extendedsignals.core.block.entity.dynamic.BoolProperty;
import venomized.mods.extendedsignals.core.create.tracks.points.ITrackEdgePoint;

@Mixin(TrackEdgePoint.class)
public abstract class MixinTrackEdgePoint implements ITrackEdgePoint {
}
