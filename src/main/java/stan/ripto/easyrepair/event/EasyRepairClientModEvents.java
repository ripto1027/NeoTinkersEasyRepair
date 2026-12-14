package stan.ripto.easyrepair.event;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import stan.ripto.easyrepair.TinkersEasyRepair;
import stan.ripto.easyrepair.key.EasyRepairKeyMappings;
import stan.ripto.easyrepair.menu.EasyRepairMenus;
import stan.ripto.easyrepair.screen.RepairItemPouchIIIScreen;
import stan.ripto.easyrepair.screen.RepairItemPouchIIScreen;
import stan.ripto.easyrepair.screen.RepairItemPouchIScreen;

@EventBusSubscriber(
        modid = TinkersEasyRepair.MOD_ID,
        bus = EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public class EasyRepairClientModEvents {
    @SubscribeEvent
    public static void onRegisterScreens(RegisterMenuScreensEvent event) {
            event.register(EasyRepairMenus.REPAIR_ITEM_POUCH_I.get(), RepairItemPouchIScreen::new);
            event.register(EasyRepairMenus.REPAIR_ITEM_POUCH_II.get(), RepairItemPouchIIScreen::new);
            event.register(EasyRepairMenus.REPAIR_ITEM_POUCH_III.get(), RepairItemPouchIIIScreen::new);
    }

    @SubscribeEvent
    public static void onRegisterKeyMapping(RegisterKeyMappingsEvent event) {
        event.register(EasyRepairKeyMappings.OPEN_POUCH_INVENTORY);
    }

}
