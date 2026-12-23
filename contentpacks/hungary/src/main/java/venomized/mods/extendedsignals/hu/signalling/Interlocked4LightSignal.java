package venomized.mods.extendedsignals.hu.signalling;

import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

public record Interlocked4LightSignal(double currentSpeed, double nextSpeed) implements IMainSignalAspect {
    /**
     * @param seconds
     * @param states
     */
    @Override
    public void applyAspect(float seconds, LightContainer states) {
        if (currentSpeed <= -1) {
            states.powered("l2");
            return;
        }

        handleMainAspect(seconds, states);
        handleDistantAspect(seconds, states);
    }

    private void handleDistantAspect(float seconds, LightContainer states) {
        if (nextSpeed <= -1) {
            states.powered("l1");
            return;
        }
        if (nextSpeed <= 60) {
            if (ISignalAspect.blink(seconds))
                states.powered("l1");
            return;
        }

        if (nextSpeed <= 100) {
            if (ISignalAspect.blink(seconds))
                states.powered("l0");
            return;
        }

        states.powered("l0");
    }

    private void handleMainAspect(float seconds, LightContainer states) {
        if (currentSpeed <= 150)
            states.powered("l3");
    }

    public static Interlocked4LightSignal interpret(SignalStateNode signalState) {
        return new Interlocked4LightSignal(
                signalState.isStop() ? -1 : signalState.getMaxProceedSpeed(),
                signalState.getNextState() == null || signalState.getNextState().isStop() ? -1 : signalState.getNextState().getMaxProceedSpeed()
        );
    }
}
