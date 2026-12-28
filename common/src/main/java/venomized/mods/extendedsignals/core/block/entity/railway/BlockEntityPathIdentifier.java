package venomized.mods.extendedsignals.core.block.entity.railway;

import com.simibubi.create.content.trains.graph.EdgePointType;
import com.simibubi.create.content.trains.track.TrackTargetingBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import venomized.mods.extendedsignals.core.block.entity.ISignalItemInteractable;
import venomized.mods.extendedsignals.core.menu.CoreMenus;
import venomized.mods.extendedsignals.core.menu.MenuPathLabelEditor;
import venomized.mods.extendedsignals.core.trains.tracks.points.CoreEdgePoints;
import venomized.mods.extendedsignals.core.trains.tracks.points.PathIdentifierEdgePoint;

import java.util.List;

public class BlockEntityPathIdentifier extends BlockEntityTrackEdgePoint<PathIdentifierEdgePoint> implements ISignalItemInteractable {
    public BlockEntityPathIdentifier(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    /**
     * @return
     */
    @Override
    public EdgePointType<PathIdentifierEdgePoint> getEdgePointType() {
        return CoreEdgePoints.PATH_IDENTIFIER;
    }

    /**
     * @param mode
     * @param context
     * @return
     */
    @Override
    public InteractionResult onSignalToolInteract(SignalTunerMode mode, UseOnContext context) {
        if (mode != SignalTunerMode.CONFIGURE)
            return ISignalItemInteractable.super.onSignalToolInteract(mode, context);

        if (context.getPlayer() instanceof ServerPlayer sp) {
            CoreMenus.PATH_LABEL_EDITOR.open(sp,
                    Component.translatable("screens.extended_signals.path_label_editor.title"),
                    (id, inv, p) -> new MenuPathLabelEditor(CoreMenus.PATH_LABEL_EDITOR.get(), id, inv, this),
                    buf -> buf.writeBlockPos(getBlockPos())
            );
        }

        return InteractionResult.sidedSuccess(context.getLevel().isClientSide());
    }
}
