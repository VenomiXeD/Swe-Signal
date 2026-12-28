package venomized.mods.extendedsignals.core.menu;

import lombok.Getter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.block.CoreBlocks;
import venomized.mods.extendedsignals.core.block.entity.IEdgePointBlockEntity;
import venomized.mods.extendedsignals.core.network.packets.edgepoints.DualBoundResyncEdgePointData;
import venomized.mods.extendedsignals.core.trains.tracks.points.PathIdentifierEdgePoint;

public class MenuPathLabelEditor extends AbstractContainerMenu {
    @Getter
    private final PathIdentifierEdgePoint pathIdentifierEdgePoint;

    public MenuPathLabelEditor(@Nullable MenuType<?> menuType, int containerId, Inventory playerInventory, IEdgePointBlockEntity<PathIdentifierEdgePoint> blockEntityWithPathIdentifierEdgePoint) {
        super(menuType, containerId);
        pathIdentifierEdgePoint = blockEntityWithPathIdentifierEdgePoint.getTrackTargetingBehavior().getEdgePoint();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 9; j++) {
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }

        for (int k = 0; k < 9; k++) {
            this.addSlot(new Slot(playerInventory, k, 8 + k * 18, 142));
        }
    }

    public MenuPathLabelEditor(@Nullable MenuType<?> menuType, int containerId, Inventory playerInventory, RegistryFriendlyByteBuf extraData) {
        this(menuType, containerId, playerInventory, playerInventory.player.level().getBlockEntity(extraData.readBlockPos(), CoreBlocks.PATH_IDENTIFIER.right().get()).orElseThrow());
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
        return pathIdentifierEdgePoint != null;
    }

    /**
     * @param player
     */
    @Override
    public void removed(Player player) {
        this.commitEdits(player);
    }

    private void commitEdits(Player player) {
        // Changes only exist on client
        if (!player.level().isClientSide()) {
            return;
        }
        PacketDistributor.sendToServer(
                new DualBoundResyncEdgePointData<>(pathIdentifierEdgePoint)
        );
    }
}
