package venomized.mods.extendedsignals.core.model.rule.types;

import net.minecraft.nbt.CompoundTag;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;
import venomized.mods.extendedsignals.core.model.rule.RuleType;

public class NotRule extends Rule<NotRule> {
    private IRule rule;

    public NotRule(RuleType<NotRule> selfRuleType) {
        super(selfRuleType);
    }

    public NotRule withRule(IRule rule) {
        this.rule = rule;
        return this;
    }

    /**
     * @return
     */
    @Override
    public boolean evaluate(IRuleEvaluationContext context) {
        if (rule == null)
            return false;

        return !rule.evaluate(context);
    }

    /**
     * @param tag
     */
    @Override
    public void writeToNbt(CompoundTag tag) {
        if (rule == null)
            return;

        tag.put("rule", rule.serialize());
    }

    /**
     * @param tag
     */
    @Override
    public void readFromNbt(CompoundTag tag) {
        if (!tag.contains("rule"))
            return;

        rule = IRule.deserialize(tag.getCompound("rule"));
    }
}
