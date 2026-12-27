package venomized.mods.extendedsignals.core.client.screen.widget.rule;

import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractContainerWidget;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.ScreenAxis;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.client.screen.ScreenRuleEditor;
import venomized.mods.extendedsignals.core.model.rule.Rules;

import java.util.List;

public class RuleTreeList extends AbstractContainerEventHandler implements Renderable, NarratableEntry {
    private final ScreenRuleEditor parent;

    @Getter
    private final int x;
    @Getter
    private final int y;
    @Getter
    private final int width;
    @Getter
    private final int height;


    @Getter
    @Setter
    private int scroll;

    private final List<Entry> ruleWidgets = new ReferenceArrayList<>();

    public RuleTreeList(ScreenRuleEditor parent, int x, int y, int width, int height) {
        super();
        this.parent = parent;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void rebuildWidgets() {
        ruleWidgets.clear();

        int j = 0;
        for (Rules.RuleTreeEntry ruleTreeEntry : Rules.flatten(parent.getMenu().getTransientRule())) {
            RuleWidget<?> widget = ruleTreeEntry.ruleInstance().type().buildRuleWidget(parent, ruleTreeEntry.ruleInstance(), ruleTreeEntry.parent());
            if (widget == null)
                continue;

            widget.setSelfIndex(ruleTreeEntry.index());
            int offset = ruleTreeEntry.nesting() * 4;
            widget.init(getX() + offset, scroll + getY() + j, getWidth() - offset, widget.getWidgetHeight());

            ruleWidgets.add(new Entry(widget, ruleTreeEntry.nesting(), j));
            j += widget.getWidgetHeight();
        }
    }

    /**
     * @param guiGraphics the GuiGraphics object used for rendering.
     * @param mouseX      the x-coordinate of the mouse cursor.
     * @param mouseY      the y-coordinate of the mouse cursor.
     * @param partialTick the partial tick time.
     */
    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.enableScissor(getX(), getY(), getX() + getWidth(), getY() + getHeight());
        guiGraphics.fill(getX(), getY(), getX() + getWidth(), getY() + getHeight(), 0xFFFF0000);
        for (Entry ruleWidget : ruleWidgets) {
            int offset = ruleWidget.nesting() * 4;
            ruleWidget.widget().render(guiGraphics, getX() + offset, scroll + getY() + ruleWidget.y(), getWidth() - offset, ruleWidget.widget.getWidgetHeight(), mouseX, mouseY, partialTick);
        }
        guiGraphics.disableScissor();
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
            if (parent.getMenu().getTransientRule() == null && parent.getGetCurrentCarryingRuleType() != null) {
                parent.getMenu().setTransientRule(parent.getGetCurrentCarryingRuleType().createRule());
                parent.setGetCurrentCarryingRuleType(null);
                parent.onRuleTreeChanged();
                return true;
            }
        }

        setFocused(null);
        boolean handled = false;
        for (GuiEventListener guieventlistener : this.children()) {
            if (guieventlistener.mouseClicked(mouseX, mouseY, button)) {
                this.setFocused(guieventlistener);
                if (button == 0) {
                    this.setDragging(true);
                }

                handled = true;
            }
        }

        return handled;
    }

    /**
     * @param mouseX the X coordinate of the mouse.
     * @param mouseY the Y coordinate of the mouse.
     * @return
     */
    @Override
    public boolean isMouseOver(double mouseX, double mouseY) {
        return x <= mouseX
                && y <= mouseY
                && x + width > mouseX
                && y + height > mouseY;
    }

    /**
     * @param mouseX
     * @param mouseY
     * @param scrollX
     * @param scrollY
     * @return
     */
    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        this.scroll = (int) Math.min(0, scroll + scrollY * 5);
        return super.mouseScrolled(mouseX, mouseY, scrollX, scroll);
    }


    /**
     * @return
     */
    @Override
    public ScreenRectangle getRectangle() {
        return ScreenRectangle.of(ScreenAxis.HORIZONTAL, x, y, width, height);
    }

    /**
     * @return
     */
    @Override
    public List<? extends GuiEventListener> children() {
        return ruleWidgets.stream().map(Entry::widget).toList();
    }

    /**
     * @return
     */
    @Override
    public NarrationPriority narrationPriority() {
        return NarrationPriority.NONE;
    }

    /**
     * @param narrationElementOutput the output to update with narration information.
     */
    @Override
    public void updateNarration(NarrationElementOutput narrationElementOutput) {
    }


    private record Entry(RuleWidget<?> widget, int nesting, int y) {

    }
}
