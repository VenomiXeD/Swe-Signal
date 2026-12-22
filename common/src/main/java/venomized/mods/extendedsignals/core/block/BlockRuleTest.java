package venomized.mods.extendedsignals.core.block;

public class BlockRuleTest extends BlockWithEntityWrapper {
    public BlockRuleTest(Properties properties) {
        super(properties);
    }

    // /**
    //  * @param state
    //  * @param level
    //  * @param pos
    //  * @param player
    //  * @param hitResult
    //  * @return
    //  */
    // @Override
    // protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
    //     if (level.isClientSide && level.getBlockEntity(hitResult.getBlockPos()) instanceof IConfigurableRuleBlockEntity ruleBlockEntity) {
    //         Minecraft.getInstance().setScreen(new ScreenRuleEditor(ruleBlockEntity));
    //     }
    //     return InteractionResult.sidedSuccess(level.isClientSide);
    // }
}
