package venomized.mods.extendedsignals.pl.block.entity.signs;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.BlockEntityModelled;
import venomized.mods.extendedsignals.core.block.entity.VariantData;
import venomized.mods.extendedsignals.pl.client.PolandModels;

public class BlockEntityW14End extends BlockEntityModelled {
    public BlockEntityW14End(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        VariantData data = super.constructVariantData(variantData);
        data.addVariantOption(new VariantData.VariantOption("c", Component.literal("Front of the train"), () -> PolandModels.W14_END_C));
        return data;
    }
}
