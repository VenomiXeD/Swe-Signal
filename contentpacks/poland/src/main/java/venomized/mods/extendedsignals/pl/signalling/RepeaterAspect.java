package venomized.mods.extendedsignals.pl.signalling;

import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.signalling.IDistantSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

public record RepeaterAspect(double nextSpeed) implements IDistantSignalAspect {

    /**
     * @param seconds
     * @param states
     */
    @Override
    public void applyAspect(float seconds, LightContainer states) {
        states.powered("white");

        if (nextSpeed <= -1) {
            states.powered("orange");
            return;
        }
        if (nextSpeed == 40 || nextSpeed == 60) {
            if (ISignalAspect.blink(seconds))
                states.powered("orange");
            return;
        }

        if (nextSpeed == 100) {
            if (ISignalAspect.blink(seconds))
                states.powered("green");
            return;
        }

        states.powered("green");
    }

    public static RepeaterAspect interpret(SignalStateNode signalState) {
        SignalStateNode nextState = signalState.getNextState();
        return new RepeaterAspect(
                nextState == null || nextState.isStop() ? -1 : nextState.getMaxProceedSpeed()
        );
    }
}
