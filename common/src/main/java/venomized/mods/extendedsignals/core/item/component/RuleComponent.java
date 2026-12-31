package venomized.mods.extendedsignals.core.item.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.Rules;
import venomized.mods.extendedsignals.core.model.rule.types.ConstantRule;

public record RuleComponent(IRule rootRule) {
    public static RuleComponent EMPTY = new RuleComponent(Rules.RULE_CONSTANT.createRule().withConstant(true));

    public static final Codec<RuleComponent> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Rules.CODEC.fieldOf("root_rule").forGetter(RuleComponent::rootRule)
            ).apply(instance, RuleComponent::new)
    );

    public static final StreamCodec<FriendlyByteBuf, RuleComponent> STREAM_CODEC = StreamCodec.composite(
            Rules.STREAM_CODEC, RuleComponent::rootRule,
            RuleComponent::new
    );
}
