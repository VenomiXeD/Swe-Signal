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
import venomized.mods.extendedsignals.de.client.GermanyModels;
import venomized.mods.extendedsignals.de.signalling.HvCombinedSignalAspectCompositor;

public class BlockEntityHVKCombinedSignal extends BlockEntityHVKSignal<IDistantSignalAspect> {
    public BlockEntityHVKCombinedSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     * @param signalLights
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("hp_proceed", new SignalLight(2.25f / 16f, 115.3f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.GREEN))
                .withLight("hp_stop_left", new SignalLight(2.25f / 16f, 111.6f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.RED))
                .withLight("hp_stop_right", new SignalLight(-2.25f / 16f, 111.6f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.RED))
                .withLight("hp_reduction", new SignalLight(2.25f / 16f, 102.1f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.YELLOW))

                .withLight("vr_braking_distance", new SignalLight(3f / 16f, 93f / 16f, -8.4f / 16f, 1.5f, 1.5f, 0f, ISignalAspect.RGB.WHITE))
                .withLight("vr_green_right", new SignalLight(-2.75f / 16f, 93.1f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.GREEN))
                .withLight("vr_yellow_right", new SignalLight(-2.75f / 16f, 89.6f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.YELLOW))
                .withLight("vr_green_left", new SignalLight(2.75f / 16f, 86.3f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.GREEN))
                .withLight("vr_yellow_left", new SignalLight(2.75f / 16f, 82.85f / 16f, -8.55f / 16f, 2.75f, 2.75f, 0, ISignalAspect.RGB.YELLOW))

                .withLight("unused0", new SignalLight(2f / 16f, 108.25f / 16f, -8.4f / 16f, 1.5f, 1.5f, 0, ISignalAspect.RGB.WHITE))
                .withLight("unused1", new SignalLight(0f / 16f, 108.25f / 16f, -8.4f / 16f, 1.5f, 1.5f, 0, ISignalAspect.RGB.WHITE))
                .withLight("unused2", new SignalLight(-2f / 16f, 108.25f / 16f, -8.4f / 16f, 1.5f, 1.5f, 0, ISignalAspect.RGB.WHITE))
                .withLight("unused3", new SignalLight(3.5f / 16f, 105.5f / 16f, -8.4f / 16f, 1.5f, 1.5f, 0, ISignalAspect.RGB.WHITE))
                .withLight("unused4", new SignalLight(0 / 16f, 105.5f / 16f, -8.4f / 16f, 1.5f, 1.5f, 0, ISignalAspect.RGB.WHITE))
                .withLight("unused5", new SignalLight(-3.5f / 16f, 105.5f / 16f, -8.4f / 16f, 1.5f, 1.5f, 0, ISignalAspect.RGB.WHITE));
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
        return true;
    }

    /**
     * @return
     */
    @Override
    public PartialModel getSign() {
        return variantData().getSelectedVariant() == 2 ? GermanyModels.HVKModels.SIGN_MAIN : GermanyModels.HVKModels.SIGN_MAIN_OFFSET;
    }

    /**
     * @param state
     * @param incomingDirection
     * @return
     */
    @Override
    public @NotNull IDistantSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return new HvCombinedSignalAspectCompositor(state, incomingDirection);
    }
}
