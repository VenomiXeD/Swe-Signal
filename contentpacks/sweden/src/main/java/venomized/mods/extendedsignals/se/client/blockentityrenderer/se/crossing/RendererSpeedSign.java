package venomized.mods.extendedsignals.se.client.blockentityrenderer.se.crossing;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.apache.commons.lang3.math.NumberUtils;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererGeneric;
import venomized.mods.extendedsignals.se.ExtendedSignalsSweden;
import venomized.mods.extendedsignals.se.block.entity.sign.BlockEntitySpeedSign;

public class RendererSpeedSign extends RendererGeneric<BlockEntitySpeedSign> {
    private static final ResourceLocation SPEED_NUMBERS_TEX_LOCATION = ExtendedSignalsSweden.res("textures/block/signs/se/speed_numbers.png");

    public RendererSpeedSign(BlockEntityRendererProvider.Context context) {
    }

    /**
     *
     */
    @Override
    public void postRender() {
        super.postRender();
        int num = NumberUtils.toInt(blockEntity.variantData().getTextBoxValues().get("number"));
        if (num >= 5 && num <= 160) {
            int speed = Mth.floor((float) num / 5);
            renderUVMappedTexturedDisplay(
                    blockEntity.corner0(), blockEntity.corner1(), calculateSpriteUV(
                            speed - 1, 512, 16, 16, 0, SPEED_NUMBERS_TEX_LOCATION
                    ), false
            );
        }
    }
}
