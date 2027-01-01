package venomized.mods.extendedsignals.core.network.packets.edgepoints;

import com.simibubi.create.Create;
import com.simibubi.create.content.trains.graph.EdgePointType;
import com.simibubi.create.content.trains.graph.TrackGraph;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.trains.tracks.points.ITrackEdgePoint;

import java.util.UUID;

public class DualBoundResyncEdgePointData<T extends TrackEdgePoint & ITrackEdgePoint> implements CustomPacketPayload {
    private final UUID pointUUID;
    private final ResourceLocation pointTypeId;

    private final CompoundTag syncTag;

    public static final Type<DualBoundResyncEdgePointData<?>> TYPE = new Type<>(ExtendedSignals.res("clientbound_resync_edgepoint_data"));

    public static final StreamCodec<RegistryFriendlyByteBuf, DualBoundResyncEdgePointData<?>> STREAM_CODEC = StreamCodec.of(
            DualBoundResyncEdgePointData::encode,
            DualBoundResyncEdgePointData::decode
    );

    private static void encode(RegistryFriendlyByteBuf registryFriendlyByteBuf, DualBoundResyncEdgePointData<?> clientBoundReSyncEdgePointData) {
        registryFriendlyByteBuf.writeUUID(clientBoundReSyncEdgePointData.pointUUID);
        registryFriendlyByteBuf.writeResourceLocation(clientBoundReSyncEdgePointData.pointTypeId);
        registryFriendlyByteBuf.writeNbt(clientBoundReSyncEdgePointData.syncTag);
    }

    private static DualBoundResyncEdgePointData<?> decode(RegistryFriendlyByteBuf registryFriendlyByteBuf) {
        return new DualBoundResyncEdgePointData<>(
                registryFriendlyByteBuf.readUUID(),
                registryFriendlyByteBuf.readResourceLocation(),
                registryFriendlyByteBuf.readNbt()
        );
    }

    private DualBoundResyncEdgePointData(UUID pointUUID, ResourceLocation pointTypeId, CompoundTag syncTag) {
        this.pointUUID = pointUUID;
        this.pointTypeId = pointTypeId;
        this.syncTag = syncTag;
    }

    public DualBoundResyncEdgePointData(T trackEdgePoint) {
        pointUUID = trackEdgePoint.getId();
        pointTypeId = trackEdgePoint.getType().getId();

        syncTag = new CompoundTag();
        trackEdgePoint.writeRuntimeSyncData(syncTag);
    }

    /**
     * @return
     */
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void handle(IPayloadContext ctx) {
        for (TrackGraph g : Create.RAILWAYS.sided(ctx.player().level()).trackNetworks.values()) {
            TrackEdgePoint p = g.getPoint(EdgePointType.TYPES.get(this.pointTypeId), this.pointUUID);
            if (p == null) {
                continue;
            }

            ((ITrackEdgePoint) p).readRuntimeSyncData(syncTag);
            break;
        }

        if (ctx.flow() == PacketFlow.SERVERBOUND) {
            PacketDistributor.sendToAllPlayers(this);
        }
    }
}
