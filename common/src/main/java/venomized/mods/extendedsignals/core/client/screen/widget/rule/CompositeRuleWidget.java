package venomized.mods.extendedsignals.core.client.screen.widget.rule;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import venomized.mods.extendedsignals.core.client.screen.ScreenRuleEditor;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.RuleType;
import venomized.mods.extendedsignals.core.model.rule.types.ICompositeRule;

public class CompositeRuleWidget<T extends ICompositeRule> extends RuleWidget<T> {
    /**
     * @param parentList
     * @param widgetForRule
     */
    public CompositeRuleWidget(ScreenRuleEditor screenRuleEditor, T widgetForRule, IRule parent) {
        super(screenRuleEditor, widgetForRule, parent);
    }

    /**
     * @param ruleType
     * @return
     */
    @Override
    boolean canDropRuleOn(RuleType<?> ruleType) {
        return true;
    }

    /**
     * @param guiGraphics the GuiGraphics object used for rendering.
     * @param left
     * @param top
     * @param width
     * @param height
     * @param mouseX      the x-coordinate of the mouse cursor.
     * @param mouseY      the y-coordinate of the mouse cursor.
     * @param partialTick the partial tick time.
     */
    @Override
    public void render(GuiGraphics guiGraphics, int left, int top, int width, int height, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, left, top, width, height, mouseX, mouseY, partialTick);
    }

}
