package venomized.mods.extendedsignals.core.client.screen.widget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.math.NumberUtils;
import org.lwjgl.glfw.GLFW;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.item.component.ItemComponents;
import venomized.mods.extendedsignals.core.trains.signals.IItemStackRuleContainer;
import venomized.mods.extendedsignals.core.trains.signals.ISpeedCondition;
import venomized.mods.extendedsignals.core.trains.signals.ITaggableCondition;

import java.util.List;
import java.util.function.Consumer;

public class ConditionWidget<T extends ITaggableCondition & IItemStackRuleContainer> extends AbstractContainerWidget {
    public static int WIDGET_WIDTH = 50;
    public static int WIDGET_HEIGHT = 70;
    private static final ResourceLocation BACKGROUND = ExtendedSignals.res("textures/gui/sprites/widget/speed_condition/background.png");

    private final T conditionInstance;
    private final EditBox editBoxTag;
    private final NumericEditBox editBoxSpeed;
    private final VirtualItemSlot virtualItemSlot;
    private final SimpleImageButton removeButton;

    /**
     * @param x
     * @param y
     * @param width
     * @param height
     * @param message
     */
    public ConditionWidget(AbstractContainerMenu menu, T conditionInstance, int x, int y, Component message, Consumer<SimpleImageButton> onRemove) {
        super(x, y, WIDGET_WIDTH, WIDGET_HEIGHT, message);
        this.conditionInstance = conditionInstance;

        int i = x + 4;
        int j = y + 4;

        editBoxTag = new EditBox(Minecraft.getInstance().font, i, j, getWidth() - 4 - 4, 16, Component.empty());
        editBoxTag.setValue(conditionInstance.tag());
        editBoxTag.setResponder(this::onTagChanged);
        j += editBoxTag.getHeight() + 4;

        editBoxSpeed = new NumericEditBox(Minecraft.getInstance().font, i, j, getWidth() - 4 - 4, 16, Component.empty());
        j += editBoxSpeed.getHeight() + 4;

        if (conditionInstance instanceof ISpeedCondition speedCondition) {
            editBoxSpeed.setValue(String.valueOf(speedCondition.speed()));
            editBoxSpeed.setResponder(this::onSpeedChanged);
        } else
            editBoxSpeed.active = false;

        virtualItemSlot = new VirtualItemSlot(menu, i, j, Component.empty(), conditionInstance::getRuleItem, this::onRuleItemChanged);
        i += virtualItemSlot.getHeight() + 4;

        removeButton = new SimpleImageButton(i + 4, j,
                18, 18,
                ExtendedSignals.res("textures/gui/sprites/widget/speed_condition/remove_button.png"),
                onRemove
        );
    }

    private void onTagChanged(String s) {
        conditionInstance.setTag(s);
    }

    private void onSpeedChanged(String s) {
        if (conditionInstance instanceof ISpeedCondition speedCondition) {
            speedCondition.setSpeedKph(NumberUtils.toDouble(s, 0));
        }
    }

    private void onRuleItemChanged(ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            conditionInstance.setRuleItem(ItemStack.EMPTY);
            return;
        }

        if (itemStack.has(ItemComponents.DYNAMIC_RULES))
            conditionInstance.setRuleItem(itemStack.copy());
    }

    /**
     * @param guiGraphics
     * @param mouseX
     * @param mouseY
     * @param partialTick
     */
    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        guiGraphics.blit(BACKGROUND, getX(), getY(), 0, 0, WIDGET_WIDTH, WIDGET_HEIGHT, WIDGET_WIDTH, WIDGET_HEIGHT);
        editBoxTag.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        editBoxSpeed.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        virtualItemSlot.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        removeButton.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
    }

    /**
     * @param narrationElementOutput
     */
    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

    }

    /**
     * @return
     */
    @Override
    public List<? extends GuiEventListener> children() {
        return List.of(virtualItemSlot, editBoxTag, editBoxSpeed, removeButton);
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
            if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == Minecraft.getInstance().options.keyInventory.getKey().getValue())
                return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
