package venomized.mods.extendedsignals.core.create.tracks.points;

import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

public interface ISignalSpeedModifier {
    double speed();

    enum ModifierAction {
        NONE,
        APPLY,
        DISCARD
    }
}
