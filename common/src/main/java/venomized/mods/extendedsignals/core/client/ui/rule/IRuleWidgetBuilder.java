package venomized.mods.extendedsignals.core.client.ui.rule;

import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.client.screen.ScreenRuleEditor;
import venomized.mods.extendedsignals.core.client.screen.widget.rule.RuleTreeList;
import venomized.mods.extendedsignals.core.client.screen.widget.rule.RuleWidget;
import venomized.mods.extendedsignals.core.model.rule.IRule;

@FunctionalInterface
public interface IRuleWidgetBuilder<T extends IRule> {
    RuleWidget<T> build(ScreenRuleEditor screen, T ruleInstance, @Nullable IRule parent);
}
