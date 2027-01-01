package venomized.mods.extendedsignals.de.block.entity.hv;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.IDistantSignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.de.signalling.HvDistantSignalAspect;

public class BlockEntityHVDistantSignal extends BlockEntitySignal<IDistantSignalAspect> {
    public BlockEntityHVDistantSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     * @return
     */
    @Override
    public @NotNull IDistantSignalAspect interpret(SignalStateNode state, Direction.AxisDirection direction) {
        SignalStateNode distant = state.getNextState();
        if (distant == null || distant.isStop())
            return HvDistantSignalAspect.EXPECT_STOP;

        return HvDistantSignalAspect.interpret(state, direction, false);
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("vr_braking_distance", SignalLight.whiteLightPx(5.25f, 99.5f, -6.5f, 1.5f, 1.5f, 0.5f))
                .withLight("vr_yellow_right", SignalLight.yellowLightPx(-2.25f, 99f, -6.65f, 2.75f, 2.75f, 0.5f))
                .withLight("vr_green_right", SignalLight.greenLightPx(-6.25f, 99f, -6.65f, 2.75f, 2.75f, 0.5f))
                .withLight("vr_yellow_left", SignalLight.yellowLightPx(6, 89.5f, -6.65f, 2.75f, 2.75f, 0.5f))
                .withLight("vr_green_left", SignalLight.greenLightPx(2, 89.5f, -6.65f, 2.75f, 2.75f, 0.5f));
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return false;
    }
}
