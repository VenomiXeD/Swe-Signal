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
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.de.client.GermanyModels;
import venomized.mods.extendedsignals.de.signalling.KsMainSignalAspect;

public class BlockEntityKsMainSignal extends BlockEntityKs<IMainSignalAspect> {
    public BlockEntityKsMainSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     * @return
     */
    @Override
    protected boolean mainSignal() {
        return true;
    }

    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("braking_distance", SignalLight.whiteLightPx(3.5f, 96.5f, -8.4f, 1.75f, 1.75f, 0f))

                .withLight("stop", SignalLight.redLightPx(0f, 93.25f, -8.55f, 2.75f, 2.75f, 0f))
                .withLight("proceed", SignalLight.greenLightPx(0f, 89.25f, -8.55f, 2.75f, 2.75f, 0f))

                .withLight("aux_0", SignalLight.yellowLightPx(2.5f, 85.5f, -8.4f, 1.75f, 1.75f, 0f))
                .withLight("aux_1", SignalLight.whiteLightPx(-0.5f, 85.5f, -8.4f, 1.75f, 1.75f, 0f))
                .withLight("aux_2", SignalLight.yellowLightPx(-3.5f, 85.5f, -8.4f, 1.75f, 1.75f, 0f))

                .withLight("aux_3", SignalLight.yellowLightPx(-0.5f, 82.5f, -8.4f, 1.75f, 1.75f, 0f))

                .withLight("zs1", SignalLight.whiteLightPx(3.5f, 82.5f, -8.4f, 1.75f, 1.75f, 0f))

                .withFadeSeconds(0.1f);
    }

    /**
     * @param state
     * @param incomingDirection
     * @return
     */
    @Override
    public @NotNull IMainSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return KsMainSignalAspect.interpret(state, incomingDirection);
    }

    /**
     * @return
     */
    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        super.constructVariantData(variantData);
        variantData.addVariantOptionLeft(new VariantData.VariantOption("400_left", Component.translatable("screens.extended_signals_de.modelconfig.offset.400.left"), () -> GermanyModels.KSModels.KS_HP_400_LEFT));
        variantData.addVariantOptionRight(new VariantData.VariantOption("400_right", Component.translatable("screens.extended_signals_de.modelconfig.offset.400.right"), () -> GermanyModels.KSModels.KS_HP_400_RIGHT));
        variantData.addVariantOptionLeft(new VariantData.VariantOption("1000_left", Component.translatable("screens.extended_signals_de.modelconfig.offset.1000.left"), () -> GermanyModels.KSModels.KS_HP_1000_LEFT));
        variantData.addVariantOptionRight(new VariantData.VariantOption("1000_right", Component.translatable("screens.extended_signals_de.modelconfig.offset.1000.right"), () -> GermanyModels.KSModels.KS_HP_1000_RIGHT));
        return variantData;
    }

    /**
     * @return
     */
    @Override
    protected boolean distantSignal() {
        return false;
    }
}
