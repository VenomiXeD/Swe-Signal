package venomized.mods.extendedsignals.hu.block.entity.signals;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.hu.signalling.ShuntSignal;

public class BlockEntityShuntSignal extends BlockEntitySignal<ISignalAspect> {
    public BlockEntityShuntSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     * @param signalLights
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("white", SignalLight.whiteLightPx(0, 17.75f, -1.5f, 4.75f, 4.75f, 0))
                .withLight("blue", SignalLight.blueLightPx(0, 8f, -1.5f, 4.75f, 4.75f, 0));
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return false;
    }

    /**
     * @param state
     * @param incomingDirection
     * @return
     */
    @Override
    public @NotNull ISignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return ShuntSignal.interpret(state);
    }
}
