package stan.ripto.easyrepair;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import stan.ripto.easyrepair.event.EasyRepairServerStartingEvent;
import stan.ripto.easyrepair.item.EasyRepairItems;
import stan.ripto.easyrepair.menu.EasyRepairMenus;
import stan.ripto.easyrepair.recipe.EasyRepairRecipeSerializers;
import stan.ripto.easyrepair.tab.EasyRepairTabs;

@Mod(TinkersEasyRepair.MOD_ID)
public class TinkersEasyRepair {
    public static final String MOD_ID = "easyrepair";

    public TinkersEasyRepair(IEventBus modBus) {
        EasyRepairItems.register(modBus);
        EasyRepairMenus.register(modBus);
        EasyRepairTabs.register(modBus);
        EasyRepairRecipeSerializers.register(modBus);
        NeoForge.EVENT_BUS.addListener(EasyRepairServerStartingEvent::onServerStarting);
    }
}
