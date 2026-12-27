package venomized.mods.extendedsignals.core.model.rule.types;

import net.minecraft.resources.ResourceLocation;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.RuleType;

public abstract class Rule<S extends IRule> implements IRule {
    private final RuleType<S> ruleType;

    @Override
    public ResourceLocation id() {
        return ruleType.id();
    }

    public Rule(RuleType<S> selfRuleType) {
        ruleType = selfRuleType;
    }
}
