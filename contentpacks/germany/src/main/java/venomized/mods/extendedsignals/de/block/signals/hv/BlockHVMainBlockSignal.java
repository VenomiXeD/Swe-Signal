package venomized.mods.extendedsignals.de.block.signals.hv;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.de.block.BlockGermanySignal;
import venomized.mods.extendedsignals.de.block.entity.GermanyBlockEntities;

public class BlockHVMainBlockSignal extends BlockGermanySignal {
    /**
     * @param pProperties
     */
    public BlockHVMainBlockSignal(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @param pPos
     * @param pState
     * @return
     */
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return GermanyBlockEntities.HVBlockEntities.HV_BLOCK_SIGNAL.create(pPos, pState);
    }
}
