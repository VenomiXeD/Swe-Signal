package venomized.mods.extendedsignals.core.item;

import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import venomized.mods.extendedsignals.core.item.component.ItemComponents;
import venomized.mods.extendedsignals.core.item.component.RuleComponent;
import venomized.mods.extendedsignals.core.menu.CoreMenus;
import venomized.mods.extendedsignals.core.menu.MenuRuleEditor;
import venomized.mods.extendedsignals.core.model.rule.Rules;

import java.util.List;
import java.util.Optional;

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
                    Component.translatable("menu.extended_signals.rule_editor.title"),
                    (id, inv, p) -> new MenuRuleEditor(CoreMenus.RULE_EDITOR.get(), id, inv, usedHand),
                    data -> {
                        data.writeEnum(usedHand);
                        Rules.STREAM_CODEC.apply(ByteBufCodecs::optional).encode(data, Optional.ofNullable(itemStack.get(ItemComponents.DYNAMIC_RULES).rootRule()));
                    }
            );
        }
        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }

    /**
     * @param stack
     * @param context
     * @param tooltipComponents
     * @param tooltipFlag
     */
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (tooltipFlag.hasShiftDown()) {
            Rules.flatten(stack.getOrDefault(ItemComponents.DYNAMIC_RULES, new RuleComponent(null)).rootRule()).forEach(entry -> {
                tooltipComponents.add(Component.literal(" ".repeat(1 + entry.nesting())).append(entry.ruleInstance().type().ruleTypeName()));
            });
        }
    }
}
