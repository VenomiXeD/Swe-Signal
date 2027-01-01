package venomized.mods.extendedsignals.hu.block;

import venomized.mods.extendedsignals.core.block.BlockModelled;
import venomized.mods.extendedsignals.core.block.BlockSignal;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.registry.BlockBlockEntityCoEntry;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.hu.ExtendedSignalsHungary;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityABSThreeLightSignal;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityInterlockedFourLightSignal;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityInterlockedTwoLightSignal;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityShuntSignal;
import venomized.mods.extendedsignals.hu.block.entity.signs.BlockEntityDistantSignalIndicator;

public final class HungaryBlocks {
    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsHungary.REGISTRATE.get();
    }

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityDistantSignalIndicator>, BlockEntityDistantSignalIndicator> MAIN_SIGNAL_INDICATOR = registrate().blockWithEntityWithDefaultRenderer("hu", "signs", "distant_signal_indicator", BlockModelled::new, BlockEntityDistantSignalIndicator::new)
            .actOnLeft(b -> b.lang("Distant Signal Indicator"))
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityInterlockedTwoLightSignal>, BlockEntityInterlockedTwoLightSignal> INTERLOCKED_2_LIGHT_SIGNAL = registrate().blockSignal("hu", "signals", "interlocked_2_signal", BlockEntityInterlockedTwoLightSignal::new)
            .actOnLeft(b -> b.lang("2 Light Signal (Interlocked)"))
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityABSThreeLightSignal>, BlockEntityABSThreeLightSignal> ABS_3_LIGHT_SIGNAL = registrate().blockSignal("hu", "signals", "abs_3_signal", BlockEntityABSThreeLightSignal::new)
            .actOnLeft(b -> b.lang("3 Light Signal (Automatic Block Signal)"))
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityInterlockedFourLightSignal>, BlockEntityInterlockedFourLightSignal> INTERLOCKED_4_LIGHT_SIGNAL = registrate().blockSignal("hu", "signals", "interlocked_4_signal", BlockEntityInterlockedFourLightSignal::new)
            .actOnLeft(o -> o.lang("4 Light Signal (Interlocked)"))
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityShuntSignal>, BlockEntityShuntSignal> SHUNT_SIGNAL = registrate().blockSignal("hu", "signals", "shunt_signal", BlockEntityShuntSignal::new)
            .actOnLeft(b -> b.lang("2 Light Signal (Shunt Signal)"))
            .register();

    public static void init() {
    }
}
