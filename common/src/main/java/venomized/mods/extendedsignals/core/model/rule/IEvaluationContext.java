package venomized.mods.extendedsignals.core.model.rule;

import venomized.mods.extendedsignals.core.api.ITrain;

public interface IEvaluationContext {
    ITrain trainData();

    boolean direction();
}
