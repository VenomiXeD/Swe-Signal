package venomized.mods.extendedsignals.core.block.railway;

import venomized.mods.extendedsignals.core.block.BlockWithEntityWrapper;
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityEdgePointPathIdentifier;

public class BlockPathIdentifier extends BlockWithEntityWrapper<BlockEntityEdgePointPathIdentifier> {
    /**
     * @param pProperties
     */
    public BlockPathIdentifier(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @return
     */
    @Override
    public Class<BlockEntityEdgePointPathIdentifier> getBlockEntityClass() {
        return BlockEntityEdgePointPathIdentifier.class;
    }
}
