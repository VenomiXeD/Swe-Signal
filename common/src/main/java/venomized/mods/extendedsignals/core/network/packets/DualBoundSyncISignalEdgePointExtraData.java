package venomized.mods.extendedsignals.core.network.packets;

import com.simibubi.create.Create;
import com.simibubi.create.content.trains.graph.EdgePointType;
import com.simibubi.create.content.trains.graph.TrackGraph;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.create.tracks.points.ISignal;

import java.util.Locale;
import java.util.UUID;

// ugly packet but it works
public record DualBoundSyncISignalEdgePointExtraData(ResourceLocation edgePointTypeId, UUID point, boolean front,
                                                     boolean mainSignal, boolean blockSignal,
                                                     String signalLabel) implements CustomPacketPayload {
    public static final Type<DualBoundSyncISignalEdgePointExtraData> TYPE = new Type<>(ExtendedSignals.res(DualBoundSyncISignalEdgePointExtraData.class.getSimpleName().toLowerCase(Locale.ROOT)));

    public static StreamCodec<FriendlyByteBuf, DualBoundSyncISignalEdgePointExtraData> CODEC = StreamCodec.composite(
            ResourceLocation.STREAM_CODEC,
            DualBoundSyncISignalEdgePointExtraData::edgePointTypeId,
            UUIDUtil.STREAM_CODEC,
            DualBoundSyncISignalEdgePointExtraData::point,
            ByteBufCodecs.BOOL,
            DualBoundSyncISignalEdgePointExtraData::front,
            ByteBufCodecs.BOOL,
            DualBoundSyncISignalEdgePointExtraData::mainSignal,
            ByteBufCodecs.BOOL,
            DualBoundSyncISignalEdgePointExtraData::blockSignal,
            ByteBufCodecs.STRING_UTF8,
            DualBoundSyncISignalEdgePointExtraData::signalLabel,
            DualBoundSyncISignalEdgePointExtraData::new
    );

    /**
     * @return
     */
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void handle(final IPayloadContext context) {
        Level level = context.player().level();

        for (TrackGraph trackGraph : Create.RAILWAYS.sided(level).trackNetworks.values()) {
            if (trackGraph.getPoint(EdgePointType.TYPES.get(edgePointTypeId), point) instanceof ISignal signalPoint) {
                signalPoint.setMainSignal(level, front, mainSignal);
                signalPoint.setBlockSignalMode(level, front, blockSignal);
                signalPoint.setSignalLabel(level, front, signalLabel);
                return;
            }
        }
    }
}
