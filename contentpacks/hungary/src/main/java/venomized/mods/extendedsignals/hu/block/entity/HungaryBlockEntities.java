package venomized.mods.extendedsignals.hu.block.entity;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererSignal;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.util.RegistrateHelper;
import venomized.mods.extendedsignals.hu.ExtendedSignalsHungary;
import venomized.mods.extendedsignals.hu.block.HungaryBlocks;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityABSThreeLightSignal;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityInterlockedTwoLightSignal;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityShuntSignal;

public final class HungaryBlockEntities {
    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsHungary.REGISTRATE.get();
    }

    public static final BlockEntityEntry<BlockEntityInterlockedTwoLightSignal> INTERLOCKED_TWO_LIGHT_SIGNAL = RegistrateHelper.simpleBlockEntity(
                    registrate(), "interlocked_2_signal", BlockEntityInterlockedTwoLightSignal::new, HungaryBlocks.INTERLOCKED_2_LIGHT_SIGNAL
            )
            .renderer(() -> RendererSignal::new)
            .register();

    public static final BlockEntityEntry<BlockEntityABSThreeLightSignal> ABS_THREE_LIGHT_SIGNAL = RegistrateHelper.simpleBlockEntity(
                    registrate(), "abs_3_signal", BlockEntityABSThreeLightSignal::new, HungaryBlocks.ABS_3_LIGHT_SIGNAL
            )
            .renderer(() -> RendererSignal::new)
            .register();

    public static final BlockEntityEntry<BlockEntityShuntSignal> SHUNT_SIGNAL = RegistrateHelper.simpleBlockEntity(
                    registrate(), "shunt_signal", BlockEntityShuntSignal::new, HungaryBlocks.SHUNT_SIGNAL
            )
            .renderer(() -> RendererSignal::new)
            .register();

    public static void init() {
    }
}
