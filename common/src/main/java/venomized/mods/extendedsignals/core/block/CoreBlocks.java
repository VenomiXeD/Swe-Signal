package venomized.mods.extendedsignals.core.block;

import com.simibubi.create.content.trains.track.TrackTargetingBlockItem;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.block.entity.CoreBlockEntities;
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityEdgePointSpeedModifier;
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityEdgePointPathIdentifier;
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityRepeaterSignal;
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityEdgePointTrainPathObserver;
import venomized.mods.extendedsignals.core.block.railway.BlockPathIdentifier;
import venomized.mods.extendedsignals.core.block.railway.BlockPathTrainDetector;
import venomized.mods.extendedsignals.core.client.CoreModels;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererTrackEdgePointOverlay;
import venomized.mods.extendedsignals.core.trains.tracks.points.CoreEdgePoints;
import venomized.mods.extendedsignals.core.registry.BlockBlockEntityCoEntry;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;

public final class CoreBlocks {
    public static final BlockEntry<BlockCrossingController> CROSSING_CONTROLLER = registrate()
            .block("crossing_controller", BlockCrossingController::new)
            .lang("Remote Redstone Interface")
            .simpleItem()
            .register();

    public static final BlockBlockEntityCoEntry<BlockRepeaterCreateSignal, BlockEntityRepeaterSignal> REPEATER_SIGNAL = registrate()
            .blockWithEntity("repeater_signal", BlockRepeaterCreateSignal::new, BlockEntityRepeaterSignal::new)
            .actOnLeft(b -> b
                    .properties(p -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK))
                    .lang("Distant/Repeater Signal")
                    .item(TrackTargetingBlockItem.ofType(CoreEdgePoints.REPEATER)).build()
            )
            .register();

    public static final BlockBlockEntityCoEntry<BlockPathTrainDetector, BlockEntityEdgePointTrainPathObserver> PATH_TRAIN_DETECTOR = registrate()
            .blockWithEntity("train_path_detector", BlockPathTrainDetector::new, BlockEntityEdgePointTrainPathObserver::new)
            .actOnLeft(b -> b
                    .lang("Train Scout Observer")
                    .properties(p -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK))
                    .item(TrackTargetingBlockItem.ofType(CoreEdgePoints.PATH_TRAIN_DETECTOR))
                    .build())
            .register();

    public static final BlockBlockEntityCoEntry<BlockPathIdentifier, BlockEntityEdgePointPathIdentifier> PATH_IDENTIFIER = registrate()
            .blockWithEntity("path_identifier", BlockPathIdentifier::new, BlockEntityEdgePointPathIdentifier::new)
            .actOnLeft(b -> b
                    .properties(p -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK))
                    .lang("Path Label Identifier")
                    .blockstate((ctx, prov) -> {
                        prov.simpleBlock(ctx.get(), new ModelFile.UncheckedModelFile("iron_block"));
                    })
                    .item(TrackTargetingBlockItem.ofType(CoreEdgePoints.PATH_IDENTIFIER))
                    .build())
            .register();

    public static final BlockEntry<BlockSteamMuffler> STEAM_MUFFLER = registrate()
            .block("steam_muffler", BlockSteamMuffler::new)
            .lang("Steam Muffler")
            .blockstate((ctx, prov) -> {
                prov.simpleBlock(ctx.get(), new ModelFile.UncheckedModelFile(ExtendedSignals.res("block/steam_muffler")));
            })
            .simpleItem()
            .register();

    public static final BlockBlockEntityCoEntry<BlockSpeedModifier, BlockEntityEdgePointSpeedModifier> SPEED_MODIFIER = registrate()
            .blockWithEntity("speed_modifier", BlockSpeedModifier::new, BlockEntityEdgePointSpeedModifier::new)
            .actOnRight(b -> b.renderer(() -> RendererTrackEdgePointOverlay.partialModel(() -> CoreModels.OVERLAY_MODIFIER)))
            .actOnLeft(b -> b.item(TrackTargetingBlockItem.ofType(CoreEdgePoints.SPEED_MODIFIER)).build())
            .register();

    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignals.REGISTRATE.get();
    }

    public static void init() {
        CoreBlockEntities.init();
    }
}
