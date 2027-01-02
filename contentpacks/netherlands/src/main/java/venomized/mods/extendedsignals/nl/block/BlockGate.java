package venomized.mods.extendedsignals.nl.block;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.block.railway.BlockCrossingObject;
import venomized.mods.extendedsignals.nl.block.entity.BlockEntityGate;

public class BlockGate extends BlockCrossingObject<BlockEntityGate> {
    public BlockGate(Properties properties) {
        super(properties);
    }

    /**
     * @param level
     * @param state
     * @param blockEntityType
     * @param <T>
     * @return
     */
    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (!blockEntityType.isValid(state))
            return null;
        return level.isClientSide() ? null : BlockEntityGate::serverTick;
    }
}
