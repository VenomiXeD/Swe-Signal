package venomized.mods.extendedsignals.core.model.rule.types;

import venomized.mods.extendedsignals.core.model.rule.ISignalScoutContext;
import venomized.mods.extendedsignals.core.model.rule.RuleType;

public class TrainNameRule extends StringPatternRule<TrainNameRule> {
    public TrainNameRule(RuleType<TrainNameRule> selfRuleType) {
        super(selfRuleType);
    }

    /**
     * @param context
     * @return
     */
    @Override
    public boolean evaluate(ISignalScoutContext context) {
        if (getPattern() == null)
            return false;
        return getPattern().asMatchPredicate().test(context.trainData().name());
    }
}
