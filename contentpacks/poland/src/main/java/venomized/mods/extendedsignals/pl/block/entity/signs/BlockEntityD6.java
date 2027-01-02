package venomized.mods.extendedsignals.pl.block.entity.signs;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.pl.client.PolandModels;

public class BlockEntityD6 extends BlockEntityW8 {
    public BlockEntityD6(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected Component normalVariantName() {
        return Component.translatable("screens.extended_signals_pl.modelconfig.variant.d6_normal");
    }

    @Override
    protected PartialModel normalModel() {
        return PolandModels.D6;
    }

    @Override
    protected Component poleVariantName() {
        return Component.translatable("screens.extended_signals_pl.modelconfig.variant.d6_pole");
    }

    @Override
    protected PartialModel poleModel() {
        return PolandModels.D6_POLE;
    }
}
