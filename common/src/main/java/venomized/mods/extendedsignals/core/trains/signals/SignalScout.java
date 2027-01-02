package venomized.mods.extendedsignals.core.trains.signals;

import com.simibubi.create.Create;
import com.simibubi.create.content.trains.entity.TravellingPoint;
import com.simibubi.create.content.trains.graph.TrackEdge;
import com.simibubi.create.content.trains.graph.TrackNode;
import com.simibubi.create.content.trains.signal.SignalBoundary;
import com.simibubi.create.content.trains.signal.SignalEdgeGroup;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import lombok.Getter;
import lombok.Setter;
import net.createmod.catnip.data.Pair;
import net.createmod.catnip.nbt.NBTHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.ExtendedSignalsConfig;
import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;
import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.model.rule.ISignalScoutContext;
import venomized.mods.extendedsignals.core.trains.NavigationDistanceValuesSnapshot;
import venomized.mods.extendedsignals.core.trains.SignalPolicy;
import venomized.mods.extendedsignals.core.trains.SwitchSelection;
import venomized.mods.extendedsignals.core.trains.tracks.ISignalStateEvaluator;
import venomized.mods.extendedsignals.core.trains.tracks.InterlockingManager;
import venomized.mods.extendedsignals.core.trains.tracks.points.*;
import venomized.mods.extendedsignals.core.mixin.AccessorNavigation;
import venomized.mods.extendedsignals.core.mixin_interfaces.INavigation;
import venomized.mods.extendedsignals.core.network.packets.ClientBoundMiscTrainDataPacket;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

import java.util.*;
import java.util.stream.Stream;

public class SignalScout implements ISignalScoutContext {
    private final ITrain train;
    private final INavigation navigation;

    private final TravellingPoint signalScoutTriggerCollector = new TravellingPoint();

    private final ReferenceArrayList<ScoutedEdgePoint> transientScoutedEdgePoints = new ReferenceArrayList<>();
    private final ReferenceArrayList<ScoutedEdgePoint> scoutedEdgePoints = new ReferenceArrayList<>();

    private final Map<String, ISpeedCondition> transientSpeedModifiers = new Object2ReferenceOpenHashMap<>();

    int dbgCounter = 0;

    @Getter
    @Setter
    private long signalScoutCooldown = 0;
    @Getter
    private SignalPolicy signalPolicyMode;
    @Getter
    private Deque<SwitchSelection> switchSelections = new ArrayDeque<>();

    public SignalScout(ITrain train) {
        this.train = train;
        this.navigation = train.navigation();
    }

    public static SignalScout from(ITrain train) {
        return train.signalScout();
    }

    public Collection<ScoutedEdgePoint> scoutedEdgePoints() {
        return scoutedEdgePoints;
    }

    public List<ITrackEdgePointReference> allPoints() {
        return Stream.concat(scoutedEdgePoints.stream().map(ITrackEdgePointReference.class::cast), train.passedEdgePoints().stream()).toList();
    }

    public void tick(Level level) {

        if (signalScoutCooldown-- > 0 && train.speed() != 0)
            return;

        if (signalPolicyMode == null) {
            ExtendedSignals.LOGGER.info("Train {} was missing a signal policy mode. Defaulting to Journey", train.name());
            signalPolicyMode = SignalPolicy.JOURNEY;
        }

        signalScoutCooldown = ExtendedSignalsConfig.SERVER.signalScoutInterval.getAsInt();
        scoutForSignals(level);
    }

    private void scoutForSignals(Level level) {
        NavigationDistanceValuesSnapshot navigationSnapshot = navigation.extendedSignals$postSignalScoutCapturedValues();

        double lookAheadDistance;
        double speedMod = 0;

        if (train.isManual()) {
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
                    navigationSnapshot.distanceToDestination()
            );

            if (train.name().equals("DBG") && train.speed() != 0 && dbgCounter == 0) {
                ExtendedSignals.LOGGER.warn("Train [{}] scan: {} {} {}(clamp, dest, sign), speedmod: {}", train.name(), lookAheadDistance, navigationSnapshot.distanceToDestination(), navigationSnapshot.distanceToSignal(), speedMod);
            }
        }

        transientScoutedEdgePoints.clear();
        transientSpeedModifiers.clear();

        // Deque<SwitchSelection> scoutSwitchQueue = new ArrayDeque<>(switchSelections);
        List<Pair<Boolean, List<Map.Entry<TrackNode, TrackEdge>>>> switches = new ReferenceArrayList<>();
        if (signalScoutTriggerCollector.edge == null && train.speed() != 0 && dbgCounter == 0) {
            ExtendedSignals.LOGGER.warn("Train [{}]signalScoutTriggerCollector.edge is null; something is not acting properly...", train.name());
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

                    boolean occupied = isWaitingAtPoint(trackEdgePoint, front);
                    transientScoutedEdgePoints.push(
                            new ScoutedEdgePoint(
                                    (ITrackEdgePoint) trackEdgePoint,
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

        Map<String, ISpeedCondition> predicted = new Object2ReferenceOpenHashMap<>();
        predicted.putAll(train.passedSpeedConditions());
        for (ScoutedEdgePoint transientScoutedEdgePoint : transientScoutedEdgePoints) {
            ITrackEdgePoint trackEdgePoint = transientScoutedEdgePoint.reference();

            if (trackEdgePoint instanceof SpeedModifier speedModifier && speedModifier.aligned(transientScoutedEdgePoint.direction())) {
                speedModifier.getSpeedConditions().forEach(speedRule -> {
                    transientSpeedModifiers.put(speedRule.tag(), speedRule);
                });

                speedModifier.getDiscardConditions().forEach(condition -> {
                    if (condition.condition(this)) {
                        transientSpeedModifiers.remove(condition.tag());
                        predicted.remove(condition.tag());
                    }
                });
            }

            transientScoutedEdgePoint.predictedConditions().addAll(predicted.values());
            transientScoutedEdgePoint.predictedConditions().addAll(transientSpeedModifiers.values());
        }

        triggerSignals(this, lookAheadDistance);
        dbgCounter = dbgCounter + 1 % 20;
    }

    private boolean isWaitingAtPoint(TrackEdgePoint trackEdgePoint, boolean primary) {
        return navigation.extendedSignals$waitingAtPoint() != null && Objects.equals(navigation.extendedSignals$waitingAtPoint().getFirst(), trackEdgePoint.getId()) && navigation.extendedSignals$waitingAtPoint().getSecond() == primary;
        // NavigationDistanceValuesSnapshot values = navigation.extendedSignals$postSignalScoutCapturedValues();
        // if ((navigation.extendedSignals$waitingAtPoint() != null && navigation.extendedSignals$waitingAtPoint().getFirst().equals(trackEdgePoint.id)) && primary == navigation.extendedSignals$waitingAtPoint().getSecond())
        //     return true;
//
        // boolean blockOccupied = false;
        // if (trackEdgePoint instanceof SignalBoundary createSignalBoundary) {
        //     UUID entering = createSignalBoundary.groups.get(primary);
        //     SignalEdgeGroup signalEdgeGroup = Create.RAILWAYS.signalEdgeGroups.get(entering);
        //     if (signalEdgeGroup != null)
        //         blockOccupied =
        //                 (signalEdgeGroup.trains.stream().noneMatch(t->Objects.equals(t.id,train.trainUUID())) && !signalEdgeGroup.trains.isEmpty()) ||
        //                         createSignalBoundary.isForcedRed(primary) ||
        //                         InterlockingManager.trainOwnsGroupIntersecting(train, signalEdgeGroup) == InterlockingManager.ReservationResult.CONFLICT;
        //        // }
        // return blockOccupied;
    }

    private void triggerSignals(ISignalScoutContext ctx, double scoutingDistance) {
        SignalStateNode upcomingSignalState = null;
        SignalStateNode currentSignalState = null;
        ScoutedEdgePoint upcoming = null;
        ScoutedEdgePoint current = null;

        while (!transientScoutedEdgePoints.isEmpty()) {
            current = transientScoutedEdgePoints.pop();
            ITrackEdgePoint trackEdgePoint = current.reference();

            boolean isInRange = current.distance() <= scoutingDistance;

            TrackEdgePoint edgePoint = trackEdgePoint.cast();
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

                double maxSpeedInKph = Double.MAX_VALUE;
                for (ISpeedCondition speedCondition : current.predictedConditions()) {
                    if (speedCondition.condition(ctx)) {
                        maxSpeedInKph = Math.min(maxSpeedInKph, speedCondition.speed());
                    }
                }


                currentSignalState.setDistanceToNextSignal(upcomingSignalState == null ? -1 : upcoming.distance() - current.distance())
                        .setNextState(upcomingSignalState)
                        .setJourneyPermitted(journeyPermitted && isInRange)
                        .setShuntingPermitted(shuntingPermitted && isInRange)
                        .setObstacle(current.obstacle())
                        .setReservedBy(train.trainUUID())
                        .setMaxProceedSpeed(maxSpeedInKph);

                // for (ISignalSpeedModifier modifier : current.signalModifierSnapshot().stream().filter(Objects::nonNull).toList()) {
                //     modifier.modify(currentSignalState);
                // }

                if (signalPoint.isMainSignal(current.direction())) {
                    upcomingSignalState = currentSignalState;
                    upcoming = current;
                }
            }

            if (edgePoint instanceof ITrackEdgePointExtension extendedTrackEdgePoint) {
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

    /**
     * @return
     */
    @Override
    public boolean direction() {
        return train.speed() > 0;
    }

    /**
     * @return
     */
    @Override
    public ITrain trainData() {
        return train;
    }
}
