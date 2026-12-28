package venomized.mods.extendedsignals.nl.block.entity;

import com.tterrag.registrate.Registrate;
import venomized.mods.extendedsignals.nl.ExtendedSignalsNetherlands;

public final class NetherlandBlockEntities {
    public static Registrate registrate() {
        return ExtendedSignalsNetherlands.REGISTRATE.get();
    }

    public static void init() {
    }
}
