package venomized.mods.extendedsignals.core.network.packets;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.item.IScrollableItem;

import java.util.Locale;

/**
 * CLIENT -> SERVER
 * Packet for handling when client scrolled
 */
public record ServerBoundScrollItemPacket(boolean up) implements CustomPacketPayload {
    public static final Type<ServerBoundScrollItemPacket> TYPE =
            new Type<>(ExtendedSignals.res(ServerBoundScrollItemPacket.class.getSimpleName().toLowerCase(Locale.ROOT)));
    public static final StreamCodec<FriendlyByteBuf, ServerBoundScrollItemPacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            ServerBoundScrollItemPacket::up,
            ServerBoundScrollItemPacket::new
    );

    /**
     * @return
     */
    @Override
    public @NotNull Type<ServerBoundScrollItemPacket> type() {
        return TYPE;
    }

    public void handle(IPayloadContext iPayloadContext) {
        iPayloadContext.enqueueWork(() -> {
            Item item = iPayloadContext.player().getItemInHand(InteractionHand.MAIN_HAND).getItem();
            if (item instanceof IScrollableItem) {
                ((IScrollableItem) item).onItemScroll(iPayloadContext.player(), iPayloadContext.player().getItemInHand(InteractionHand.MAIN_HAND), up());
            }
        });
    }
}
