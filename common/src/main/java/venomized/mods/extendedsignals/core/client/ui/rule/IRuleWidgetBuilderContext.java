package venomized.mods.extendedsignals.core.client.ui.rule;

import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;

public interface IRuleWidgetBuilderContext {
    Screen screenInstance();

    <T extends Renderable> T pushWidget(T widget);

    <T extends Renderable> T addRenderableWidget(T widget);
}
