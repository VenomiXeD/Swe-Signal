package venomized.mods.extendedsignals.core.model.rule;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilder;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilderContext;

import java.util.function.Supplier;

public record RuleType<T extends IRule>(
        ResourceLocation id,
        IRuleFactory<T> ruleFactory,
        Supplier<Supplier<IRuleWidgetBuilder<T>>> ruleWidgetBuilder
) implements Supplier<T> {
    public T createRule() {
        return ruleFactory.create(this);
    }

    public void createWidget(IRuleWidgetBuilderContext context, IRule instance) {
        if (ruleWidgetBuilder == null || ruleWidgetBuilder.get() == null || ruleWidgetBuilder.get().get() == null) {
            ExtendedSignals.LOGGER.error("Rule Widget Builder or Rule Factory is null");
            return;
        }

        //noinspection unchecked
        ruleWidgetBuilder.get().get().build(context, (T) instance);
    }

    public Component ruleTypeName() {
        return Component.translatable("rule.%s.%s.name".formatted(id.getNamespace(), id.getPath()));
    }


    /**
     * @return
     */
    @Override
    public T get() {
        return createRule();
    }
}
