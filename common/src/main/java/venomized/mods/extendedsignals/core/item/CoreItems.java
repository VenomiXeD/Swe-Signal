package venomized.mods.extendedsignals.core.item;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.registry.ExtendedSignalsRegistrate;

public class CoreItems {
    public static <T extends Item> ItemBuilder<T, Registrate> item(String iName, NonNullFunction<Item.Properties, T> iFactory) {
        return registrate().item(iName, iFactory);
    }

    public static final ItemEntry<ItemProgrammer> SIGNAL_TUNER =
            item("signalitem", ItemProgrammer::new)
                    .tab(ExtendedSignals.CREATIVE_TAB.getKey())
                    .register();

    public static final ItemEntry<ItemRuleProgrammer> RULE_CONTAINER =
            item("rule_programmer", ItemRuleProgrammer::new)
                    .model((ctx, prov) -> {
                        prov.basicItem(Items.BLAZE_ROD.asItem());
                    })
                    .tab(ExtendedSignals.CREATIVE_TAB.getKey())
                    .register();


    public static ExtendedSignalsRegistrate registrate() {
        return ExtendedSignals.REGISTRATE.get();
    }

    public static void init() {
    }
}