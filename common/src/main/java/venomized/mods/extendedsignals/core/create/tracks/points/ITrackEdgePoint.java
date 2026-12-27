package venomized.mods.extendedsignals.core.create.tracks.points;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;

import javax.sound.midi.Track;

public interface ITrackEdgePoint {
    default TrackEdgePoint self() {
        return (TrackEdgePoint) this;
    }
}
