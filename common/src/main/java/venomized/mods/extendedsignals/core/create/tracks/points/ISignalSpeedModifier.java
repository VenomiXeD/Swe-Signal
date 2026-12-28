package venomized.mods.extendedsignals.core.create.tracks.points;

public interface ISignalSpeedModifier {
    double speed();

    enum ModifierAction {
        NONE,
        APPLY,
        DISCARD
    }
}
