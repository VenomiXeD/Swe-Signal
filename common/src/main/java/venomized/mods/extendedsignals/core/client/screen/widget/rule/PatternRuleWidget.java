package venomized.mods.extendedsignals.core.client.screen.widget.rule;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.client.screen.ScreenRuleEditor;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.RuleType;
import venomized.mods.extendedsignals.core.model.rule.types.StringPatternRule;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class PatternRuleWidget<T extends StringPatternRule<T>> extends RuleWidget<T> {
    private boolean populatedPattern;
    private EditBox patternEditBox;

    public PatternRuleWidget(ScreenRuleEditor screenRuleEditor, T widgetForRule, @Nullable IRule parent) {
        super(screenRuleEditor, widgetForRule, parent);

    }

    /**
     *
     */
    @Override
    public void init(int left, int top, int width, int height) {
        int textWidth = Minecraft.getInstance().font.width(getSelfRule().type().ruleTypeName());
        patternEditBox = new EditBox(Minecraft.getInstance().font, 0, 0, 0, 0, Component.empty());
        patternEditBox.setPosition(left + textWidth + 8, top + 2);
        patternEditBox.setSize(width - textWidth - 8 - 4, height - 4);
        patternEditBox.setValue(Optional.ofNullable(getSelfRule().getPattern()).map(Pattern::pattern).orElse(""));
        patternEditBox.setResponder(this::onPatternChange);
    }

    private void onPatternChange(String s) {
        Pattern newPattern = null;
        try {
            newPattern = Pattern.compile(s);
            patternEditBox.setTextColor(0xFFFFFFFF);
        } catch (PatternSyntaxException pse) {
            patternEditBox.setTextColor(0xFFFF0000);
        } finally {
            getSelfRule().setPattern(newPattern);
        }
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
        int textWidth = Minecraft.getInstance().font.width(getSelfRule().type().ruleTypeName());
        patternEditBox.setPosition(left + textWidth + 8, top + 2);
        patternEditBox.setSize(width - textWidth - 8 - 4, height - 4);
        patternEditBox.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    /**
     * @param mouseX the X coordinate of the mouse.
     * @param mouseY the Y coordinate of the mouse.
     * @param button the button that was clicked.
     * @return
     */
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // if (patternEditBox.isMouseOver(mouseX, mouseY)) {
        //     super.mouseClicked(mouseX, mouseY, button);
        // }
        // else
        //     patternEditBox.setFocused(false);
        return super.mouseClicked(mouseX, mouseY, button);
        // return super.mouseClicked(mouseX, mouseY, button);
    }

    /**
     * @param ruleType
     * @return
     */
    @Override
    boolean canDropRuleOn(RuleType<?> ruleType) {
        return false;
    }

    /**
     * @return
     */
    @Override
    public List<? extends GuiEventListener> children() {
        return List.of(patternEditBox);
    }
}
