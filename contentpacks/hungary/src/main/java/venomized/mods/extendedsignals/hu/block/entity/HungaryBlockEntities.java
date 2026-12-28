package venomized.mods.extendedsignals.hu.block.entity;

import com.tterrag.registrate.util.entry.BlockEntityEntry;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererSignal;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;
import venomized.mods.extendedsignals.core.util.RegistrateHelper;
import venomized.mods.extendedsignals.hu.ExtendedSignalsHungary;
import venomized.mods.extendedsignals.hu.block.HungaryBlocks;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityABSThreeLightSignal;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityInterlockedTwoLightSignal;
import venomized.mods.extendedsignals.hu.block.entity.signals.BlockEntityShuntSignal;

public final class HungaryBlockEntities {
    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignalsHungary.REGISTRATE.get();
    }

    public static void init() {
    }
}
