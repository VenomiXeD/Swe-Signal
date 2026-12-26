package venomized.mods.extendedsignals.core.client.screen.widget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSelectionList;
import net.minecraft.client.gui.components.ObjectSelectionList;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.client.screen.ScreenRuleEditor;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.RuleType;

@OnlyIn(Dist.CLIENT)
public class RuleSelectionList extends AbstractSelectionList<RuleSelectionList.Entry<?>> {
    public RuleSelectionList(ScreenRuleEditor parent, int x, int y, int w, int h) {
        super(parent.getMinecraft(), w, h, y, 24);
        setX(x);
    }

    /**
     * @return
     */
    @Override
    protected int getScrollbarPosition() {
        return getX() + width;
    }

    /**
     * @return
     */
    @Override
    public int getRowWidth() {
        return 96;
    }

    @Override
    public int getRowLeft() {
        return super.getRowLeft() - 1;
    }

    /**
     * @param narrationElementOutput
     */
    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
    }

    public static class Entry<T extends IRule> extends ObjectSelectionList.Entry<Entry<?>> {
        private static final ResourceLocation BACKGROUND = ExtendedSignals.res("textures/gui/sprites/rule_editor/rule_entry_bg.png");

        private final ScreenRuleEditor editor;
        private final RuleType<T> ruleType;

        public Entry(ScreenRuleEditor editor, RuleType<T> rule) {
            this.ruleType = rule;
            this.editor = editor;
        }

        /**
         * @return
         */
        @Override
        public Component getNarration() {
            return null;
        }

        /**
         * @param guiGraphics
         * @param index
         * @param top
         * @param left
         * @param width
         * @param height
         * @param mouseX
         * @param mouseY
         * @param hovering
         * @param partialTick
         */
        @Override
        public void render(GuiGraphics guiGraphics, int index, int top, int left, int width, int height, int mouseX, int mouseY, boolean hovering, float partialTick) {
            if (hovering)
                guiGraphics.setColor(.75f, .75f, 1f, 1);
            guiGraphics.blit(BACKGROUND, list.getX(), top - 2, 0, 0, width, height + 4, 96, 24);
            guiGraphics.drawString(Minecraft.getInstance().font, ruleType.ruleTypeName(), left + 4, top + 6, 0xFFFFFFFF);

            guiGraphics.setColor(1, 1, 1, 1);
        }

        /**
         * @param guiGraphics
         * @param index
         * @param top
         * @param left
         * @param width
         * @param height
         * @param mouseX
         * @param mouseY
         * @param isMouseOver
         * @param partialTick
         */
        @Override
        public void renderBack(GuiGraphics guiGraphics, int index, int top, int left, int width, int height, int mouseX, int mouseY, boolean isMouseOver, float partialTick) {
            // guiGraphics.blit(BACKGROUND, left - 1, top - 1, 0, 0, width, height, 96, 24);
        }

        /**
         * @param p_331676_ the X coordinate of the mouse.
         * @param p_330254_ the Y coordinate of the mouse.
         * @param p_331536_ the button that was clicked.
         * @return
         */
        @Override
        public boolean mouseClicked(double p_331676_, double p_330254_, int p_331536_) {
            if (editor.getCurrentAddingRule() == null)
                editor.setCurrentAddingRule(ruleType);
            return super.mouseClicked(p_331676_, p_330254_, p_331536_);
        }
    }
}
