package venomized.mods.extendedsignals.se.block;

import com.simibubi.create.content.trains.track.TrackTargetingBlockItem;
import com.tterrag.registrate.util.entry.BlockEntry;
import venomized.mods.extendedsignals.core.block.BlockModelled;
import venomized.mods.extendedsignals.core.block.BlockSignal;
import venomized.mods.extendedsignals.core.block.entity.BlockEntityCrossingObject;
import venomized.mods.extendedsignals.core.block.entity.BlockEntityModelled;
import venomized.mods.extendedsignals.core.block.railway.BlockCrossingObject;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererCrossingGate;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererTrackEdgePointOverlay;
import venomized.mods.extendedsignals.core.registry.BlockBlockEntityCoEntry;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.util.RegistrateHelper;
import venomized.mods.extendedsignals.se.ExtendedSignalsSweden;
import venomized.mods.extendedsignals.se.block.crossing.BlockCrossingGate;
import venomized.mods.extendedsignals.se.block.entity.BlockEntityATCController;
import venomized.mods.extendedsignals.se.block.entity.BlockEntityCrossbucks;
import venomized.mods.extendedsignals.se.block.entity.crossing.BlockEntityCrossingGate;
import venomized.mods.extendedsignals.se.block.entity.crossing.BlockEntityThreeLightCrossingLights;
import venomized.mods.extendedsignals.se.block.entity.sign.BlockEntitySpeedSign;
import venomized.mods.extendedsignals.se.block.entity.signals.*;
import venomized.mods.extendedsignals.se.block.entity.signals.auxillary.BlockEntityCrossingDistantSignal;
import venomized.mods.extendedsignals.se.block.entity.signals.auxillary.BlockEntityCrossingSignal;
import venomized.mods.extendedsignals.se.block.entity.signals.auxillary.BlockEntityDwarfSignal;
import venomized.mods.extendedsignals.se.block.entity.signals.auxillary.BlockEntityEndpointSignal;
import venomized.mods.extendedsignals.se.block.entity.signals.tgoj.BlockEntityTGOJ2BlockSignal;
import venomized.mods.extendedsignals.se.block.trainsound.BlockOnix1500TrainSound;
import venomized.mods.extendedsignals.se.client.SwedenModels;
import venomized.mods.extendedsignals.se.client.blockentityrenderer.se.crossing.RendererCrossingDistantSignal;
import venomized.mods.extendedsignals.se.client.blockentityrenderer.se.crossing.RendererCrossingLights;
import venomized.mods.extendedsignals.se.client.blockentityrenderer.se.crossing.RendererCrossingSignal;
import venomized.mods.extendedsignals.se.client.blockentityrenderer.se.crossing.RendererSpeedSign;
import venomized.mods.extendedsignals.se.create.tracks.SwedenEdgePoints;

/**
 * Swedish railway content (blocks)
 */
public final class SwedenBlocks {
    // == SWEDISH CONTENT ==
    // == SIGNALS FROM 2-5 LIGHTS ==
    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityTGOJ2BlockSignal>, BlockEntityTGOJ2BlockSignal> TGOJ_BLOCK_SIGNAL = registrate().blockSignal("se", "signals", "tgoj.block_2l_signal", BlockEntityTGOJ2BlockSignal::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntity2MainSignal>, BlockEntity2MainSignal> SIGNAL_MAIN_2_MODERN = registrate().blockSignal("se", "signals", "2l_signal_modern", BlockEntity2MainSignal::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntity3MainSignal>, BlockEntity3MainSignal> SIGNAL_MAIN_3_MODERN = registrate().blockSignal("se", "signals", "3l_signal_modern", BlockEntity3MainSignal::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntity4CombinedSignal>, BlockEntity4CombinedSignal> SIGNAL_COMBINED_4_MODERN = registrate().blockSignal("se", "signals", "4l_signal_modern", BlockEntity4CombinedSignal::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntity5CombinedSignal>, BlockEntity5CombinedSignal> SIGNAL_COMBINED_5_MODERN = registrate().blockSignal("se", "signals", "5l_signal_modern", BlockEntity5CombinedSignal::new)
            .register();

    // == DISTANT SIGNALS ==
    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntity3DistantSignal>, BlockEntity3DistantSignal> SIGNAL_DISTANT_3_MODERN = registrate().blockSignal("se", "signals", "3l_distant_signal_modern", BlockEntity3DistantSignal::new)
            .register();

    // == DWARF SIGNALS ==
    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityDwarfSignal>, BlockEntityDwarfSignal> SIGNAL_DWARF_MODERN = registrate().blockSignal("se", "signals", "dwarf_signal_modern", BlockEntityDwarfSignal::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityMainDwarfSignal>, BlockEntityMainDwarfSignal> SIGNAL_MAIN_DWARF_MODERN = registrate().blockSignal("se", "signals", "dwarf_main_signal_modern", BlockEntityMainDwarfSignal::new)
            .register();

    // == MISC SIGNALS ==
    public static final BlockBlockEntityCoEntry<BlockSignal<BlockEntityEndpointSignal>, BlockEntityEndpointSignal> SIGNAL_ENDPOINT = registrate().blockSignal("se", "signals", "endpoint_signal_modern", BlockEntityEndpointSignal::new)
            .register();

    // public static final BlockEntry<BlockGenericRotateableBlock> BLOCK_U_SIGN = RegistrateHelper.signalBlock(registrate(),"signals", "se", "u_sign", BlockGenericRotateableBlock::new)
    //         .register();
    // == RAILROAD CROSSING SIGNALS ==
    public static final BlockBlockEntityCoEntry<BlockCrossingObject<BlockEntityCrossingObject>, BlockEntityCrossingObject> SIGNAL_CROSSING_DISTANT_MODERN = registrate().blockWithEntity("se", "signals", "crossing_distant_signal_modern", BlockCrossingObject::new, BlockEntityCrossingDistantSignal::new, () -> RendererCrossingDistantSignal::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockCrossingObject<BlockEntityCrossingSignal>, BlockEntityCrossingSignal> SIGNAL_CROSSING_MODERN = registrate().blockWithEntity("se", "signals", "crossing_signal_modern", BlockCrossingObject::new, BlockEntityCrossingSignal::new, () -> RendererCrossingSignal::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockCrossingGate, BlockEntityCrossingGate> CROSSING_GATE_MODERN = registrate().blockWithEntity("se", "crossings", "base", BlockCrossingGate::new, BlockEntityCrossingGate::new, () -> RendererCrossingGate::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockCrossingObject<BlockEntityThreeLightCrossingLights>, BlockEntityThreeLightCrossingLights> CROSSING_LIGHTS_MODERN = registrate().blockWithEntity("se", "crossings", "crossing_lights_modern", BlockCrossingObject::new, BlockEntityThreeLightCrossingLights::new, () -> RendererCrossingLights::new)
            .register();


    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityCrossbucks>, BlockEntityCrossbucks> CROSSBUCKS = registrate().blockWithEntityWithDefaultRenderer("se", "crossings", "crossbucks_modern", BlockModelled::new, BlockEntityCrossbucks::new)
            .register();

    // == MISC ==
    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityModelled>, BlockEntityModelled> CONTINUED_DRIVING_PERMISSION_SIGN = registrate().blockWithEntityWithDefaultRenderer("se", "signs", "continued_driving_permission", BlockModelled::new, BlockEntityModelled::new)
            .register();


    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityModelled>, BlockEntityModelled> PLOW_RAISE_SIGN = registrate().blockWithEntityWithDefaultRenderer("se", "signs", "plow_raise", BlockModelled::new, BlockEntityModelled::new)
            .register();


    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntitySpeedSign>, BlockEntitySpeedSign> SPEED_SIGN = registrate().blockWithEntity("se", "signs", "speed_sign", BlockModelled::new, BlockEntitySpeedSign::new, () -> RendererSpeedSign::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityModelled>, BlockEntityModelled> SIGN_WEIGHT = registrate().blockWithEntityWithDefaultRenderer("se", "signs", "weight_sign", BlockModelled::new, BlockEntityModelled::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockModelled<BlockEntityModelled>, BlockEntityModelled> POLE = registrate().blockWithEntityWithDefaultRenderer("se", "misc", "pole", BlockModelled::new, BlockEntityModelled::new)
            .register();

    public static final BlockEntry<BlockOnix1500TrainSound> TRAIN_SOUND_X60 = RegistrateHelper
            .modelledBlock(registrate(), "se", "trainsound", "onix1500", BlockOnix1500TrainSound::new)
            .register();

    public static final BlockBlockEntityCoEntry<BlockATCBalise, BlockEntityATCController> ATC_CONTROLLER = ExtendedSignalsSweden.REGISTRATE.get()
            .blockWithEntity("se", "utils", "atc_balise", BlockATCBalise::new, BlockEntityATCController::new)
            .actOnLeft(b -> b
                    .item(TrackTargetingBlockItem.ofType(SwedenEdgePoints.BALISE))
                    .lang("ATC-2 Track Balise")
                    .build()
            )
            .actOnRight(b -> b.renderer(() -> RendererTrackEdgePointOverlay.partialModel(() -> SwedenModels.ATC)))
            .register();


    private static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsSweden.REGISTRATE.get();
    }

    public static void init() {
    }
}
