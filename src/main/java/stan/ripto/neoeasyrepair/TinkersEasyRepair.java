package stan.ripto.neoeasyrepair;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import stan.ripto.neoeasyrepair.item.EasyRepairItems;
import stan.ripto.neoeasyrepair.menu.EasyRepairMenus;
import stan.ripto.neoeasyrepair.recipe.EasyRepairRecipeSerializers;
import stan.ripto.neoeasyrepair.tab.EasyRepairTabs;

@Mod(TinkersEasyRepair.MOD_ID)
public class TinkersEasyRepair {
    public static final String MOD_ID = "neoeasyrepair";

    public TinkersEasyRepair(IEventBus modBus) {
        EasyRepairItems.register(modBus);
        EasyRepairMenus.register(modBus);
        EasyRepairTabs.register(modBus);
        EasyRepairRecipeSerializers.register(modBus);
    }
}
