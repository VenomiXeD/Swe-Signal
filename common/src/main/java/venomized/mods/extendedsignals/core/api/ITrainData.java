package venomized.mods.extendedsignals.core.api;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;

import java.util.stream.Stream;

public interface ITrainData {
    int carriageCount();

    EdgePointCollection<TrackEdgePoint> passedEdgePoints();

    EdgePointCollection<TrackEdgePoint> scoutedEdgePoints();

    default EdgePointCollection<TrackEdgePoint> pathEdgePoints() {
        return new EdgePointCollection<>(Stream.concat(passedEdgePoints().stream(), scoutedEdgePoints().stream()).toList());
    }

    String name();
}
