package venomized.mods.extendedsignals.pl.signalling;

import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

public record SemiAutoAspect(double currentSpeed, double nextSpeed,
                              boolean shuntingPermitted) implements IMainSignalAspect {

    /**
     * @param seconds
     * @param states
     */
    @Override
    public void applyAspect(float seconds, LightContainer states) {
        if (shuntingPermitted) {
            states.powered("white");
            return;
        }

        if (currentSpeed == -1) {
            states.powered("red");
            return;
        }

        handleDistantAspect(seconds, states);
        handleMainAspect(seconds, states);
    }

    private void handleDistantAspect(float seconds, LightContainer states) {
        if (nextSpeed <= -1) {
            states.powered("orangeTop");
            return;
        }
        if (nextSpeed == 40 || nextSpeed == 60) {
            if (ISignalAspect.blink(seconds))
                states.powered("orangeTop");
            return;
        }

        if (nextSpeed == 100) {
            if (ISignalAspect.blink(seconds))
                states.powered("green");
            return;
        }

        states.powered("green");
    }

    private void handleMainAspect(float seconds, LightContainer states) {
        if (currentSpeed == 40 || currentSpeed == 60 || currentSpeed == 100)
            states.powered("orangeBottom");
    }

    public static SemiAutoAspect interpret(SignalStateNode signalState) {
        return new SemiAutoAspect(
                signalState.isStop() ? -1 : signalState.getMaxProceedSpeed(),
                signalState.getNextState() == null || signalState.getNextState().isStop() ? -1 : signalState.getNextState().getMaxProceedSpeed(),
                signalState.isShuntingPermitted()
        );
    }
}
