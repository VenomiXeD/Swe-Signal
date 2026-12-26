package venomized.mods.extendedsignals.core.network.packets;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.InteractionHand;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.item.component.ItemComponents;
import venomized.mods.extendedsignals.core.item.component.RuleComponent;
import venomized.mods.extendedsignals.core.menu.MenuRuleEditor;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.Rules;

import java.util.Locale;
import java.util.Optional;

public record ServerBoundConfigureRuleProgramPacket(InteractionHand interactionHand,
                                                    Optional<IRule> editedRules) implements CustomPacketPayload {
    public static final Type<ServerBoundConfigureRuleProgramPacket> TYPE = new Type<>(ExtendedSignals.res(ServerBoundConfigureRuleProgramPacket.class.getSimpleName().toLowerCase(Locale.ROOT)));

    public static final StreamCodec<FriendlyByteBuf, ServerBoundConfigureRuleProgramPacket> STREAM_CODEC = StreamCodec.composite(
            StreamCodec.of(FriendlyByteBuf::writeEnum, b -> b.readEnum(InteractionHand.class)),
            ServerBoundConfigureRuleProgramPacket::interactionHand,
            Rules.STREAM_CODEC.apply(ByteBufCodecs::optional), ServerBoundConfigureRuleProgramPacket::editedRules,
            ServerBoundConfigureRuleProgramPacket::new
    );

    /**
     * @return
     */
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void handle(final IPayloadContext context) {
        context.player().getItemInHand(interactionHand).set(
                ItemComponents.DYNAMIC_RULES, new RuleComponent(editedRules.orElse(null))
        );
    }
}
