package venomized.mods.extendedsignals.se.block.entity.signals.auxillary;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.BlockEntityCrossingObject;

public class BlockEntityCrossingDistantSignal extends BlockEntityCrossingObject {
    public float lightLevel = 0;
    private int tick;

    public BlockEntityCrossingDistantSignal(BlockEntityType<?> pType, BlockPos pPos, BlockState pBlockState) {
        super(pType, pPos, pBlockState);
    }

    public boolean blink() {
        return tick > 10;
    }

    public void tick(Level level, BlockPos pos, BlockState state, Object blockEntity) {
        this.tick = (this.tick + 1) % 20;
    }
}
