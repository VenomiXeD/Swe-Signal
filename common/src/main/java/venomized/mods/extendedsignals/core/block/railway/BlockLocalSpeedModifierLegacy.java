package venomized.mods.extendedsignals.core.block.railway;

import net.minecraft.world.level.block.entity.BlockEntityType;
import venomized.mods.extendedsignals.core.block.entity.CoreBlockEntities;
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityLocalSpeedModifierLegacy;

@Deprecated
public class BlockLocalSpeedModifierLegacy extends EdgePointBlock<BlockEntityLocalSpeedModifierLegacy> {
    /**
     * @param pProperties
     */
    public BlockLocalSpeedModifierLegacy(Properties pProperties) {
        super(pProperties);
    }

    /**
     * @return
     */
    @Override
    public Class<BlockEntityLocalSpeedModifierLegacy> getBlockEntityClass() {
        return BlockEntityLocalSpeedModifierLegacy.class;
    }

    /**
     * @return
     */
    @Override
    public BlockEntityType<? extends BlockEntityLocalSpeedModifierLegacy> getBlockEntityType() {
        return CoreBlockEntities.LOCAL_SPEED_MODIFIER.get();
    }
}
