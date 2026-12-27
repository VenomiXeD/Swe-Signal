package venomized.mods.extendedsignals.core.menu;

import lombok.Getter;
import lombok.Setter;
import mezz.jei.common.network.codecs.EnumStreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.item.component.ItemComponents;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.Rules;
import venomized.mods.extendedsignals.core.network.packets.ServerBoundConfigureRuleProgramPacket;

import java.util.Optional;

public class MenuRuleEditor extends AbstractContainerMenu {
    @Getter
    private final InteractionHand interactionHand;
    @Getter
    @Setter
    private IRule transientRule;

    /**
     * @param menuType
     * @param containerId
     */
    public MenuRuleEditor(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, InteractionHand interactionHand) {
        super(menuType, containerId);
        this.interactionHand = interactionHand;


        // IRule.copy(editingItem.get(ItemComponents.DYNAMIC_RULES).rootRule());
    }

    public MenuRuleEditor(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, RegistryFriendlyByteBuf extraData) {
        this(menuType, containerId, inventory, extraData.readEnum(InteractionHand.class));
        transientRule = Rules.STREAM_CODEC.apply(ByteBufCodecs::optional).decode(extraData).orElse(null);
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
        return player.getItemInHand(interactionHand).get(ItemComponents.DYNAMIC_RULES) != null;
    }
    // slots.clear();
    // slots.add(new Slot(new Container() {
    //     @Override
    //     public int getContainerSize() {
    //         return 1;
    //     }

    //     @Override
    //     public boolean isEmpty() {
    //         return false;
    //     }

    //     @Override
    //     public ItemStack getItem(int slot) {
    //         return Items.IRON_INGOT.getDefaultInstance();
    //     }

    //     @Override
    //     public ItemStack removeItem(int slot, int amount) {
    //         return ItemStack.EMPTY;
    //     }

    //     @Override
    //     public ItemStack removeItemNoUpdate(int slot) {
    //         return ItemStack.EMPTY;
    //     }

    //     @Override
    //     public void setItem(int slot, ItemStack stack) {

    //     }

    //     @Override
    //     public void setChanged() {

    //     }

    //     @Override
    //     public boolean stillValid(Player player) {
    //         return true;
    //     }

    //     @Override
    //     public void clearContent() {

    //     }
    // }, 0, 0, 0));


    /**
     * @param player
     */
    @Override
    public void removed(Player player) {
        super.removed(player);
        commitEdits(player);
    }

    private void commitEdits(Player player) {
        if (!player.level().isClientSide()) {
            return;
        }

        // transientRule = Rules.RULE_AND.createRule()
        //         .withRules(
        //                 Rules.RULE_AND.createRule().withRules(
        //                         Rules.RULE_AND.createRule()
        //                 ),
        //                 Rules.RULE_AND.createRule()
        //         );
        PacketDistributor.sendToServer(new ServerBoundConfigureRuleProgramPacket(interactionHand, Optional.ofNullable(transientRule)));
    }
}

