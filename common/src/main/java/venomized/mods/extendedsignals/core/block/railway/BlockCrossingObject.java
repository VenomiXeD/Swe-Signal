package venomized.mods.extendedsignals.core.block.railway;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import venomized.mods.extendedsignals.core.block.BlockModelled;
import venomized.mods.extendedsignals.core.block.entity.BlockEntityCrossingObject;

public class BlockCrossingObject<T extends BlockEntity> extends BlockModelled<T> {
    public BlockCrossingObject(BlockBehaviour.Properties properties) {
        super(properties);
    }
}
