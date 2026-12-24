package venomized.mods.extendedsignals.core.model.rule;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilder;

public interface IRule {
    ResourceLocation id();

    default RuleType<? extends IRule> type() {
        return Rules.getRule(id());
    }

    boolean evaluate(IRuleEvaluationContext context);

    void writeToNbt(CompoundTag tag);

    void readFromNbt(CompoundTag tag);

    default CompoundTag serialize() {
        return Rules.serialize(this);
    }

    static IRule deserialize(CompoundTag tag) {
        return Rules.deserialize(tag);
    }

    static IRule copy(IRule rule) {

        return deserialize(rule.serialize());
    }
}
