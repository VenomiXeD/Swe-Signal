package venomized.mods.extendedsignals.de.block.entity.ks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.block.entity.VariantData;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.ICombinedSignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.de.client.GermanyModels;
import venomized.mods.extendedsignals.de.signalling.KsCombinedSignalAspect;

public class BlockEntityKsCombinedSignal extends BlockEntityKs<ICombinedSignalAspect> {
    public BlockEntityKsCombinedSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     * @return
     */
    @Override
    protected boolean distantSignal() {
        return true;
    }

    /**
     * @return
     */
    @Override
    protected boolean mainSignal() {
        return true;
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("braking_distance", SignalLight.whiteLightPx(3.5f, 96.5f, -8.4f, 1.75f, 1.75f, 0f))

                .withLight("stop", SignalLight.redLightPx(0f, 93.25f, -8.55f, 2.75f, 2.75f, 0f))
                .withLight("proceed", SignalLight.greenLightPx(2.5f, 89.25f, -8.55f, 2.75f, 2.75f, 0f))
                .withLight("danger", SignalLight.yellowLightPx(-2.5f, 89.25f, -8.55f, 2.75f, 2.75f, 0f))

                .withLight("zs7_0", SignalLight.yellowLightPx(2.5f, 85.5f, -8.4f, 1.75f, 1.75f, 0f))
                .withLight("zs7_1", SignalLight.yellowLightPx(-3.5f, 85.5f, -8.4f, 1.75f, 1.75f, 0f))
                .withLight("zs7_2", SignalLight.yellowLightPx(-0.5f, 82.5f, -8.4f, 1.75f, 1.75f, 0f))

                .withLight("unused", SignalLight.yellowLightPx(-0.5f, 85.5f, -8.4f, 1.75f, 1.75f, 0f))

                .withLight("zs1", SignalLight.whiteLightPx(3.5f, 82.5f, -8.4f, 1.75f, 1.75f, 0f))

                .withFadeSeconds(0.1f);
    }

    /**
     * @param state
     * @param incomingDirection
     * @return
     */
    @Override
    public @NotNull ICombinedSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        if (this.variantData().getCheckboxOptionsTicked().contains("zs3v_metal")) {
            state.getMiscTags().put("zs3v_metal", "present");
        }
        return KsCombinedSignalAspect.interpret(state, incomingDirection);
    }

    /**
     * @return
     */
    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        VariantData variants = super.constructVariantData(variantData);
        variants.addVariantOptionLeft(new VariantData.VariantOption("400_left", Component.translatable("screens.extended_signals_de.modelconfig.offset.400.left"), () -> GermanyModels.KSModels.KS_HP_VR_400_LEFT));
        variants.addVariantOptionRight(new VariantData.VariantOption("400_right", Component.translatable("screens.extended_signals_de.modelconfig.offset.400.right"), () -> GermanyModels.KSModels.KS_HP_VR_400_RIGHT));
        variants.addVariantOptionLeft(new VariantData.VariantOption("1000_left", Component.translatable("screens.extended_signals_de.modelconfig.offset.1000.left"), () -> GermanyModels.KSModels.KS_HP_VR_1000_LEFT));
        variants.addVariantOptionRight(new VariantData.VariantOption("1000_right", Component.translatable("screens.extended_signals_de.modelconfig.offset.1000.right"), () -> GermanyModels.KSModels.KS_HP_VR_1000_RIGHT));
        return variants;
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return true;
    }
}
