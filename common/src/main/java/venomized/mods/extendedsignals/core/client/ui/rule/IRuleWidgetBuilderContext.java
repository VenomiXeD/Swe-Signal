package venomized.mods.extendedsignals.core.client.ui.rule;

import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.neoforged.neoforge.client.model.renderable.IRenderable;

public interface IRuleWidgetBuilderContext {
    Screen screenInstance();

    <T extends Renderable> T addRenderableWidget(T widget);
}
