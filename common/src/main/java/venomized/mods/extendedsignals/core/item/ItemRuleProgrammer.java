package venomized.mods.extendedsignals.core.item;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import venomized.mods.extendedsignals.core.item.component.ItemComponents;
import venomized.mods.extendedsignals.core.item.component.RuleComponent;
import venomized.mods.extendedsignals.core.menu.CoreMenus;
import venomized.mods.extendedsignals.core.menu.MenuRuleEditor;

public class ItemRuleProgrammer extends Item {
    public ItemRuleProgrammer(Properties properties) {
        super(properties.component(ItemComponents.DYNAMIC_RULES.get(), new RuleComponent(null)));
    }

    /**
     * @param stack The ItemStack
     * @return
     */
    @Override
    public int getMaxStackSize(ItemStack stack) {
        return 1;
    }

    /**
     * @param level
     * @param player
     * @param usedHand
     * @return
     */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack itemStack = player.getItemInHand(usedHand);
        if (player instanceof ServerPlayer serverPlayer) {
            CoreMenus.RULE_EDITOR.open(
                    serverPlayer,
                    Component.translatable("PLACEHOLDER"),
                    (id, inv, p) -> new MenuRuleEditor(CoreMenus.RULE_EDITOR.get(), id, inv, itemStack),
                    data -> ItemStack.STREAM_CODEC.encode(data, itemStack)
            );
        }
        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }
}
