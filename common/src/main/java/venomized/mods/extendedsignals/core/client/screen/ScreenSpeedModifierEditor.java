package venomized.mods.extendedsignals.core.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.block.entity.IEdgePointBlockEntity;
import venomized.mods.extendedsignals.core.client.screen.widget.*;
import venomized.mods.extendedsignals.core.menu.MenuSpeedModifierEditor;
import venomized.mods.extendedsignals.core.trains.tracks.points.SpeedModifier;

public class ScreenSpeedModifierEditor extends AbstractContainerScreen<MenuSpeedModifierEditor> {
    private static final ResourceLocation CONTAINER_TEX = ExtendedSignals.res("textures/gui/container/speed_modifier_editor.png");

    private TabContainer tabContainer;
    private ConditionCollectionWidget<SpeedModifier.SpeedCondition> speedConditionCollectionWidget;
    private ConditionCollectionWidget<SpeedModifier.DiscardCondition> discardConditionCollectionWidget;

    public ScreenSpeedModifierEditor(MenuSpeedModifierEditor menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);

        imageWidth = 176;
        imageHeight = 202;

        inventoryLabelY += 202 - 166;
    }

    /**
     *
     */
    @Override
    protected void init() {
        super.init();

        int i = leftPos + 8;
        int j = topPos + 8;

        tabContainer = new TabContainer(i, j, imageWidth - 8, imageHeight - 8, Component.empty());
        tabContainer.addTab(this::buildSpeedConditionTab, new TabContainerButton(tabContainer, leftPos, topPos - 22, 26, 26, Component.empty(), ExtendedSignals.res("textures/gui/sprites/speed_modifier_editor/tab_apply.png")));
        tabContainer.addTab(this::buildDiscardConditionTab, new TabContainerButton(tabContainer, leftPos + 26, topPos - 22, 26, 26, Component.empty(), ExtendedSignals.res("textures/gui/sprites/speed_modifier_editor/tab_discard.png")));

        addRenderableWidget(tabContainer);
        tabContainer.setTab(0);
    }

    private void buildSpeedConditionTab(TabContainer.TabContents.Builder tab) {
        int k = leftPos + 8;
        int l = topPos + 8;
        LayoutElement e;

        e = tab.addRenderableWidget(new StringWidget(k, l, imageWidth - 8, 16, Component.translatable("screen.extended_signals.speed_modifier_editor.speed_conditions.label"), font).alignLeft());
        l += e.getHeight() + 4;


        speedConditionCollectionWidget = tab.addRenderableWidget(new ConditionCollectionWidget<>(menu, getMenu().getEdgePoint().getSpeedConditions(), k + 18 + 4, l, 100, 100));
        tab.addTabLoadedListener(speedConditionCollectionWidget::rebuildWidgets);

        e = tab.addRenderableWidget(new SimpleImageButton(k, l, 18, 18, ExtendedSignals.res("textures/gui/sprites/speed_modifier_editor/plus_button.png"), this::onPressedAddSpeedCondition));
        l += e.getHeight() + 4;

        tab.addRenderableWidget(new SimpleImageButton(k, l, 18, 18, ExtendedSignals.res("textures/gui/sprites/speed_modifier_editor/clear_button.png"), this::onPressedClearSpeedConditions));
    }

    private void buildDiscardConditionTab(TabContainer.TabContents.Builder tab) {
        int k = leftPos + 8;
        int l = topPos + 8;
        LayoutElement e;

        e = tab.addRenderableWidget(new StringWidget(k, l, imageWidth - 8, 16, Component.translatable("screen.extended_signals.speed_modifier_editor.discard_conditions.label"), font).alignLeft());
        l += e.getHeight() + 4;

        discardConditionCollectionWidget = tab.addRenderableWidget(new ConditionCollectionWidget<>(menu, getMenu().getEdgePoint().getDiscardConditions(), k + 18 + 4, l, 100, 100));
        tab.addTabLoadedListener(discardConditionCollectionWidget::rebuildWidgets);

        e = tab.addRenderableWidget(new SimpleImageButton(k, l, 18, 18, ExtendedSignals.res("textures/gui/sprites/speed_modifier_editor/plus_button.png"), this::onPressedAddDiscardCondition));
        l += e.getHeight() + 4;

        tab.addRenderableWidget(new SimpleImageButton(k, l, 18, 18, ExtendedSignals.res("textures/gui/sprites/speed_modifier_editor/clear_button.png"), this::onPressedClearDiscardConditions));
    }

    private void onPressedClearSpeedConditions(SimpleImageButton simpleImageButton) {
        menu.getEdgePoint().getSpeedConditions().clear();
        speedConditionCollectionWidget.rebuildWidgets();
    }

    private void onPressedAddSpeedCondition(SimpleImageButton button) {
        menu.getEdgePoint().getSpeedConditions().add(new SpeedModifier.SpeedCondition());
        speedConditionCollectionWidget.rebuildWidgets();
    }

    private void onPressedAddDiscardCondition(SimpleImageButton simpleImageButton) {
        menu.getEdgePoint().getDiscardConditions().add(new SpeedModifier.DiscardCondition());
        discardConditionCollectionWidget.rebuildWidgets();
    }

    private void onPressedClearDiscardConditions(SimpleImageButton button) {
        menu.getEdgePoint().getDiscardConditions().clear();
        discardConditionCollectionWidget.rebuildWidgets();
    }

    /**
     * @param guiGraphics
     * @param partialTick
     * @param mouseX
     * @param mouseY
     */
    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        tabContainer.renderBackgroundButtons(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.blit(
                CONTAINER_TEX,
                leftPos, topPos,
                0, 0,
                imageWidth, imageHeight,
                300, imageHeight
        );
    }
}
