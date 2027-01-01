package venomized.mods.extendedsignals.se.block.entity.signals;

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
import venomized.mods.extendedsignals.se.block.entity.BlockEntitySwedishSignal;
import venomized.mods.extendedsignals.se.client.SwedenModels;
import venomized.mods.extendedsignals.se.signaling.MainSignalAspect;

public class BlockEntity3MainSignal extends BlockEntitySwedishSignal<IMainSignalAspect> {
    public BlockEntity3MainSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("l0", new SignalLight(0f, 33.75f / 16f, 0.25f / 16f, 3.25f, 3.25f, 0f).withDefaultColor(0, 255, 0))
                .withLight("l1", new SignalLight(0f, 26.75f / 16f, 0.25f / 16f, 3.25f, 3.25f, 0f).withDefaultColor(255, 0, 0))
                .withLight("l2", new SignalLight(0f, 19.75f / 16f, 0.25f / 16f, 3.25f, 3.25f, 0f).withDefaultColor(0, 255, 0));
    }

    /**
     * @return
     */
    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        VariantData variants = super.constructVariantData(variantData);
        variants.addVariantOptionRight(new VariantData.VariantOption("gantry", Component.translatable("screens.extended_signals_se.modelconfig.main_signal.gantry"), () -> SwedenModels.SignalModels.SIGNAL_3L_GANTRY));
        variants.addVariantOptionRight(new VariantData.VariantOption("gantry", Component.translatable("screens.extended_signals_se.modelconfig.option.pole"), () -> SwedenModels.SignalModels.SIGNAL_3L_POLE));
        return variants;
    }

    /**
     * @param state
     * @param direction
     * @return
     */
    @Override
    public @NotNull IMainSignalAspect interpret(SignalStateNode state, Direction.AxisDirection direction) {
        return MainSignalAspect.interpret(state, direction, false);
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return true;
    }
}
