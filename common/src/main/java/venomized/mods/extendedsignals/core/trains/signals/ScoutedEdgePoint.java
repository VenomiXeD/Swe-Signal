package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;
import venomized.mods.extendedsignals.core.trains.tracks.points.ITrackEdgePoint;

public record ScoutedEdgePoint(
        ITrackEdgePoint boundary,
        boolean primary,
        boolean obstacle,
        double distance
) implements ITrackEdgePointReference {
    /**
     * @return
     */
    @Override
    public ITrackEdgePoint reference() {
        return boundary();
    }

    /**
     * @return
     */
    @Override
    public boolean direction() {
        return primary();
    }
}
