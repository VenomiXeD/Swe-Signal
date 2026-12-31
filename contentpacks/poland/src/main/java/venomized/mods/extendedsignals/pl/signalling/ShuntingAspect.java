package venomized.mods.extendedsignals.pl.signalling;

import venomized.mods.extendedsignals.core.blockentity.LightContainer;
import venomized.mods.extendedsignals.core.signalling.IDistantSignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

public record ShuntingAspect(double currentSpeed, boolean shuntingPermitted) implements IDistantSignalAspect {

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
            states.powered(states.keyedLight("red") != null ? "red" : "blue");
            return;
        }

    }
    public static ShuntingAspect interpret(SignalStateNode signalState) {
        return new ShuntingAspect(
                signalState.isStop() ? -1 : signalState.getMaxProceedSpeed(),
                signalState.isShuntingPermitted()
        );
    }
}
