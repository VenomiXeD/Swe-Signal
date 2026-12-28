package venomized.mods.extendedsignals.se.block.entity;


import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.se.ExtendedSignalsSweden;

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