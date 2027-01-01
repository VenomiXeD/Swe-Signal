package venomized.mods.extendedsignals.se.block.entity.signals.auxillary;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.se.block.entity.BlockEntitySwedishSignal;
import venomized.mods.extendedsignals.se.signaling.DwarfSignalAspect;

public class BlockEntityDwarfSignal extends BlockEntitySwedishSignal<DwarfSignalAspect> {
    public BlockEntityDwarfSignal(BlockEntityType t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight(
                        "l0", new SignalLight(-0.18611f, 0.896875f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(255, 255, 255))
                .withLight(
                        "l1", new SignalLight(0.1f, 0.796875f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(255, 255, 255))
                .withLight(
                        "l2", new SignalLight(0.186197f, 0.466614f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(255, 255, 255))
                .withLight(
                        "l3", new SignalLight(-0.18611f, 0.466614f, -0.175f, 3.25f, 3.25f, 0f).withDefaultColor(255, 255, 255));
    }

    /**
     * @param state
     * @param side
     * @return
     */
    @Override
    public @NotNull DwarfSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return DwarfSignalAspect.interpret(state);
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return false;
    }
}
