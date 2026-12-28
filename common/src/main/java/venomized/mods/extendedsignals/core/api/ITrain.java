package venomized.mods.extendedsignals.core.api;

import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.entity.TravellingPoint;
import com.simibubi.create.content.trains.graph.TrackGraph;
import venomized.mods.extendedsignals.core.mixin_interfaces.INavigation;
import venomized.mods.extendedsignals.core.trains.signals.SignalScout;
import venomized.mods.extendedsignals.core.util.TrackedValue;

import java.util.Collection;
import java.util.UUID;

public interface ITrain {
    TrackedValue<Double> trackedSpeed();

    SignalScout signalScout();

    INavigation navigation();

    boolean isManual();

    static ITrain createTrain(Train train) {
        return (ITrain) train;
    }

    Collection<ITrackEdgePointReference> passedEdgePoints();

    default Collection<ITrackEdgePointReference> scoutedEdgePoints() {
        return signalScout().scoutedEdgePoints().stream().map(ITrackEdgePointReference.class::cast).toList();
    }

    default Collection<ITrackEdgePointReference> journeyEdgePoints() {
        return signalScout().allPoints();
    }

    UUID trainUUID();

    String name();

    int carriageCount();

    double speed();

    TrackGraph graph();

    TravellingPoint leadingPoint();
}
