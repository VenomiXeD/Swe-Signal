package venomized.mods.extendedsignals.core.client.screen;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.lwjgl.glfw.GLFW;
import venomized.mods.extendedsignals.core.client.screen.widget.RuleSelectionList;
import venomized.mods.extendedsignals.core.client.screen.widget.rule.RuleTreeList;
import venomized.mods.extendedsignals.core.menu.MenuRuleEditor;
import venomized.mods.extendedsignals.core.model.rule.RuleType;
import venomized.mods.extendedsignals.core.model.rule.Rules;

@OnlyIn(Dist.CLIENT)
public class ScreenRuleEditor extends AbstractContainerScreen<MenuRuleEditor> {
    @Getter
    @Setter
    private RuleType<?> getCurrentCarryingRuleType;

    private RuleTreeList ruleTreeList;

    /**
     * @param menu
     * @param playerInventory
     * @param title
     */
    public ScreenRuleEditor(MenuRuleEditor menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }


    @Override
    protected void init() {
        imageWidth = 320;
        imageHeight = 220;
        super.init();

        buildAvailableRuleList();
        buiildRuleTreeList();
    }

    private void buiildRuleTreeList() {
        ruleTreeList = addRenderableWidget(new RuleTreeList(
                this,
                leftPos + imageWidth - 4 - 177, topPos + 4 + 8 * 4, 177, imageHeight - 40
        ));

        int j = ruleTreeList.getY();

        Button saveButton = addRenderableWidget(Button.builder(Component.literal("SAVE"), null).bounds(
                ruleTreeList.getX() - 24 - 4, j, 24, 24
        ).build());
        j += 24 + 4;

        Button loadButton = addRenderableWidget(Button.builder(Component.literal("LOAD"), null).bounds(
                ruleTreeList.getX() - 24 - 4, j, 24, 24
        ).build());
        j += 24 + 4;

        Button clearButton = addRenderableWidget(ImageButton.builder(Component.literal("CLEAR"), null).bounds(
                ruleTreeList.getX() - 24 - 4, j, 24, 24
        ).build());

        ruleTreeList.rebuildWidgets();

    }

    private void buildAvailableRuleList() {
        int i = leftPos + 4;
        int j = topPos + 4 + 8 + 8;
        addRenderableWidget(new StringWidget(i, j, 96, 16, Component.translatable("screens.extended_signals.rule_programmer.label.available_rule_list"), font).alignLeft());
        j += 8 + 8;
        RuleSelectionList list = addRenderableWidget(new RuleSelectionList(this, i, j, 96, imageHeight - (8 * 5)));
        Rules.getRules().forEach(item -> list.children().add(new RuleSelectionList.Entry<>(this, item)));
    }

    public void onRuleTreeChanged() {
        ruleTreeList.rebuildWidgets();
    }

    /**
     * @param guiGraphics the GuiGraphics object used for rendering.
     * @param mouseX      the x-coordinate of the mouse cursor.
     * @param mouseY      the y-coordinate of the mouse cursor.
     * @param partialTick the partial tick time.
     */
    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);

        if (getCurrentCarryingRuleType != null) {
            guiGraphics.drawString(font, getCurrentCarryingRuleType.ruleTypeName(), mouseX + 4, mouseY + 4, 0xFFFFFF);
        }
    }

    /**
     * @param keyCode   the key code of the pressed key.
     * @param scanCode  the scan code of the pressed key.
     * @param modifiers the keyboard modifiers.
     * @return
     */
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (getCurrentCarryingRuleType != null) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
                getCurrentCarryingRuleType = null;
                return true;
            }
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    /**
     * @param guiGraphics
     * @param mouseX
     * @param mouseY
     */
    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, this.title, this.titleLabelX, this.titleLabelY, 4210752, false);
    }

    /**
     * @param guiGraphics
     * @param partialTick
     * @param mouseX
     * @param mouseY
     */
    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        guiGraphics.fill(leftPos, topPos, leftPos + imageWidth, topPos + imageHeight, 0xFFFFFFFF);
    }
}
