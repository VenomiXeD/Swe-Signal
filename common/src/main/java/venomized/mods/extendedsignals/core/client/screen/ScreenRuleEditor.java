package venomized.mods.extendedsignals.core.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.client.model.renderable.IRenderable;
import venomized.mods.extendedsignals.core.client.ui.rule.IRuleWidgetBuilderContext;
import venomized.mods.extendedsignals.core.menu.MenuRuleEditor;

@OnlyIn(Dist.CLIENT)
public class ScreenRuleEditor extends AbstractContainerScreen<MenuRuleEditor> {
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
        imageWidth = 400;
        imageHeight = 300;
        super.init();

        buildRuleWidgets();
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
    }

    protected void buildRuleWidgets() {
        IRuleWidgetBuilderContext context = new IRuleWidgetBuilderContext() {
            @Override
            public Screen screenInstance() {
                return ScreenRuleEditor.this;
            }

            /**
             * @param widget
             * @param <T>
             */
            @Override
            public <T extends Renderable> T addRenderableWidget(T widget) {
                return ScreenRuleEditor.this.addRenderableOnly(widget);
            }
        };

        menu.getTransientRule().type().createWidget(context, menu.getTransientRule());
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
