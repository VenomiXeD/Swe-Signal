package venomized.mods.extendedsignals.core.trains.tracks;

import com.simibubi.create.Create;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.signal.SignalBoundary;
import com.simibubi.create.content.trains.signal.SignalEdgeGroup;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import lombok.extern.slf4j.Slf4j;
import net.createmod.catnip.data.Pair;
import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.mixin.AccessorSignalEdgeGroup;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Slf4j
public class InterlockingManager {
    public static final Map<UUID, InterlockedSignalReservation> groupOwnerships = new Object2ObjectOpenHashMap<>();

    public static int flushReservations() {
        // LOGGER.info("Clearing {} reservation entries", groupOwnerships.size());
        int size = groupOwnerships.size();
        groupOwnerships.clear();
        return size;
    }

    public static ReservationResult tryReserveChain(ITrain train, Map<UUID, Pair<SignalBoundary, Boolean>> groups) {
        // for (UUID group : groups) {
        //     ReservationResult result = trainOwnsGroup(train, group);
        //     if (result == ReservationResult.CONFLICT)
        //         return ReservationResult.CONFLICT;
        // }
        for (Map.Entry<UUID, Pair<SignalBoundary, Boolean>> entry : groups.entrySet()) {
            UUID uuid = entry.getKey();
            Pair<SignalBoundary, Boolean> signalBoundaryBooleanPair = entry.getValue();
            groupOwnerships.put(uuid, new InterlockedSignalReservation(
                    train.trainUUID(), signalBoundaryBooleanPair.getFirst(),
                    0
            ));
        }
        // LOGGER.info("Train {} reserved group of size {}", train.id, groups.size());

        return ReservationResult.OWNED;
    }

    public static ReservationResult trainOwnsGroup(ITrain self, SignalEdgeGroup group) {
        if (group == null)
            return ReservationResult.NONE;
        InterlockedSignalReservation interlockedSignalReservation = groupOwnerships.get(group.id);
        if (interlockedSignalReservation == null)
            return ReservationResult.NONE;
        return Objects.equals(interlockedSignalReservation.train(), self.trainUUID()) ? ReservationResult.OWNED : ReservationResult.CONFLICT;
    }

    //
    public static ReservationResult trainOwnsGroup(ITrain self, UUID group) {
        if (group == null)
            return ReservationResult.NONE;
        return trainOwnsGroup(self, Create.RAILWAYS.signalEdgeGroups.get(group));
    }

    public static ReservationResult trainOwnsGroupIntersecting(ITrain self, SignalEdgeGroup group) {
        if (group == null)
            return ReservationResult.NONE;
        ReservationResult direct = trainOwnsGroup(self, group);
//
        if (direct != ReservationResult.NONE) {
            return direct; // OWNED or CONFLICT
        }
//
        if (group.intersectingResolved.isEmpty()) {
            ((AccessorSignalEdgeGroup) group).extendedSignals$walkIntersecting(group.intersectingResolved::add);
        }
//
        boolean ownsAny = false;
        for (SignalEdgeGroup intersecting : group.intersectingResolved) {
            ReservationResult result = trainOwnsGroup(self, intersecting);
            switch (result) {
                case OWNED -> ownsAny = true;
                case CONFLICT -> {
                    return ReservationResult.CONFLICT;
                }
            }
        }
//
        return ownsAny ? ReservationResult.OWNED : ReservationResult.NONE;
    }

    public static InterlockingManager.ReservationResult trainOwnsGroupIntersecting(ITrain self, UUID signalEdgeGroupId) {
        if (signalEdgeGroupId == null)
            return InterlockingManager.ReservationResult.NONE;

        return trainOwnsGroupIntersecting(self, Create.RAILWAYS.signalEdgeGroups.get(signalEdgeGroupId));
    }

    public static void clearReservationsForTrain(ITrain train) {
        groupOwnerships.values().removeIf(next -> next.train().equals(train.trainUUID()));
        //LOGGER.info("Cleared all reservations for {} ({})", train.id, train.name.getString());
    }

    public static void clearReservationForTrain(ITrain self, SignalEdgeGroup group) {
        if (group == null)
            return;

        groupOwnerships.entrySet().removeIf(
                entry -> Objects.equals(entry.getKey(), group.id) && Objects.equals(entry.getValue().train, self.trainUUID())
        );
    }

    public static void clearReservationForTrain(ITrain self, UUID groupId) {
        clearReservationForTrain(self, Create.RAILWAYS.signalEdgeGroups.get(groupId));
    }

    public enum ReservationResult {
        NONE,
        OWNED,
        CONFLICT
    }

    public record InterlockedSignalReservation(
            UUID train,
            SignalBoundary boundary,
            int priority
    ) {
    }
}
