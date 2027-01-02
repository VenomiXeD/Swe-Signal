package venomized.mods.extendedsignals.core.client.screen.widget;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import venomized.mods.extendedsignals.core.ExtendedSignals;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class VirtualItemSlot extends AbstractWidget {
    private static final ResourceLocation VIRTUAL_SLOT_TEX = ExtendedSignals.res("textures/gui/sprites/widget/virtual_slot.png");
    @Getter
    private AbstractContainerMenu menu;
    @Getter
    private final Supplier<ItemStack> itemSlotEmulation;
    @Setter
    private Consumer<ItemStack> responder;

    public VirtualItemSlot(AbstractContainerMenu menu, int x, int y, Component message, Supplier<ItemStack> getter) {
        super(x + 1, y + 1, 16, 16, message);
        this.menu = menu;
        itemSlotEmulation = Objects.requireNonNull(getter);
    }

    public VirtualItemSlot(AbstractContainerMenu menu, int x, int y, Component message, Supplier<ItemStack> getter, Consumer<ItemStack> responder) {
        this(menu, x, y, message, getter);
        setResponder(responder);
    }

    /**
     * @param guiGraphics
     * @param mouseX
     * @param mouseY
     * @param partialTick
     */
    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.blit(VIRTUAL_SLOT_TEX, getX() - 1, getY() - 1, 0, 0, 18, 18, 18, 18);
        guiGraphics.renderItem(itemSlotEmulation.get(), getX(), getY());

        if (isMouseOver(mouseX, mouseY)) {
            guiGraphics.fill(getX(), getY(), getX() + getWidth(), getY() + getHeight(), 0x8FFFFFFF);
        }
    }

    /**
     * @param narrationElementOutput
     */
    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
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
            if (responder != null)
                responder.accept(menu.getCarried());
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
