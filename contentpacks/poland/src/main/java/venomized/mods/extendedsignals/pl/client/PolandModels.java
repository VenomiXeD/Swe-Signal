package venomized.mods.extendedsignals.pl.client;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import venomized.mods.extendedsignals.pl.ExtendedSignalsPoland;

@OnlyIn(Dist.CLIENT)
public final class PolandModels {
    public static final PartialModel SINGLE_LIGHTBAR = model("block/accesories/pl/1chamber_lightbar");
    public static final PartialModel DOUBLE_LIGHTBAR = model("block/accesories/pl/2chamber_lightbar");

    private PolandModels() {
    }

    private static PartialModel model(String path) {
        return PartialModel.of(ExtendedSignalsPoland.res(path));
    }

    public static void init() {
    }
}
