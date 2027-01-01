package venomized.mods.extendedsignals.hu.block.entity.signals;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;

public abstract class BlockEntityFourLightSignal<T extends ISignalAspect> extends BlockEntitySignal<T> {
    public BlockEntityFourLightSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     * @param signalLights
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("l0", SignalLight.greenLightPx(0, 31.625f, -1.5015f, 4.75f, 4.75f, 0))
                .withLight("l1", SignalLight.yellowLightPx(0, 23.75f, -1.5015f, 4.75f, 4.75f, 0))
                .withLight("l2", SignalLight.redLightPx(0, 15.875f, -1.5015f, 4.75f, 4.75f, 0))
                .withLight("l3", SignalLight.yellowLightPx(0, 8f, -1.5015f, 4.75f, 4.75f, 0));
    }
}
