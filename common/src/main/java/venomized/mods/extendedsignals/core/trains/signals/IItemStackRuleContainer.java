package venomized.mods.extendedsignals.core.trains.signals;

import net.minecraft.world.item.ItemStack;

public interface IItemStackRuleContainer {
    void setRuleItem(ItemStack stack);

    ItemStack getRuleItem();
}
