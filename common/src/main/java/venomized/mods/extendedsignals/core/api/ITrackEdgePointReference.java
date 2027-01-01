package venomized.mods.extendedsignals.core.api;

import venomized.mods.extendedsignals.core.trains.tracks.points.ITrackEdgePoint;

public interface ITrackEdgePointReference {
    ITrackEdgePoint reference();

    boolean direction();
}
