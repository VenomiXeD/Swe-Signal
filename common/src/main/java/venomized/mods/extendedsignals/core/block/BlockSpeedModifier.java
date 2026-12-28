package venomized.mods.extendedsignals.core.block;

import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityEdgePointSpeedModifier;

public class BlockSpeedModifier extends BlockWithEntityWrapper<BlockEntityEdgePointSpeedModifier> {
    /**
     * @param pProperties
     */
    public BlockSpeedModifier(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @return
     */
    @Override
    public Class<BlockEntityEdgePointSpeedModifier> getBlockEntityClass() {
        return BlockEntityEdgePointSpeedModifier.class;
    }
}
