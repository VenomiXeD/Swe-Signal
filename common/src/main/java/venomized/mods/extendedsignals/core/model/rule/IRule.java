package venomized.mods.extendedsignals.core.model.rule;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;

public interface IRule {
    ResourceLocation id();

    boolean evaluate(IRuleEvaluationContext context);

    default void writeToNbt(CompoundTag tag) {
    }

    default void readFromNbt(CompoundTag tag) {
    }

    default CompoundTag serialize() {
        return Rules.serialize(this);
    }

    static IRule deserialize(CompoundTag tag) {
        return Rules.deserialize(tag);
    }
}
