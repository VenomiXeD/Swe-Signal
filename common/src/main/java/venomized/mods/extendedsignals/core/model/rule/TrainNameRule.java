package venomized.mods.extendedsignals.core.model.rule;

import net.minecraft.nbt.CompoundTag;

public class TrainNameRule extends StringPatternRule<TrainNameRule> {
    public TrainNameRule(RuleType<TrainNameRule> selfRuleType) {
        super(selfRuleType);
    }

    /**
     * @param context
     * @return
     */
    @Override
    public boolean evaluate(IRuleEvaluationContext context) {
        if (getPattern() == null)
            return false;
        return getPattern().asMatchPredicate().test(context.trainData().name());
    }
}
