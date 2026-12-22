package venomized.mods.extendedsignals.core.item.component;

import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.util.ExtraCodecs;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.item.ExtendedSignalsItems;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.Rule;
import venomized.mods.extendedsignals.core.model.rule.Rules;

public record RuleComponent(@Nullable IRule rootRule) {
    public static final Codec<RuleComponent> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Rules.CODEC.fieldOf("root_rule").forGetter(RuleComponent::rootRule)
            ).apply(instance, RuleComponent::new));
}
