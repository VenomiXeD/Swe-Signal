package venomized.mods.extendedsignals.core.item;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import net.minecraft.world.item.Item;
import venomized.mods.extendedsignals.core.ExtendedSignals;

public class ExtendedSignalsItems {
    public static <T extends Item> ItemBuilder<T, Registrate> item(String iName, NonNullFunction<Item.Properties, T> iFactory) {
        return ExtendedSignals.REGISTRATE.get().item(iName, iFactory);
    }

    public static final ItemEntry<ItemSignalTuner> SIGNAL_TUNER =
            item("signalitem", ItemSignalTuner::new)
                    .tab(ExtendedSignals.CREATIVE_TAB.getKey())
                    .register();

    public static final ItemEntry<ItemRuleProgrammer> RULE_CONTAINER =
            item("rule_programmer", ItemRuleProgrammer::new)
                    .tab(ExtendedSignals.CREATIVE_TAB.getKey())
                    .register();


    public static void init() {
    }
}