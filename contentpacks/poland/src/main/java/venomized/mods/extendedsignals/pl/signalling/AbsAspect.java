package venomized.mods.extendedsignals.pl.signalling;

import venomized.mods.extendedsignals.core.block.entity.LightContainer;
import venomized.mods.extendedsignals.core.signalling.IMainSignalAspect;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

public record AbsAspect(
        boolean stop,
        boolean nextOccupied,
        boolean secondOccupied,
        boolean blocks2AheadOccupied,
        boolean fourAspect,
        boolean distant,
        double distantSpeed
) implements IMainSignalAspect {

    @Override
    public void applyAspect(float seconds, LightContainer states) {
        if (stop) {
            states.powered("red");
            return;
        }

        if (nextOccupied || blocks2AheadOccupied) {
            states.powered("orange");
            return;
        }

        if (distant && (distantSpeed == 40 || distantSpeed == 60)) {
            if (ISignalAspect.blink(seconds))
                states.powered("orange");
            return;
        }

        if (distant && distantSpeed == 100) {
            if (ISignalAspect.blink(seconds))
                states.powered("green");
            return;
        }

        if (fourAspect && secondOccupied) {
            if (ISignalAspect.blink(seconds))
                states.powered("green");
            return;
        }

        states.powered("green");
    }

    public static AbsAspect interpret(SignalStateNode signalState, boolean fourAspect, boolean distant) {
        SignalStateNode next = signalState.getNextState();
        SignalStateNode second = next == null ? null : next.getNextState();
        boolean nextOccupied = next != null && next.isStop();
        boolean secondOccupied = second != null && second.isStop();
        boolean blocks2AheadOccupied = next != null
                && next.isStop()
                && second != null
                && second.isStop();
        double distantSpeed = next == null || next.isStop()
                ? -1
                : next.getMaxProceedSpeed();

        return new AbsAspect(
                signalState.isStop(),
                nextOccupied,
                secondOccupied,
                blocks2AheadOccupied,
                fourAspect,
                distant,
                distantSpeed
        );
    }
}
