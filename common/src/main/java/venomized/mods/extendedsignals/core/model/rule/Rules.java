package venomized.mods.extendedsignals.core.model.rule;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ReferenceArrayMap;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import net.createmod.catnip.nbt.NBTHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilder;
import venomized.mods.extendedsignals.core.client.ui.rule.widgets.AndRuleWidget;

import java.util.*;
import java.util.function.Supplier;

public class Rules {
    private static final Map<ResourceLocation, RuleType<?>> RULES = new Object2ReferenceArrayMap<>();

    public static <T extends IRule> RuleType<T> registerRule(RuleType<T> rule) {
        if (RULES.putIfAbsent(rule.id(), rule) != null)
            throw new IllegalStateException("Duplicate rule ID: " + rule.id());

        return rule;
    }

    public static <T extends IRule> RuleType<T> registerRule(ResourceLocation id, IRuleFactory<T> factory, Supplier<Supplier<IRuleWidgetBuilder<T>>> builder) {
        return registerRule(new RuleType<>(id, factory, builder));
    }

    private static <T extends IRule> RuleType<T> registerRule(String name, IRuleFactory<T> factory, Supplier<Supplier<IRuleWidgetBuilder<T>>> builder) {
        return registerRule(ResourceLocation.fromNamespaceAndPath("extended_signals", name), factory, builder);
    }

    public static RuleType<?> getRule(ResourceLocation id) {
        return Objects.requireNonNull(RULES.get(id));
    }

    public static Collection<RuleType<?>> getRules() {
        return RULES.values();
    }

    public static RuleType<EmptyRule> RULE_EMPTY = registerRule("empty", EmptyRule::new, null);
    public static RuleType<ConstantRule> RULE_CONSTANT = registerRule("constant", ConstantRule::new, null);
    public static RuleType<NotRule> RULE_NOT = registerRule("invert", NotRule::new, null);
    public static RuleType<AndRule> RULE_AND = registerRule("and", AndRule::new, () -> AndRuleWidget::new);
    public static RuleType<OrRule> RULE_OR = registerRule("or", OrRule::new, null);

    public static RuleType<PathLabelRule> RULE_PATH_LABEL = registerRule("path", PathLabelRule::new, null);
    public static RuleType<CartCountRule> RULE_CART_COUNT = registerRule("cart_count", CartCountRule::new, null);
    public static RuleType<TrainNameRule> RULE_TRAIN_NAME = registerRule("train_name", TrainNameRule::new, null);

    public static final Codec<IRule> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    CompoundTag.CODEC.fieldOf("rule").forGetter(IRule::serialize)
            ).apply(instance, IRule::deserialize)
    );

    public static final StreamCodec<FriendlyByteBuf, IRule> STREAM_CODEC = StreamCodec.of(
            (b, v) -> b.writeNbt(v.serialize()),
            (b) -> IRule.deserialize(b.readNbt())
    );

    public static CompoundTag serialize(IRule instance) {
        CompoundTag serialized = new CompoundTag();
        if (instance == null)
            return serialized;

        NBTHelper.writeResourceLocation(serialized, "type", instance.id());

        CompoundTag ruleData = new CompoundTag();
        instance.writeToNbt(ruleData);
        serialized.put("data", ruleData);


        return serialized;
    }

    public static IRule deserialize(CompoundTag nbt) {
        if (nbt.isEmpty())
            return null;

        ResourceLocation id = NBTHelper.readResourceLocation(nbt, "type");
        CompoundTag data = nbt.getCompound("data");

        IRule instance = getRule(id).createRule();
        instance.readFromNbt(data);
        return instance;
    }

    public static List<RuleTreeEntry<? extends IRule>> flatten(IRule instance) {
        List<RuleTreeEntry<?>> entries = new ReferenceArrayList<>();
        innerFlatten(instance, 0, entries);

        return entries;
    }

    private static void innerFlatten(IRule instance, int currentDepth, List<RuleTreeEntry<?>> result) {
        if (instance == null)
            return;
        result.add(new RuleTreeEntry<>(instance, currentDepth));
        if (instance instanceof ICompositeRule compositeRule) {
            for (IRule child : compositeRule.children()) {
                innerFlatten(child, currentDepth + 1, result);
            }
        }
    }

    public record RuleTreeEntry<T extends IRule>(T ruleInstance, int nesting) {
    }
}
