package venomized.mods.extendedsignals.pl.blockentity.signals;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.blockentity.LightContainer;
import venomized.mods.extendedsignals.core.blockentity.VariantData;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.pl.client.PolandModels;
import venomized.mods.extendedsignals.pl.signalling.SemiAutoAspect;

public class BlockEntitySemiAuto5Signal extends BlockEntityPolandSignal<IMainSignalAspect> {
    public BlockEntitySemiAuto5Signal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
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
                () -> PolandModels.SEMI_AUTO_5_SIGNAL_DEFAULT
        ));
        variants.addVariantOptionLeft(new VariantData.VariantOption(
                "left",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.left"),
                () -> PolandModels.SEMI_AUTO_5_SIGNAL_LEFT_MAST
        ));
        variants.addVariantOptionRight(new VariantData.VariantOption(
                "right",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.right"),
                () -> PolandModels.SEMI_AUTO_5_SIGNAL_RIGHT_MAST
        ));

        variants.addCheckboxOption(new VariantData.VariantOption(
                "single_lightbar",
                Component.translatable("screens.extended_signals_pl.modelconfig.lightbar.single"),
                () -> lightbarForVariant(
                        variants,
                        PolandModels.LIGHTBAR_SINGLE,
                        PolandModels.LIGHTBAR_SINGLE_LEFT,
                        PolandModels.LIGHTBAR_SINGLE_RIGHT
                )
        ));
        variants.addCheckboxOption(new VariantData.VariantOption(
                "double_lightbar",
                Component.translatable("screens.extended_signals_pl.modelconfig.lightbar.double"),
                () -> lightbarForVariant(
                        variants,
                        PolandModels.LIGHTBAR_DOUBLE,
                        PolandModels.LIGHTBAR_DOUBLE_LEFT,
                        PolandModels.LIGHTBAR_DOUBLE_RIGHT
                )
        ));
        return variants;
    }

    private static PartialModel lightbarForVariant(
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
        return true;
    }

    /**
     * @param signalLights
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        final double z = -1.715d;
        final float d = 2.95f;
        signalLights
                .withLight("green", SignalLight.greenLightPx(0d, 95.95d, z, d, d, 0f))
                .withLight("orangeTop", SignalLight.yellowLightPx(0d, 90.35d, z, d, d, 0f))
                .withLight("red", SignalLight.redLightPx(0d, 84.75d, z, d, d, 0f))
                .withLight("orangeBottom", SignalLight.yellowLightPx(0d, 79.15d, z, d, d, 0f))
                .withLight("white", SignalLight.whiteLightPx(0d, 73.55d, z, d, d, 0f));

    }

    /**
     * @param state
     * @param incomingDirection
     * @return
     */
    @Override
    public @NotNull IMainSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return SemiAutoAspect.interpret(state);
    }
}
