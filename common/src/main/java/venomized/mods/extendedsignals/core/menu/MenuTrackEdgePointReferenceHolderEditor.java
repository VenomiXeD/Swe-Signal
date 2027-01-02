package venomized.mods.extendedsignals.core.menu;

import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.block.entity.IEdgePointBlockEntity;
import venomized.mods.extendedsignals.core.network.packets.edgepoints.DualBoundResyncEdgePointData;
import venomized.mods.extendedsignals.core.trains.tracks.points.ITrackEdgePoint;

public class MenuTrackEdgePointReferenceHolderEditor<T extends TrackEdgePoint & ITrackEdgePoint, B extends BlockEntity & IEdgePointBlockEntity<T>> extends MenuExtendedSignalsContainerMenu {
    @Getter
    private final B blockEntity;
    @Getter
    private final T edgePoint;

    @SuppressWarnings("unchecked")
    public MenuTrackEdgePointReferenceHolderEditor(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, BlockPos blockEntityBlockPos) {
        super(menuType, containerId, inventory);
        if (inventory.player.level().getBlockEntity(blockEntityBlockPos) instanceof IEdgePointBlockEntity<?> be) {
            blockEntity = (B) be;
            edgePoint = (T) be.getTrackTargetingBehavior().getEdgePoint();

            return;
        }

        blockEntity = null;
        edgePoint = null;
    }

    public MenuTrackEdgePointReferenceHolderEditor(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, FriendlyByteBuf extraData) {
        this(menuType, containerId, inventory, extraData.readBlockPos());
    }

    /**
     * @param player
     * @param index
     * @return
     */
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    /**
     * @param player
     * @return
     */
    @Override
    public boolean stillValid(Player player) {
        return blockEntity != null && edgePoint != null && blockEntity.getTrackTargetingBehavior().hasValidTrack();
    }

    /**
     * @param player
     */
    @Override
    public void removed(Player player) {
        commitEdits(player);
    }

    protected void commitEdits(Player player) {
        // Changes only exist on client
        if (!player.level().isClientSide()) {
            return;
        }
        PacketDistributor.sendToServer(
                new DualBoundResyncEdgePointData<>(getEdgePoint())
        );
    }
}
