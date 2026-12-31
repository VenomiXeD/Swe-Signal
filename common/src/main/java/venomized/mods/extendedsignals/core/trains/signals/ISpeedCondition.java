package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.model.rule.IEvaluationContext;

public interface ISpeedCondition extends ITaggableCondition {
    void setSpeedKph(double kph);
    double speed();

    boolean condition(IEvaluationContext context);
}
