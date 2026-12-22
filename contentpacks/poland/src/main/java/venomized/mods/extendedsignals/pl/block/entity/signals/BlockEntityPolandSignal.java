package venomized.mods.extendedsignals.pl.block.entity.signals;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;

public abstract class BlockEntityPolandSignal<T extends ISignalAspect> extends BlockEntitySignal<T> {
    public BlockEntityPolandSignal(BlockEntityType<?> t, BlockPos pPos, BlockState pBlockState) {
        super(t, pPos, pBlockState);
    }
}
