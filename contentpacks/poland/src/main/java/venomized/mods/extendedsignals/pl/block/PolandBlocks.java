package venomized.mods.extendedsignals.pl.block.signals;

import venomized.mods.extendedsignals.core.block.BlockModelled;
import venomized.mods.extendedsignals.core.block.BlockSignal;
import venomized.mods.extendedsignals.core.block.entity.BlockEntityModelled;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.registry.BlockBlockEntityCoEntry;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.pl.ExtendedSignalsPoland;
import venomized.mods.extendedsignals.pl.block.entity.signals.BlockEntityDistant1Signal;
import venomized.mods.extendedsignals.pl.block.entity.signs.BlockEntityW9End;
import venomized.mods.extendedsignals.pl.block.entity.signs.BlockEntityW9Start;
import venomized.mods.extendedsignals.pl.block.entity.signs.BlockEntityW14End;
import venomized.mods.extendedsignals.pl.block.entity.signs.BlockEntityW8;
import venomized.mods.extendedsignals.pl.block.entity.signs.BlockEntityD6;
import venomized.mods.extendedsignals.pl.block.entity.signs.BlockEntityW27A;
import venomized.mods.extendedsignals.pl.block.entity.signs.BlockEntityW11;
import venomized.mods.extendedsignals.pl.block.entity.signals.BlockEntityDistant2Signal;
import venomized.mods.extendedsignals.pl.block.entity.signals.BlockEntitySemiAuto5Signal;
import venomized.mods.extendedsignals.pl.block.entity.signals.BlockEntityRepeaterSignal;
import venomized.mods.extendedsignals.pl.block.entity.signals.BlockEntityRepeater2Signal;
import venomized.mods.extendedsignals.pl.block.entity.signals.BlockEntityAbsSignal;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererGeneric;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererW9Start;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererW8;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererD6;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererW27A;
import venomized.mods.extendedsignals.pl.client.blockentityrenderer.RendererPoland5Signal;

public class PolandBlocks {
    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityW9End>, BlockEntityW9End> W9_END = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithEntity(
                    "pl",
                    "signs",
                    "w9_end",
                    BlockModelled::new,
                    BlockEntityW9End::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererGeneric::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityW9Start>, BlockEntityW9Start> W9_START = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithEntity(
                    "pl",
                    "signs",
                    "w9_start",
                    BlockModelled::new,
                    BlockEntityW9Start::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererW9Start::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityW9Start>, BlockEntityW9Start> W14_START = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithEntity(
                    "pl",
                    "signs",
                    "w14_start",
                    BlockModelled::new,
                    BlockEntityW9Start::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererW9Start::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityW14End>, BlockEntityW14End> W14_END = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithEntity(
                    "pl",
                    "signs",
                    "w14_end",
                    BlockModelled::new,
                    BlockEntityW14End::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererGeneric::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityW11>, BlockEntityW11> W11 = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithEntity(
                    "pl",
                    "signs",
                    "w11",
                    BlockModelled::new,
                    BlockEntityW11::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererGeneric::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityW27A>, BlockEntityW27A> W27A = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithEntity(
                    "pl",
                    "signs",
                    "w27a",
                    BlockModelled::new,
                    BlockEntityW27A::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererW27A::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityW8>, BlockEntityW8> W8 = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithEntity(
                    "pl",
                    "signs",
                    "w8",
                    BlockModelled::new,
                    BlockEntityW8::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererW8::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityD6>, BlockEntityD6> D6 = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithEntity(
                    "pl",
                    "signs",
                    "d6",
                    BlockModelled::new,
                    BlockEntityD6::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererD6::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityModelled>, BlockEntityModelled> W1 = ExtendedSignalsPoland.REGISTRATE.get()
            .blockWithEntity(
                    "pl",
                    "signs",
                    "w1",
                    BlockModelled::new,
                    BlockEntityModelled::new
            )
            .actOnRight(builder -> builder.renderer(() -> RendererGeneric::new))
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntitySignal<IMainSignalAspect>>, BlockEntitySignal<IMainSignalAspect>> SEMI_AUTO_5L_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "semi_auto_5_signal",
                    BlockEntitySemiAuto5Signal::new,
                    () -> RendererPoland5Signal::new
            )
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityDistant1Signal>, BlockEntityDistant1Signal> DISTANT_1_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "distant_1_signal",
                    BlockEntityDistant1Signal::new
            )
            .register();
    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityDistant2Signal>, BlockEntityDistant2Signal> DISTANT_2_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "distant_2_signal",
                    BlockEntityDistant2Signal::new
            )
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityRepeaterSignal>, BlockEntityRepeaterSignal> REPEATER_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "repeater_signal",
                    BlockEntityRepeaterSignal::new
            )
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityRepeater2Signal>, BlockEntityRepeater2Signal> REPEATER_2_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal(
                    "pl",
                    "signals",
                    "repeater_2_signal",
                    BlockEntityRepeater2Signal::new
            )
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityAbsSignal>, BlockEntityAbsSignal> ABS_SIGNAL = ExtendedSignalsPoland.REGISTRATE.get()
            .blockSignal("pl", "signals", "abs_signal", BlockEntityAbsSignal::new)
            .register();

    public static void init() {
    }
}
