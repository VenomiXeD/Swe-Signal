package venomized.mods.extendedsignals.core.trains.tracks.points;

import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.model.rule.IEvaluationContext;

public interface ITrainSpeedModifier {
    void applySpeedForTrain(boolean front, IEvaluationContext context, ITrain train);
}
