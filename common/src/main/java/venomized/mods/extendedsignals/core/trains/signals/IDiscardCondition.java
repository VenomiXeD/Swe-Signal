package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;

public interface IDiscardCondition {
    boolean condition(IRuleEvaluationContext context);
}
