package venomized.mods.extendedsignals.nl.block;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import venomized.mods.extendedsignals.core.block.BlockModelled;
import venomized.mods.extendedsignals.core.block.BlockSignal;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.registry.BlockBlockEntityCoEntry;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.util.RegistrateHelper;
import venomized.mods.extendedsignals.nl.ExtendedSignalsNetherlands;
import venomized.mods.extendedsignals.nl.block.entity.BlockEntityCrossingSign;
import venomized.mods.extendedsignals.nl.block.entity.BlockEntityMainThreeLightSignal;

public final class NetherlandBlocks {
    public static BlockEntry<BlockGate> CROSSING_GATE = RegistrateHelper
            .modelledBlock(registrate(), "nl", "crossings", "gate", BlockGate::new)
            .lang("Crossing Gate")
            .register();

    public static BlockEntry<BlockModelled> CROSSING_SIGN = RegistrateHelper
            .modelledBlock(registrate(), "nl", "signs", "crossing_sign", BlockModelled::modelBlockEntity, BlockEntityCrossingSign::new)
            .lang("Crossing Gate")
            .register();

    public static BlockBlockEntityCoEntry<BlockSignal, BlockEntitySignal<IMainSignalAspect>> MAIN_3_SIGNAL = registrate()
            .blockSignal("nl", "signals", "main_signal_3", BlockEntityMainThreeLightSignal::new)
            .actOnLeft(o -> o.lang("Main Signal (3 Light)"))
            .register();

    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsNetherlands.REGISTRATE.get();
    }

    public static void init() {
    }
}
