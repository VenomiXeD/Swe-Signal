package venomized.mods.extendedsignals.core.block.entity;

import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;

public interface IEdgePointBlockEntity {
    TrackTargetingBehaviour<?> getTrackTargetingBehavior();
}
