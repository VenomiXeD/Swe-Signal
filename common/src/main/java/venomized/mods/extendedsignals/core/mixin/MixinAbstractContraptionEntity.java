package venomized.mods.extendedsignals.core.mixin;

import com.simibubi.create.Create;
import com.simibubi.create.content.contraptions.AbstractContraptionEntity;
import com.simibubi.create.content.trains.entity.CarriageContraptionEntity;
import com.simibubi.create.content.trains.entity.Train;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContraptionEntity.class)
public abstract class MixinAbstractContraptionEntity {
    @Inject(method = "handlePlayerInteraction", at = @At("HEAD"), cancellable = true)
    public void onPlayerInteract(Player player, BlockPos localPos, Direction side, InteractionHand interactionHand, CallbackInfoReturnable<Boolean> cir) {
        //noinspection ConstantValue
        if (player.getItemInHand(interactionHand).is(Items.BARRIER) && (Object) this instanceof CarriageContraptionEntity cce) {
            Train train = Create.RAILWAYS.sided(player.level()).trains.get(cce.trainId);
            if (train == null)
                return;

            // TODO: Potential train config system
            System.out.printf("Carriage Contraption Entity: %s\n", cce);
            cir.cancel();
        }
    }
}
