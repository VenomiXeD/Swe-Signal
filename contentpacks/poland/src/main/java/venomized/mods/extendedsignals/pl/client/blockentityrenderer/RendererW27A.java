package venomized.mods.extendedsignals.pl.client.blockentityrenderer;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import org.apache.commons.lang3.math.NumberUtils;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererGeneric;
import venomized.mods.extendedsignals.pl.ExtendedSignalsPoland;
import venomized.mods.extendedsignals.pl.block.entity.signs.BlockEntityW27A;

public class RendererW27A extends RendererGeneric<BlockEntityW27A> {
    public RendererW27A(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void postRender() {
        super.postRender();
        int number = NumberUtils.toInt(blockEntity.variantData().getTextBoxValues().get("number"));
        if (number >= 1 && number <= 16) {
            renderUVMappedTexturedDisplay(
                    blockEntity.corner0(),
                    blockEntity.corner1(),
                    calculateSpriteUV(
                            number - 1,
                            175,
                            16,
                            10,
                            1,
                            ExtendedSignalsPoland.res("textures/block/signs/pl/numbers.png")
                    ),
                    false
            );
        }
    }
}
