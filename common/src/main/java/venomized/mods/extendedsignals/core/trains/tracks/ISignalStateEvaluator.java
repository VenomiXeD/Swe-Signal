package venomized.mods.extendedsignals.core.trains.tracks;

import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

import javax.annotation.Nullable;

public interface ISignalStateEvaluator {
    SignalStateNode evaluateSignalState(
            boolean direction,
            @Nullable SignalStateNode upcomingSignal,
            ITrain train
    );
}
