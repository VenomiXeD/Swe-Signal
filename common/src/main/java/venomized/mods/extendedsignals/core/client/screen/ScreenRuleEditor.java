package venomized.mods.extendedsignals.core.client.screen;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerListener;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.lwjgl.glfw.GLFW;
import venomized.mods.extendedsignals.core.client.screen.widget.RuleSelectionList;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilderContext;
import venomized.mods.extendedsignals.core.menu.MenuRuleEditor;
import venomized.mods.extendedsignals.core.model.rule.RuleType;
import venomized.mods.extendedsignals.core.model.rule.Rules;

@OnlyIn(Dist.CLIENT)
public class ScreenRuleEditor extends AbstractContainerScreen<MenuRuleEditor> {
    @Getter
    @Setter
    private RuleType<?> currentAddingRule;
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
        imageWidth = 240;
        imageHeight = 180;
        super.init();

        buildAvailableRuleList();
        buildRuleWidgets();
    }

    private void buildAvailableRuleList() {
        int i = leftPos + 4;
        int j = topPos + 4 + 8 + 8;
        addRenderableWidget(new StringWidget(i, j, 96, 16, Component.translatable("screens.extended_signals.rule_programmer.label.available_rule_list"), font).alignLeft());
        j += 8 + 8;
        RuleSelectionList list = addRenderableWidget(new RuleSelectionList(this, i, j, 96, imageHeight - (8 * 5)));

        Rules.getRules().forEach(item -> {
            list.children().add(new RuleSelectionList.Entry<>(this, item));
        });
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

        if (currentAddingRule != null) {
            guiGraphics.drawString(font, currentAddingRule.ruleTypeName(), mouseX + 4, mouseY + 4, 0xFFFFFF);
        }
    }

    protected void buildRuleWidgets() {

    }

    /**
     * @param keyCode   the key code of the pressed key.
     * @param scanCode  the scan code of the pressed key.
     * @param modifiers the keyboard modifiers.
     * @return
     */
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (currentAddingRule != null && (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_MOUSE_BUTTON_2)) {
            currentAddingRule = null;
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    /**
     * @param mouseX the X coordinate of the mouse.
     * @param mouseY the Y coordinate of the mouse.
     * @param button the button that was clicked.
     * @return
     */
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (currentAddingRule != null && button == GLFW.GLFW_MOUSE_BUTTON_2) {
            currentAddingRule = null;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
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
