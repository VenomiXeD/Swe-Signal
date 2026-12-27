package venomized.mods.extendedsignals.core.client.screen.widget.rule;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import venomized.mods.extendedsignals.core.client.screen.ScreenRuleEditor;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.RuleType;
import venomized.mods.extendedsignals.core.model.rule.types.ICompositeRule;

import java.util.List;

public abstract class RuleWidget<T extends IRule> extends AbstractContainerEventHandler {
    private GuiEventListener focused;

    @Getter
    private int x;
    @Getter
    private int y;
    @Getter
    private int width;
    @Getter
    private int height;

    private final ScreenRuleEditor screenRuleEditor;

    @Getter
    @Nullable
    private final IRule parentRule;
    @Getter
    private final T selfRule;

    @Getter
    @Setter
    private int selfIndex = -1;

    public int getWidgetHeight() {
        return 24;
    }

    public RuleWidget(ScreenRuleEditor screenRuleEditor, T widgetForRule, @Nullable IRule parent) {
        super();
        this.screenRuleEditor = screenRuleEditor;
        this.selfRule = widgetForRule;
        this.parentRule = parent;
    }

    abstract boolean canDropRuleOn(RuleType<?> ruleType);

    public void onRuleDropped(IRule instance) {
        if (getSelfRule() instanceof ICompositeRule compositeRule) {
            compositeRule.addRule(instance);
        }

        markTreeChanged();
    }

    public void onRuleSelfDelete() {
        if (getParentRule() == null) {
            screenRuleEditor.getMenu().setTransientRule(null);
        }

        if (getParentRule() instanceof ICompositeRule compositeRule) {
            compositeRule.removeRule(selfIndex);
        }

        markTreeChanged();
    }

    protected void markTreeChanged() {
        screenRuleEditor.onRuleTreeChanged();
    }

    public void init(int left, int top, int width, int height) {
    }

    /**
     * @param guiGraphics the GuiGraphics object used for rendering.
     * @param mouseX      the x-coordinate of the mouse cursor.
     * @param mouseY      the y-coordinate of the mouse cursor.
     * @param partialTick the partial tick time.
     */
    public void render(GuiGraphics guiGraphics, int left, int top, int width, int height, int mouseX, int mouseY, float partialTick) {
        x = left;
        y = top;
        this.width = width;
        this.height = height;

        guiGraphics.fill(getX(), getY(), getX() + getWidth(), getY() + getWidgetHeight(), 0xFF00FF00);
        guiGraphics.drawString(Minecraft.getInstance().font, this.getSelfRule().type().ruleTypeName(), getX() + 4, getY() + 7, 0xFFFFFFFF);
    }

    /**
     * @param keyCode   the key code of the pressed key.
     * @param scanCode  the scan code of the pressed key.
     * @param modifiers the keyboard modifiers.
     * @return
     */
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.getFocused() instanceof EditBox editBox) {
            if (keyCode == Minecraft.getInstance().options.keyInventory.getKey().getValue())
                return true;
        }

        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    /// **
    // * @param mouseX the X coordinate of the mouse.
    // * @param mouseY the Y coordinate of the mouse.
    // * @return
    // */
    @Override
    public boolean isMouseOver(double mouseX, double mouseY) {
        return
                x <= mouseX
                        && x + width >= mouseX
                        && y <= mouseY
                        && y + height >= mouseY;
    }

    /**
     * @return
     */
    @Override
    public List<? extends GuiEventListener> children() {
        return List.of();
    }

    /**
     * @param mouseX the X coordinate of the mouse.
     * @param mouseY the Y coordinate of the mouse.
     * @param button the button that was clicked.
     * @return
     */
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (isMouseOver(mouseX, mouseY)) {
            switch (button) {
                case GLFW.GLFW_MOUSE_BUTTON_LEFT:
                    RuleType<?> carryingRuleType = screenRuleEditor.getGetCurrentCarryingRuleType();
                    if (carryingRuleType == null)
                        break;

                    if (this.canDropRuleOn(carryingRuleType)) {
                        this.onRuleDropped(carryingRuleType.createRule());
                        screenRuleEditor.setGetCurrentCarryingRuleType(null);
                    }
                    return true;
                case GLFW.GLFW_MOUSE_BUTTON_RIGHT:
                    this.onRuleSelfDelete();
                    return true;
            }
        } else {
            children().forEach(e -> e.setFocused(false));
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
