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
import venomized.mods.extendedsignals.pl.signalling.RepeaterAspect;

public class BlockEntityRepeaterSignal extends BlockEntityPolandSignal<IMainSignalAspect> {
    public BlockEntityRepeaterSignal(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        VariantData variants = super.constructVariantData(variantData);
        variants.setDisplayBlockModel(false);

        VariantData.VariantOption defaultOption = variants.getVariants().get(0);
        variants.getVariants().set(0, new VariantData.VariantOption(
                defaultOption.key(),
                defaultOption.variantOptionDisplayName(),
                this::defaultRepeaterModel
        ));
        variants.addVariantOptionLeft(new VariantData.VariantOption(
                "left",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.left"),
                this::leftRepeaterModel
        ));
        variants.addVariantOptionRight(new VariantData.VariantOption(
                "right",
                Component.translatable("screens.extended_signals_pl.modelconfig.variant.right"),
                this::rightRepeaterModel
        ));
        variants.setSelectedVariant(1);

        variants.addCheckboxOption(new VariantData.VariantOption(
                "sp_1",
                Component.translatable("screens.extended_signals_pl.modelconfig.accessory.sp_1"),
                () -> indicatorForVariant(
                        variants,
                        PolandModels.SP_INDICATOR_1,
                        PolandModels.SP_INDICATOR_1_LEFT,
                        PolandModels.SP_INDICATOR_1_RIGHT
                )
        ));
        variants.addCheckboxOption(new VariantData.VariantOption(
                "sp_2",
                Component.translatable("screens.extended_signals_pl.modelconfig.accessory.sp_2"),
                () -> indicatorForVariant(
                        variants,
                        PolandModels.SP_INDICATOR_2,
                        PolandModels.SP_INDICATOR_2_LEFT,
                        PolandModels.SP_INDICATOR_2_RIGHT
                )
        ));
        variants.addCheckboxOption(new VariantData.VariantOption(
                "sp_3",
                Component.translatable("screens.extended_signals_pl.modelconfig.accessory.sp_3"),
                () -> indicatorForVariant(
                        variants,
                        PolandModels.SP_INDICATOR_3,
                        PolandModels.SP_INDICATOR_3_LEFT,
                        PolandModels.SP_INDICATOR_3_RIGHT
                )
        ));
        return variants;
    }

    protected PartialModel defaultRepeaterModel() {
        return PolandModels.GRAY_3L_DEFAULT;
    }

    protected PartialModel leftRepeaterModel() {
        return PolandModels.GRAY_3L_LEFT;
    }

    protected PartialModel rightRepeaterModel() {
        return PolandModels.GRAY_3L_RIGHT;
    }

    private static PartialModel indicatorForVariant(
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

    @Override
    public boolean hasMainSignalCapability() {
        return false;
    }

    @Override
    public void configureSignalLights(LightContainer signalLights) {
        final float z = -1.715f;
        final float diameter = 2.95f;
        signalLights
                .withLight("orange", SignalLight.yellowLightPx(0f, 84.75f, z, diameter, diameter, 0f))
                .withLight("green", SignalLight.greenLightPx(0f, 79.15f, z, diameter, diameter, 0f))
                .withLight("white", SignalLight.whiteLightPx(0f, 73.55f, z, diameter, diameter, 0f));
    }

    @Override
    public @NotNull IMainSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return RepeaterAspect.interpret(state);
    }
}
