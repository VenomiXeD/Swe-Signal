package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;

public interface ISpeedCondition extends ITaggableCondition {
    void setSpeedKph(double kph);
    double speed();

    boolean condition(IRuleEvaluationContext context);
}
