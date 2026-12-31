package venomized.mods.extendedsignals.core.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.Create;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.entity.TravellingPoint;
import com.simibubi.create.content.trains.graph.DimensionPalette;
import com.simibubi.create.content.trains.graph.TrackEdge;
import com.simibubi.create.content.trains.graph.TrackGraph;
import com.simibubi.create.content.trains.graph.TrackNode;
import com.simibubi.create.content.trains.signal.SignalBlockEntity;
import com.simibubi.create.content.trains.signal.SignalBoundary;
import com.simibubi.create.content.trains.signal.SignalEdgeGroup;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import net.createmod.catnip.data.Couple;
import net.createmod.catnip.data.Iterate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.ExtendedSignalsConfig;
import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;
import venomized.mods.extendedsignals.core.trains.tracks.ISignalStateEvaluator;
import venomized.mods.extendedsignals.core.trains.tracks.InterlockingManager;
import venomized.mods.extendedsignals.core.trains.tracks.points.ISignal;
import venomized.mods.extendedsignals.core.trains.tracks.points.ITrainSpeedModifier;
import venomized.mods.extendedsignals.core.network.packets.edgepoints.DualBoundSyncISignalEdgePointExtraData;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.core.util.TrainHelp;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Debug(export = true, print = true)
@Mixin(value = SignalBoundary.class, remap = false)
public abstract class MixinSignalBoundary extends TrackEdgePoint implements ISignal, ISignalStateEvaluator, ITrainSpeedModifier {
    /**
     * @return
     */
    @Override
    public Component getName() {
        return Component.translatable("train_map.extended_signals.edgepoint.create_signal.name");
    }

    @Unique
    private boolean extendedSignals$biDirectionalSingleTrackSignal;
    @Unique
    private boolean extendedSignals$trafficFlowDirection;

    @Unique
    private Couple<Double> extendedSignals$waitingDistance;


    @Unique
    private Couple<String> extendedSignals$signalLabelIdentifier;
    @Unique
    private Couple<SignalStateNode> extendedSignals$blockSignalState;
    @Unique
    private Couple<UUID> extendedSignals$nextSignalBoundaryEdgePointId;
    @Unique
    private Couple<Boolean> extendedSignals$nextSignalBoundaryEdgePointFront;
    @Unique
    private Couple<Boolean> extendedSignals$hasScoutedNextSignalEdgePoint;
    // @Unique
    // private Couple<SignalBlockEntity.SignalState> extendedSignals$previousCachedState;
    @Unique
    private Couple<Boolean> extendedSignals$frontPassed;
    @Unique
    private Couple<Integer> extendedSignals$reversionDelay;
    /**
     * Prevents the signal from setting itself to stop when in block mode and flickering between proceed and stop
     * due to train pinging the signal meanwhile the block signal logic reads it at stop
     */
    @Unique
    private Couple<Integer> extendedSignals$ticksUntilFallbackAutoBlockMode;
    @Unique
    private Couple<Boolean> extendedSignals$blockSignalMarkedProceed;
    @Shadow
    public Couple<UUID> groups;
    @Unique
    private Couple<Boolean> extendedSignals$isMainSignal;
    @Unique
    private Couple<Boolean> extendedSignals$clientFacingDirections;
    @Unique
    private Couple<Boolean> extendedSignals$blockSignalModeEnabled;

    @Shadow
    public abstract boolean isForcedRed(boolean primary);

    @Shadow
    public Couple<Map<BlockPos, Boolean>> blockEntities;

    @Shadow
    public abstract boolean canNavigateVia(TrackNode side);

    @Shadow
    public Couple<SignalBlockEntity.SignalState> cachedStates;

    @Shadow
    public Couple<Boolean> sidesToUpdate;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void extendedSignals$Ctor(CallbackInfo ci) {
        extendedSignals$isMainSignal = Couple.create(() -> false);
        extendedSignals$clientFacingDirections = Couple.create(() -> false);

        extendedSignals$hasScoutedNextSignalEdgePoint = Couple.create(() -> false);
        extendedSignals$nextSignalBoundaryEdgePointId = Couple.create(() -> null);
        extendedSignals$nextSignalBoundaryEdgePointFront = Couple.create(() -> false);
        extendedSignals$frontPassed = Couple.create(() -> false);
        extendedSignals$blockSignalMarkedProceed = Couple.create(() -> false);
        // extendedSignals$previousCachedState = Couple.create(() -> SignalBlockEntity.SignalState.INVALID);
        extendedSignals$blockSignalState = Couple.create(SignalStateNode::EMPTY);
        extendedSignals$blockSignalModeEnabled = Couple.create(() -> false);
        // extendedSignals$stateRemapperIDs = Couple.create(SignalStateRemapper.NONE.getId(), SignalStateRemapper.NONE.getId());
        extendedSignals$signalLabelIdentifier = Couple.create(String::new);
        extendedSignals$ticksUntilFallbackAutoBlockMode = Couple.create(() -> 0);
        extendedSignals$reversionDelay = Couple.create(() -> 0);
        extendedSignals$waitingDistance = Couple.create(() -> 0d);
    }

    /**
     * @param direction
     * @return
     */
    @Override
    public boolean aligned(boolean direction) {
        //return extendedSignals$clientFacingDirections.get(primary);
        return true;
    }


    /**
     * @param upcomingSignal
     * @return
     */
    @Override
    public SignalStateNode evaluateSignalState(boolean direction, SignalStateNode upcomingSignal, ITrain train) {
        if (extendedSignals$blockSignalModeEnabled.get(direction) && extendedSignals$ticksUntilFallbackAutoBlockMode.get(direction) <= 0) {
            return extendedSignals$blockSignalState.get(direction);
        }
        SignalEdgeGroup entering = Create.RAILWAYS.signalEdgeGroups.get(groups.get(direction));
        if (isForcedRed(direction))
            return ExtendedSignals.serverNetworkCache().getSignalState(id, direction).setJourneyPermitted(false);
        if (InterlockingManager.trainOwnsGroupIntersecting(train, entering) == InterlockingManager.ReservationResult.CONFLICT)
            return ExtendedSignals.serverNetworkCache().getSignalState(id, direction).setJourneyPermitted(false);

        return ExtendedSignals.serverNetworkCache().getSignalState(id, direction).setJourneyPermitted(true);
    }

    @Inject(method = "write(Lnet/minecraft/network/FriendlyByteBuf;Lcom/simibubi/create/content/trains/graph/DimensionPalette;)V", at = @At("TAIL"))
    public void extendedSignals$networkWrite(FriendlyByteBuf buffer, DimensionPalette dimensions, CallbackInfo ci) {
        for (int i = 1; i <= 2; i++) {
            buffer.writeBoolean(extendedSignals$isMainSignal.get(i == 1));
            buffer.writeBoolean(extendedSignals$blockSignalModeEnabled.get(i == 1));
            buffer.writeBoolean(blockEntities.get(i == 1).isEmpty());
            buffer.writeInt(extendedSignals$reversionDelay.get(i == 1));
            buffer.writeDouble(extendedSignals$waitingDistance.get(i == 1));
            buffer.writeUtf(extendedSignals$signalLabelIdentifier.get(i == 1));
        }
    }

    @Inject(method = "read(Lnet/minecraft/network/FriendlyByteBuf;Lcom/simibubi/create/content/trains/graph/DimensionPalette;)V", at = @At("TAIL"))
    public void extendedSignals$networkRead(FriendlyByteBuf buffer, DimensionPalette dimensions, CallbackInfo ci) {
        for (int i = 1; i <= 2; i++) {
            extendedSignals$isMainSignal.set(i == 1, buffer.readBoolean());
            extendedSignals$blockSignalModeEnabled.set(i == 1, buffer.readBoolean());
            extendedSignals$clientFacingDirections.set(i == 1, buffer.readBoolean());
            extendedSignals$reversionDelay.set(i == 1, buffer.readInt());
            extendedSignals$waitingDistance.set(i == 1, buffer.readDouble());
            extendedSignals$signalLabelIdentifier.set(i == 1, buffer.readUtf());
        }
    }


    @Inject(method = "read(Lnet/minecraft/nbt/CompoundTag;Lnet/minecraft/core/HolderLookup$Provider;ZLcom/simibubi/create/content/trains/graph/DimensionPalette;)V",
            at = @At(
                    value = "HEAD"
            )
    )
    public void extendedSignals$read(CompoundTag nbt, HolderLookup.Provider registries, boolean migration, DimensionPalette dimensions, CallbackInfo ci) {
        for (boolean side : Iterate.trueAndFalse) {
            // TODO: Remove this NBT Migration data in the future
            if (nbt.contains("chaining" + (side ? "0" : "1"))) {
                extendedSignals$isMainSignal.set(
                        side, !nbt.getBoolean("chaining" + (side ? "0" : "1"))
                );
            } else {
                extendedSignals$isMainSignal.set(
                        side, nbt.getBoolean("main_signal_capable" + (side ? "0" : "1"))
                );
            }

            if (nbt.contains("next_signal_id" + (side ? "0" : "1")))
                extendedSignals$nextSignalBoundaryEdgePointId.set(side, nbt.getUUID("next_signal_id" + (side ? "0" : "1")));
            extendedSignals$nextSignalBoundaryEdgePointFront.set(side, nbt.getBoolean("next_signal_front" + (side ? "0" : "1")));
            extendedSignals$blockSignalModeEnabled.set(side, nbt.getBoolean("block_signal_mode" + (side ? "0" : "1")));
            extendedSignals$signalLabelIdentifier.set(side, nbt.getString("signal_label" + (side ? "0" : "1")));
            extendedSignals$reversionDelay.set(side, nbt.contains("reversion_delay" + (side ? "0" : "1")) ? nbt.getInt("reversion_delay" + (side ? "0" : "1")) : -1);
            extendedSignals$waitingDistance.set(side, nbt.contains("waiting_distance" + (side ? "0" : "1")) ? nbt.getDouble("waiting_distance" + (side ? "0" : "1")) : -1);
        }
    }

    @Inject(method = "write(Lnet/minecraft/nbt/CompoundTag;Lnet/minecraft/core/HolderLookup$Provider;Lcom/simibubi/create/content/trains/graph/DimensionPalette;)V", at = @At("HEAD"))
    public void extendedSignals$write(CompoundTag nbt, HolderLookup.Provider registries, DimensionPalette dimensions, CallbackInfo ci) {
        for (boolean side : Iterate.trueAndFalse) {
            nbt.putBoolean("main_signal_capable" + (side ? "0" : "1"), extendedSignals$isMainSignal.get(side));

            UUID next = extendedSignals$nextSignalBoundaryEdgePointId.get(side);
            if (next != null)
                nbt.putUUID("next_signal_id" + (side ? "0" : "1"), next);
            nbt.putBoolean("next_signal_front" + (side ? "0" : "1"), extendedSignals$nextSignalBoundaryEdgePointFront.get(side));

            nbt.putBoolean("block_signal_mode" + (side ? "0" : "1"), extendedSignals$blockSignalModeEnabled.get(side));
            nbt.putString("signal_label" + (side ? "0" : "1"), extendedSignals$signalLabelIdentifier.get(side));
            nbt.putInt("reversion_delay" + (side ? "0" : "1"), extendedSignals$reversionDelay.get(side));
            nbt.putDouble("waiting_distance" + (side ? "0" : "1"), extendedSignals$waitingDistance.get(side));
        }
    }

    @Unique
    private void extendedSignals$scoutForNextSignal(TrackGraph graph, boolean front) {
        if (graph == null)
            return;
        if (extendedSignals$hasScoutedNextSignalEdgePoint.get(front) && !sidesToUpdate.get(front))
            return;

        Couple<TrackNode> nodes = edgeLocation.map(
                graph::locateNode
        );
        TrackEdge connection = graph.getConnection(nodes);
        TravellingPoint nextBlockSignalScout = new TravellingPoint(
                nodes.getFirst(),
                nodes.getSecond(),
                connection,
                position,
                false
        );

        nextBlockSignalScout.travel(
                graph,
                ExtendedSignalsConfig.SERVER.defaultScanDistance.getAsDouble(),
                nextBlockSignalScout.steer(
                        TravellingPoint.SteerDirection.NONE,
                        new Vec3(0, 1, 0)
                ),
                (distance, detected) -> {
                    if (detected.getFirst() instanceof SignalBoundary signalBoundary && detected.getFirst() instanceof ISignal signalPoint) {
                        if ((Object) this == signalBoundary) //Ignore self if we... Scouted self?
                            return false;

                        if (!signalPoint.isMainSignal(front))
                            return false;

                        extendedSignals$nextSignalBoundaryEdgePointId.set(front, signalBoundary.getId());
                        extendedSignals$nextSignalBoundaryEdgePointFront.set(front,
                                signalBoundary.isPrimary(detected.getSecond().getSecond())
                        );
                        extendedSignals$hasScoutedNextSignalEdgePoint.set(front, true);
                        return true;
                    }
                    return false;
                }
        );
    }

    /**
     * @return
     */
    @Override
    public boolean isMainSignal(boolean front) {
        return extendedSignals$isMainSignal.get(front);
    }

    /**
     * @param level
     * @param front
     * @param mainSignal
     */
    @Override
    public void setMainSignal(LevelAccessor level, boolean front, boolean mainSignal) {
        extendedSignals$isMainSignal.set(front, mainSignal);
        extendedSignals$resyncExtraData(level, front);
    }

    /**
     * @param level
     * @param front
     * @param blockSignalMode
     */
    @Override
    public void setBlockSignalMode(LevelAccessor level, boolean front, boolean blockSignalMode) {
        if (!blockSignalMode)
            ExtendedSignals.sidedNetwork(level).modifyState(id, front, SignalStateNode::toStop);

        extendedSignals$blockSignalModeEnabled.set(front, blockSignalMode);
        sidesToUpdate.set(front, true);

        extendedSignals$resyncExtraData(level, front);
    }

    /**
     * @param front
     * @return
     */
    @Override
    public boolean isBlockSignalMode(boolean front) {
        return extendedSignals$blockSignalModeEnabled.get(front);
    }

    /**
     * @param front
     * @return
     */
    @Override
    public String signalLabel(boolean front) {
        return extendedSignals$signalLabelIdentifier.get(front);
    }

    /**
     * @param level
     * @param front
     * @param signalLabel
     */
    @Override
    public void setSignalLabel(LevelAccessor level, boolean front, String signalLabel) {
        extendedSignals$signalLabelIdentifier.set(front, signalLabel.strip());
        extendedSignals$resyncExtraData(level, front);
    }

    /**
     * @param front
     * @return
     */
    @Override
    public int reversionDelay(boolean front) {
        return Math.max(extendedSignals$reversionDelay.get(front), -1);
    }

    /**
     * @param level
     * @param front
     * @param reversionDelay
     */
    @Override
    public void setReversionDelay(LevelAccessor level, boolean front, int reversionDelay) {
        extendedSignals$reversionDelay.set(front, reversionDelay);

        extendedSignals$resyncExtraData(level, front);
    }

    /**
     * @param front
     * @return
     */
    @Override
    public double waitingDistance(boolean front) {
        return extendedSignals$waitingDistance.get(front);
    }

    /**
     * @param level
     * @param front
     * @param distance
     */
    @Override
    public void setWaitingDistance(LevelAccessor level, boolean front, double distance) {
        extendedSignals$waitingDistance.set(front, distance);

        extendedSignals$resyncExtraData(level, front);
    }

    @Unique
    private void extendedSignals$resyncExtraData(LevelAccessor level, boolean front) {
        if (level.isClientSide())
            return;

        PacketDistributor.sendToAllPlayers(
                new DualBoundSyncISignalEdgePointExtraData(
                        getType().getId(), getId(), front,
                        isMainSignal(front), isBlockSignalMode(front), reversionDelay(front), signalLabel(front), waitingDistance(front)
                )
        );
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/createmod/catnip/data/Couple;get(Z)Ljava/lang/Object;", ordinal = 0))
    public void extendedSignals$tick(CallbackInfo ci, @Local(name = "graph") TrackGraph graph, @Local(name = "front") boolean front) {
        if (!isBlockSignalMode(front)) {
            return;
        }
        if (!isMainSignal(front)) {
            return;
        }

        if (!sidesToUpdate.get(front)) {
            if (extendedSignals$frontPassed.get(front)) {
                return;
            }
            if (extendedSignals$blockSignalMarkedProceed.get(front))
                return;
        }
        extendedSignals$ticksUntilFallbackAutoBlockMode.set(
                front,
                Math.max(extendedSignals$ticksUntilFallbackAutoBlockMode.get(front) - 1, 0)
        );

        extendedSignals$scoutForNextSignal(graph, front);

        final UUID nextPoint = extendedSignals$nextSignalBoundaryEdgePointId.get(front);
        final boolean nextFront = extendedSignals$nextSignalBoundaryEdgePointFront.get(front);

        boolean proceed = cachedStates.get(front) != SignalBlockEntity.SignalState.RED;
        // cachedStates.get(front)== SignalBlockEntity.SignalState.GREEN
        extendedSignals$blockSignalState.set(front, ExtendedSignals.serverNetworkCache().prepareModification(this.id, front)
                .setJourneyPermitted(proceed)
                .setNextState(new SignalStateNode(nextPoint, nextFront)));
        ExtendedSignals.serverNetworkCache().synchronize(extendedSignals$blockSignalState.get(front));
        if (proceed)
            extendedSignals$blockSignalMarkedProceed.set(front, true);
    }

    /**
     * @param direction
     * @param signalState
     * @param train
     */
    @Override
    public void onSignalCrossedImmediate(boolean direction, SignalStateNode signalState, ITrain train) {
        for (boolean side : Iterate.trueAndFalse)
            extendedSignals$blockSignalMarkedProceed.set(side, false);
        extendedSignals$frontPassed.set(direction, true);
        ISignal.super.onSignalCrossedImmediate(direction, signalState, train);
    }

    /**
     * @param direction
     * @param signalState
     * @param train
     */
    @Override
    public void onSignalCrossedLate(boolean direction, SignalStateNode signalState, ITrain train) {
        extendedSignals$frontPassed.set(direction, false);
        ISignal.super.onSignalCrossedLate(direction, signalState, train);
    }

    /**
     * @param direction
     * @param newState
     * @param train
     * @param distance
     */
    @Override
    public void onSignalScout(boolean direction, SignalStateNode newState, ITrain train, double distance) {
        extendedSignals$ticksUntilFallbackAutoBlockMode.set(direction, 20);
        ISignal.super.onSignalScout(direction, newState, train, distance);
    }

    /**
     * @param front
     * @param points
     * @param train
     */
    @Override
    public void applySpeedForTrain(boolean front, List<ITrackEdgePointReference> points, Train train) {
        if (isMainSignal(front))
            TrainHelp.updateSpeed(train, currentSignalState(front).getMaxProceedSpeed());
    }


}
