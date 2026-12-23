package venomized.mods.extendedsignals.nl.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.block.entity.VariantData;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;
import venomized.mods.extendedsignals.core.signalling.Aspect;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.nl.client.NetherlandModels;

public class BlockEntityMainThreeLightSignal extends BlockEntitySignal<IMainSignalAspect> {
    public BlockEntityMainThreeLightSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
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
        super.configureSignalLights(signalLights);
        signalLights
                .withLight("green", SignalLight.greenLightPx(0, 79.5f, -1.5f, 3.25f, 3.25f, 0))
                .withLight("yellow", SignalLight.yellowLightPx(0, 73.7f, -1.5f, 3.25f, 3.25f, 0))
                .withLight("red", SignalLight.redLightPx(0, 67.9f, -1.5f, 3.25f, 3.25f, 0));
    }

    /**
     * @param variantData
     * @return
     */
    @Override
    protected VariantData constructVariantData(VariantData variantData) {
        variantData.addVariantOptionLeft(new VariantData.VariantOption("left", Component.translatable("screens.extended_signals_nl.modelconfig.variant.main_3.left"), () -> NetherlandModels.MAIN_SIGNAL_3_LEFT));
        variantData.addVariantOptionRight(new VariantData.VariantOption("right", Component.translatable("screens.extended_signals_nl.modelconfig.variant.main_3.right"), () -> NetherlandModels.MAIN_SIGNAL_3_RIGHT));

        return variantData;
    }

    /**
     * @param state
     * @param incomingDirection
     * @return
     */
    @Override
    public @NotNull IMainSignalAspect interpret(SignalStateNode state, Direction.AxisDirection incomingDirection) {
        return (seconds, states) -> {
            if (state.isStop()) {
                states.powered("red");
                return;
            }

            if (state.getNextState() != null && (state.getNextState().isStop() || state.getNextState().getMaxProceedSpeed() < state.getMaxProceedSpeed())) {
                states.powered("yellow");
                return;
            }

            if (state.getMaxProceedSpeed() <= 40) {
                if (ISignalAspect.blink(seconds))
                    states.powered("green");
                return;
            }

            states.powered("green");
        };
    }
}
