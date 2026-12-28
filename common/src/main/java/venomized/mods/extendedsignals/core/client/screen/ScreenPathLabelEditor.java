package venomized.mods.extendedsignals.core.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import org.lwjgl.glfw.GLFW;
import venomized.mods.extendedsignals.core.menu.MenuPathLabelEditor;

public class ScreenPathLabelEditor extends AbstractContainerScreen<MenuPathLabelEditor> {
    private EditBox editBoxLabel;

    public ScreenPathLabelEditor(MenuPathLabelEditor menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    /**
     *
     */
    @Override
    protected void init() {
        imageWidth = 176;
        imageHeight = 60;

        super.init();

        editBoxLabel = addRenderableWidget(new EditBox(font, leftPos + 4, topPos + 8 + 8, imageWidth - 8, 16, Component.empty()));
        editBoxLabel.setValue(menu.getPathIdentifierEdgePoint().getPathKey());
        editBoxLabel.setResponder(this::onLabelChanged);
    }

    private void onLabelChanged(String s) {
        menu.getPathIdentifierEdgePoint().setPathKey(s);
    }

    /**
     * @param keyCode   the key code of the pressed key.
     * @param scanCode  the scan code of the pressed key.
     * @param modifiers the keyboard modifiers.
     * @return
     */
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (getFocused() instanceof EditBox) {
            if (keyCode == getMinecraft().options.keyInventory.getKey().getValue())
                return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    /**
     * @param guiGraphics
     * @param partialTick
     * @param mouseX
     * @param mouseY
     */
    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {

    }
}
