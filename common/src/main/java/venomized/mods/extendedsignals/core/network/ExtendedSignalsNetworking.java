package venomized.mods.extendedsignals.core.network;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import venomized.mods.extendedsignals.core.network.packets.*;
import venomized.mods.extendedsignals.core.network.packets.edgepoints.DualBoundResyncEdgePointData;
import venomized.mods.extendedsignals.core.network.packets.edgepoints.DualBoundSyncISignalEdgePointExtraData;

public class ExtendedSignalsNetworking {
    private static final String NET_VERSION = "3.3";
    public static PayloadRegistrar CHANNEL;

    public static void init() {
        // CHANNEL.registerMessage(MSG_ID++,
        //         ServerBoundScrollItemPacket.class,
        //         ServerBoundScrollItemPacket::encode,
        //         ServerBoundScrollItemPacket::decode,
        //         ServerBoundScrollItemPacket::handle
        // );
//
        // CHANNEL.registerMessage(MSG_ID++,
        //         UpdateATCEventPacket.class,
        //         UpdateATCEventPacket::encode,
        //         UpdateATCEventPacket::decode,
        //         UpdateATCEventPacket::handle
        // );
//
        // CHANNEL.registerMessage(MSG_ID++,
        //         ClientBoundSyncSignalStatesPacket.class,
        //         ClientBoundSyncSignalStatesPacket::encode,
        //         ClientBoundSyncSignalStatesPacket::decode,
        //         ClientBoundSyncSignalStatesPacket::handle
        // );
//
        // CHANNEL.registerMessage(MSG_ID++,
        //         ClientBoundSyncSignalStatePacket.class,
        //         ClientBoundSyncSignalStatePacket::encode,
        //         ClientBoundSyncSignalStatePacket::decode,
        //         ClientBoundSyncSignalStatePacket::handle
        // );
//
        // CHANNEL.registerMessage(MSG_ID++,
        //         ServerBoundRequestShuntPacket.class,
        //         ServerBoundRequestShuntPacket::encode,
        //         ServerBoundRequestShuntPacket::decode,
        //         ServerBoundRequestShuntPacket::handle
        // );
//
        // CHANNEL.registerMessage(MSG_ID++,
        //         ServerBoundTranslateBlockPacket.class,
        //         ServerBoundTranslateBlockPacket::encode,
        //         ServerBoundTranslateBlockPacket::decode,
        //         ServerBoundTranslateBlockPacket::handle
        // );
//
        // CHANNEL.registerMessage(MSG_ID++,
        //         ServerBoundModelConfigurePacket.class,
        //         ServerBoundModelConfigurePacket::encode,
        //         ServerBoundModelConfigurePacket::decode,
        //         ServerBoundModelConfigurePacket::handle
        // );
    }

    @SubscribeEvent
    public static void registerNetworking(final RegisterPayloadHandlersEvent event) {
        CHANNEL = event.registrar(NET_VERSION);
        registerClientBoundPackets();
        registerServerBoundPackets();
        registerDualBoundPackets();
    }

    private static void registerServerBoundPackets() {
        CHANNEL.playToServer(
                ServerBoundScrollItemPacket.TYPE,
                ServerBoundScrollItemPacket.STREAM_CODEC,
                ServerBoundScrollItemPacket::handle
        );

        CHANNEL.playToServer(
                ServerBoundTranslateBlockPacket.TYPE,
                ServerBoundTranslateBlockPacket.STREAM_CODEC,
                ServerBoundTranslateBlockPacket::handle
        );

        CHANNEL.playToServer(
                ServerBoundRequestShuntPacket.TYPE,
                ServerBoundRequestShuntPacket.STREAM_CODEC,
                ServerBoundRequestShuntPacket::handle
        );

        CHANNEL.playToServer(
                ServerBoundModelConfigurePacket.TYPE,
                ServerBoundModelConfigurePacket.STREAM_CODEC,
                ServerBoundModelConfigurePacket::handle
        );

        CHANNEL.playToServer(
                ServerBoundConfigureRuleProgramPacket.TYPE,
                ServerBoundConfigureRuleProgramPacket.STREAM_CODEC,
                ServerBoundConfigureRuleProgramPacket::handle
        );
    }

    private static void registerClientBoundPackets() {
        CHANNEL.playToClient(
                ClientBoundATCEventPacket.TYPE,
                ClientBoundATCEventPacket.STREAM_CODEC,
                ClientBoundATCEventPacket::handle
        );
        CHANNEL.playToClient(
                ClientBoundSyncSignalStatePacket.TYPE,
                ClientBoundSyncSignalStatePacket.STREAM_CODEC,
                ClientBoundSyncSignalStatePacket::handle
        );
        CHANNEL.playToClient(
                ClientBoundSyncSignalStatesPacket.TYPE,
                ClientBoundSyncSignalStatesPacket.STREAM_CODEC,
                ClientBoundSyncSignalStatesPacket::handle
        );
        CHANNEL.playToClient(
                ClientBoundMiscTrainDataPacket.TYPE,
                ClientBoundMiscTrainDataPacket.STREAM_CODEC,
                ClientBoundMiscTrainDataPacket::handle
        );
    }

    private static void registerDualBoundPackets() {
        CHANNEL.playBidirectional(
                DualBoundSyncISignalEdgePointExtraData.TYPE,
                DualBoundSyncISignalEdgePointExtraData.STREAM_CODEC,
                DualBoundSyncISignalEdgePointExtraData::handle
        );

        CHANNEL.playBidirectional(
                DualBoundResyncEdgePointData.TYPE,
                DualBoundResyncEdgePointData.STREAM_CODEC,
                DualBoundResyncEdgePointData::handle
        );
    }
}
