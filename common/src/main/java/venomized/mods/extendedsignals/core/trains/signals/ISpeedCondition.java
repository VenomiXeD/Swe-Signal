package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;

public interface ISpeedCondition {
    double speed();

    boolean condition(IRuleEvaluationContext context);
}
