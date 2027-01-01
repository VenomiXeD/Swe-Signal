package venomized.mods.extendedsignals.de.block.entity.hv;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.ICombinedSignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.de.signalling.HvCombinedSignalAspectCompositor;

public class BlockEntityHVCombinedSignal extends BlockEntitySignal<ICombinedSignalAspect> {
    public BlockEntityHVCombinedSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("hp_proceed", SignalLight.greenLightPx(2.75f, 114, -7.65f, 2.75f, 2.75f, 0.1f))
                .withLight("hp_stop_left", SignalLight.redLightPx(2.75f, 109, -7.65f, 2.75f, 2.75f, 0.1f))
                .withLight("hp_stop_right", SignalLight.redLightPx(-2.75f, 109, -7.65f, 2.75f, 2.75f, 0.1f))
                .withLight("hp_shunt_right", SignalLight.whiteLightPx(-2.75f, 105.25f, -7.65f, 1.75f, 1.75f, 0.1f))
                .withLight("hp_shunt_left", SignalLight.whiteLightPx(2.75f, 100.25f, -7.65f, 1.75f, 1.75f, 0.1f))
                .withLight("hp_reduction", SignalLight.yellowLightPx(2.75f, 96.25f, -7.65f, 2.75f, 2.75f, 0.1f))

                .withLight("vr_braking", SignalLight.whiteLightPx(5.25f, 78.5f, -6.65f, 1.5f, 1.5f, 0.5f))
                .withLight("vr_yellow_right", SignalLight.yellowLightPx(-2.25f, 78f, -6.65f, 2.75f, 2.75f, 0.5f))
                .withLight("vr_green_right", SignalLight.greenLightPx(-6.25f, 78f, -6.65f, 2.75f, 2.75f, 0.5f))
                .withLight("vr_yellow_left", SignalLight.yellowLightPx(6, 68.5f, -6.65f, 2.75f, 2.75f, 0.5f))
                .withLight("vr_green_left", SignalLight.greenLightPx(2, 68.5f, -6.65f, 2.75f, 2.75f, 0.5f));
    }

    /**
     * @param state
     * @param side
     * @return
     */
    @Override
    public @NotNull ICombinedSignalAspect interpret(SignalStateNode state, Direction.AxisDirection direction) {
        return new HvCombinedSignalAspectCompositor(state, direction);
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return true;
    }
}
