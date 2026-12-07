package venomized.mods.extendedsignals.pl.client.blockentityrenderer;

import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import venomized.mods.extendedsignals.core.blockentity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.blockentity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererSignal;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.pl.signalling.SemiAuto5Aspect;

public class RendererPoland5Signal extends RendererSignal<BlockEntitySignal<IMainSignalAspect>> {
    private static final double[] LENS_X_POSITIONS = {-0.1946, 0.0, 0.1946};
    private static final double UPPER_LENS_Y = 3.94375;
    private static final double LOWER_LENS_Y = 3.834375;
    private static final double LENS_Z = -0.464;

    public RendererPoland5Signal(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void renderAdditionalSignals(ISignalAspect aspect, LightContainer signalLights) {
        super.renderAdditionalSignals(aspect, signalLights);

        int selectedVariant = blockEntity.variantData().getSelectedVariant();
        if (selectedVariant == 0 || !(aspect instanceof SemiAuto5Aspect polishAspect)
                || polishAspect.shuntingPermitted()) {
            return;
        }

        double speed = polishAspect.currentSpeed();
        if (selectedVariant == 2) {
            if (speed >= 60 && speed <= 90) {
                renderChamber(LOWER_LENS_Y, 255, 140);
            } else if (speed >= 100 && speed <= 140) {
                renderChamber(UPPER_LENS_Y, 0, 255);
            }
            return;
        }

        if (speed >= 60 && speed <= 90) {
            renderChamber(UPPER_LENS_Y, 255, 140);
        } else if (speed >= 100 && speed <= 140) {
            renderChamber(UPPER_LENS_Y, 0, 255);
        }
    }

    private void renderChamber(double y, int red, int green) {
        renderLightAt(LENS_X_POSITIONS[0], y, LENS_Z, 2.553f, 1.135f, 0f, red, green, 0);
        renderLightAtWithFlare(LENS_X_POSITIONS[1], y, LENS_Z, 2.553f, 1.135f, 0f, red, green, 0, 255);
        renderLightAt(LENS_X_POSITIONS[2], y, LENS_Z, 2.553f, 1.135f, 0f, red, green, 0);
    }
}
