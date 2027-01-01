package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.model.rule.ISignalScoutContext;

public interface ISpeedCondition extends ITaggableCondition {
    void setSpeedKph(double kph);
    double speed();

    boolean condition(ISignalScoutContext context);
}
