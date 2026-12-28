package venomized.mods.extendedsignals.core.block;

import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityRepeaterCreateSignal;

public class BlockRepeaterCreateSignal extends BlockWithEntityWrapper<BlockEntityRepeaterCreateSignal> {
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
    public Class<BlockEntityRepeaterCreateSignal> getBlockEntityClass() {
        return BlockEntityRepeaterCreateSignal.class;
    }
}
