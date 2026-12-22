package venomized.mods.extendedsignals.de.block.entity.hv;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.de.signalling.HvBlockSignalAspect;

public class BlockEntityHVMainBlockSignal extends BlockEntitySignal<HvBlockSignalAspect> {
    public BlockEntityHVMainBlockSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("proceed", new SignalLight(2d / 16d, 97d / 16d, -7.65d / 16d, 2.75f, 2.75f, 0.5f, 0, 255, 0))
                .withLight("stop", new SignalLight(-2d / 16d, 97d / 16d, -7.65d / 16d, 2.75f, 2.75f, 0.5f).withDefaultColor(255, 0, 0));
    }

    /**
     * @param state
     * @param incomingDirection
     * @return
     */
    @Override
    public @NotNull HvBlockSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return HvBlockSignalAspect.interpret(state, incomingDirection);
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return true;
    }
}
