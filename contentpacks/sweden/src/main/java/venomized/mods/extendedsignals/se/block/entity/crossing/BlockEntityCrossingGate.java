package venomized.mods.extendedsignals.se.block.entity.crossing;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;
import venomized.mods.extendedsignals.core.util.MathHelp;
import venomized.mods.extendedsignals.se.SwedenSounds;
import venomized.mods.extendedsignals.se.client.SwedenModels;

public class BlockEntityCrossingGate extends venomized.mods.extendedsignals.core.block.entity.BlockEntityCrossingGate {
    private int tick;

    public BlockEntityCrossingGate(BlockEntityType<?> pType, BlockPos pPos, BlockState pBlockState) {
        super(pType, pPos, pBlockState);
    }

    public static <S extends BlockEntity> void serverTick(Level level, BlockPos blockPos, BlockState blockState, S s) {
        BlockEntityCrossingGate be = (BlockEntityCrossingGate) s;
        be.tick++;

        if (be.crossingControllerActive()) {
            if (be.tick % 10 == 0) {
                level.playSound(
                        null,
                        blockPos,
                        SwedenSounds.SE_CROSSING_BELL.get(),
                        SoundSource.BLOCKS,
                        1F,
                        1.01F
                );
            } else if (be.tick % 11 == 0) {
                level.playSound(
                        null,
                        blockPos,
                        SwedenSounds.SE_CROSSING_BELL.get(),
                        SoundSource.BLOCKS,
                        1F,
                        1.0F
                );
            }
        }
    }

    /**
     * @param partialTick
     * @return
     */
    @Override
    public float getProgressPercent(float partialTick) {
        return MathHelp.easeInOutBack(super.getProgressPercent(partialTick), 1.05f, 1.1f);
    }

    /**
     * @return
     */
    @Override
    public float gateArmMovementTimeTicks() {
        return 20f * 15f;
    }

    /**
     * @return
     */
    @Override
    public PartialModel gateArmModel() {
        return SwedenModels.ARM_6;
    }

    /**
     * @return
     */
    @Override
    public Vector3f gateArmPivotPoint() {
        return new Vector3f(0, 8.5f / 16f, 0);
    }


    // public static void clientTick(Level level, BlockPos blockPos, BlockState blockState, BlockEntityCrossingGate t) {
    //     t.ARM_MOVEMENT_TICKS = Mth.clamp(t.ARM_MOVEMENT_TICKS + (t.isRailroadCrossingControllerPowered() ? 1 : -1), 0, MAX_ARM_MOVEMENT_TICKS);

}
