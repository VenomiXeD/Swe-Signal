package venomized.mods.extendedsignals.pl.signalling;

import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.signalling.IDistantSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

public record DistantAspect(double nextSpeed) implements IDistantSignalAspect {

    /**
     * @param seconds
     * @param states
     */
    @Override
    public void applyAspect(float seconds, LightContainer states) {
        if (nextSpeed <= -1) {
            states.powered("orange");
            states.powered("white");
            return;
        }
        if (nextSpeed == 40 || nextSpeed == 60) {
            if (ISignalAspect.blink(seconds))
                states.powered("orange");
                states.powered("white");
            return;
        }

        if (nextSpeed == 100) {
            if (ISignalAspect.blink(seconds))
                states.powered("green");
                states.powered("white");
            return;
        }

        states.powered("green");
        states.powered("white");
    }

    public static DistantAspect interpret(SignalStateNode signalState) {
        SignalStateNode nextState = signalState.getNextState();
        return new DistantAspect(
                nextState == null || nextState.isStop() ? -1 : nextState.getMaxProceedSpeed()
        );
    }
}
