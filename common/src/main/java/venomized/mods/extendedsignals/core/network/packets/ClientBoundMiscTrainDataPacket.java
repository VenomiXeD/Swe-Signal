package venomized.mods.extendedsignals.core.network.packets;

import net.minecraft.core.UUIDUtil;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.client.MiscTrainDataClientSync;
import venomized.mods.extendedsignals.core.trains.SignalPolicy;

import java.util.Locale;
import java.util.UUID;

public record ClientBoundMiscTrainDataPacket(UUID trainID, double trainSpeed,
                                             double acceleration,
                                             SignalPolicy signalPolicy) implements CustomPacketPayload {
    public static Type<ClientBoundMiscTrainDataPacket> TYPE = new Type<>(ExtendedSignals.res(ClientBoundMiscTrainDataPacket.class.getSimpleName().toLowerCase(Locale.ROOT)));

    public static final StreamCodec<FriendlyByteBuf, ClientBoundMiscTrainDataPacket> STREAM_CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC,
            ClientBoundMiscTrainDataPacket::trainID,
            ByteBufCodecs.DOUBLE,
            ClientBoundMiscTrainDataPacket::trainSpeed,
            ByteBufCodecs.DOUBLE,
            ClientBoundMiscTrainDataPacket::acceleration,
            SignalPolicy.STREAM_CODEC,
            ClientBoundMiscTrainDataPacket::signalPolicy,
            ClientBoundMiscTrainDataPacket::new
    );

    public static void broadcastTrainUpdate(ITrain trainInstance, boolean stopped) {
        if (trainInstance == null)
            return;

        PacketDistributor.sendToAllPlayers(
                new ClientBoundMiscTrainDataPacket(
                        trainInstance.trainUUID(),
                        stopped ? 0 : trainInstance.speed() * 20f,
                        stopped ? 0 : (trainInstance.trackedSpeed().fromValue() - trainInstance.trackedSpeed().toValue()) * 20f,
                        trainInstance.signalScout().getSignalPolicyMode()
                )
        );
    }

    /**
     * @return
     */
    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void handle(IPayloadContext context) {
        MiscTrainDataClientSync.updateTrainData(trainID, new MiscTrainDataClientSync.TrainData(trainSpeed, acceleration, signalPolicy));
    }
}
