package venomized.mods.extendedsignals.core.menu;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.MenuEntry;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.client.screen.ScreenCreateSignal;
import venomized.mods.extendedsignals.core.client.screen.ScreenModelConfig;
import venomized.mods.extendedsignals.core.client.screen.ScreenPathLabelEditor;
import venomized.mods.extendedsignals.core.client.screen.ScreenRuleEditor;

public final class CoreMenus {
    public static final MenuEntry<MenuModelConfig> MODEL_CONFIG = registrate()
            .menu("model_config", MenuModelConfig::new, () -> ScreenModelConfig::new)
            .register();

    public static final MenuEntry<MenuRuleEditor> RULE_EDITOR = registrate()
            .menu("rule_editor", MenuRuleEditor::new, () -> ScreenRuleEditor::new)
            .register();

    public static final MenuEntry<MenuCreateSignal> CREATE_SIGNAL = registrate()
            .menu("create_signal", MenuCreateSignal::new, () -> ScreenCreateSignal::new)
            .register();

    public static final MenuEntry<MenuPathLabelEditor> PATH_LABEL_EDITOR = registrate()
            .menu("path_label_editor", MenuPathLabelEditor::new, () -> ScreenPathLabelEditor::new)
            .register();

    public static Registrate registrate() {
        return ExtendedSignals.REGISTRATE.get();
    }

    public static void init() {
    }
}
