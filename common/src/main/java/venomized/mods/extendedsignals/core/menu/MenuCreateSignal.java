package venomized.mods.extendedsignals.core.menu;

import com.simibubi.create.AllBlockEntityTypes;
import com.simibubi.create.content.trains.signal.SignalBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

import java.lang.ref.WeakReference;
import java.util.Optional;

public class MenuCreateSignal extends AbstractContainerMenu {
    private final WeakReference<SignalBlockEntity> targetSignalBlockEntity;

    public SignalBlockEntity getSignalBlockEntity() {
        return targetSignalBlockEntity.get();
    }

    public MenuCreateSignal(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, BlockPos targetCreateSignalBlockEntity) {
        super(menuType, containerId);

        Optional<SignalBlockEntity> blockEntity = inventory.player.level().getBlockEntity(targetCreateSignalBlockEntity, AllBlockEntityTypes.TRACK_SIGNAL.get());
        targetSignalBlockEntity = blockEntity.map(WeakReference::new).orElse(null);
    }

    public MenuCreateSignal(@Nullable MenuType<?> menuType, int containerId, Inventory inventory, RegistryFriendlyByteBuf extraData) {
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
        return targetSignalBlockEntity != null && targetSignalBlockEntity.get() != null;
    }
}
