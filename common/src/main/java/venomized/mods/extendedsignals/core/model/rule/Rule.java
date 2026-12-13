package venomized.mods.extendedsignals.core.model.rule;

import net.minecraft.resources.ResourceLocation;

public abstract class Rule<S extends IRule> implements IRule {
    private final RuleType<S> ruleType;

    /**
     * @return
     */
    @Override
    public ResourceLocation id() {
        return ruleType.id();
    }

    public Rule(RuleType<S> selfRuleType) {
        ruleType = selfRuleType;
    }
}
