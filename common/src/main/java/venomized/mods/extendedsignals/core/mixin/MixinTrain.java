package venomized.mods.extendedsignals.core.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.trains.entity.*;
import com.simibubi.create.content.trains.graph.TrackGraph;
import com.simibubi.create.content.trains.schedule.ScheduleRuntime;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.content.trains.station.GlobalStation;
import it.unimi.dsi.fastutil.objects.Object2ReferenceArrayMap;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.ExtendedSignalsConfig;
import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;
import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.mixin_interfaces.INavigation;
import venomized.mods.extendedsignals.core.trains.signals.*;
import venomized.mods.extendedsignals.core.trains.ITrainDoorData;
import venomized.mods.extendedsignals.core.trains.tracks.InterlockingManager;
import venomized.mods.extendedsignals.core.trains.tracks.points.*;
import venomized.mods.extendedsignals.core.network.packets.ClientBoundMiscTrainDataPacket;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.core.util.TrackedValue;

import java.util.*;


@Mixin(value = Train.class, remap = false)
public abstract class MixinTrain implements ITrainDoorData, ITrain {
    @Unique
    private List<DelayedSignalCrossTrigger> extendedSignals$frontDelayedOnCrossedTriggering;
    @Unique
    private List<DelayedSignalCrossTrigger> extendedSignals$backDelayedOnCrossedTriggering;
    @Unique
    private TrackedValue<Double> extendedSignals$speedTracker;
    @Unique
    private SignalScout extendedSignals$advancedSignalScout;
    @Unique
    private List<PassedEdgePoint> extendedSignals$passedEdgePoints;

    @Unique
    private Map<String, ISpeedCondition> extendedSignals$passedSpeedConditions;

    /**
     * @return
     */
    @Override
    public TrackedValue<Double> trackedSpeed() {
        return extendedSignals$speedTracker;
    }
    @Shadow
    public ScheduleRuntime runtime;
    @Shadow
    public Navigation navigation;
    @Shadow
    public TrackGraph graph;
    @Shadow
    public List<Carriage> carriages;
    @Shadow
    public UUID id;
    @Shadow
    public double speed;
    @Shadow
    public boolean manualTick;
    @Shadow
    public double throttle;
    @Shadow
    public Set<UUID> reservedSignalBlocks;

    @Shadow
    public abstract float maxSpeed();

    @Unique
    private boolean extendedSignals$doorOpen = false;

    @Unique
    private void extendedSignals$onSpeedChanged(double oldValue, double newValue) {
        if (oldValue == 0 || newValue == 0) {
            extendedSignals$advancedSignalScout.setSignalScoutCooldown(0);
        }
        ClientBoundMiscTrainDataPacket.broadcastTrainUpdate(this, false);
    }

    @Inject(method = "<init>(Ljava/util/UUID;Ljava/util/UUID;Lcom/simibubi/create/content/trains/graph/TrackGraph;Ljava/util/List;Ljava/util/List;ZLnet/minecraft/network/chat/Component;Lcom/simibubi/create/content/trains/entity/TrainIconType;I)V", at = @At("RETURN"))
    public void extendedSignals$Ctor(UUID id, UUID owner, TrackGraph graph, List<Carriage> carriages, List<Integer> carriageSpacing, boolean doubleEnded, Component name, TrainIconType icon, int mapColorIndex, CallbackInfo ci) {
        extendedSignals$speedTracker = new TrackedValue<>(0d, this::extendedSignals$onSpeedChanged);

        extendedSignals$backDelayedOnCrossedTriggering = new ReferenceArrayList<>();
        extendedSignals$frontDelayedOnCrossedTriggering = new ReferenceArrayList<>();

        extendedSignals$passedEdgePoints = new ReferenceArrayList<>();
        extendedSignals$passedSpeedConditions = new Object2ReferenceArrayMap<>();

        extendedSignals$advancedSignalScout = new SignalScout(this);
    }

    @ModifyExpressionValue(method = "lambda$frontSignalListener$14", at = @At(value = "INVOKE", target = "Ljava/util/UUID;equals(Ljava/lang/Object;)Z"))
    public boolean extendedSignals$ignoreRedSignalsAtFrontListener(boolean original) {
        return original && !extendedSignals$advancedSignalScout.bypassesRedSignals();
    }

    @ModifyReturnValue(method = "frontSignalListener", at = @At("RETURN"), order = 900)
    // Order = 900, Steam n' Rails on NeoForge prematurely cancels our handler so it never gets executed and as such, signals never flip to red.
    public TravellingPoint.IEdgePointListener extendedSignals$hookFrontSignalListener(TravellingPoint.IEdgePointListener original) {
        return (distance, couple) -> {
            TrackEdgePoint trackEdgePoint = couple.getFirst();
            boolean front = trackEdgePoint.isPrimary(couple.getSecond()
                    .getSecond());// Objects.equals(enteringGroup, signalBoundary.groups.getFirst());

            SignalScoutEvaluationContext evaluationContext = new SignalScoutEvaluationContext(front, this);

            if (trackEdgePoint instanceof SpeedModifier speedModifier) {
                speedModifier.getSpeedConditions().forEach(speedRule -> {
                    extendedSignals$passedSpeedConditions.put(speedRule.tag(), speedRule);
                });

                speedModifier.getDiscardConditions().forEach(discardCondition -> {
                    if (discardCondition.condition(evaluationContext))
                        extendedSignals$passedSpeedConditions.remove(discardCondition.tag());
                });
            }

            if (trackEdgePoint instanceof ITrainSpeedModifier speedPoint) {
                speedPoint.applySpeedForTrain(front, evaluationContext, this);
            }

            if (trackEdgePoint instanceof ITrackEdgePointExtension signalBoundary) {
                SignalStateNode signalState = ExtendedSignals.serverNetworkCache().getSignalState(trackEdgePoint.getId(), front);
                signalBoundary.onSignalCrossedImmediate(front, signalState, this);
                if (navigation.distanceToSignal != 0 || isManual()) {
                    extendedSignals$frontDelayedOnCrossedTriggering.add(
                            new DelayedSignalCrossTrigger(ExtendedSignalsConfig.SERVER.signalPassedStateChangeDelay.getAsInt(), front, signalBoundary)
                    );
                }


                // if (trackEdgePoint instanceof TrackEdgePointSignalModifier<?> modifierPoint) {
                //     if (modifierPoint.isAligned(front)) {
                //         if (modifierPoint.isDiscardMode()) {
                //             extendedSignals$encounteredPoints().remove(modifierPoint.getType().getId());
                //         } else {
                //             extendedSignals$encounteredPoints().put(modifierPoint.getType().getId(), new EncounteredPoint(front, modifierPoint));
                //         }
                //     }
                // }
            }

            extendedSignals$passedEdgePoints.add(new PassedEdgePoint((ITrackEdgePoint) trackEdgePoint, front));


            return original.test(distance, couple);
        };
    }

    @Inject(method = "arriveAt", at = @At("RETURN"))
    public void extendedSignals$flushReservationsOnArrival(GlobalStation station, CallbackInfo ci) {
        ClientBoundMiscTrainDataPacket.broadcastTrainUpdate(this, true);

        InterlockingManager.clearReservationsForTrain(this);
        extendedSignals$passedEdgePoints.clear();
        extendedSignals$passedSpeedConditions.clear();
    }

    @Inject(method = "crash", at = @At("RETURN"))
    public void extendedSignals$flushReservationsOnCrash(CallbackInfo ci) {
        ClientBoundMiscTrainDataPacket.broadcastTrainUpdate(this, true);

        InterlockingManager.clearReservationsForTrain(this);
        extendedSignals$passedEdgePoints.clear();
        extendedSignals$passedSpeedConditions.clear();
    }

    @ModifyReturnValue(method = "backSignalListener", at = @At("RETURN"))
    public TravellingPoint.IEdgePointListener extendedSignals$hookBackSignalListener(TravellingPoint.IEdgePointListener original) {
        return (distance, couple) -> {
            TrackEdgePoint trackEdgePoint = couple.getFirst();
            boolean front = trackEdgePoint.isPrimary(couple.getSecond()
                    .getSecond());// Objects.equals(enteringGroup, signalBoundary.groups.getFirst());

            if (trackEdgePoint instanceof ITrackEdgePointExtension signalBoundary) {
                int delay = signalBoundary instanceof ISignal isignal ? isignal.reversionDelay(front) : ExtendedSignalsConfig.SERVER.signalPassedStateChangeDelay.getAsInt();
                if (delay <= -1)
                    delay = ExtendedSignalsConfig.SERVER.signalPassedStateChangeDelay.getAsInt();

                extendedSignals$backDelayedOnCrossedTriggering.add(
                        new DelayedSignalCrossTrigger(delay, front, signalBoundary)
                );
            }

            return original.test(distance, couple);
        };
    }

    @Inject(method = "occupy", at = @At("HEAD"))
    public void extendedSignals$removeReservationOnOccupy(UUID groupId, UUID boundaryId, CallbackInfoReturnable<Boolean> cir) {
        InterlockingManager.clearReservationForTrain((Train) (Object) this, groupId);
    }

    @Inject(method = "tick", at = @At("RETURN"))
    public void extendedSignals$returnTick(Level level, CallbackInfo ci) {
        extendedSignals$processFrontDelayedCrossCallbacks();
        extendedSignals$processBackDelayedCrossCallbacks();
        extendedSignals$speedTracker.change(speed);
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/trains/entity/Navigation;tick(Lnet/minecraft/world/level/Level;)V", shift = At.Shift.AFTER))
    public void extendedSignals$advancedSignalScoutTick(Level level, CallbackInfo ci) {
        extendedSignals$advancedSignalScout.tick(level);
    }


    @Unique
    private void extendedSignals$processFrontDelayedCrossCallbacks() {
        Iterator<DelayedSignalCrossTrigger> it = extendedSignals$frontDelayedOnCrossedTriggering.iterator();
        while (it.hasNext()) {
            DelayedSignalCrossTrigger delayedSignalCrossTrigger = it.next();
            if (delayedSignalCrossTrigger.getRemainingDelayTicks() <= 0) {
                SignalStateNode signalState = delayedSignalCrossTrigger.getSignalBoundary() instanceof ISignal
                        ? ExtendedSignals.serverNetworkCache().getSignalState(((TrackEdgePoint) delayedSignalCrossTrigger.getSignalBoundary()).getId(), delayedSignalCrossTrigger.isPrimary())
                        : null;

                delayedSignalCrossTrigger.getSignalBoundary()
                        .onSignalCrossedFrontDelayed(
                                delayedSignalCrossTrigger.isPrimary(), signalState,
                                this
                        );
                it.remove();
                continue;
            }

            delayedSignalCrossTrigger.setRemainingDelayTicks(
                    delayedSignalCrossTrigger.getRemainingDelayTicks() - 1
            );
        }
    }


    @Unique
    private void extendedSignals$processBackDelayedCrossCallbacks() {
        Iterator<DelayedSignalCrossTrigger> it = extendedSignals$backDelayedOnCrossedTriggering.iterator();
        while (it.hasNext()) {
            DelayedSignalCrossTrigger delayedSignalCrossTrigger = it.next();
            if (delayedSignalCrossTrigger.getRemainingDelayTicks() <= 0) {
                SignalStateNode signalState = delayedSignalCrossTrigger.getSignalBoundary() instanceof ISignal
                        ? ExtendedSignals.serverNetworkCache().getSignalState(((TrackEdgePoint) delayedSignalCrossTrigger.getSignalBoundary()).getId(), delayedSignalCrossTrigger.isPrimary())
                        : null;

                delayedSignalCrossTrigger.getSignalBoundary()
                        .onSignalCrossedLate(
                                delayedSignalCrossTrigger.isPrimary(), signalState,
                                this
                        );
                it.remove();
                continue;
            }

            delayedSignalCrossTrigger.setRemainingDelayTicks(
                    delayedSignalCrossTrigger.getRemainingDelayTicks() - 1
            );
        }
    }

    @ModifyReturnValue(method = "write", at = @At("RETURN"))
    public CompoundTag extendedSignals$write(CompoundTag original) {
        CompoundTag signalScoutTag = new CompoundTag();
        extendedSignals$advancedSignalScout.toNBT(signalScoutTag);
        original.put("signal_scout", signalScoutTag);
        return original;
    }

    @ModifyReturnValue(method = "read", at = @At("RETURN"))
    private static Train extendedSignals$read(Train original, @Local(name = "tag") CompoundTag tag) {
        ((ITrain) original).signalScout().fromNBT(tag.getCompound("signal_scout"));
        return original;
    }

    /**
     * @return
     */
    @Override
    public boolean extendedSignals$doorForcedClosed() {
        return extendedSignals$doorOpen;
    }

    /**
     * @param closed
     */
    @Override
    public void extendedSignals$setDoorForcedClosed(boolean closed) {
        this.extendedSignals$doorOpen = closed;
    }

    /**
     *
     * @return
     */
    @Override
    public SignalScout signalScout() {
        return extendedSignals$advancedSignalScout;
    }

    /**
     * @return
     */
    @Override
    public boolean isManual() {
        return runtime.getSchedule() == null || runtime.paused;
    }

    /**
     * @return
     */
    @Override
    public UUID trainUUID() {
        return ((Train) (Object) this).id;
    }

    /**
     * @return
     */
    @Override
    public String name() {
        return ((Train) (Object) this).name.getString();
    }

    /**
     * @return
     */
    @Override
    public int carriageCount() {
        return carriages.size();
    }

    /**
     * @return
     */
    @Override
    public double speed() {
        return speed;
    }

    /**
     * @param speed
     */
    @Override
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * @return
     */
    @Override
    public double throttle() {
        return this.throttle;
    }

    /**
     * @param throttle
     * @return
     */
    @Override
    public void setThrottle(double throttle) {
        this.throttle = throttle;
    }

    /**
     * @return
     */
    @Override
    public INavigation navigation() {
        return (INavigation) navigation;
    }


    /**
     * @return
     */
    @Override
    public TrackGraph graph() {
        return graph;
    }

    /**
     * @return
     */
    @Override
    public TravellingPoint leadingPoint() {
        return speed > 0
                ? ((Train) (Object) this).carriages.getFirst().getLeadingPoint()
                : ((Train) (Object) this).carriages.getLast().getTrailingPoint();
    }

    /**
     * @return
     */
    @Override
    public Collection<ITrackEdgePointReference> passedEdgePoints() {
        return extendedSignals$passedEdgePoints.stream().map(ITrackEdgePointReference.class::cast).toList();
    }

    /**
     * @return
     */
    @Override
    public Map<String, ISpeedCondition> passedSpeedConditions() {
        return extendedSignals$passedSpeedConditions;
    }

    /**
     * @return
     */
    @Override
    public double topSpeed() {
        return maxSpeed();
    }
}

