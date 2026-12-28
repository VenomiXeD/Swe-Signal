package venomized.mods.extendedsignals.core.trains.signals;

import com.simibubi.create.Create;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.entity.TravellingPoint;
import com.simibubi.create.content.trains.graph.TrackEdge;
import com.simibubi.create.content.trains.graph.TrackNode;
import com.simibubi.create.content.trains.signal.SignalBoundary;
import com.simibubi.create.content.trains.signal.SignalEdgeGroup;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import it.unimi.dsi.fastutil.objects.Object2ReferenceArrayMap;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import lombok.Getter;
import lombok.Setter;
import net.createmod.catnip.data.Pair;
import net.createmod.catnip.nbt.NBTHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.ExtendedSignalsConfig;
import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;
import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.trains.NavigationDistanceValuesSnapshot;
import venomized.mods.extendedsignals.core.trains.SignalPolicy;
import venomized.mods.extendedsignals.core.trains.SwitchSelection;
import venomized.mods.extendedsignals.core.trains.tracks.ISignalStateEvaluator;
import venomized.mods.extendedsignals.core.trains.tracks.InterlockingManager;
import venomized.mods.extendedsignals.core.trains.tracks.points.IExtendedEdgePoint;
import venomized.mods.extendedsignals.core.trains.tracks.points.ISignal;
import venomized.mods.extendedsignals.core.trains.tracks.points.ISignalSpeedModifier;
import venomized.mods.extendedsignals.core.mixin.AccessorNavigation;
import venomized.mods.extendedsignals.core.mixin_interfaces.INavigation;
import venomized.mods.extendedsignals.core.network.packets.ClientBoundMiscTrainDataPacket;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.core.trains.tracks.points.ITrackEdgePoint;

import java.util.*;
import java.util.stream.Stream;

public class SignalScout {
    private static final int SIGNAL_SCOUT_INTERVAL = 10;

    private final ITrain train;
    private final INavigation navigation;

    private final TravellingPoint signalScoutTriggerCollector = new TravellingPoint();

    private final ReferenceArrayList<ScoutedEdgePoint> transientScoutedEdgePoints = new ReferenceArrayList<>();
    private final ReferenceArrayList<ScoutedEdgePoint> scoutedEdgePoints = new ReferenceArrayList<>();

    private final ReferenceArrayList<PassedEdgePoint> passedEdgePoints = new ReferenceArrayList<>();

    @Getter
    @Setter
    private long signalScoutCooldown = 0;
    @Getter
    private SignalPolicy signalPolicyMode;
    @Getter
    private Deque<SwitchSelection> switchSelections = new ArrayDeque<>();

    private boolean manualTrainDriving;

    public SignalScout(ITrain train, INavigation navigation) {
        this.train = train;
        this.navigation = navigation;
    }

    public static SignalScout from(Train train) {
        return ITrain.createTrain(train).signalScout();
    }

    public Collection<ScoutedEdgePoint> scoutedEdgePoints() {
        return scoutedEdgePoints;
    }

    public List<ITrackEdgePointReference> allPoints() {
        return Stream.concat(scoutedEdgePoints.stream().map(ITrackEdgePointReference.class::cast), train.passedEdgePoints().stream()).toList();
    }

    public void tick(Level level) {
        manualTrainDriving = train.isManual();

        if (signalScoutCooldown-- > 0 && train.speed() != 0)
            return;

        if (signalPolicyMode == null) {
            ExtendedSignals.LOGGER.info("Train {} was missing a signal policy mode. Defaulting to Journey", train.name());
            signalPolicyMode = SignalPolicy.JOURNEY;
        }

        signalScoutCooldown = SIGNAL_SCOUT_INTERVAL;
        triggerForwardSignals(level);
    }

    private void triggerForwardSignals(Level level) {
        NavigationDistanceValuesSnapshot navigationSnapshot = navigation.extendedSignals$postSignalScoutCapturedValues();

        double lookAheadDistance;
        double speedMod = 0;

        if (manualTrainDriving) {
            // When manually driving, we need to get our own leadingPoint object
            speedMod = Mth.sign(train.speed());

            TravellingPoint leadingPoint = train.leadingPoint();

            // Manually assign the signal scout values so we can replicate
            TravellingPoint signalScout = ((AccessorNavigation) navigation).signalScout();
            signalScout.node1 = leadingPoint.node1;
            signalScout.node2 = leadingPoint.node2;
            signalScout.edge = leadingPoint.edge;
            signalScout.position = leadingPoint.position;

            signalScoutTriggerCollector.node1 = leadingPoint.node1;
            signalScoutTriggerCollector.node2 = leadingPoint.node2;
            signalScoutTriggerCollector.edge = leadingPoint.edge;
            signalScoutTriggerCollector.position = leadingPoint.position;

            lookAheadDistance = train.speed() == 0 ? 0 : ExtendedSignalsConfig.SERVER.defaultScanDistance.get();
        } else {
            speedMod = navigation.extendedSignals$speedMod();

            // TravellingPoint leadingPoint = !navigation.destinationBehindTrain
            //         ? train.carriages.getFirst().getLeadingPoint()
            //         : train.carriages.getLast().getTrailingPoint();

            // For automatic routing, we can simply reuse the signal scout values that are captured by the mixin
            signalScoutTriggerCollector.node1 = navigation.extendedSignals$startScoutNode1();
            signalScoutTriggerCollector.node2 = navigation.extendedSignals$startScoutNode2();
            signalScoutTriggerCollector.edge = navigation.extendedSignals$startScoutEdge();

            // Shift it a bit back - otherwise it can't see the track edge point it's currently standing on
            signalScoutTriggerCollector.position = navigation.extendedSignals$startScoutPosition() - speedMod;

            lookAheadDistance = Math.min(
                    ExtendedSignalsConfig.SERVER.defaultScanDistance.get(),
                    Math.min(navigationSnapshot.distanceToDestination(), navigationSnapshot.distanceToSignal())
            );

            if (train.name().equals("DBG"))
                ExtendedSignals.LOGGER.debug("look dist: {} {} {}(clamp, dest, sign), speedmod: {}", lookAheadDistance, navigationSnapshot.distanceToDestination(), navigationSnapshot.distanceToSignal(), speedMod);
        }

        transientScoutedEdgePoints.clear();

        // Deque<SwitchSelection> scoutSwitchQueue = new ArrayDeque<>(switchSelections);
        List<Pair<Boolean, List<Map.Entry<TrackNode, TrackEdge>>>> switches = new ReferenceArrayList<>();
        if (((AccessorNavigation) navigation).signalScout().edge == null) {
            // ExtendedSignals.LOGGER.warn("Signal Scout Edge was null...? Should probably not happen; prevented crashing from NPE");
            return;
        }

        signalScoutTriggerCollector.travel(
                train.graph(),
                (lookAheadDistance + 50f) * speedMod,
                navigationSnapshot.iTrackSelector(),
                (distance, point) -> {
                    // if (!switches.isEmpty() && train.manualTick) {
                    //     return true;
                    // }

                    TrackEdgePoint trackEdgePoint = point.getFirst();
                    boolean front = trackEdgePoint.isPrimary(point.getSecond().getSecond());

                    if (!(trackEdgePoint instanceof IExtendedEdgePoint extendedSignalPoint)) {
                        return false;
                    }

                    boolean occupied = isWaitingAtPoint(trackEdgePoint, front);
                    transientScoutedEdgePoints.push(
                            new ScoutedEdgePoint(
                                    extendedSignalPoint,
                                    front,
                                    occupied,
                                    distance
                            )
                    );
                    return occupied && !bypassesRedSignals();
                }
        );
        // if (!switches.isEmpty()) {
        //     System.out.println("switches count: " + switches.size());
        // }
        scoutedEdgePoints.clear();
        scoutedEdgePoints.addAll(transientScoutedEdgePoints);

        final Map<ResourceLocation, ISignalSpeedModifier> predictedModifiers = new Object2ReferenceArrayMap<>();
        // for (Map.Entry<ResourceLocation, EncounteredPoint> entry : activeModifiers.entrySet()) {
        //     ResourceLocation key = entry.getKey();
        //     EncounteredPoint value = entry.getValue();
        //     ISignalSpeedModifier modifierPoint = value.modifier();
        //     if (modifierPoint == null)
        //         continue;
//
        //     ISignalSpeedModifier.ModifierAction action =
        //             modifierPoint.shouldApply(value.front(), persistentCollectedEdgePoints, train);
//
        //     if (action == ISignalSpeedModifier.ModifierAction.APPLY)
        //         predictedModifiers.put(key, value.modifier());
        //     else if (action == ISignalSpeedModifier.ModifierAction.DISCARD)
        //         predictedModifiers.remove(key);
        // }

        // for (CollectedEdgePoint collected : collectedEdgePoints) {
        //     IExtendedEdgePoint boundary = collected.boundary().get();
        //     if (boundary == null)
        //         continue;
//
        //     if (boundary instanceof TrackEdgePointSignalModifier<?> modifierPoint) {
        //         ISignalSpeedModifier.ModifierAction modifierAction = modifierPoint.shouldApply(
        //                 collected.signalDirection() == Direction.AxisDirection.POSITIVE,
        //                 persistentCollectedEdgePoints, train);
        //         if (modifierAction == null) {
        //             ExtendedSignals.LOGGER.info("A Signal modifier returned *null* as an action. This is undefined behavior: {}", modifierPoint.getClass().getName());
        //             continue;
        //         }
//
        //         switch (modifierAction) {
        //             case APPLY -> predictedModifiers
        //                     .put(modifierPoint.getType().getId(), modifierPoint);
        //             case DISCARD -> predictedModifiers
        //                     .remove(modifierPoint.getType().getId());
        //         }
        //     }
//
        //     collected.signalModifierSnapshot().addAll(predictedModifiers.values());
        // }

        processForwardSignals(lookAheadDistance);
    }

    private boolean isWaitingAtPoint(TrackEdgePoint trackEdgePoint, boolean primary) {
        NavigationDistanceValuesSnapshot values = navigation.extendedSignals$postSignalScoutCapturedValues();
        if ((values.waitingForSignal() != null && values.waitingForSignal().getFirst().equals(trackEdgePoint.id)) && primary == values.waitingForSignal().getSecond())
            return true;

        boolean blockOccupied = false;
        if (trackEdgePoint instanceof SignalBoundary createSignalBoundary) {
            UUID entering = createSignalBoundary.groups.get(primary);
            SignalEdgeGroup signalEdgeGroup = Create.RAILWAYS.signalEdgeGroups.get(entering);
            if (signalEdgeGroup != null)
                blockOccupied =
                        (!signalEdgeGroup.trains.contains(train) && !signalEdgeGroup.trains.isEmpty()) ||
                                createSignalBoundary.isForcedRed(primary) ||
                                InterlockingManager.trainOwnsGroupIntersecting(train, signalEdgeGroup) == InterlockingManager.ReservationResult.CONFLICT;
        }
        return blockOccupied;
    }

    private void processForwardSignals(double scoutingDistance) {
        SignalStateNode upcomingSignalState = null;
        SignalStateNode currentSignalState = null;
        ScoutedEdgePoint upcoming = null;
        ScoutedEdgePoint current = null;

        while (!transientScoutedEdgePoints.isEmpty()) {
            current = transientScoutedEdgePoints.pop();
            ITrackEdgePoint trackEdgePoint = current.reference();

            boolean isInRange = current.distance() <= scoutingDistance;

            TrackEdgePoint edgePoint = trackEdgePoint.self();
            if (trackEdgePoint instanceof ISignal signalPoint) {
                if (trackEdgePoint instanceof ISignalStateEvaluator evaluator) {
                    currentSignalState = evaluator.evaluateSignalState(current.direction(), upcomingSignalState, train);
                } else {
                    currentSignalState = ExtendedSignals.serverNetworkCache().getSignalState(edgePoint.getId(), current.direction());
                }


                boolean shuntingPermitted =
                        signalPolicyMode == SignalPolicy.SHUNT_COUPLING || (signalPolicyMode == SignalPolicy.SHUNT_MOVEMENT && !current.obstacle());

                boolean journeyPermitted =
                        !current.obstacle() && signalPolicyMode == SignalPolicy.JOURNEY;


                currentSignalState.setDistanceToNextSignal(upcomingSignalState == null ? -1 : upcoming.distance() - current.distance())
                        .setNextState(upcomingSignalState)
                        .setJourneyPermitted(journeyPermitted && isInRange)
                        .setShuntingPermitted(shuntingPermitted && isInRange)
                        .setObstacle(current.obstacle())
                        .setReservedBy(train.trainUUID())
                        .setMaxProceedSpeed(Double.MAX_VALUE); // Reset the speed mainSignal to max, modifiers will end up clamping it

                // for (ISignalSpeedModifier modifier : current.signalModifierSnapshot().stream().filter(Objects::nonNull).toList()) {
                //     modifier.modify(currentSignalState);
                // }

                if (signalPoint.isMainSignal(current.direction())) {
                    upcomingSignalState = currentSignalState;
                    upcoming = current;
                }
            }

            if (edgePoint instanceof IExtendedEdgePoint extendedTrackEdgePoint) {
                extendedTrackEdgePoint.onSignalScout(
                        current.direction(), currentSignalState, train, current.distance()
                );
            }
        }

        // if (current != null && current.obstacle() && manualTrainDriving)
        //     navigation.distanceToSignal = current.distance();
    }

    public void setSignalPolicyMode(SignalPolicy signalPolicyMode) {
        this.signalPolicyMode = signalPolicyMode;
        ClientBoundMiscTrainDataPacket.broadcastTrainUpdate(train, false);
    }

    public boolean bypassesRedSignals() {
        return signalPolicyMode == SignalPolicy.SHUNT_COUPLING;
    }

    public void onPassSwitch(boolean direction, TrackNode targetNode) {
    }

    public void fromNBT(CompoundTag tag) {
        if (tag.contains("signal_mode"))
            setSignalPolicyMode(NBTHelper.readEnum(tag, "signal_mode", SignalPolicy.class));
    }

    public void toNBT(CompoundTag tag) {
        if (signalPolicyMode != null)
            NBTHelper.writeEnum(tag, "signal_mode", signalPolicyMode);
    }

}
