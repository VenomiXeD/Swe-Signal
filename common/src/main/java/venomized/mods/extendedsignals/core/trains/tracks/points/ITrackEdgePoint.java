package venomized.mods.extendedsignals.core.trains.tracks.points;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;

public interface ITrackEdgePoint {
    default TrackEdgePoint self() {
        return (TrackEdgePoint) this;
    }
}
