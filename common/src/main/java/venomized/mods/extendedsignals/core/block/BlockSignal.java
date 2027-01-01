package venomized.mods.extendedsignals.core.block;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;

/**
 * General purpose, generic signal block intended to cover most basic signals
 */
public class BlockSignal<T extends BlockEntity> extends BlockModelled<T> {
    /**
     * @param pProperties
     */
    public BlockSignal(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public <E extends BlockEntity> BlockEntityTicker<E> getTicker(Level pLevel, BlockState pState, BlockEntityType<E> pBlockEntityType) {
        if (pLevel.isClientSide() && pBlockEntityType.isValid(pState)) {
            return (level, pos, state, be) -> {
                BlockEntitySignal.clientTick((BlockEntitySignal<?>) be, pLevel, pos, state);
            };
        }
        return super.getTicker(pLevel, pState, pBlockEntityType);
    }
}
