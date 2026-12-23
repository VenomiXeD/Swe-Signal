package venomized.mods.extendedsignals.core.item.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.Rules;

public record RuleComponent(@Nullable IRule rootRule) {
    public static final Codec<RuleComponent> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Rules.CODEC.fieldOf("root_rule").forGetter(RuleComponent::rootRule)
            ).apply(instance, RuleComponent::new));
}
