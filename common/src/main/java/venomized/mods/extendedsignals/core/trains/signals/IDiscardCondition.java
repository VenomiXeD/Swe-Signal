package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.model.rule.ISignalScoutContext;

public interface IDiscardCondition extends ITaggableCondition {
    boolean condition(ISignalScoutContext context);
}
