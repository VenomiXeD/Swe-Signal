package venomized.mods.extendedsignals.core.menu;

import com.simibubi.create.foundation.blockEntity.ItemHandlerContainer;
import io.netty.buffer.ByteBufUtil;
import lombok.Getter;
import mezz.jei.common.util.TagUtil;
import net.createmod.catnip.nbt.NBTHelper;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import net.neoforged.neoforge.common.util.FriendlyByteBufUtil;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.item.component.ItemComponents;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.Rules;

public class MenuRuleEditor extends AbstractContainerMenu {
    @Getter
    private ItemStack editingItem;
    @Getter
    private IRule transientRule;

    /**
     * @param menuType
     * @param containerId
     */
    public MenuRuleEditor(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, ItemStack editingItem) {
        super(menuType, containerId);
        this.editingItem = editingItem;

        transientRule = Rules.RULE_AND.createRule()
                .withRules(
                        Rules.RULE_CONSTANT.createRule().withConstant(true),
                        Rules.RULE_CONSTANT.createRule().withConstant(true)
                );
        // IRule.copy(editingItem.get(ItemComponents.DYNAMIC_RULES).rootRule());
    }

    public MenuRuleEditor(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, RegistryFriendlyByteBuf extraData) {
        this(menuType, containerId, inventory, ItemStack.STREAM_CODEC.decode(extraData));
    }

    /**
     * @param player
     * @param index
     * @return
     */
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    /**
     * @param player
     * @return
     */
    @Override
    public boolean stillValid(Player player) {
        return editingItem.get(ItemComponents.DYNAMIC_RULES) != null;
    }
}
