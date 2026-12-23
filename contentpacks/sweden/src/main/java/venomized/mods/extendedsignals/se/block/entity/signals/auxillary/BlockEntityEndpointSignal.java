package venomized.mods.extendedsignals.se.block.entity.signals.auxillary;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.se.block.entity.BlockEntitySwedishSignal;

public class BlockEntityEndpointSignal extends BlockEntitySwedishSignal<ISignalAspect> {
    public BlockEntityEndpointSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights.withLight("l0", new SignalLight(0f, 1.17188f, 0.005f, 3.25f, 3.25f, 0f).withDefaultColor(255, 0, 0));
    }

    /**
     * @param state
     * @param side
     * @return
     */
    @Override
    public @NotNull ISignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return (totalTicksForBlockEntity, states) -> {
            if (state.isStop())
                states.powered("l0");
        };
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return false;
    }
}
