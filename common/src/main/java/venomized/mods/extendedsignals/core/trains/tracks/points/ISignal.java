package venomized.mods.extendedsignals.core.trains.tracks.points;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import net.minecraft.world.level.LevelAccessor;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.ExtendedSignalsConfig;
import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

public interface ISignal extends ITrackEdgePointExtension {
    boolean isMainSignal(boolean front);

    default boolean isDistantSignal(boolean front) {
        return true;
    } // TODO: Allow signals to determine if they're a distant signal too

    void setMainSignal(LevelAccessor level, boolean front, boolean mainSignal);

    boolean isBlockSignalMode(boolean front);

    void setBlockSignalMode(LevelAccessor level, boolean front, boolean blockSignalMode);

    String signalLabel(boolean front);

    void setSignalLabel(LevelAccessor level, boolean front, String signalLabel);

    default int reversionDelay(boolean front) {
        return ExtendedSignalsConfig.SERVER.signalPassedStateChangeDelay.getAsInt();
    }

    void setReversionDelay(LevelAccessor level, boolean front, int reversionDelay);

    default double waitingDistance(boolean front) {
        return 0;
    }

    default void setWaitingDistance(LevelAccessor level, boolean front, double distance) {
    }

    /**
     * @param direction
     * @param newState
     * @param train
     * @param distance
     */
    @Override
    default void onSignalScout(boolean direction, SignalStateNode newState, final ITrain train, double distance) {
        ExtendedSignals.serverNetworkCache().synchronize(newState);
    }

    /**
     * @param direction
     * @param signalState
     * @param train
     */
    @Override
    default void onSignalCrossedFrontDelayed(boolean direction, SignalStateNode signalState, ITrain train) {
        if (signalState == null)
            return;

        ExtendedSignals.serverNetworkCache().synchronize(signalState.toStop());
    }

    /**
     * @param direction
     * @param signalState
     * @param train
     */
    @Override
    default void onSignalCrossedLate(boolean direction, SignalStateNode signalState, ITrain train) {
    }

    default SignalStateNode currentSignalState(boolean front) {
        return SignalStateNode.fromCache(((TrackEdgePoint) this).id, front);
    }
}
