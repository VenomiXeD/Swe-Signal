package venomized.mods.extendedsignals.core.menu;

import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
import venomized.mods.extendedsignals.core.block.entity.railway.BlockEntityEdgePointPathIdentifier;
import venomized.mods.extendedsignals.core.network.packets.edgepoints.DualBoundResyncEdgePointData;
import venomized.mods.extendedsignals.core.trains.tracks.points.PathIdentifierEdgePoint;

public class MenuPathLabelEditor extends MenuTrackEdgePointReferenceHolderEditor<PathIdentifierEdgePoint, BlockEntityEdgePointPathIdentifier> {
    public MenuPathLabelEditor(@Nullable MenuType<?> menuType, int containerId, Inventory playerInventory, BlockPos blockEntityBlockPos) {
        super(menuType, containerId, playerInventory, blockEntityBlockPos);
        addInventorySlots(playerInventory);
    }

    public MenuPathLabelEditor(@Nullable MenuType<?> menuType, int containerId, Inventory playerInventory, RegistryFriendlyByteBuf extraData) {
        this(menuType, containerId, playerInventory, extraData.readBlockPos());
    }
}
