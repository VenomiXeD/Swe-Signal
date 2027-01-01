package venomized.mods.extendedsignals.core.trains.signals;

import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;
import venomized.mods.extendedsignals.core.trains.tracks.points.ITrackEdgePoint;

import java.util.List;

public record ScoutedEdgePoint(
        ITrackEdgePoint boundary,
        boolean primary,
        boolean obstacle,
        double distance,
        List<ISpeedCondition> predictedConditions
) implements ITrackEdgePointReference {
    public ScoutedEdgePoint(ITrackEdgePoint boundary,
                            boolean primary,
                            boolean obstacle,
                            double distance) {
        this(boundary, primary, obstacle, distance, new ReferenceArrayList<>());
    }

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
