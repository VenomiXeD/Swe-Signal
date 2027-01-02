package venomized.mods.extendedsignals.se.block.entity.signals;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.se.block.entity.BlockEntitySwedishSignal;
import venomized.mods.extendedsignals.se.signaling.MainDwarfSignalAspect;

public class BlockEntityMainDwarfSignal extends BlockEntitySwedishSignal<MainDwarfSignalAspect> {
    public BlockEntityMainDwarfSignal(BlockEntityType t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("stop", new SignalLight(0.411157f, 1.36563f, -0.185f, 3.25f, 3.25f, 0f).withDefaultColor(255, 0, 0))

                .withLight("l0", new SignalLight(-0.16966f, 1.20938f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(255, 255, 255))
                .withLight("l1", new SignalLight(0.118182f, 1.08029f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(255, 255, 255))
                .withLight("l2", new SignalLight(0.186197f, 0.773161f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(255, 255, 255))
                .withLight("l3", new SignalLight(-0.18611f, 0.773161f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(255, 255, 255))

                .withLight("green_left", new SignalLight(0.186197f, 0.466614f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(0, 255, 0))
                .withLight("green_right", new SignalLight(-0.18611f, 0.466614f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(0, 255, 0));
    }

    /**
     * @param state
     * @param side
     * @return
     */
    @Override
    public @NotNull MainDwarfSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return new MainDwarfSignalAspect(state);
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return true;
    }
}
