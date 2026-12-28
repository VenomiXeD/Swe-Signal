package venomized.mods.extendedsignals.hu.block.entity;

import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.hu.ExtendedSignalsHungary;

public final class HungaryBlockEntities {
    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsHungary.REGISTRATE.get();
    }

    public static void init() {
    }
}
