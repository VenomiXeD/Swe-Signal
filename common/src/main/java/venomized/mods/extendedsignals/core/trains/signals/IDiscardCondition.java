package venomized.mods.extendedsignals.core.trains.signals;

import net.neoforged.neoforge.common.conditions.ICondition;
import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;

public interface IDiscardCondition extends ITaggableCondition {
    boolean condition(IRuleEvaluationContext context);
}
