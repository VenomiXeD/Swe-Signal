package venomized.mods.extendedsignals.de.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.block.railway.BlockCrossingObject;
import venomized.mods.extendedsignals.de.block.entity.BlockEntityCrossingLight;
import venomized.mods.extendedsignals.de.block.entity.GermanyBlockEntities;

public class BlockCrossingLight extends BlockCrossingObject<BlockEntityCrossingLight> implements EntityBlock {
    public BlockCrossingLight(Properties properties) {
        super(properties);
    }

    /**
     * @param pos
     * @param state
     * @return
     */
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return GermanyBlockEntities.CROSSING_LIGHT.get().create(pos, state);
    }

    /**
     * @param p_153212_
     * @param p_153213_
     * @param p_153214_
     * @param <S>
     * @return
     */
    @Override
    public <S extends BlockEntity> BlockEntityTicker<S> getTicker(Level p_153212_, BlockState p_153213_, BlockEntityType<S> p_153214_) {
        return !p_153212_.isClientSide && p_153214_.isValid(p_153213_) ? BlockEntityCrossingLight::serverTick : null;
    }
}
