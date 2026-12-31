package venomized.mods.extendedsignals.core.trains.tracks.points;

import com.simibubi.create.content.trains.graph.DimensionPalette;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;

import java.util.List;

public class PathIdentifierEdgePoint extends DirectionalEdgePoint<PathIdentifierEdgePoint> implements ITrackEdgePointExtension {
    /**
     * @return
     */
    @Override
    public Component getName() {
        return Component.translatable("train_map.extended_signals.edgepoint.path_label.name");

    }

    /**
     * @return
     */
    @Override
    public List<Component> getDescription(boolean shiftDown) {
        return List.of(Component.literal(pathKey).withStyle(ChatFormatting.BOLD));
    }

    @Getter
    @Setter
    private String pathKey = "";

    /**
     * @param nbt
     * @param registries
     * @param dimensions
     */
    @Override
    public void write(CompoundTag nbt, HolderLookup.Provider registries, DimensionPalette dimensions) {
        super.write(nbt, registries, dimensions);
        nbt.putString("path_key", pathKey);
    }

    /**
     * @param buffer
     * @param dimensions
     */
    @Override
    public void write(FriendlyByteBuf buffer, DimensionPalette dimensions) {
        super.write(buffer, dimensions);
        buffer.writeUtf(pathKey);
    }

    /**
     * @param buffer
     * @param dimensions
     */
    @Override
    public void read(FriendlyByteBuf buffer, DimensionPalette dimensions) {
        super.read(buffer, dimensions);
        pathKey = buffer.readUtf();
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
        pathKey = nbt.getString("path_key");
    }


    /**
     * @param tag
     */
    @Override
    public void writeRuntimeSyncData(CompoundTag tag) {
        tag.putString("path_key", pathKey);
    }

    /**
     * @param tag
     */
    @Override
    public void readRuntimeSyncData(CompoundTag tag) {
        pathKey = tag.getString("path_key");
    }
}
