package venomized.mods.extendedsignals.core.client.screen.widget;

import it.unimi.dsi.fastutil.objects.ReferenceArrayList;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractContainerWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.trains.signals.IItemStackRuleContainer;
import venomized.mods.extendedsignals.core.trains.signals.ITaggableCondition;

public class ConditionCollectionWidget<T extends ITaggableCondition & IItemStackRuleContainer>
        extends AbstractContainerWidget {
    private static final ResourceLocation CONTAINER_BG = ExtendedSignals.res("textures/gui/sprites/widget/condition_container.png");

    private int horizontalScroll;

    private final AbstractContainerMenu menu;
    private final List<T> conditionsCollectionReference;
    private final List<ConditionWidget<T>> conditionWidgets = new ReferenceArrayList<>();

    public ConditionCollectionWidget(AbstractContainerMenu menu, List<T> conditionsCollection, int x, int y, int w, int h) {
        super(x, y, 54, 78, Component.empty());
        this.menu = menu;
        conditionsCollectionReference = conditionsCollection;
    }

    private ConditionWidget<T> currentShowingWidget() {
        if (conditionWidgets.size() <= horizontalScroll) {
            return null;
        }
        return conditionWidgets.get(horizontalScroll);
    }

    public void rebuildWidgets() {
        this.conditionWidgets.clear();
        int i = getX() + 4 + 1;
        int j = getY() + 4 + 1;
        for (T speedRule : conditionsCollectionReference) {
            ConditionWidget<T> widget = new ConditionWidget<>(this.menu, speedRule, i, j, Component.empty(), button -> {
                conditionsCollectionReference.remove(speedRule);
                rebuildWidgets();
            });
            conditionWidgets.add(widget);
            // i += widget.getWidth();
        }
    }

    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        //guiGraphics.pose().pushPose();
        guiGraphics.blit(
                CONTAINER_BG,
                getX(), getY(),
                0, 0,
                60, 80, 60, 80
        );
        //guiGraphics.enableScissor(getX() + 5, getY() + 5, getX() + getWidth() + 1, getY() + getHeight() - 3);
        // guiGraphics.pose().translate(-horizontalScroll*50, 0.0, 0.0);
        ConditionWidget<T> currentShowingWidget = currentShowingWidget();
        if (currentShowingWidget != null) {
            currentShowingWidget.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        }
        //conditionWidgets.forEach(widget -> widget.render(guiGraphics, mouseX - (int)horizontalScroll, mouseY, partialTick));
        //guiGraphics.pose().popPose();
        //guiGraphics.disableScissor();
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (isMouseOver(mouseX, mouseY)) {
            //noinspection SuspiciousNameCombination
            horizontalScroll = Mth.clamp(horizontalScroll - Mth.sign(scrollY), 0, Math.max(0, conditionsCollectionReference.size() - 1));
            setFocused(null);
            return true;
        }
        return super.mouseScrolled(mouseX + horizontalScroll, mouseY, scrollX, scrollY);
    }

    // public boolean mouseClicked(double p_313764_, double p_313832_, int p_313688_) {
    //     return super.mouseClicked(p_313764_ + horizontalScroll, p_313832_, p_313688_);
    // }
////
    // public boolean mouseReleased(double p_313886_, double p_313935_, int p_313751_) {
    //     return super.mouseReleased(p_313886_ + horizontalScroll, p_313935_, p_313751_);
    // }
////
    // public void onRelease(double mouseX, double mouseY) {
    //     super.onRelease(mouseX + horizontalScroll, mouseY);
    // }
////
    // protected void onDrag(double mouseX, double mouseY, double dragX, double dragY) {
    //     super.onDrag(mouseX + horizontalScroll, mouseY, dragX, dragY);
    // }
////
    // public boolean isMouseOver(double mouseX, double mouseY) {
    //     return super.isMouseOver(mouseX, mouseY);
    // }
////
    // public void mouseMoved(double mouseX, double mouseY) {
    //     super.mouseMoved(mouseX + horizontalScroll, mouseY);
    // }
////
    // public void onClick(double mouseX, double mouseY, int button) {
    //     super.onClick(mouseX + horizontalScroll, mouseY, button);
    // }

    /// /
    // public boolean mouseDragged(double p_313749_, double p_313887_, int p_313839_, double p_313844_, double p_313686_) {
    //     return super.mouseDragged(p_313749_ + horizontalScroll, p_313887_, p_313839_, p_313844_, p_313686_);
    // }
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
    }

    @NotNull
    public List<? extends GuiEventListener> children() {
        ConditionWidget<T> current = currentShowingWidget();
        if (current != null) {
            return List.of(current);
        }
        return List.of();
    }
}
