package venomized.mods.extendedsignals.pl.client;

import com.ibm.icu.text.MessagePattern;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import venomized.mods.extendedsignals.pl.ExtendedSignalsPoland;

@OnlyIn(Dist.CLIENT)
public final class PolandModels {
    public static final PartialModel SIGNAL = model("block/signals/pl/gray_2_signal");
    public static final PartialModel RIGHT_SIGNAL_MAST = model("block/signals/pl/semi_auto_5_signal_left");
    public static final PartialModel LEFT_SIGNAL_MAST = model("block/signals/pl/semi_auto_5_signal_right");
    public static final PartialModel RIGHT_GRAY_MAST = model("block/signals/pl/gray_2_signal_left");
    public static final PartialModel LEFT_GRAY_MAST = model("block/signals/pl/gray_2_signal_right");
    public static final PartialModel SINGLE_LIGHTBAR = model("block/accesories/pl/1chamber_lightbar");
    public static final PartialModel DOUBLE_LIGHTBAR = model("block/accesories/pl/2chamber_lightbar");
    public static final PartialModel RIGHT_SINGLE_LIGHTBAR = model("block/accesories/pl/1chamber_lightbar_left");
    public static final PartialModel RIGHT_DOUBLE_LIGHTBAR = model("block/accesories/pl/2chamber_lightbar_left");
    public static final PartialModel LEFT_SINGLE_LIGHTBAR = model("block/accesories/pl/1chamber_lightbar_right");
    public static final PartialModel LEFT_DOUBLE_LIGHTBAR = model("block/accesories/pl/2chamber_lightbar_right");

    private PolandModels() {
    }

    private static PartialModel model(String path) {
        return PartialModel.of(ExtendedSignalsPoland.res(path));
    }

    public static void init() {
    }
}
