package venomized.mods.extendedsignals.de.block.signals.ks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.de.block.BlockGermanySignal;
import venomized.mods.extendedsignals.de.block.entity.GermanyBlockEntities;

public class BlockKsDistantRepeaterSignal extends BlockGermanySignal {
    /**
     * @param pProperties
     */
    public BlockKsDistantRepeaterSignal(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @param pos
     * @param state
     * @return
     */
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return GermanyBlockEntities.KSBlockEntities.KS_DISTANT_REPEATER_SIGNAL.create(pos, state);
    }
}
