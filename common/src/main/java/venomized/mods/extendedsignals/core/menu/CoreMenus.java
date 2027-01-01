package venomized.mods.extendedsignals.core.menu;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.MenuEntry;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.client.screen.*;

public final class CoreMenus {
    public static final MenuEntry<MenuModelConfig> MODEL_CONFIG = registrate()
            .menu("model_config", MenuModelConfig::new, () -> ScreenModelConfig::new)
            .register();

    public static final MenuEntry<MenuRuleEditor> RULE_EDITOR = registrate()
            .menu("rule_editor", MenuRuleEditor::new, () -> ScreenRuleEditor::new)
            .register();

    public static final MenuEntry<MenuSignalEditor> CREATE_SIGNAL = registrate()
            .menu("create_signal", MenuSignalEditor::new, () -> ScreenSignalEditor::new)
            .register();

    public static final MenuEntry<MenuPathLabelEditor> PATH_LABEL_EDITOR = registrate()
            .menu("path_label_editor", MenuPathLabelEditor::new, () -> ScreenPathLabelEditor::new)
            .register();

    public static final MenuEntry<MenuSpeedModifierEditor> SPEED_MODIFIER_EDITOR = registrate()
            .menu("speed_modifier_editor", MenuSpeedModifierEditor::new, () -> ScreenSpeedModifierEditor::new)
            .register();

    public static Registrate registrate() {
        return ExtendedSignals.REGISTRATE.get();
    }

    public static void init() {
    }
}
