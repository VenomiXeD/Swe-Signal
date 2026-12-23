package venomized.mods.extendedsignals.hu.block;

import com.tterrag.registrate.util.entry.BlockEntry;
import venomized.mods.extendedsignals.core.block.BlockModelled;
import venomized.mods.extendedsignals.core.block.BlockSignal;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.registry.BlockBlockEntityCoEntry;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.util.RegistrateHelper;
import venomized.mods.extendedsignals.hu.ExtendedSignalsHungary;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityInterlockedFourLightSignal;
import venomized.mods.extendedsignals.hu.block.signals.BlockABS3LightSignal;
import venomized.mods.extendedsignals.hu.block.signals.BlockInterlocked2LightSignal;
import venomized.mods.extendedsignals.hu.block.signals.BlockShuntSignal;
import venomized.mods.extendedsignals.hu.block.entity.signs.BlockEntityDistantSignalIndicator;

public final class HungaryBlocks {
    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsHungary.REGISTRATE.get();
    }

    public static final BlockEntry<BlockModelled> MAIN_SIGNAL_INDICATOR = RegistrateHelper.modelledBlock(registrate(), "hu", "signs", "distant_signal_indicator", BlockModelled::modelBlockEntity, BlockEntityDistantSignalIndicator::new)
            .lang("Distant Signal Indicator")
            .register();

    public static final BlockEntry<BlockInterlocked2LightSignal> INTERLOCKED_2_LIGHT_SIGNAL = RegistrateHelper.modelledBlock(registrate(), "hu", "signals", "interlocked_2_signal", BlockInterlocked2LightSignal::new)
            .lang("2 Light Signal (Interlocked)")
            .register();

    public static final BlockEntry<BlockABS3LightSignal> ABS_3_LIGHT_SIGNAL = RegistrateHelper.modelledBlock(registrate(), "hu", "signals", "abs_3_signal", BlockABS3LightSignal::new)
            .lang("3 Light Signal (Automatic Block Signal)")
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal, BlockEntitySignal<ISignalAspect>> INTERLOCKED_4_LIGHT_SIGNAL = registrate().blockSignal("hu", "signals", "interlocked_4_signal", BlockEntityInterlockedFourLightSignal::new)
            .actOnLeft(o -> o.lang("4 Light Signal (Interlocked)"))
            .register();

    public static final BlockEntry<BlockShuntSignal> SHUNT_SIGNAL = RegistrateHelper.modelledBlock(registrate(), "hu", "signals", "shunt_signal", BlockShuntSignal::new)
            .lang("2 Light Signal (Shunt Signal)")
            .register();

    public static void init() {
    }
}
