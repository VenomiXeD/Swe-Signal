package venomized.mods.extendedsignals.core.model.rule;

import net.minecraft.nbt.CompoundTag;

public class EmptyRule extends Rule<EmptyRule> {
    public EmptyRule(RuleType<EmptyRule> selfRuleType) {
        super(selfRuleType);
    }

    /**
     * @return
     */
    @Override
    public boolean evaluate(IRuleEvaluationContext context) {
        return false;
    }

    /**
     * @param tag
     */
    @Override
    public void writeToNbt(CompoundTag tag) {

    }

    /**
     * @param tag
     */
    @Override
    public void readFromNbt(CompoundTag tag) {

    }
}
