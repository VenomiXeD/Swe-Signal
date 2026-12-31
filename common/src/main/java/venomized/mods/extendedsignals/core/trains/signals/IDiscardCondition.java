package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.model.rule.IEvaluationContext;

public interface IDiscardCondition extends ITaggableCondition {
    boolean condition(IEvaluationContext context);
}
