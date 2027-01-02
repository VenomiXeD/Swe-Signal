package venomized.mods.extendedsignals.de.block.signals.hv;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.de.block.BlockGermanySignal;
import venomized.mods.extendedsignals.de.block.entity.GermanyBlockEntities;

public class BlockHVDistantSignal extends BlockGermanySignal {
    /**
     * @param pProperties
     */
    public BlockHVDistantSignal(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @param pos
     * @param state
     * @return
     */
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return GermanyBlockEntities.HVBlockEntities.HV_DISTANT_SIGNAL.create(pos, state);
    }
}
