package venomized.mods.extendedsignals.core.block.entity.railway;

import com.simibubi.create.api.contraption.transformable.TransformableBlockEntity;
import com.simibubi.create.content.contraptions.StructureTransform;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.IEdgePointBlockEntity;
import venomized.mods.extendedsignals.core.block.entity.dynamic.BoolProperty;
import venomized.mods.extendedsignals.core.block.entity.dynamic.PointModifierProperties;
import venomized.mods.extendedsignals.core.create.tracks.points.IConfigurableEdgePoint;

public abstract class BlockEntityPointModifier<T extends TrackEdgePoint> extends SmartBlockEntity implements TransformableBlockEntity, IEdgePointBlockEntity {
    protected TrackTargetingBehaviour<T> edgePoint;

    @Getter
    private PointModifierProperties properties;

    public BlockEntityPointModifier(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);

        PointModifierProperties defaultProperties = new PointModifierProperties();
        defaultProperties.addProperty("discard", new BoolProperty(Component.translatable("screens.extended_signals_de.pointconfig.discard.label"), Component.translatable("screens.extended_signals_de.pointconfig.discard.tooltip")));
        defaultProperties.addProperty("forced", new BoolProperty(Component.translatable("screens.extended_signals_de.pointconfig.forced.label"), Component.translatable("screens.extended_signals_de.pointconfig.forced.tooltip")));
        defaultProperties.addProperty("self_trigger", new BoolProperty(Component.translatable("screens.extended_signals_de.pointconfig.trigger.label"), Component.translatable("screens.extended_signals_de.pointconfig.trigger.tooltip")));

        attachProperties(defaultProperties);

        properties = defaultProperties;


        if (edgePoint == null) {
            throw new NullPointerException("Edge point is null, did you forget to attach an edge point?");
        }
    }

    protected abstract void attachProperties(PointModifierProperties properties);

    public void refreshPointProperties() {
        if (edgePoint.getEdgePoint() instanceof IConfigurableEdgePoint point) {
            point.refreshPointProperties(getProperties());
        }
        this.sendData();
        this.setChanged();
    }

    public void transform(BlockEntity blockEntity, StructureTransform transform) {
        edgePoint.transform(blockEntity, transform);
    }

    /**
     * @param tag
     * @param registries
     * @param clientPacket
     */
    @Override
    protected void write(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        super.write(tag, registries, clientPacket);
        tag.put("properties", getProperties().toNBT());
    }

    /**
     * @param tag
     * @param registries
     * @param clientPacket
     */
    @Override
    protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(tag, registries, clientPacket);
        getProperties().fromNBT(tag.getCompound("properties"));
    }

    /**
     * @return
     */
    @Override
    public TrackTargetingBehaviour<?> getTrackTargetingBehavior() {
        return edgePoint;
    }
}
