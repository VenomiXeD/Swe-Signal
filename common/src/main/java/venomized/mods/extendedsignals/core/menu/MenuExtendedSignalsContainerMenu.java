package venomized.mods.extendedsignals.core.menu;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;

public abstract class MenuExtendedSignalsContainerMenu extends AbstractContainerMenu {
    protected MenuExtendedSignalsContainerMenu(@Nullable MenuType<?> menuType, int containerId, Inventory inventory) {
        super(menuType, containerId);
    }

    public void addInventorySlots(Inventory inventory, int baseX, int baseY) {
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 9; x++) {
                this.addSlot(new Slot(inventory, x + y * 9 + 9, baseX + x * 18, baseY + y * 18));
            }
        }

        for (int x = 0; x < 9; x++) {
            this.addSlot(new Slot(inventory, x, baseX + x * 18, baseY + 58));
        }
    }

    public void addInventorySlots(Inventory inventory) {
        addInventorySlots(inventory, 8, 84);
    }
}
