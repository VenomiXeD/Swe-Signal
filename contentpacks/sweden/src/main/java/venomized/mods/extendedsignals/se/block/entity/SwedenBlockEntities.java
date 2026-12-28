package venomized.mods.extendedsignals.se.block.entity;


import com.tterrag.registrate.util.entry.BlockEntityEntry;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererCrossingGate;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererSignal;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.util.RegistrateHelper;
import venomized.mods.extendedsignals.se.ExtendedSignalsSweden;
import venomized.mods.extendedsignals.se.block.SwedenBlocks;
import venomized.mods.extendedsignals.se.block.entity.crossing.BlockEntityCrossingGate;
import venomized.mods.extendedsignals.se.block.entity.crossing.BlockEntityThreeLightCrossingLights;
import venomized.mods.extendedsignals.se.block.entity.sign.BlockEntitySpeedSign;
import venomized.mods.extendedsignals.se.block.entity.signals.*;
import venomized.mods.extendedsignals.se.block.entity.signals.auxillary.BlockEntityCrossingDistantSignal;
import venomized.mods.extendedsignals.se.block.entity.signals.auxillary.BlockEntityCrossingSignal;
import venomized.mods.extendedsignals.se.block.entity.signals.auxillary.BlockEntityDwarfSignal;
import venomized.mods.extendedsignals.se.block.entity.signals.auxillary.BlockEntityEndpointSignal;
import venomized.mods.extendedsignals.se.block.entity.signals.tgoj.BlockEntityTGOJ2BlockSignal;
import venomized.mods.extendedsignals.se.client.blockentityrenderer.se.crossing.RendererCrossingDistantSignal;
import venomized.mods.extendedsignals.se.client.blockentityrenderer.se.crossing.RendererCrossingLights;
import venomized.mods.extendedsignals.se.client.blockentityrenderer.se.crossing.RendererCrossingSignal;
import venomized.mods.extendedsignals.se.client.blockentityrenderer.se.crossing.RendererSpeedSign;

public final class SwedenBlockEntities {
    // == DISTANT SIGNALS ==
    // == DWARF SIGNALS ==
    // == MISC SIGNALS ==
    // == RAILROAD CROSSING SIGNALS ==
    // public static BlockEntityEntry<BlockEntityCrossbucks> CROSSBUCKS = RegistrateHelper
    //         .simpleBlockEntity(registrate(), "crossbucks", BlockEntityCrossbucks::new, SwedenBlocks.CROSSBUCKS)
    //         .renderer(() -> RendererGeneric::new)
    //         .register();

    private static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsSweden.REGISTRATE.get();
    }

    public static void init() {
    }
    //endregion

}