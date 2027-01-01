package venomized.mods.extendedsignals.core.client.screen.widget;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

public class SimpleImageButton extends AbstractButton {
    private final ResourceLocation texture;
    private final Consumer<SimpleImageButton> onPress;

    public SimpleImageButton(int x, int y, int width, int height, ResourceLocation texture, Consumer<SimpleImageButton> onPress) {
        super(x, y, width, height, Component.empty());
        this.texture = texture;
        this.onPress = onPress;
    }


    /**
     *
     */
    @Override
    public void onPress() {
        onPress.accept(this);
    }

    /**
     * @param guiGraphics
     * @param mouseX
     * @param mouseY
     * @param partialTick
     */
    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        if (isMouseOver(mouseX, mouseY)) {
            guiGraphics.setColor(0.75f, 0.75f, 1f, 1f);
        }
        guiGraphics.blit(texture, getX(), getY(), 0, 0, getWidth(), getHeight(), getWidth(), getHeight());
        guiGraphics.setColor(1, 1, 1, 1);
    }

    /**
     * @param narrationElementOutput
     */
    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

    }
}
