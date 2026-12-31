package venomized.mods.extendedsignals.core.client.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.network.PacketDistributor;
import org.apache.commons.lang3.math.NumberUtils;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.client.screen.widget.NumericEditBox;
import venomized.mods.extendedsignals.core.trains.tracks.points.ISignal;
import venomized.mods.extendedsignals.core.menu.MenuSignalEditor;
import venomized.mods.extendedsignals.core.network.packets.edgepoints.DualBoundSyncISignalEdgePointExtraData;

public class ScreenSignalEditor extends AbstractContainerScreen<MenuSignalEditor> {
    private static final ResourceLocation CONTAINER_TEX = ExtendedSignals.res("textures/gui/container/signal_editor.png");

    public ScreenSignalEditor(MenuSignalEditor menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
    }

    private boolean front() {
        return menu.getSignalBlockEntity().edgePoint.getTargetDirection() == Direction.AxisDirection.POSITIVE;
    }

    /**
     *
     */
    @Override
    protected void init() {
        imageWidth = 176;
        imageHeight = 168;
        super.init();

        int i = leftPos + 8;
        int j = topPos + 8 + 8 + 4;

        Checkbox checkboxPropogateSignal = addRenderableWidget(
                Checkbox.builder(Component.translatable("screens.extended_signals.create_signal.propogate_signal"), minecraft.font)
                        .pos(i, j)
                        .tooltip(Tooltip.create(Component.translatable("screens.extended_signals.create_signal.propogate_signal.tooltip")))
                        .onValueChange(this::onPropogateSignalChanged)
                        .selected(((ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint()).isMainSignal(front()))
                        .build()
        );
        j += 8 + 8 + 8;

        Checkbox checkboxBlockSignal = addRenderableWidget(
                Checkbox.builder(Component.translatable("screens.extended_signals.create_signal.block_signal"), minecraft.font)
                        .pos(i, j)
                        .tooltip(Tooltip.create(Component.translatable("screens.extended_signals.create_signal.block_signal.tooltip")))
                        .onValueChange(this::onBlockSignalChanged)
                        .selected(((ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint()).isBlockSignalMode(front()))
                        .build()
        );
        j += 8 + 8 + 4;


        addRenderableWidget(new StringWidget(i, j, imageWidth - 8 - 8, 16, Component.translatable("screens.extended_signals.create_signal.signal_label.label"), minecraft.font).alignLeft());
        j += 8 + 8;

        EditBox editBoxSignalLabel = addRenderableWidget(
                new EditBox(minecraft.font, i, j, imageWidth - 8 - 8, 16, Component.empty())
        );
        j += 8 + 8;

        editBoxSignalLabel.setValue(((ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint()).signalLabel(front()));
        editBoxSignalLabel.setTooltip(Tooltip.create(Component.translatable("screens.extended_signals.create_signal.signal_label.tooltip")));
        editBoxSignalLabel.setResponder(this::onSignalLabelChanged);

        addRenderableWidget(new StringWidget(i, j, imageWidth - 8 - 8, 16, Component.translatable("screens.extended_signals.create_signal.reversion.label"), minecraft.font).alignLeft());
        j += 8 + 8;

        NumericEditBox editBoxReversionDelay = addRenderableWidget(
                new NumericEditBox(minecraft.font, i, j, imageWidth - 8 - 8, 16, Component.empty())
        );
        j += 8 + 8;

        editBoxReversionDelay.setValue(String.valueOf(((ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint()).reversionDelay(front())));
        editBoxReversionDelay.setTooltip(Tooltip.create(Component.translatable("screens.extended_signals.create_signal.reversion.tooltip")));
        editBoxReversionDelay.setResponder(this::onSignalReversionChanged);

        addRenderableWidget(new StringWidget(i, j, imageWidth - 8 - 8, 16, Component.translatable("screens.extended_signals.create_signal.waiting_distance.label"), minecraft.font).alignLeft());
        j += 8 + 8;

        NumericEditBox editBoxWaitingDistance = addRenderableWidget(
                new NumericEditBox(minecraft.font, i, j, imageWidth - 8 - 8, 16, Component.empty())
        );
        j += 8 + 8;

        editBoxWaitingDistance.setValue(String.valueOf(((ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint()).waitingDistance(front())));
        editBoxWaitingDistance.setTooltip(Tooltip.create(Component.translatable("screens.extended_signals.create_signal.waiting_distance.tooltip")));
        editBoxWaitingDistance.setResponder(this::onSignalWaitingDistanceChanged);
    }

    private void onSignalWaitingDistanceChanged(String s) {
        int waitingOffset = NumberUtils.toInt(s, 0);

        ISignal signal = (ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint();
        signal.setWaitingDistance(minecraft.level, front(), waitingOffset);

        syncToServer();
    }

    private void onSignalReversionChanged(String s) {
        int delay = NumberUtils.toInt(s, -1);

        ISignal signal = (ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint();
        signal.setReversionDelay(minecraft.level, front(), delay);

        syncToServer();
    }

    private void onSignalLabelChanged(String s) {
        ISignal signal = (ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint();
        signal.setSignalLabel(minecraft.level, front(), s);

        syncToServer();
    }

    private void onBlockSignalChanged(Checkbox checkbox, boolean b) {
        ISignal signal = (ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint();
        signal.setBlockSignalMode(minecraft.level, front(), b);

        syncToServer();
    }

    private void onPropogateSignalChanged(Checkbox checkbox, boolean b) {
        ISignal signal = (ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint();
        signal.setMainSignal(minecraft.level, front(), b);

        syncToServer();
    }

    private void syncToServer() {
        ISignal signal = (ISignal) menu.getSignalBlockEntity().edgePoint.getEdgePoint();
        PacketDistributor.sendToServer(new DualBoundSyncISignalEdgePointExtraData(
                menu.getSignalBlockEntity().edgePoint.getEdgePoint().getType().getId(),
                menu.getSignalBlockEntity().edgePoint.getEdgePoint().id,
                front(),
                signal.isMainSignal(front()),
                signal.isBlockSignalMode(front()),
                signal.reversionDelay(front()),
                signal.signalLabel(front()),
                signal.waitingDistance(front())
        ));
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
        // guiGraphics.fill(leftPos, topPos, leftPos + imageWidth, topPos + imageHeight, 0xFF0000FF);
        guiGraphics.blit(CONTAINER_TEX, leftPos, topPos, 0, 0, imageWidth, imageHeight);
    }


    /**
     * @param keyCode   the key code of the pressed key.
     * @param scanCode  the scan code of the pressed key.
     * @param modifiers the keyboard modifiers.
     * @return
     */
    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == Minecraft.getInstance().options.keyInventory.getKey().getValue())
            if (this.getFocused() instanceof EditBox)
                return true;

        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
