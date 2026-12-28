package venomized.mods.extendedsignals.core.trains.tracks.points;

import com.simibubi.create.content.trains.entity.Train;
import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;

import java.util.List;

public interface ITrainSpeedModifier {
    void applySpeedForTrain(boolean front, List<ITrackEdgePointReference> points, Train train);
}
