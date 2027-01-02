package venomized.mods.extendedsignals.nl.block;

import venomized.mods.extendedsignals.core.block.BlockModelled;
import venomized.mods.extendedsignals.core.block.BlockSignal;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.registry.BlockBlockEntityCoEntry;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.nl.ExtendedSignalsNetherlands;
import venomized.mods.extendedsignals.nl.block.entity.BlockEntityCrossingSign;
import venomized.mods.extendedsignals.nl.block.entity.BlockEntityGate;
import venomized.mods.extendedsignals.nl.block.entity.BlockEntityMainThreeLightSignal;
import venomized.mods.extendedsignals.nl.client.renderer.RendererGate;

public final class NetherlandBlocks {
    public static BlockBlockEntityCoEntry<BlockGate, BlockEntityGate> CROSSING_GATE = registrate().blockWithEntity("nl", "crossings", "gate", BlockGate::new, BlockEntityGate::new, () -> RendererGate::new)
            .actOnLeft(b -> b.lang("Crossing Gate"))
            .register();

    public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityCrossingSign>, BlockEntityCrossingSign> CROSSING_SIGN = registrate().blockWithEntityWithDefaultRenderer("nl", "signs", "crossing_sign", BlockModelled::new, BlockEntityCrossingSign::new)
            .actOnLeft(b -> b.lang("Crossing Gate"))
            .register();

    public static BlockBlockEntityCoEntry<BlockSignal<BlockEntityMainThreeLightSignal>, BlockEntityMainThreeLightSignal> MAIN_3_SIGNAL = registrate()
            .blockSignal("nl", "signals", "main_signal_3", BlockEntityMainThreeLightSignal::new)
            .actOnLeft(b -> b.lang("Main Signal (3 Light)"))
            .register();

    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsNetherlands.REGISTRATE.get();
    }

    public static void init() {
    }
}
