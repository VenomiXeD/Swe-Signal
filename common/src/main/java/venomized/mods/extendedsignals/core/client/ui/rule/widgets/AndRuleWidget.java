package venomized.mods.extendedsignals.core.client.ui.rule.widgets;

import net.minecraft.client.gui.components.ImageWidget;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilder;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilderContext;
import venomized.mods.extendedsignals.core.model.rule.AndRule;

public class AndRuleWidget implements IRuleWidgetBuilder<AndRule> {
    /**
     * @param context
     * @param ruleInstance
     */
    @Override
    public void build(IRuleWidgetBuilderContext context, AndRule ruleInstance) {
        context.addRenderableWidget(ImageWidget.texture(200, 200,
                ExtendedSignals.res("textures/block/atc_controller.png"), 32, 32)
        );
    }
}
