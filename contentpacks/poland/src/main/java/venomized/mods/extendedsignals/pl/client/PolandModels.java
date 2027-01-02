package venomized.mods.extendedsignals.pl.client;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import venomized.mods.extendedsignals.pl.ExtendedSignalsPoland;

@OnlyIn(Dist.CLIENT)
public final class PolandModels {
    public static final PartialModel GRAY_1L_DEFAULT = model("block/signals/pl/gray_1_signal");
    public static final PartialModel GRAY_1L_LEFT_MAST = model("block/signals/pl/gray_1_signal_right");
    public static final PartialModel GRAY_1L_RIGHT_MAST = model("block/signals/pl/gray_1_signal_left");

    public static final PartialModel GRAY_2L_DEFAULT = model("block/signals/pl/gray_2_signal");
    public static final PartialModel GRAY_2L_LEFT_MAST = model("block/signals/pl/gray_2_signal_right");
    public static final PartialModel GRAY_2L_RIGHT_MAST = model("block/signals/pl/gray_2_signal_left");

    public static final PartialModel GRAY_3L_DEFAULT = model("block/signals/pl/gray_3_signal");
    public static final PartialModel GRAY_3L_LEFT = model("block/signals/pl/gray_3_signal_right");
    public static final PartialModel GRAY_3L_RIGHT = model("block/signals/pl/gray_3_signal_left");

    public static final PartialModel SEMI_AUTO_5_SIGNAL_DEFAULT = model("block/signals/pl/semi_auto_5_signal");
    public static final PartialModel SEMI_AUTO_5_SIGNAL_LEFT_MAST = model("block/signals/pl/semi_auto_5_signal_right");
    public static final PartialModel SEMI_AUTO_5_SIGNAL_RIGHT_MAST = model("block/signals/pl/semi_auto_5_signal_left");

    public static final PartialModel ABS_SIGNAL_DEFAULT = model("block/signals/pl/abs_signal");
    public static final PartialModel ABS_SIGNAL_LEFT_MAST = model("block/signals/pl/abs_signal_right");
    public static final PartialModel ABS_SIGNAL_RIGHT_MAST = model("block/signals/pl/abs_signal_left");

    public static final PartialModel SP_INDICATOR_1 = model("block/accesories/pl/sp_1");
    public static final PartialModel SP_INDICATOR_1_RIGHT = model("block/accesories/pl/sp_1_left");
    public static final PartialModel SP_INDICATOR_1_LEFT = model("block/accesories/pl/sp_1_right");
    public static final PartialModel SP_INDICATOR_2 = model("block/accesories/pl/sp_2");
    public static final PartialModel SP_INDICATOR_2_RIGHT = model("block/accesories/pl/sp_2_left");
    public static final PartialModel SP_INDICATOR_2_LEFT = model("block/accesories/pl/sp_2_right");
    public static final PartialModel SP_INDICATOR_3 = model("block/accesories/pl/sp_3");
    public static final PartialModel SP_INDICATOR_3_RIGHT = model("block/accesories/pl/sp_3_left");
    public static final PartialModel SP_INDICATOR_3_LEFT = model("block/accesories/pl/sp_3_right");

    public static final PartialModel LIGHTBAR_SINGLE = model("block/accesories/pl/1chamber_lightbar");
    public static final PartialModel LIGHTBAR_SINGLE_LEFT = model("block/accesories/pl/1chamber_lightbar_right");
    public static final PartialModel LIGHTBAR_SINGLE_RIGHT = model("block/accesories/pl/1chamber_lightbar_left");

    public static final PartialModel LIGHTBAR_DOUBLE = model("block/accesories/pl/2chamber_lightbar");
    public static final PartialModel LIGHTBAR_DOUBLE_LEFT = model("block/accesories/pl/2chamber_lightbar_right");
    public static final PartialModel LIGHTBAR_DOUBLE_RIGHT = model("block/accesories/pl/2chamber_lightbar_left");

    public static final PartialModel W1_ACCESSORY = model("block/accesories/pl/w1");
    public static final PartialModel W1_ACCESSORY_LEFT = model("block/accesories/pl/w1_right");
    public static final PartialModel W1_ACCESSORY_RIGHT = model("block/accesories/pl/w1_left");
    public static final PartialModel W18_ACCESSORY = model("block/accesories/pl/w18");
    public static final PartialModel W18_ACCESSORY_LEFT = model("block/accesories/pl/w18_right");
    public static final PartialModel W18_ACCESSORY_RIGHT = model("block/accesories/pl/w18_left");

    public static final PartialModel W8 = model("block/signs/pl/w8");
    public static final PartialModel W8_POLE = model("block/signs/pl/w8_pole");
    public static final PartialModel D6 = model("block/signs/pl/d6");
    public static final PartialModel D6_POLE = model("block/signs/pl/d6_pole");

    public static final PartialModel W9_END_C = model("block/signs/pl/w9_end_c");

    public static final PartialModel W11_1 = model("block/signs/pl/w11_1");
    public static final PartialModel W11_2 = model("block/signs/pl/w11_2");
    public static final PartialModel W11_3 = model("block/signs/pl/w11_3");
    public static final PartialModel W11_4 = model("block/signs/pl/w11_4");

    public static final PartialModel W14_END_C = model("block/signs/pl/w14_end_c");

    public static final PartialModel W27A = model("block/signs/pl/w27a");
    public static final PartialModel W27A_POLE = model("block/signs/pl/w27a_pole");

    private PolandModels() {
    }

    private static PartialModel model(String path) {
        return PartialModel.of(ExtendedSignalsPoland.res(path));
    }

    public static void init() {
    }
}
