package venomized.mods.extendedsignals.core.trains.tracks.points;

import com.simibubi.create.content.trains.graph.DimensionPalette;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.neoforge.network.PacketDistributor;
import venomized.mods.extendedsignals.core.network.packets.edgepoints.DualBoundSyncISignalEdgePointExtraData;

public class RepeaterSignalEdgePoint extends DirectionalEdgePoint<RepeaterSignalEdgePoint> implements ISignal {
    private String signalLabel = "";

    /**
     * @param level
     * @param front
     * @param mainSignal
     */
    @Override
    public void setMainSignal(LevelAccessor level, boolean front, boolean mainSignal) {
    }

    /**
     * @return
     */
    @Override
    public boolean canMerge() {
        return false;
    }

    /**
     * @param level
     */
    @Override
    public void invalidate(LevelAccessor level) {
    }

    /**
     * @param front
     * @return
     */
    @Override
    public boolean isMainSignal(boolean front) {
        return false;
    }

    /**
     * @return
     */
    @Override
    public Component getName() {
        return Component.translatable("train_map.extended_signals.edgepoint.repeater.name");
    }

    /**
     * @param level
     * @param front
     * @param blockSignalMode
     */
    @Override
    public void setBlockSignalMode(LevelAccessor level, boolean front, boolean blockSignalMode) {
    }

    /**
     * @param front
     * @return
     */
    @Override
    public String signalLabel(boolean front) {
        return signalLabel;
    }

    /**
     * @param level
     * @param front
     * @param signalLabel
     */
    @Override
    public void setSignalLabel(LevelAccessor level, boolean front, String signalLabel) {
        this.signalLabel = signalLabel.strip();
    }

    /**
     * @param level
     * @param front
     * @param reversionDelay
     */
    @Override
    public void setReversionDelay(LevelAccessor level, boolean front, int reversionDelay) {
    }

    private void resyncExtraData(LevelAccessor level, boolean front) {
        if (level.isClientSide()) {
            return;
        }

        PacketDistributor.sendToAllPlayers(new DualBoundSyncISignalEdgePointExtraData(
                getType().getId(),
                getId(),
                front, false, false, -1, signalLabel
        ));
    }

    /**
     * @param front
     * @return
     */
    @Override
    public boolean isBlockSignalMode(boolean front) {
        return false;
    }

    /**
     * @param buffer
     * @param dimensions
     */
    @Override
    public void write(FriendlyByteBuf buffer, DimensionPalette dimensions) {
        super.write(buffer, dimensions);
        buffer.writeUtf(signalLabel);
    }

    /**
     * @param buffer
     * @param dimensions
     */
    @Override
    public void read(FriendlyByteBuf buffer, DimensionPalette dimensions) {
        super.read(buffer, dimensions);
        signalLabel = buffer.readUtf();
    }

    /**
     * @param nbt
     * @param registries
     * @param migration
     * @param dimensions
     */
    @Override
    public void read(CompoundTag nbt, HolderLookup.Provider registries, boolean migration, DimensionPalette dimensions) {
        super.read(nbt, registries, migration, dimensions);
        signalLabel = nbt.getString("signal_label");
    }

    /**
     * @param nbt
     * @param registries
     * @param dimensions
     */
    @Override
    public void write(CompoundTag nbt, HolderLookup.Provider registries, DimensionPalette dimensions) {
        super.write(nbt, registries, dimensions);
        nbt.putString("signal_label", signalLabel);
    }
}
