package venomized.mods.extendedsignals.core.model.rule.types;

import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;
import venomized.mods.extendedsignals.core.model.rule.RuleType;

public class AndRule extends CompositeRule<AndRule> {
    public AndRule(RuleType<AndRule> selfRuleType) {
        super(selfRuleType);
    }

    /**
     * @return
     */
    @Override
    public boolean evaluate(IRuleEvaluationContext context) {
        for (IRule rule : children()) {
            if (!rule.evaluate(context)) {
                return false;
            }
        }
        return true;
    }
}
