package venomized.mods.extendedsignals.se.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;

public abstract class BlockEntitySwedishSignal<T extends ISignalAspect> extends BlockEntitySignal<T> {
    public BlockEntitySwedishSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
        getLightContainer()
                .withFadeMilliSeconds(375);
    }
}
