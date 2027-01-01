package venomized.mods.extendedsignals.core.client.screen.widget;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class TabContainerButton extends AbstractButton {
    private final TabContainer tabContainer;
    private final ResourceLocation texture;

    @Getter
    @Setter
    private int forTabIndex = -1;

    public TabContainerButton(TabContainer containerParent, int x, int y, int width, int height, Component message, ResourceLocation texture) {
        super(x, y, width, height, message);
        tabContainer = containerParent;
        this.texture = texture;
    }

    /**
     *
     */
    @Override
    public void onPress() {
        tabContainer.setTab(forTabIndex);
    }

    public boolean isSelected() {
        return tabContainer.getTabIndex() == getForTabIndex();
    }

    /**
     * @param guiGraphics
     * @param mouseX
     * @param mouseY
     * @param partialTick
     */
    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        float brightness = isSelected() ? 1 : 0.5f;

        guiGraphics.pose().pushPose();
        guiGraphics.setColor(brightness, brightness, brightness, 1);

        guiGraphics.blit(texture, getX(), getY(), 0, 0, getWidth(), getHeight(), getWidth(), getHeight());
        guiGraphics.setColor(1, 1, 1, 1);
        guiGraphics.pose().popPose();
    }

    /**
     * @param narrationElementOutput
     */
    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

    }
}
