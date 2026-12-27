package venomized.mods.extendedsignals.core.block.railway;

import net.minecraft.world.level.block.entity.BlockEntityType;
import venomized.mods.extendedsignals.core.block.entity.CoreBlockEntities;
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityLineSpeedModifierLegacy;

@Deprecated
public class BlockLineSpeedModifierLegacy extends EdgePointBlock<BlockEntityLineSpeedModifierLegacy> {
    /**
     * @param pProperties
     */
    public BlockLineSpeedModifierLegacy(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @return
     */
    @Override
    public Class<BlockEntityLineSpeedModifierLegacy> getBlockEntityClass() {
        return BlockEntityLineSpeedModifierLegacy.class;
    }

    /**
     * @return
     */
    @Override
    public BlockEntityType<BlockEntityLineSpeedModifierLegacy> getBlockEntityType() {
        return CoreBlockEntities.LINE_SPEED_MODIFIER.get();
    }


}
