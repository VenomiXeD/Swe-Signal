package venomized.mods.extendedsignals.core.api;

import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.entity.TravellingPoint;
import com.simibubi.create.content.trains.graph.TrackGraph;
import venomized.mods.extendedsignals.core.mixin_interfaces.INavigation;
import venomized.mods.extendedsignals.core.trains.signals.ISpeedCondition;
import venomized.mods.extendedsignals.core.trains.signals.SignalScout;
import venomized.mods.extendedsignals.core.util.TrackedValue;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;

public interface ITrain {
    static ITrain castCreateTrain(Train train) {
        return (ITrain) train;
    }

    TrackedValue<Double> trackedSpeed();

    SignalScout signalScout();

    INavigation navigation();

    boolean isManual();

    Map<String, ISpeedCondition> passedSpeedConditions();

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

    double topSpeed();

    double speed();

    void setSpeed(double speed);

    double throttle();

    void setThrottle(double throttle);

    TrackGraph graph();

    TravellingPoint leadingPoint();
}
