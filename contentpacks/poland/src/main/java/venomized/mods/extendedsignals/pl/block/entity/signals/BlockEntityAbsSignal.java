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
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.pl.client.PolandModels;
import venomized.mods.extendedsignals.pl.signalling.AbsAspect;

public class BlockEntityAbsSignal extends BlockEntityPolandSignal<IMainSignalAspect> {
    public BlockEntityAbsSignal(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    protected VariantData constructVariantData(VariantData data) {
        VariantData variants = super.constructVariantData(data);
        variants.setDisplayBlockModel(false);

        VariantData.VariantOption defaultOption = variants.getVariants().get(0);
        variants.getVariants().set(0, new VariantData.VariantOption(
                defaultOption.key(),
                defaultOption.variantOptionDisplayName(),
                () -> PolandModels.ABS_SIGNAL_DEFAULT
        ));
        variants.addVariantOptionLeft(new VariantData.VariantOption(
                "left",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.left"),
                () -> PolandModels.ABS_SIGNAL_LEFT_MAST
        ));
        variants.addVariantOptionRight(new VariantData.VariantOption(
                "right",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.right"),
                () -> PolandModels.ABS_SIGNAL_RIGHT_MAST
        ));
        variants.addCheckboxOption(new VariantData.VariantOption("w1",
                Component.translatable("screens.extended_signals_pl.modelconfig.accessory.w1"),
                () -> lightbarForVariant(variants, PolandModels.W1_ACCESSORY,
                        PolandModels.W1_ACCESSORY_LEFT, PolandModels.W1_ACCESSORY_RIGHT)));
        variants.addCheckboxOption(new VariantData.VariantOption("w18",
                Component.translatable("screens.extended_signals_pl.modelconfig.accessory.w18"),
                () -> lightbarForVariant(variants, PolandModels.W18_ACCESSORY,
                        PolandModels.W18_ACCESSORY_LEFT, PolandModels.W18_ACCESSORY_RIGHT)));
        variants.addCheckboxOption(new VariantData.VariantOption("four_aspect",
                Component.translatable("screens.extended_signals_pl.modelconfig.four_aspect"), () -> null));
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

    @Override
    public void configureSignalLights(LightContainer lights) {
        final float z = -1.715f;
        final float d = 2.95f;
        lights.withLight("green", SignalLight.greenLightPx(0f, 84.75f, z, d, d, 0f))
                .withLight("red", SignalLight.redLightPx(0f, 79.15f, z, d, d, 0f))
                .withLight("orange", SignalLight.yellowLightPx(0f, 73.55f, z, d, d, 0f));
    }

    @Override
    public @NotNull IMainSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        var options = variantData().getCheckboxOptionsTicked();
        return AbsAspect.interpret(state, options.contains("four_aspect"), options.contains("w18"));
    }
}