package venomized.mods.extendedsignals.pl.block.entity.signs;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySingleTextModel;

public class BlockEntityW9Start extends BlockEntitySingleTextModel {
    public BlockEntityW9Start(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    @Override
    public Vector3f corner0() {
        return new Vector3f(1.25f / 16f, 22.55f / 16f, -2f / 16f);
    }

    @Override
    public Vector3f corner1() {
        return new Vector3f(-1.25f / 16f, 19.05f / 16f, -2f / 16f);
    }
}
