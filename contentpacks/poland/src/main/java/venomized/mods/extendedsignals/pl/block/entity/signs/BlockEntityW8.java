package venomized.mods.extendedsignals.pl.block.entity.signs;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySingleTextModel;
import venomized.mods.extendedsignals.core.blockentity.BlockEntitySingleTextModel;
import venomized.mods.extendedsignals.core.blockentity.VariantData;
import venomized.mods.extendedsignals.pl.client.PolandModels;

public class BlockEntityW8 extends BlockEntitySingleTextModel {
    public BlockEntityW8(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        VariantData data = super.constructVariantData(variantData);
        data.setDisplayBlockModel(false);

        VariantData.VariantOption defaultOption = data.getVariants().get(0);
        data.getVariants().set(0, new VariantData.VariantOption(
                defaultOption.key(),
                normalVariantName(),
                this::normalModel
        ));
        data.addVariantOption(new VariantData.VariantOption(
                "pole",
                poleVariantName(),
                this::poleModel
        ));
        return data;
    }

    protected Component normalVariantName() {
        return Component.translatable("screens.extended_signals_pl.modelconfig.variant.w8_normal");
    }

    protected PartialModel normalModel() {
        return PolandModels.W8;
    }

    protected Component poleVariantName() {
        return Component.translatable("screens.extended_signals_pl.modelconfig.variant.w8_pole");
    }

    protected PartialModel poleModel() {
        return PolandModels.W8_POLE;
    }

    @Override
    public Vector3f corner0() {
        float centerY = variantData().getSelectedVariant() == 1 ? 41.3333f : 9.3333f;
        return new Vector3f(1.71875f / 16f, (centerY + 2.75f) / 16f, -1.6f / 16f);
    }

    @Override
    public Vector3f corner1() {
        float centerY = variantData().getSelectedVariant() == 1 ? 41.3333f : 9.3333f;
        return new Vector3f(-1.71875f / 16f, (centerY - 2.75f) / 16f, -1.6f / 16f);
    }
}
