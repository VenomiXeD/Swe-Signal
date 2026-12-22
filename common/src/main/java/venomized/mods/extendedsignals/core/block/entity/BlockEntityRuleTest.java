package venomized.mods.extendedsignals.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.model.rule.IRule;

public class BlockEntityRuleTest extends CoreBlockEntity implements IConfigurableRuleBlockEntity {
    public BlockEntityRuleTest(BlockEntityType<?> pType, BlockPos pPos, BlockState pBlockState) {
        super(pType, pPos, pBlockState);
    }

    /**
     * @return
     */
    @Override
    public @Nullable IRule getRoot() {
        return null;
    }
}
