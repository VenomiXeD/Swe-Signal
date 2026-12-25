package venomized.mods.extendedsignals.core.create.tracks.points;

import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelAccessor;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.ExtendedSignalsConfig;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

public interface ISignal extends IExtendedEdgePoint {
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

    /**
     * @param direction
     * @param newState
     * @param train
     * @param distance
     */
    @Override
    default void onSignalScout(Direction.AxisDirection direction, SignalStateNode newState, final Train train, double distance) {
        ExtendedSignals.serverNetworkCache().synchronize(newState);
    }

    /**
     * @param direction
     * @param signalState
     * @param train
     */
    @Override
    default void onSignalCrossedFrontDelayed(Direction.AxisDirection direction, SignalStateNode signalState, Train train) {
        if (signalState == null)
            return;

        ExtendedSignals.serverNetworkCache().synchronize(signalState.passed());
    }

    /**
     * @param direction
     * @param signalState
     * @param train
     */
    @Override
    default void onSignalCrossedLate(Direction.AxisDirection direction, SignalStateNode signalState, Train train) {
    }

    default SignalStateNode currentSignalState(boolean front) {
        return SignalStateNode.fromCache(((TrackEdgePoint) this).id, front);
    }
}
