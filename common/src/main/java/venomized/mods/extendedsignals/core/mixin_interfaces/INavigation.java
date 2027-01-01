package venomized.mods.extendedsignals.core.mixin_interfaces;

import com.simibubi.create.content.trains.entity.Navigation;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.graph.TrackEdge;
import com.simibubi.create.content.trains.graph.TrackNode;
import net.createmod.catnip.data.Pair;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.trains.NavigationDistanceValuesSnapshot;

import java.util.UUID;

public interface INavigation {
    @NotNull
    NavigationDistanceValuesSnapshot extendedSignals$postSignalScoutCapturedValues();

    Pair<UUID, Boolean> extendedSignals$waitingAtPoint();

    double extendedSignals$speedMod();

    TrackNode extendedSignals$startScoutNode1();

    TrackNode extendedSignals$startScoutNode2();

    TrackEdge extendedSignals$startScoutEdge();

    double extendedSignals$startScoutPosition();

    static INavigation from(Train train) {
        return cast(train.navigation);
    }

    static INavigation cast(Navigation navigation) {
        return (INavigation) navigation;
    }
}
