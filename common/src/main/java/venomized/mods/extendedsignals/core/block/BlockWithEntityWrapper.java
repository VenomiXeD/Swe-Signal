package venomized.mods.extendedsignals.core.block;

import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.ExtendedSignals;

public class BlockWithEntityWrapper<E extends BlockEntity> extends ExtendedSignalsBlock implements IBlockWithBlockEntityType<E>, IBE<E> {
    protected BlockEntityType<E> blockEntityType;


    /**
     * @param pProperties
     */
    public BlockWithEntityWrapper(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @param factory
     */
    @Override
    public void setBlockEntityType(BlockEntityType<E> blockEntityType) {
        if (this.blockEntityType != null) {
            throw new IllegalStateException("Already initialized with a BlockEntityFactory");
        }
        ExtendedSignals.LOGGER.info("Attached BlockEntityFactory to BlockWithEntityWrapper<{}>", blockEntityType);
        this.blockEntityType = blockEntityType;
    }

    /**
     * @return
     */
    @Override
    public Class getBlockEntityClass() {
        return BlockEntity.class;
    }

    /**
     * @return
     */
    @Override
    public BlockEntityType<E> getBlockEntityType() {
        return blockEntityType;
    }

    /**
     * @param pos
     * @param state
     * @return
     */
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        if (blockEntityType == null) {
            ExtendedSignals.LOGGER.fatal("BlockEntityFactory for a BlockWithEntityWrapper is null; This shouldn't happen!");
            return null;
        }
        return blockEntityType.create(pos, state);
    }

    /**
     * @param state
     * @param level
     * @param pos
     * @param newState
     * @param movedByPiston
     */
    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        IBE.onRemove(state, level, pos, newState);
        super.onRemove(state, level, pos, newState, movedByPiston);
    }
}
