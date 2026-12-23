package venomized.mods.extendedsignals.de.block.entity.hvk;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.IDistantSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.de.block.GermanyBlocks;
import venomized.mods.extendedsignals.de.client.GermanyModels;
import venomized.mods.extendedsignals.de.signalling.HvDistantSignalAspect;

public class BlockEntityHVKDistantSignal extends BlockEntityHVKSignal<IDistantSignalAspect> {
    public BlockEntityHVKDistantSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     * @return
     */
    @Override
    protected boolean distantSignal() {
        return true;
    }

    /**
     * @return
     */
    @Override
    protected boolean mainSignal() {
        return false;
    }

    /**
     * @return
     */
    @Override
    public PartialModel getSign() {
        if (getBlockState().is(GermanyBlocks.HVKBlocks.HVK_REPEATER_SIGNAL))
            return null;
        return variantData().getSelectedVariant() == 2 ? GermanyModels.HVKModels.SIGN_DISTANT : GermanyModels.HVKModels.SIGN_DISTANT_OFFSET;
    }

    /**
     * @param signalLights
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("vr_braking_distance", new SignalLight(3f / 16f, 93f / 16f, -8.4f / 16f, 1.5f, 1.5f, 0f, ISignalAspect.RGB.WHITE))
                .withLight("vr_green_right", new SignalLight(-2.75f / 16f, 93.1f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.GREEN))
                .withLight("vr_yellow_right", new SignalLight(-2.75f / 16f, 89.6f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.YELLOW))
                .withLight("vr_green_left", new SignalLight(2.75f / 16f, 86.3f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.GREEN))
                .withLight("vr_yellow_left", new SignalLight(2.75f / 16f, 82.85f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.YELLOW));
    }

    /**
     * @param state
     * @param incomingDirection
     * @return
     */
    @Override
    public @NotNull IDistantSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        if (state.getNextState() == null || state.getNextState().isStop())
            return HvDistantSignalAspect.EXPECT_STOP;
        return HvDistantSignalAspect.interpret(state, incomingDirection, false);
    }
}
