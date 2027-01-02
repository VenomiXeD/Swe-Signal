package venomized.mods.extendedsignals.core.network.packets;

import net.minecraft.core.UUIDUtil;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;

import java.util.Locale;
import java.util.UUID;

public record ClientBoundSyncSignalStatePacket(UUID uuid, boolean side,
                                               SignalStateNode signalStateNode) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<ClientBoundSyncSignalStatePacket> TYPE = new CustomPacketPayload.Type<>(
            ExtendedSignals.res(ClientBoundSyncSignalStatePacket.class.getSimpleName().toLowerCase(Locale.ROOT)));

    public static final StreamCodec<FriendlyByteBuf, ClientBoundSyncSignalStatePacket> STREAM_CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC,
            ClientBoundSyncSignalStatePacket::uuid,
            ByteBufCodecs.BOOL,
            ClientBoundSyncSignalStatePacket::side,
            SignalStateNode.STREAM_CODEC,
            ClientBoundSyncSignalStatePacket::signalStateNode,
            ClientBoundSyncSignalStatePacket::new
    );

    /**
     * @return
     */
    @Override
    public @NotNull Type<ClientBoundSyncSignalStatePacket> type() {
        return TYPE;
    }

    public void handle(IPayloadContext iPayloadContext) {
        // ExtendedSignals.LOGGER
        //         .info("new signal state update: {}, {}", uuid(), NbtUtils.prettyPrint(this.signalStateNode().toNBT()));
        ExtendedSignals.clientNetworkCache().updateState(
                uuid(),
                side(),
                signalStateNode()
        );
    }
}
