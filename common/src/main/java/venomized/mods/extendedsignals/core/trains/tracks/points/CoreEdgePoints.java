package venomized.mods.extendedsignals.core.trains.tracks.points;

import com.simibubi.create.content.trains.graph.EdgePointType;
import venomized.mods.extendedsignals.core.ExtendedSignals;

public final class CoreEdgePoints {
    public static final EdgePointType<RepeaterSignalEdgePoint> REPEATER = EdgePointType.register(
            ExtendedSignals.res("repeater"), RepeaterSignalEdgePoint::new
    );
    public static final EdgePointType<SpeedModifier> SPEED_MODIFIER = EdgePointType.register(
            ExtendedSignals.res("speed"), SpeedModifier::new
    );
    public static final EdgePointType<PathTrainDetector> PATH_TRAIN_DETECTOR = EdgePointType.register(
            ExtendedSignals.res("path_train_detector"), PathTrainDetector::new
    );
    public static final EdgePointType<PathIdentifierEdgePoint> PATH_IDENTIFIER = EdgePointType.register(
            ExtendedSignals.res("path_identifier"), PathIdentifierEdgePoint::new
    );

    public static void init() {
    }
}
