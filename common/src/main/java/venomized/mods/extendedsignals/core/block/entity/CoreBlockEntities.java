package venomized.mods.extendedsignals.core.block.entity;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.block.CoreBlocks;
import venomized.mods.extendedsignals.core.block.entity.railway.*;
import venomized.mods.extendedsignals.core.client.ExtendedSignalsCoreModels;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererTrackEdgePointOverlay;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.util.RegistrateHelper;

public final class CoreBlockEntities {
    public static final BlockEntityEntry<BlockEntityCrossingController> CROSSING_CONTROLLER = RegistrateHelper
            .simpleBlockEntity(registrate(), "crossing_controller", BlockEntityCrossingController::new, CoreBlocks.CROSSING_CONTROLLER)
            .register();
    public static final BlockEntityEntry<BlockEntityRepeaterCreateSignal> SIGNAL_REPEATER = RegistrateHelper
            .simpleBlockEntity(registrate(), "repeater_signal", BlockEntityRepeaterCreateSignal::new, CoreBlocks.REPEATER_SIGNAL)
            .register();
    public static final BlockEntityEntry<BlockEntityLocalSpeedModifierLegacy> LOCAL_SPEED_MODIFIER = RegistrateHelper
            .simpleBlockEntity(registrate(), "local_modifier_speed", BlockEntityLocalSpeedModifierLegacy::new, CoreBlocks.LOCAL_SPEED_MODIFIER)
            .renderer(() -> RendererTrackEdgePointOverlay.partialModel(() -> ExtendedSignalsCoreModels.OVERLAY_MODIFIER))
            .register();
    public static final BlockEntityEntry<BlockEntityLineSpeedModifierLegacy> LINE_SPEED_MODIFIER = RegistrateHelper
            .simpleBlockEntity(registrate(), "line_modifier_speed", BlockEntityLineSpeedModifierLegacy::new, CoreBlocks.LINE_SPEED_MODIFIER)
            .renderer(() -> RendererTrackEdgePointOverlay.partialModel(() -> ExtendedSignalsCoreModels.OVERLAY_MODIFIER))
            .register();
    public static BlockEntityEntry<BlockEntityTrainPathObserver> PATH_TRAIN_DETECTOR = RegistrateHelper
            .simpleBlockEntity(registrate(), "path_train_detector", BlockEntityTrainPathObserver::new, CoreBlocks.PATH_TRAIN_DETECTOR)
            .register();
    public static BlockEntityEntry<BlockEntityPathIdentifier> PATH_IDENTIFIER = RegistrateHelper
            .simpleBlockEntity(registrate(), "path_identifier", BlockEntityPathIdentifier::new, CoreBlocks.PATH_IDENTIFIER)
            .renderer(() -> RendererTrackEdgePointOverlay.partialModel(() -> ExtendedSignalsCoreModels.OVERLAY_PATH_LABEL))
            .register();

    private static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignals.REGISTRATE.get();
    }

    public static void init() {

    }
}
