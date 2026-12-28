package venomized.mods.extendedsignals.core.trains.tracks.points;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import net.minecraft.nbt.CompoundTag;

public interface ITrackEdgePoint {
    default TrackEdgePoint self() {
        return (TrackEdgePoint) this;
    }

    default void writeRuntimeSyncData(CompoundTag tag) {
    }

    default void readRuntimeSyncData(CompoundTag tag) {
    }
}
