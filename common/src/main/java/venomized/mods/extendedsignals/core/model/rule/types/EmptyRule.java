package venomized.mods.extendedsignals.core.model.rule.types;

import net.minecraft.nbt.CompoundTag;
import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;
import venomized.mods.extendedsignals.core.model.rule.RuleType;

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
