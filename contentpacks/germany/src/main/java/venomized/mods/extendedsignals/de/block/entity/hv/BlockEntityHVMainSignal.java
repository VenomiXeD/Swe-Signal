package venomized.mods.extendedsignals.de.block.entity.hv;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.de.signalling.HvMainSignalAspect;

public class BlockEntityHVMainSignal extends BlockEntitySignal<IMainSignalAspect> {
    public BlockEntityHVMainSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    @Override
    public @NotNull IMainSignalAspect interpret(SignalStateNode state, Direction.AxisDirection direction) {
        return HvMainSignalAspect.interpret(state, direction);
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("hp_proceed", SignalLight.greenLightPx(2.75f, 114f, -7.65f, 2.75f, 2.75f, 0.1f))
                .withLight("hp_stop_left", SignalLight.redLightPx(2.75f, 109f, -7.65f, 2.75f, 2.75f, 0.1f))
                .withLight("hp_stop_right", SignalLight.redLightPx(-2.75f, 109f, -7.65f, 2.75f, 2.75f, 0.1f))
                .withLight("hp_shunt_right", SignalLight.whiteLightPx(-2.75f, 105.25f, -7.65f, 1.75f, 1.75f, 0.1f))
                .withLight("hp_shunt_left", SignalLight.whiteLightPx(2.75f, 100.25f, -7.65f, 1.75f, 1.75f, 0.1f))
                .withLight("hp_reduction", SignalLight.yellowLightPx(2.75f, 96.25f, -7.65f, 2.75f, 2.75f, 0.1f));
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return true;
    }
}
