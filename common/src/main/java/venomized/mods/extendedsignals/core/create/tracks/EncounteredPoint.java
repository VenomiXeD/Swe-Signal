package venomized.mods.extendedsignals.core.create.tracks;

import venomized.mods.extendedsignals.core.create.tracks.points.ISignalSpeedModifier;

public record EncounteredPoint(boolean front, ISignalSpeedModifier modifier) {
}
