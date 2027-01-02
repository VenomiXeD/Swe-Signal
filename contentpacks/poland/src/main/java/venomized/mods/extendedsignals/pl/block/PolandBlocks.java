package venomized.mods.extendedsignals.pl.block.signals;

import venomized.mods.extendedsignals.core.block.BlockModelled;
import venomized.mods.extendedsignals.core.block.BlockSignal;
import venomized.mods.extendedsignals.core.blockentity.BlockEntityModelled;
import venomized.mods.extendedsignals.core.blockentity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.registry.BlockBlockEntityCoEntry;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.pl.ExtendedSignalsPoland;
import venomized.mods.extendedsignals.pl.blockentity.signals.BlockEntityDistant1Signal;
import venomized.mods.extendedsignals.pl.blockentity.signs.BlockEntityW9End;
import venomized.mods.extendedsignals.pl.blockentity.signs.BlockEntityW9Start;
import venomized.mods.extendedsignals.pl.blockentity.signs.BlockEntityW14End;
import venomized.mods.extendedsignals.pl.blockentity.signs.BlockEntityW8;
import venomized.mods.extendedsignals.pl.blockentity.signs.BlockEntityD6;
import venomized.mods.extendedsignals.pl.blockentity.signs.BlockEntityW27A;
import venomized.mods.extendedsignals.pl.blockentity.signs.BlockEntityW11;
import venomized.mods.extendedsignals.pl.blockentity.signals.BlockEntityDistant2Signal;
import venomized.mods.extendedsignals.pl.blockentity.signals.BlockEntitySemiAuto5Signal;
import venomized.mods.extendedsignals.pl.blockentity.signals.BlockEntityRepeaterSignal;
import venomized.mods.extendedsignals.pl.blockentity.signals.BlockEntityRepeater2Signal;
import venomized.mods.extendedsignals.pl.blockentity.signals.BlockEntityAbsSignal;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererGeneric;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererW9Start;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererW8;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererD6;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererW27A;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererPoland5Signal;

public class PolandBlocks {
    public static final BlockBlockEntityCoEntry<BlockModelled, BlockEntityW9End> W9_END = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithBlockEntityAttached(
                    "pl",
                    "signs",
                    "w9_end",
                    BlockModelled::new,
                    BlockEntityW9End::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererGeneric::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled, BlockEntityW9Start> W9_START = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithBlockEntityAttached(
                    "pl",
                    "signs",
                    "w9_start",
                    BlockModelled::new,
                    BlockEntityW9Start::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererW9Start::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled, BlockEntityW9Start> W14_START = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithBlockEntityAttached(
                    "pl",
                    "signs",
                    "w14_start",
                    BlockModelled::new,
                    BlockEntityW9Start::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererW9Start::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled, BlockEntityW14End> W14_END = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithBlockEntityAttached(
                    "pl",
                    "signs",
                    "w14_end",
                    BlockModelled::new,
                    BlockEntityW14End::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererGeneric::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled, BlockEntityW11> W11 = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithBlockEntityAttached(
                    "pl",
                    "signs",
                    "w11",
                    BlockModelled::new,
                    BlockEntityW11::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererGeneric::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled, BlockEntityW27A> W27A = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithBlockEntityAttached(
                    "pl",
                    "signs",
                    "w27a",
                    BlockModelled::new,
                    BlockEntityW27A::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererW27A::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled, BlockEntityW8> W8 = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithBlockEntityAttached(
                    "pl",
                    "signs",
                    "w8",
                    BlockModelled::new,
                    BlockEntityW8::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererW8::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled, BlockEntityD6> D6 = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithBlockEntityAttached(
                    "pl",
                    "signs",
                    "d6",
                    BlockModelled::new,
                    BlockEntityD6::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererD6::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled, BlockEntityModelled> W1 = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithBlockEntityAttached(
                    "pl",
                    "signs",
                    "w1",
                    BlockModelled::new,
                    BlockEntityModelled::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererGeneric::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal, BlockEntitySignal<IMainSignalAspect>> SEMI_AUTO_5L_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "semi_auto_5_signal",
                    BlockEntitySemiAuto5Signal::new,
                    () -> RendererPoland5Signal::new
            )
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal, BlockEntitySignal<IMainSignalAspect>> DISTANT_1_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "distant_1_signal",
                    BlockEntityDistant1Signal::new
            )
            .register();
    public static final BlockBlockEntityCoEntry<BlockSignal, BlockEntitySignal<IMainSignalAspect>> DISTANT_2_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "distant_2_signal",
                    BlockEntityDistant2Signal::new
            )
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal, BlockEntitySignal<IMainSignalAspect>> REPEATER_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "repeater_signal",
                    BlockEntityRepeaterSignal::new
            )
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal, BlockEntitySignal<IMainSignalAspect>> REPEATER_2_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "repeater_2_signal",
                    BlockEntityRepeater2Signal::new
            )
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal, BlockEntitySignal<IMainSignalAspect>> ABS_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal("pl", "signals", "abs_signal", BlockEntityAbsSignal::new)
            .register();

    public static void init() {
    }
}
