package venomized.mods.extendedsignals.core.block.railway;

import venomized.mods.extendedsignals.core.block.BlockWithEntityWrapper;
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityPathIdentifier;

public class BlockPathIdentifier extends BlockWithEntityWrapper<BlockEntityPathIdentifier> {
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
    public Class<BlockEntityPathIdentifier> getBlockEntityClass() {
        return BlockEntityPathIdentifier.class;
    }
}
