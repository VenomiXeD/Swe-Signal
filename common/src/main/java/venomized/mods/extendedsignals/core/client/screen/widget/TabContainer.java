package venomized.mods.extendedsignals.core.client.screen.widget;

import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import lombok.Getter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractContainerWidget;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TabContainer extends AbstractContainerWidget {
    @Getter
    private int tabIndex;

    private final List<TabContainerButton> tabButtons = new ReferenceArrayList<>();
    private final List<TabContents> widgetsForTab = new ReferenceArrayList<>();

    public TabContainer(int x, int y, int w, int h, Component message) {
        super(x, y, w, h, message);
    }

    public void setTab(int tabIndex) {
        this.tabIndex = Mth.clamp(tabIndex, 0, this.widgetsForTab.size() - 1);
        widgetsForTab.get(tabIndex).tabLoadedListeners().forEach(Runnable::run);
    }

    public void addTab(TabContents tab, TabContainerButton button) {
        widgetsForTab.add(tab.tabPageIndex(), tab);
        button.setForTabIndex(widgetsForTab.indexOf(tab));
        tabButtons.add(button);
    }

    public void addTab(Consumer<TabContents.Builder> build, TabContainerButton button) {
        TabContents.Builder builder = new TabContents.Builder();
        build.accept(builder);
        addTab(builder.build(widgetsForTab.size()), button);
    }

    /**
     * @param guiGraphics
     * @param mouseX
     * @param mouseY
     * @param partialTick
     */
    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        TabContents tabContents = widgetsForTab.get(tabIndex);
        for (TabContainerButton button : tabButtons) {
            if (button.isSelected()) {
                button.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
            }
        }
        for (Renderable renderable : tabContents.renderables()) {
            renderable.render(guiGraphics, mouseX, mouseY, partialTick);
        }
    }

    public void renderBackgroundButtons(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        for (TabContainerButton tabButton : tabButtons) {
            if (!tabButton.isSelected()) {
                tabButton.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
            }
        }
    }

    /**
     * @param narrationElementOutput
     */
    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
    }

    /**
     * @return
     */
    @Override
    public List<? extends GuiEventListener> children() {
        return Stream.concat(widgetsForTab.get(tabIndex).listeners().stream(), tabButtons.stream()).toList();
    }

    public record TabContents(int tabPageIndex, List<Renderable> renderables, List<GuiEventListener> listeners,
                              List<Runnable> tabLoadedListeners) {
        public static class Builder {
            private final List<Renderable> renderables = new ReferenceArrayList<>();
            private final List<GuiEventListener> listeners = new ReferenceArrayList<>();
            private final List<Runnable> tabLoadedListeners = new ReferenceArrayList<>();

            public <T extends GuiEventListener & Renderable> T addRenderableWidget(T widget) {
                renderables.add(widget);
                listeners.add(widget);
                return widget;
            }

            public <T extends GuiEventListener> T addWidget(T widget) {
                listeners.add(widget);
                return widget;
            }


            public <T extends Renderable> T addRenderable(T widget) {
                renderables.add(widget);
                return widget;
            }

            public void addTabLoadedListener(Runnable listener) {
                tabLoadedListeners.add(listener);
            }

            public TabContents build(int page) {
                return new TabContents(page, renderables, listeners, tabLoadedListeners);
            }
        }
    }
}
