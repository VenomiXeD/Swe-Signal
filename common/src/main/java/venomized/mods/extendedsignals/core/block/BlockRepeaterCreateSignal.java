package venomized.mods.extendedsignals.core.block;

import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityRepeaterSignal;

public class BlockRepeaterCreateSignal extends BlockWithEntityWrapper<BlockEntityRepeaterSignal> {
    /**
     * @param pProperties
     */
    public BlockRepeaterCreateSignal(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @return
     */
    @Override
    public Class<BlockEntityRepeaterSignal> getBlockEntityClass() {
        return BlockEntityRepeaterSignal.class;
    }
}
