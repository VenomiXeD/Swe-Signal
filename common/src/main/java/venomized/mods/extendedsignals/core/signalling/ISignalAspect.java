package venomized.mods.extendedsignals.core.signalling;

import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.SignalLight;

import java.util.Set;

@FunctionalInterface
public interface ISignalAspect {
    void applyAspect(float seconds, LightContainer states);

    record RGB(int color) {
        public static final RGB RED = new RGB(0xFF0000);
        public static final RGB YELLOW = new RGB(0xEDB508);
        public static final RGB GREEN = new RGB(0x00FF00);
        public static final RGB BLUE = new RGB(0x0000FF);

        public static final RGB WHITE = new RGB(0xFFFFFF);
        public static final RGB BLACK = new RGB(0x000000);

        public void apply(SignalLight.LightState state) {
            int r = (color >> 16) & 0xFF;
            int g = (color >> 8) & 0xFF;
            int b = color & 0xFF;

            state.setColor(
                    r, g, b
            );
        }

        public int argb() {
            return 0xFF000000 | color;
        }

        public int r() {
            return color >> 16 & 0xFF;
        }

        public int g() {
            return color >> 8 & 0xFF;
        }

        public int b() {
            return color & 0xFF;
        }
    }

    static boolean blink(float seconds, float blinkRate, float dutyCycle) {
        float period = 60.0f / blinkRate;
        return seconds % period < period * dutyCycle;
    }

    static boolean blink(float seconds, float blinkRate) {
        return blink(seconds, blinkRate, 0.5f);
    }

    static boolean blink(float seconds) {
        return blink(seconds, 60, 0.5f);
    }

    static ISignalAspect combo(Set<? extends ISignalAspect> signals) {
        return (s, c) -> signals.forEach(signal -> signal.applyAspect(s, c));
    }
}
