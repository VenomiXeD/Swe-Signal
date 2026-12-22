package venomized.mods.extendedsignals.se.block.signals;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.se.block.BlockSwedenSignal;
import venomized.mods.extendedsignals.se.block.entity.SwedenBlockEntities;

public class Block2SignalModern extends BlockSwedenSignal {
    public Block2SignalModern(Properties p) {
        super(p);
    }

    /**
     * @param pPos
     * @param pState
     * @return
     */
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return SwedenBlockEntities.MAIN_2_SIGNAL.create(pPos, pState);
    }
}
