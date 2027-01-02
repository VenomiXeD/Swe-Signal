package venomized.mods.extendedsignals.core.network.packets.edgepoints;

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
import venomized.mods.extendedsignals.core.trains.tracks.points.ISignal;

import java.util.Locale;
import java.util.UUID;

// ugly packet but it works
public record DualBoundSyncISignalEdgePointExtraData(ResourceLocation edgePointTypeId, UUID point, boolean front,
                                                     SignalFlags flags) implements CustomPacketPayload {
    public DualBoundSyncISignalEdgePointExtraData(ResourceLocation edgePointTypeId, UUID point, boolean front, boolean mainSignal, boolean blockSignal, int reversionDelay, String signalLabel, double waitingOffset) {
        this(edgePointTypeId, point, front, new SignalFlags(mainSignal, blockSignal, reversionDelay, signalLabel, waitingOffset));
    }

    public static final Type<DualBoundSyncISignalEdgePointExtraData> TYPE = new Type<>(ExtendedSignals.res(DualBoundSyncISignalEdgePointExtraData.class.getSimpleName().toLowerCase(Locale.ROOT)));

    public static StreamCodec<FriendlyByteBuf, DualBoundSyncISignalEdgePointExtraData> STREAM_CODEC = StreamCodec.composite(
            ResourceLocation.STREAM_CODEC,
            DualBoundSyncISignalEdgePointExtraData::edgePointTypeId,
            UUIDUtil.STREAM_CODEC,
            DualBoundSyncISignalEdgePointExtraData::point,
            ByteBufCodecs.BOOL,
            DualBoundSyncISignalEdgePointExtraData::front,
            SignalFlags.STREAM_CODEC,
            DualBoundSyncISignalEdgePointExtraData::flags,
            DualBoundSyncISignalEdgePointExtraData::new
    );

    public record SignalFlags(boolean mainSignal, boolean blockSignal, int reversionDelay,
                              String signalLabel, double waitingOffset) {

        public static StreamCodec<FriendlyByteBuf, SignalFlags> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.BOOL,
                SignalFlags::mainSignal,
                ByteBufCodecs.BOOL,
                SignalFlags::blockSignal,
                ByteBufCodecs.INT,
                SignalFlags::reversionDelay,
                ByteBufCodecs.STRING_UTF8,
                SignalFlags::signalLabel,
                ByteBufCodecs.DOUBLE,
                SignalFlags::waitingOffset,
                SignalFlags::new
        );
    }

    /**
     * @return
     */
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void handle(final IPayloadContext context) {
        Level level = context.player().level();

        SignalFlags flags = this.flags();
        for (TrackGraph trackGraph : Create.RAILWAYS.sided(level).trackNetworks.values()) {
            if (trackGraph.getPoint(EdgePointType.TYPES.get(edgePointTypeId), point) instanceof ISignal signalPoint) {
                signalPoint.setMainSignal(level, front, flags.mainSignal());
                signalPoint.setBlockSignalMode(level, front, flags.blockSignal());
                signalPoint.setReversionDelay(level, front, flags.reversionDelay());
                signalPoint.setSignalLabel(level, front, flags.signalLabel());
                signalPoint.setWaitingDistance(level, front, flags.waitingOffset());
                return;
            }
        }
    }
}
