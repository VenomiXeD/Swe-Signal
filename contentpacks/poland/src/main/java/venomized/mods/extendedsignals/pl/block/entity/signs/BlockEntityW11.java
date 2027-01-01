package venomized.mods.extendedsignals.pl.block.entity.signs;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.BlockEntityModelled;
import venomized.mods.extendedsignals.core.block.entity.VariantData;
import venomized.mods.extendedsignals.pl.client.PolandModels;

public class BlockEntityW11 extends BlockEntityModelled {
    public BlockEntityW11(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        VariantData data = super.constructVariantData(variantData);
        data.setDisplayBlockModel(false);

        VariantData.VariantOption defaultOption = data.getVariants().get(0);
        data.getVariants().set(0, new VariantData.VariantOption(
                defaultOption.key(),
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.w11_1"),
                () -> PolandModels.W11_1
        ));
        data.addVariantOption(new VariantData.VariantOption(
                "2",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.w11_2"),
                () -> PolandModels.W11_2
        ));
        data.addVariantOption(new VariantData.VariantOption(
                "3",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.w11_3"),
                () -> PolandModels.W11_3
        ));
        data.addVariantOption(new VariantData.VariantOption(
                "4",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.w11_4"),
                () -> PolandModels.W11_4
        ));
        return data;
    }
}
