package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;
import venomized.mods.extendedsignals.core.trains.tracks.points.ISignalSpeedModifier;
import venomized.mods.extendedsignals.core.trains.tracks.points.ITrackEdgePoint;

public record PassedEdgePoint(ITrackEdgePoint point, boolean primary) implements ITrackEdgePointReference {
    /**
     * @return
     */
    @Override
    public ITrackEdgePoint reference() {
        return point();
    }

    /**
     * @return
     */
    @Override
    public boolean direction() {
        return primary();
    }
}
