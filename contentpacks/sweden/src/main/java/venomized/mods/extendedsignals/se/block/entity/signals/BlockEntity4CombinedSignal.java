package venomized.mods.extendedsignals.se.block.entity.signals;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.block.entity.VariantData;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.ICombinedSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.core.signalling.SignalStateRemapper;
import venomized.mods.extendedsignals.se.block.entity.BlockEntitySwedishSignal;
import venomized.mods.extendedsignals.se.client.SwedenModels;

public class BlockEntity4CombinedSignal extends BlockEntitySwedishSignal<ICombinedSignalAspect> {
    // public static Combined4SignalStateMapper COMBINED_4_SIGNAL_MAPPER = SignalStateRemapper.register(new Combined4SignalStateMapper(ExtendedSignalsSweden.res("4_combined_signal")));

    public BlockEntity4CombinedSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }

    /**
     *
     */
    @Override
    public void configureSignalLights(LightContainer signalLights) {
        signalLights
                .withLight("l0", new SignalLight(0, 40.75f / 16f, 0.25f / 16f, 3.25f, 3.25f, 0).withDefaultColor(0, 255, 0))
                .withLight("l1", new SignalLight(0, 33.75f / 16f, 0.25f / 16f, 3.25f, 3.25f, 0).withDefaultColor(255, 0, 0))
                .withLight("l2", new SignalLight(0, 26.75f / 16f, 0.25f / 16f, 3.25f, 3.25f, 0).withDefaultColor(0, 255, 0))
                .withLight("l3", new SignalLight(0, 19.75f / 16f, 0.25f / 16f, 3.25f, 3.25f, 0).withDefaultColor(255, 255, 255));
    }

    /**
     * @return
     */
    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        VariantData variants = super.constructVariantData(variantData);
        variants.addVariantOptionRight(new VariantData.VariantOption("gantry", Component.translatable("screens.extended_signals_se.modelconfig.main_signal.gantry"), () -> SwedenModels.SignalModels.SIGNAL_4L_GANTRY));
        variants.addVariantOptionRight(new VariantData.VariantOption("gantry", Component.translatable("screens.extended_signals_se.modelconfig.option.pole"), () -> SwedenModels.SignalModels.SIGNAL_4L_POLE));
        return variants;
    }

    // /**
    //  * @param referenceProvider
    //  */
    // @Override
    // public void bindToCreateSignal(ISignalBoundaryReferenceProvider referenceProvider) {
    //     super.bindToCreateSignal(referenceProvider);
    //     TrackEdgePoint point = referenceProvider.getTrackTargetingBehavior().getEdgePoint();
    //     if (point instanceof IExtendedEdgePoint<?> boundary) {
    //         boundary.setMapper(referenceProvider.getTrackTargetingBehavior().getTargetDirection() == Direction.AxisDirection.POSITIVE,
    //                 COMBINED_4_SIGNAL_MAPPER
    //         );
    //     }
    // }

    /**
     * @param state
     * @param direction
     * @return
     */
    @Override
    public @NotNull ICombinedSignalAspect interpret(SignalStateNode state, Direction.AxisDirection direction) {
        return (seconds, lights) -> {
            if (state.isStop()) {
                lights.powered("l1");
                return;
            }

            boolean blink = ISignalAspect.blink(seconds, 80, 0.5f);
            if (state.getMaxProceedSpeed() >= 80) {
                lights.powered("l0");
            } else {
                lights.powered("l0");
                lights.powered("l2");

                return;
            }

            SignalStateNode distant = state.getNextState();
            if (distant == null || distant.isStop()) {
                if (blink)
                    lights.powered("l2");
                return;
            }

            // Next is showing 40, 4-light signal has no way to display that, so proceed 40 is used instead
            if (distant.getMaxProceedSpeed() <= 40) {
                lights.powered("l2");
                return;
            }

            if (blink)
                lights.powered("l3");
        };
        // return CombinedSignalAspectCompositor.interpret(state);
    }

    public static class Combined4SignalStateMapper extends SignalStateRemapper {
        public Combined4SignalStateMapper(ResourceLocation id) {
            super(id);
        }

        @Override
        public SignalStateNode remap(SignalStateNode old) {
            // Since a 4 light signal cannot display expect proceed 40, we'll remap it to proceed 40
            SignalStateNode distant = old.getNextState();
            if (distant == null)
                return old;

            if (distant.getMaxProceedSpeed() <= 40)
                old.setMaxProceedSpeed(distant.getMaxProceedSpeed());

            return old;
        }
    }

    /**
     * @return
     */
    @Override
    public boolean hasMainSignalCapability() {
        return true;
    }
}
