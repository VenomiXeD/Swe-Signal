package venomized.mods.extendedsignals.core.client.ui.rule;

import venomized.mods.extendedsignals.core.model.rule.IRule;

public interface IRuleWidgetBuilder<T extends IRule> {
    void build(IRuleWidgetBuilderContext context, T ruleInstance);

    static void build(IRule rule) {

    }
}
