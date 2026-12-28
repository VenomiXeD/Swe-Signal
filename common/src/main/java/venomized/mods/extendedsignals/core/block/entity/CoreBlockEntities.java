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

    private static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignals.REGISTRATE.get();
    }

    public static void init() {

    }
}
