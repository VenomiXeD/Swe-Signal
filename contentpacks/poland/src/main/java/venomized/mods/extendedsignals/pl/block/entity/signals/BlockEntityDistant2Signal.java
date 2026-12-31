package venomized.mods.extendedsignals.pl.block.entity.signals;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.block.entity.VariantData;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.IDistantSignalAspect;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.pl.client.PolandModels;
import venomized.mods.extendedsignals.pl.signalling.DistantAspect;

public class BlockEntityDistant2Signal extends BlockEntityPolandSignal<IDistantSignalAspect> {
    public BlockEntityDistant2Signal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        VariantData variants = super.constructVariantData(variantData);
        variants.setDisplayBlockModel(false);
        VariantData.VariantOption defaultOption = variants.getVariants().get(0);
        variants.getVariants().set(0, new VariantData.VariantOption(
                defaultOption.key(),
                defaultOption.variantOptionDisplayName(),
                () -> PolandModels.GRAY_2L_DEFAULT
        ));
        variants.addVariantOptionLeft(new VariantData.VariantOption(
                "left",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.left"),
                () -> PolandModels.GRAY_2L_LEFT_MAST
        ));
        variants.addVariantOptionRight(new VariantData.VariantOption(
                "right",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.right"),
                () -> PolandModels.GRAY_2L_RIGHT_MAST
        ));
        variants.addCheckboxOption(new VariantData.VariantOption(
                "w1",
                Component.translatable("screens.extended_signals_pl.modelconfig.accessory.w1"),
                () -> accessoryForVariant(
                        variants,
                        PolandModels.W1_ACCESSORY,
                        PolandModels.W1_ACCESSORY_LEFT,
                        PolandModels.W1_ACCESSORY_RIGHT
                )
        ));
        return variants;
    }

    private static PartialModel accessoryForVariant(
            VariantData variants,
            PartialModel defaultModel,
            PartialModel leftModel,
            PartialModel rightModel
    ) {
        int selectedVariant = variants.getSelectedVariant();
        if (selectedVariant < 0 || selectedVariant >= variants.getVariants().size()) {
            return defaultModel;
        }

        return switch (variants.getVariants().get(selectedVariant).key()) {
            case "left" -> leftModel;
            case "right" -> rightModel;
            default -> defaultModel;
        };
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return false;
    }

    /**
     * @param signalLights
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        final float z = -1.715f;
        final float d = 2.95f;
        signalLights
                .withLight("green", SignalLight.greenLightPx(0f, 79.15f, z, d, d, 0f))
                .withLight("orange", SignalLight.yellowLightPx(0f, 73.55f, z, d, d, 0f));

    }

    /**
     * @param state
     * @param incomingDirection
     * @return
     */
    @Override
    public @NotNull IDistantSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return DistantAspect.interpret(state);
    }
}
