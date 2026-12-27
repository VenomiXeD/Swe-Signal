package venomized.mods.extendedsignals.core.item.component;

import com.tterrag.registrate.util.entry.RegistryEntry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import venomized.mods.extendedsignals.core.ExtendedSignals;

public final class ItemComponents {
    public static final RegistryEntry<DataComponentType<?>, DataComponentType<RuleComponent>> DYNAMIC_RULES = ExtendedSignals.REGISTRATE.get().simple("rule_program",
            Registries.DATA_COMPONENT_TYPE,
            DataComponentType
                    .<RuleComponent>builder()
                    .persistent(RuleComponent.CODEC)
                    .networkSynchronized(RuleComponent.STREAM_CODEC)
                    ::build
    );

    public static void init() {
    }
}
