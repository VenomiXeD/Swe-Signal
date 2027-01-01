package venomized.mods.extendedsignals.core.trains.tracks.points;

import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.model.rule.ISignalScoutContext;

public interface ITrainSpeedModifier {
    void applySpeedForTrain(boolean front, ISignalScoutContext context, ITrain train);
}
