package venomized.mods.extendedsignals.core.block;

import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public interface IBlockWithBlockEntityType<E extends BlockEntity> extends EntityBlock {
    void setBlockEntityType(BlockEntityType<E> blockEntityType);
}
