package venomized.mods.extendedsignals.core.model.rule;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.client.screen.ScreenRuleEditor;
import venomized.mods.extendedsignals.core.client.screen.widget.rule.RuleTreeList;
import venomized.mods.extendedsignals.core.client.screen.widget.rule.RuleWidget;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilder;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilderContext;

import java.util.function.Supplier;

public record RuleType<T extends IRule>(
        ResourceLocation id,
        IRuleFactory<T> ruleFactory,
        Supplier<IRuleWidgetBuilder<T>> ruleWidgetBuilder
) implements Supplier<T> {
    public T createRule() {
        return ruleFactory.create(this);
    }

    public Component ruleTypeName() {
        return Component.translatable("rule.%s.type.%s.name".formatted(id.getNamespace(), id.getPath()));
    }

    public Component tooltip() {
        return Component.translatable("rule.%s.%s.type.tooltip".formatted(id.getNamespace(), id.getPath()));
    }


    @OnlyIn(Dist.CLIENT)
    public RuleWidget<T> buildRuleWidget(ScreenRuleEditor screenRuleEditor, IRule instance, @Nullable IRule parent) {
        if (ruleWidgetBuilder == null || ruleWidgetBuilder.get() == null) {
            ExtendedSignals.LOGGER.warn("Missing WidgetBuilder for {}", instance.type().id());
            return null;
        }
        return ruleWidgetBuilder.get().build(screenRuleEditor, (T) instance, parent);
    }

    /**
     * @return
     */
    @Override
    public T get() {
        return createRule();
    }
}
