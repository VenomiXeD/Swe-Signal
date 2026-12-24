package venomized.mods.extendedsignals.pl.client.blockentityrenderer;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererSignal;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.pl.signalling.SemiAuto5Aspect;

public class RendererPoland5Signal extends RendererSignal<BlockEntitySignal<IMainSignalAspect>> {
    private static final double[] LENS_X_POSITIONS = {-0.1946, 0.0, 0.1946};
    private static final double UPPER_LENS_Y = 3.94375;
    private static final double LOWER_LENS_Y = 3.834375;
    private static final double LENS_Z = -0.464;
    private static final double LIGHTBAR_SIDE_OFFSET = 6.72 / 16d;

    public RendererPoland5Signal(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void renderAdditionalSignals(ISignalAspect aspect, LightContainer signalLights) {
        super.renderAdditionalSignals(aspect, signalLights);

        if (!(aspect instanceof SemiAuto5Aspect polishAspect) || polishAspect.shuntingPermitted()) {
            return;
        }

        double speed = polishAspect.currentSpeed();
        int selectedVariant = blockEntity.variantData().getSelectedVariant();
        if (selectedVariant < 0 || selectedVariant >= blockEntity.variantData().getVariants().size()) {
            return;
        }
        double xOffset = switch (blockEntity.variantData().getVariants().get(selectedVariant).key()) {
            case "left" -> LIGHTBAR_SIDE_OFFSET;
            case "right" -> -LIGHTBAR_SIDE_OFFSET;
            default -> 0d;
        };
        boolean doubleLightbar = blockEntity.variantData().getCheckboxOptionsTicked().contains("double_lightbar");
        boolean singleLightbar = blockEntity.variantData().getCheckboxOptionsTicked().contains("single_lightbar");
        if (doubleLightbar && speed >= 60 && speed <= 90) {
            renderChamber(xOffset, LOWER_LENS_Y, 255, 140);
        } else if (doubleLightbar && speed >= 100 && speed <= 140) {
            renderChamber(xOffset, UPPER_LENS_Y, 0, 255);
        } else if (singleLightbar && speed >= 60 && speed <= 90) {
            renderChamber(xOffset, UPPER_LENS_Y, 255, 140);
        } else if (singleLightbar && speed >= 100 && speed <= 140) {
            renderChamber(xOffset, UPPER_LENS_Y, 0, 255);
        }
    }

    private void renderChamber(double xOffset, double y, int red, int green) {
        renderLightAt(LENS_X_POSITIONS[0] + xOffset, y, LENS_Z, 2.553f, 1.135f, 0f, red, green, 0);
        renderLightAtWithFlare(LENS_X_POSITIONS[1] + xOffset, y, LENS_Z, 2.553f, 1.135f, 0f, red, green, 0, 255);
        renderLightAt(LENS_X_POSITIONS[2] + xOffset, y, LENS_Z, 2.553f, 1.135f, 0f, red, green, 0);
    }
}
