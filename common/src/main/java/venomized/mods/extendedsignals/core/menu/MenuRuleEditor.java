package venomized.mods.extendedsignals.core.menu;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class MenuRuleEditor extends AbstractContainerMenu {
    /**
     * @param menuType
     * @param containerId
     */
    public MenuRuleEditor(@Nullable MenuType<?> menuType, int containerId, Inventory inventory) {
        super(menuType, containerId);
    }


    /**
     * @param player
     * @param index
     * @return
     */
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return null;
    }

    /**
     * @param player
     * @return
     */
    @Override
    public boolean stillValid(Player player) {
        return true;
    }
}
