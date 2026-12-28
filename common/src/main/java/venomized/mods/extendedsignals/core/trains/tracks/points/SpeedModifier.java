package venomized.mods.extendedsignals.core.trains.tracks.points;

import net.minecraft.network.chat.Component;

public class SpeedModifier extends DirectionalEdgePoint<SpeedModifier> {
    /**
     * @return
     */
    @Override
    public Component getName() {
        return Component.literal("Speed");
    }
}
