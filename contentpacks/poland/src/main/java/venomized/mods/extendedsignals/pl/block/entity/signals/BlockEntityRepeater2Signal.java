package venomized.mods.extendedsignals.pl.block.entity.signals;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.pl.client.PolandModels;

public class BlockEntityRepeater2Signal extends BlockEntityRepeaterSignal {
    public BlockEntityRepeater2Signal(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected PartialModel defaultRepeaterModel() {
        return PolandModels.GRAY_2L_DEFAULT;
    }

    @Override
    protected PartialModel leftRepeaterModel() {
        return PolandModels.GRAY_2L_LEFT_MAST;
    }

    @Override
    protected PartialModel rightRepeaterModel() {
        return PolandModels.GRAY_2L_RIGHT_MAST;
    }

    @Override
    public void configureSignalLights(LightContainer signalLights) {
        final float z = -1.715f;
        final float diameter = 2.95f;
        signalLights
                .withLight("orange", SignalLight.yellowLightPx(0f, 79.15f, z, diameter, diameter, 0f))
                .withLight("white", SignalLight.whiteLightPx(0f, 73.55f, z, diameter, diameter, 0f));
    }
}
