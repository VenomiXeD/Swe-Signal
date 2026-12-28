package venomized.mods.extendedsignals.core.trains.tracks.points;


import net.minecraft.network.chat.Component;
import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

import javax.annotation.Nullable;

public interface IExtendedEdgePoint extends ITrackEdgePoint {
    Component getName();

    default Component getDescription() {
        return Component.empty();
    }

    default boolean aligned(boolean direction) {
        return false;
    }

    default void onSignalScout(boolean direction, @Nullable SignalStateNode newState, final ITrain train, double distance) {
    }

    default void onSignalCrossedImmediate(boolean direction, @Nullable SignalStateNode signalState, ITrain train) {
    }

    default void onSignalCrossedFrontDelayed(boolean direction, @Nullable SignalStateNode signalState, ITrain train) {
    }

    default void onSignalCrossedLate(boolean direction, @Nullable SignalStateNode signalState, ITrain train) {
    }
}
