package venomized.mods.extendedsignals.core.menu;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityEdgePointSpeedModifier;
import venomized.mods.extendedsignals.core.trains.tracks.points.SpeedModifier;

public class MenuSpeedModifierEditor extends MenuTrackEdgePointReferenceHolderEditor<SpeedModifier, BlockEntityEdgePointSpeedModifier> {
    public MenuSpeedModifierEditor(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, BlockPos blockEntityBlockPos) {
        super(menuType, containerId, inventory, blockEntityBlockPos);

        addInventorySlots(inventory, 8, 120);
    }

    /**
     * @param menuType
     * @param containerId
     * @param inventory
     * @param extraData
     */
    public MenuSpeedModifierEditor(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, FriendlyByteBuf extraData) {
        this(menuType, containerId, inventory, extraData.readBlockPos());
    }
}
