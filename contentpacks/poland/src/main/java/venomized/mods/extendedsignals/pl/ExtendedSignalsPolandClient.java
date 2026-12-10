package venomized.mods.extendedsignals.pl;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import venomized.mods.extendedsignals.pl.client.PolandModels;

@Mod(value = ExtendedSignalsPoland.MOD_ID, dist = Dist.CLIENT)
public class ExtendedSignalsPolandClient {
    public ExtendedSignalsPolandClient(IEventBus eventBus) {
        PolandModels.init();
    }
}
