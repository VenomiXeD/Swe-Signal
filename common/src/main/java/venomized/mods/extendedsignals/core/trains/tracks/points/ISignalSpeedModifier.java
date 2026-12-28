package venomized.mods.extendedsignals.core.trains.tracks.points;

public interface ISignalSpeedModifier {
    double speed();

    enum ModifierAction {
        NONE,
        APPLY,
        DISCARD
    }
}
