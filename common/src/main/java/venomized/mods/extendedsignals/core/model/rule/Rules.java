package venomized.mods.extendedsignals.core.model.rule;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ReferenceArrayMap;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import net.createmod.catnip.nbt.NBTHelper;
import net.minecraft.core.Registry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.client.screen.widget.rule.CompositeRuleWidget;
import venomized.mods.extendedsignals.core.client.screen.widget.rule.PatternRuleWidget;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilder;
import venomized.mods.extendedsignals.core.model.rule.types.*;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

public class Rules {
    public static ResourceKey<Registry<RuleType<?>>> RULETYPE_RESOURCE_KEY = ResourceKey.createRegistryKey(ExtendedSignals.res("rules"));

    private static final Map<ResourceLocation, RuleType<?>> RULES = new Object2ReferenceArrayMap<>();

    public static <T extends IRule> RuleType<T> registerRule(RuleType<T> rule) {
        if (RULES.putIfAbsent(rule.id(), rule) != null)
            throw new IllegalStateException("Duplicate rule ID: " + rule.id());

        return rule;
    }

    public static <T extends IRule> RuleType<T> registerRule(ResourceLocation id, IRuleFactory<T> factory, Supplier<IRuleWidgetBuilder<T>> builder) {
        return registerRule(new RuleType<>(id, factory, builder));
    }

    private static <T extends IRule> RuleType<T> registerRule(String name, IRuleFactory<T> factory, Supplier<IRuleWidgetBuilder<T>> builder) {
        return registerRule(ExtendedSignals.res(name), factory, builder);
    }

    public static RuleType<?> getRule(ResourceLocation id) {
        return RULES.get(id);
    }

    public static RuleType<?> getRule(IRule rule) {
        return Objects.requireNonNull(RULES.get(rule.id()));
    }

    public static Collection<RuleType<?>> getRules() {
        return RULES.values();
    }

    // public static RuleType<EmptyRule> RULE_EMPTY = registerRule("empty", EmptyRule::new, null);
    public static RuleType<ConstantRule> RULE_CONSTANT = registerRule("constant", ConstantRule::new, null);
    public static RuleType<NotRule> RULE_NOT = registerRule("invert", NotRule::new, null);
    public static RuleType<AndRule> RULE_AND = registerRule("and", AndRule::new, () -> CompositeRuleWidget::new);

    public static RuleType<OrRule> RULE_OR = registerRule("or", OrRule::new, () -> CompositeRuleWidget::new);

    public static RuleType<PathLabelRule> RULE_PATH_LABEL = registerRule("path", PathLabelRule::new, () -> PatternRuleWidget::new);
    // public static RuleType<CartCountRule> RULE_CART_COUNT = registerRule("cart_count", CartCountRule::new, null);
    public static RuleType<TrainNameRule> RULE_TRAIN_NAME = registerRule("train_name", TrainNameRule::new, () -> PatternRuleWidget::new);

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

        RuleType<?> ruleType = RULES.get(id);
        if (ruleType == null) {
            ExtendedSignals.LOGGER.error("Missing rule type: " + id);
            return null;
        }
        IRule instance = ruleType.createRule();
        instance.readFromNbt(data);
        return instance;
    }

    public static List<RuleTreeEntry> flatten(IRule instance) {
        List<RuleTreeEntry> entries = new ReferenceArrayList<>();
        innerFlatten(instance, null, 0, 0, entries);

        return entries;
    }

    private static void innerFlatten(IRule instance, IRule parent, int idx, int currentDepth, List<RuleTreeEntry> result) {
        if (instance == null)
            return;
        result.add(new RuleTreeEntry(parent, instance, idx, currentDepth));
        if (instance instanceof ICompositeRule compositeRule) {
            int i = 0;
            for (IRule child : compositeRule.children()) {
                innerFlatten(child, instance, i++, currentDepth + 1, result);
            }
        }
    }

    public record RuleTreeEntry(@Nullable IRule parent, IRule ruleInstance, int index, int nesting) {
    }
}
