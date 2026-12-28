package venomized.mods.extendedsignals.core.block.entity;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;

public interface IEdgePointBlockEntity<T extends TrackEdgePoint> {
    TrackTargetingBehaviour<T> getTrackTargetingBehavior();
}
