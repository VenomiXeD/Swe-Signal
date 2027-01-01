package venomized.mods.extendedsignals.core.trains.signals;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import venomized.mods.extendedsignals.core.trains.tracks.points.ITrackEdgePointExtension;

@AllArgsConstructor
@Getter
@Setter
public final class DelayedSignalCrossTrigger {
    int remainingDelayTicks;
    boolean primary;
    ITrackEdgePointExtension signalBoundary;
}
