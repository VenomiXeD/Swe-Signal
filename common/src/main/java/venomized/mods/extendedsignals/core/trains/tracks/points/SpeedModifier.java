package venomized.mods.extendedsignals.core.trains.tracks.points;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.content.trains.graph.DimensionPalette;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;
import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.item.component.ItemComponents;
import venomized.mods.extendedsignals.core.item.component.RuleComponent;
import venomized.mods.extendedsignals.core.model.rule.IEvaluationContext;
import venomized.mods.extendedsignals.core.trains.signals.IDiscardCondition;
import venomized.mods.extendedsignals.core.trains.signals.IItemStackRuleContainer;
import venomized.mods.extendedsignals.core.trains.signals.ISpeedCondition;
import venomized.mods.extendedsignals.core.util.MathHelp;
import venomized.mods.extendedsignals.core.util.TrainHelp;

import java.util.ArrayList;
import java.util.List;

public class SpeedModifier extends DirectionalEdgePoint<SpeedModifier> implements ITrainSpeedModifier {
    @Getter
    private final List<SpeedCondition> speedConditions = new ReferenceArrayList<>();
    @Getter
    private final List<DiscardCondition> discardConditions = new ReferenceArrayList<>();


    /**
     * @param nbt
     * @param registries
     * @param dimensions
     */
    @Override
    public void write(CompoundTag nbt, HolderLookup.Provider registries, DimensionPalette dimensions) {
        super.write(nbt, registries, dimensions);
        nbt.put(
                "speed_conditions",
                SpeedCondition.CODEC
                        .listOf()
                        .encodeStart(NbtOps.INSTANCE, speedConditions)
                        .getOrThrow()
        );

        nbt.put("discard_conditions",
                DiscardCondition.CODEC
                        .listOf()
                        .encodeStart(NbtOps.INSTANCE, discardConditions)
                        .getOrThrow()
        );
    }

    /**
     * @param nbt
     * @param registries
     * @param migration
     * @param dimensions
     */
    @Override
    public void read(CompoundTag nbt, HolderLookup.Provider registries, boolean migration, DimensionPalette dimensions) {
        super.read(nbt, registries, migration, dimensions);
        if (nbt.contains("speed_conditions")) {
            speedConditions.clear();
            speedConditions.addAll(
                    SpeedCondition.CODEC.listOf().parse(NbtOps.INSTANCE, nbt.get("speed_conditions")).getOrThrow()
            );
        }

        if (nbt.contains("discard_conditions")) {
            discardConditions.clear();
            discardConditions.addAll(
                    DiscardCondition.CODEC.listOf().parse(NbtOps.INSTANCE, nbt.get("discard_conditions")).getOrThrow()
            );
        }
    }

    /**
     * @param buffer
     * @param dimensions
     */
    @Override
    public void read(FriendlyByteBuf buffer, DimensionPalette dimensions) {
        super.read(buffer, dimensions);
        // This is genuinely so bad but who cares
        CompoundTag tag = buffer.readNbt();
        speedConditions.clear();
        speedConditions.addAll(
                SpeedCondition.CODEC.listOf().parse(NbtOps.INSTANCE, tag.getList("speed_conditions", Tag.TAG_COMPOUND)).getOrThrow()
        );

        discardConditions.clear();
        discardConditions.addAll(
                DiscardCondition.CODEC.listOf().parse(NbtOps.INSTANCE, tag.getList("discard_conditions", Tag.TAG_COMPOUND)).getOrThrow()
        );
    }

    /**
     * @param buffer
     * @param dimensions
     */
    @Override
    public void write(FriendlyByteBuf buffer, DimensionPalette dimensions) {
        super.write(buffer, dimensions);
        CompoundTag tag = new CompoundTag();
        tag.put("speed_conditions", SpeedCondition.CODEC.listOf().encodeStart(NbtOps.INSTANCE, speedConditions).getOrThrow());
        tag.put("discard_conditions", DiscardCondition.CODEC.listOf().encodeStart(NbtOps.INSTANCE, discardConditions).getOrThrow());
        buffer.writeNbt(tag);
    }

    /**
     * @param tag
     */
    @Override
    public void writeRuntimeSyncData(CompoundTag tag) {
        super.writeRuntimeSyncData(tag);
        tag.put("speed_conditions", SpeedCondition.CODEC.listOf().encodeStart(NbtOps.INSTANCE, speedConditions).getOrThrow());
        tag.put("discard_conditions", DiscardCondition.CODEC.listOf().encodeStart(NbtOps.INSTANCE, discardConditions).getOrThrow());
    }

    /**
     * @param tag
     */
    @Override
    public void readRuntimeSyncData(CompoundTag tag) {
        super.readRuntimeSyncData(tag);
        if (tag.contains("speed_conditions")) {
            speedConditions.clear();
            speedConditions.addAll(
                    SpeedCondition.CODEC.listOf().parse(NbtOps.INSTANCE, tag.get("speed_conditions")).getOrThrow()
            );
        }

        if (tag.contains("speed_conditions")) {
            discardConditions.clear();
            discardConditions.addAll(
                    DiscardCondition.CODEC.listOf().parse(NbtOps.INSTANCE, tag.get("discard_conditions")).getOrThrow()
            );
        }
    }

    /**
     * @param front
     * @param context
     * @param train
     */
    @Override
    public void applySpeedForTrain(boolean front, IEvaluationContext context, ITrain train) {
        if (!aligned(context.direction()))
            return;

        double speed = Double.MAX_VALUE;
        boolean match = false;
        for (SpeedCondition speedCondition : getSpeedConditions()) {
            if (speedCondition.condition(context)) {
                match = true;
                speed = Math.min(speed, speedCondition.speed());
            }
        }

        if (match)
            TrainHelp.updateSpeed(train, speed);
    }

    public static class SpeedCondition implements ISpeedCondition, IItemStackRuleContainer {
        @Setter
        private String tag;
        @Setter
        private double speedKph;

        private ItemStack ruleItem;

        public static Codec<SpeedCondition> CODEC = RecordCodecBuilder.create(ins -> ins.group(
                Codec.STRING.fieldOf("tag").forGetter(SpeedCondition::tag),
                Codec.DOUBLE.fieldOf("speed").forGetter(SpeedCondition::speed),
                ItemStack.OPTIONAL_CODEC.fieldOf("rule_item").forGetter(SpeedCondition::getRuleItem)
        ).apply(ins, SpeedCondition::new));

        /**
         * @param stack
         */
        @Override
        public void setRuleItem(ItemStack stack) {
            ruleItem = stack;
        }

        /**
         * @return
         */
        @Override
        public ItemStack getRuleItem() {
            return ruleItem;
        }

        public SpeedCondition(String tag, double speedKph, ItemStack ruleItem) {
            this.tag = tag;
            this.speedKph = speedKph;
            this.ruleItem = ruleItem;
        }

        public SpeedCondition(String tag, double speedKph) {
            this(tag, speedKph, ItemStack.EMPTY);
        }

        public SpeedCondition() {
            this("", 10d);
        }

        /**
         * @return
         */
        @Override
        public String tag() {
            return tag;
        }

        /**
         * @return
         */
        @Override
        public double speed() {
            return speedKph;
        }

        /**
         * @param context
         * @return
         */
        @Override
        public boolean condition(IEvaluationContext context) {
            RuleComponent ruleComponent = ruleItem.getOrDefault(ItemComponents.DYNAMIC_RULES, RuleComponent.EMPTY);
            return ruleComponent.rootRule().evaluate(context);
        }

        // Unused
        // public static StreamCodec<RegistryFriendlyByteBuf, SpeedCondition> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);

        public List<Component> description() {
            return List.of(
                    Component.literal(tag()).withStyle(ChatFormatting.BOLD),
                    Component.literal(String.valueOf(MathHelp.round(speed(), 2)))
            );
        }
    }

    public static class DiscardCondition implements IDiscardCondition, IItemStackRuleContainer {
        private String tag;
        private ItemStack ruleItem;


        public static Codec<DiscardCondition> CODEC = RecordCodecBuilder.create(ins -> ins.group(
                Codec.STRING.fieldOf("tag").forGetter(DiscardCondition::tag),
                ItemStack.OPTIONAL_CODEC.fieldOf("rule_item").forGetter(DiscardCondition::getRuleItem)
        ).apply(ins, DiscardCondition::new));

        public DiscardCondition(String tag, ItemStack ruleItem) {
            this.tag = tag;
            this.ruleItem = ruleItem;
        }

        public DiscardCondition(String tag) {
            this(tag, ItemStack.EMPTY);
        }

        public DiscardCondition() {
            this("");
        }

        @Override
        public boolean condition(IEvaluationContext context) {
            RuleComponent ruleComponent = ruleItem.getOrDefault(ItemComponents.DYNAMIC_RULES, RuleComponent.EMPTY);
            return ruleComponent.rootRule().evaluate(context);
        }

        /**
         * @param stack
         */
        @Override
        public void setRuleItem(ItemStack stack) {
            ruleItem = stack;
        }

        /**
         * @return
         */
        @Override
        public ItemStack getRuleItem() {
            return ruleItem;
        }

        /**
         * @param tag
         */
        @Override
        public void setTag(String tag) {
            this.tag = tag;
        }

        /**
         * @return
         */
        @Override
        public String tag() {
            return tag;
        }
    }

    /**
     * @return
     */
    @Override
    public Component getName() {
        return Component.translatable("train_map.extended_signals.edgepoint.speed_modifier.name");
    }

    /**
     * @return
     */
    @Override
    public List<Component> getDescription(boolean shiftDown) {
        if (!shiftDown)
            return super.getDescription(shiftDown);

        List<Component> components = new ArrayList<>();
        for (SpeedCondition speedRule : getSpeedConditions()) {
            components.addAll(speedRule.description());
        }

        return components;
    }
}
