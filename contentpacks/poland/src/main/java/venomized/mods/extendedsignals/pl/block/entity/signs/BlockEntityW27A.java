package venomized.mods.extendedsignals.pl.block.entity.signs;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySingleTextModel;
import venomized.mods.extendedsignals.core.block.entity.VariantData;
import venomized.mods.extendedsignals.pl.client.PolandModels;

public class BlockEntityW27A extends BlockEntitySingleTextModel {
    public BlockEntityW27A(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        VariantData data = super.constructVariantData(variantData);
        data.setDisplayBlockModel(false);

        VariantData.VariantOption defaultOption = data.getVariants().get(0);
        data.getVariants().set(0, new VariantData.VariantOption(
                defaultOption.key(),
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.w27a_normal"),
                () -> PolandModels.W27A
        ));
        data.addVariantOption(new VariantData.VariantOption(
                "pole",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.w27a_pole"),
                () -> PolandModels.W27A_POLE
        ));
        return data;
    }

    @Override
    public Vector3f corner0() {
        float centerY = variantData().getSelectedVariant() == 1 ? 41.44f : 12f;
        return new Vector3f(1.875f / 16f, (centerY + 3f) / 16f, -1.6f / 16f);
    }

    @Override
    public Vector3f corner1() {
        float centerY = variantData().getSelectedVariant() == 1 ? 41.44f : 12f;
        return new Vector3f(-1.875f / 16f, (centerY - 3f) / 16f, -1.6f / 16f);
    }
}
