package venomized.mods.extendedsignals.core.create.tracks.points;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;

public interface ITrackEdgePoint {
    default TrackEdgePoint self() {
        return (TrackEdgePoint) this;
    }
}
