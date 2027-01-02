package venomized.mods.extendedsignals.de.block;

import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.level.block.Block;
import venomized.mods.extendedsignals.core.block.BlockModelled;
import venomized.mods.extendedsignals.core.block.entity.BlockEntityModelled;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererCrossingGate;
import venomized.mods.extendedsignals.core.registry.BlockBlockEntityCoEntry;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.util.RegistrateHelper;
import venomized.mods.extendedsignals.de.ExtendedSignalsGermany;
import venomized.mods.extendedsignals.de.block.entity.BlockEntityCrossbuck;
import venomized.mods.extendedsignals.de.block.entity.BlockEntityCrossingLight;
import venomized.mods.extendedsignals.de.block.entity.BlockEntityGate;
import venomized.mods.extendedsignals.de.block.entity.signs.*;
import venomized.mods.extendedsignals.de.block.signals.hv.BlockHVCombinedSignal;
import venomized.mods.extendedsignals.de.block.signals.hv.BlockHVDistantSignal;
import venomized.mods.extendedsignals.de.block.signals.hv.BlockHVMainBlockSignal;
import venomized.mods.extendedsignals.de.block.signals.hv.BlockHVMainSignal;
import venomized.mods.extendedsignals.de.block.signals.hvk.*;
import venomized.mods.extendedsignals.de.block.signals.ks.BlockKsCombinedSignal;
import venomized.mods.extendedsignals.de.block.signals.ks.BlockKsDistantRepeaterSignal;
import venomized.mods.extendedsignals.de.block.signals.ks.BlockKsDistantSignal;
import venomized.mods.extendedsignals.de.block.signals.ks.BlockKsMainSignal;
import venomized.mods.extendedsignals.de.client.blockentityrenderer.RendererCrossingLight;
import venomized.mods.extendedsignals.de.client.blockentityrenderer.RendererLf;

public final class GermanyBlocks {
    // HV System
    // HP + VR
    public static final class HVBlocks {
        public static final BlockEntry<BlockHVCombinedSignal> HV_COMBINED_SIGNAL = RegistrateHelper
                .modelledBlock(registrate(), "de", "signals", "hv_hp_vr", BlockHVCombinedSignal::new)
                .lang("[HV] Combined Signal")
                .register();
        public static final BlockEntry<BlockHVMainBlockSignal> HV_BLOCK_SIGNAL = RegistrateHelper
                .modelledBlock(registrate(), "de", "signals", "hv_bk_hp_s", BlockHVMainBlockSignal::new)
                .lang("[HV] Block Signal")
                .register();
        // VR, Vorsignal
        public static final BlockEntry<? extends Block> HV_DISTANT_SIGNAL = RegistrateHelper
                .modelledBlock(registrate(), "de", "signals", "hv_vr", BlockHVDistantSignal::new)
                .lang("[HV] Distant Signal")
                .register();
        public static BlockEntry<BlockHVMainSignal> HV_MAIN_SIGNAL = RegistrateHelper
                .modelledBlock(registrate(), "de", "signals", "hv_hp", BlockHVMainSignal::new)
                .lang("[HV] Main Signal")
                .register();

        public static void init() {
        }
    }

    public static final class HVKBlocks {
        public static BlockEntry<BlockHVKMainSignal> HVK_MAIN_SIGNAL = RegistrateHelper
                .modelledBlock(
                        registrate(), "de", "signals", "hvk.main", BlockHVKMainSignal::new)
                .lang("[HVK] Main Signal")
                .register();

        public static BlockEntry<BlockHVKDistantSignal> HVK_DISTANT_SIGNAL = RegistrateHelper
                .modelledBlock(
                        registrate(), "de", "signals", "hvk.distant", BlockHVKDistantSignal::new)
                .lang("[HVK] Distant Signal")
                .register();

        public static BlockEntry<BlockHVKRepeaterSignal> HVK_REPEATER_SIGNAL = RegistrateHelper
                .modelledBlock(
                        registrate(), "de", "signals", "hvk.repeater", BlockHVKRepeaterSignal::new)
                .lang("[HVK] Repeater Signal")
                .register();

        public static BlockEntry<BlockHVKCombinedSignal> HVK_COMBINED_SIGNAL = RegistrateHelper
                .modelledBlock(
                        registrate(), "de", "signals", "hvk.combined", BlockHVKCombinedSignal::new)
                .lang("[HVK] Combined Signal")
                .register();

        public static BlockEntry<BlockHVKBlockSignal> HVK_BLOCK_SIGNAL = RegistrateHelper
                .modelledBlock(
                        registrate(), "de", "signals", "hvk.block", BlockHVKBlockSignal::new)
                .lang("[HVK] Block Signal")
                .register();

        public static BlockEntry<BlockHVKBlockCombinedSignal> HVK_BLOCK_COMBINED_SIGNAL = RegistrateHelper
                .modelledBlock(
                        registrate(), "de", "signals", "hvk.block_combined", BlockHVKBlockCombinedSignal::new)
                .lang("[HVK] Block Combined Signal")
                .register();

        public static void init() {
        }
    }

    public static final class KSBlocks {
        public static final BlockEntry<BlockKsMainSignal> KS_MAIN_SIGNAL = RegistrateHelper
                .modelledBlock(registrate(), "de", "signals", "ks.ks_hp", BlockKsMainSignal::new)
                .lang("[KS] Main Signal")
                .register();
        public static final BlockEntry<BlockKsDistantRepeaterSignal> KS_DISTANT_REPEATER_SIGNAL = RegistrateHelper
                .modelledBlock(registrate(), "de", "signals", "ks.ks_vr_r", BlockKsDistantRepeaterSignal::new)
                .lang("[KS] Distant Repeater Signal")
                .register();
        public static final BlockEntry<BlockKsDistantSignal> KS_DISTANT_SIGNAL = RegistrateHelper
                .modelledBlock(registrate(), "de", "signals", "ks.ks_vr", BlockKsDistantSignal::new)
                .lang("[KS] Distant Signal")
                .register();
        public static final BlockEntry<BlockKsCombinedSignal> KS_COMBINED_SIGNAL = RegistrateHelper
                .modelledBlock(registrate(), "de", "signals", "ks.ks_hp_vr", BlockKsCombinedSignal::new)
                .lang("[KS] Combined Signal")
                .register();

        public static void init() {
        }
    }

    public static final class SignBlocks {
        public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityLf6>, BlockEntityLf6> LF_6 = registrate()
                .blockWithEntity("de", "signs", "lf_6", BlockModelled::new, BlockEntityLf6::new, () -> RendererLf::new)
                .register();
        public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityLf7>, BlockEntityLf7> LF_7 = registrate().blockWithEntity("de", "signs", "lf_7", BlockModelled::new, BlockEntityLf7::new, () -> RendererLf::new)
                .register();
        public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityModelled>, BlockEntityModelled> NE_1 = registrate().blockWithEntityWithDefaultRenderer("de", "signs", "ne_1", BlockModelled::new, BlockEntityModelled::new)
                .actOnLeft(b -> b.lang("Auxiliary Sign [Ne 1]"))
                .register();
        public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityNe2>, BlockEntityNe2> NE_2 = registrate().blockWithEntityWithDefaultRenderer("de", "signs", "ne_2_west", BlockModelled::new, BlockEntityNe2::new)
                .actOnLeft(b -> b.lang("Auxiliary Sign [Ne 2]"))
                .register();
        public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityNe2Small>, BlockEntityNe2Small> NE_2_SMALL = registrate().blockWithEntityWithDefaultRenderer("de", "signs", "ne_2_small_west", BlockModelled::new, BlockEntityNe2Small::new)
                .actOnLeft(b -> b.lang("Auxiliary Sign [Ne 2, Small]"))
                .register();
        public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityNe3>, BlockEntityNe3> NE_3 = registrate().blockWithEntityWithDefaultRenderer("de", "signs", "ne_3", BlockModelled::new, BlockEntityNe3::new)
                .actOnLeft(b -> b.lang("Auxiliary Sign [Ne 3]"))
                .register();
        public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityModelled>, BlockEntityModelled> NE_4 = registrate().blockWithEntityWithDefaultRenderer("de", "signs", "ne_4_west", BlockModelled::new, BlockEntityModelled::new)
                .actOnLeft(b -> b.lang("Auxiliary Sign [Ne 4]"))
                .register();
        public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityNe5>, BlockEntityNe5> NE_5 = registrate().blockWithEntityWithDefaultRenderer("de", "signs", "ne_5_west", BlockModelled::new, BlockEntityNe5::new)
                .actOnLeft(b -> b.lang("Auxiliary Sign [Ne 5]"))
                .register();
        public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityNe5Small>, BlockEntityNe5Small> NE_5_SMALL = registrate().blockWithEntityWithDefaultRenderer("de", "signs", "ne_5_small_west", BlockModelled::new, BlockEntityNe5Small::new)
                .actOnLeft(b -> b.lang("Auxiliary Sign [Ne 5, Small]"))
                .register();

        public static void init() {
        }
    }

    // MISC
    public static BlockBlockEntityCoEntry<BlockGate, BlockEntityGate> CROSSING_GATE = registrate().blockWithEntity("de", "crossings", "gate", BlockGate::new, BlockEntityGate::new, () -> RendererCrossingGate::new)
            .actOnLeft(b -> b.lang("Railway Crossing Gate"))
            .register();

    public static BlockBlockEntityCoEntry<BlockCrossingLight, BlockEntityCrossingLight> CROSSING_LIGHT = registrate().blockWithEntity("de", "crossings", "crossing_light", BlockCrossingLight::new, BlockEntityCrossingLight::new, () -> RendererCrossingLight::new)
            .actOnLeft(b -> b.lang("Railway Crossing Light"))
            .register();

    public static BlockBlockEntityCoEntry<BlockModelled<BlockEntityCrossbuck>, BlockEntityCrossbuck> CROSSBUCKS = registrate().blockWithEntityWithDefaultRenderer("de", "crossings", "crossbuck", BlockModelled::new, BlockEntityCrossbuck::new)
            .actOnLeft(b -> b.lang("Crossbucks"))
            .register();


    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsGermany.REGISTRATE.get();
    }

    public static void init() {
        HVKBlocks.init();
        KSBlocks.init();
        HVBlocks.init();
        SignBlocks.init();
    }
}
