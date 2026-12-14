package stan.ripto.easyrepair.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import stan.ripto.easyrepair.TinkersEasyRepair;
import stan.ripto.easyrepair.inventory.RepairItemPouchInventory;
import stan.ripto.easyrepair.item.EasyRepairItems;

@EventBusSubscriber(modid = TinkersEasyRepair.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class EasyRepairCommonForgeEvents {
    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerItem(Capabilities.ItemHandler.ITEM, (stack, context) -> new RepairItemPouchInventory(stack, 9), EasyRepairItems.REPAIR_ITEM_POUCH_I.get());
        event.registerItem(Capabilities.ItemHandler.ITEM, (stack, context) -> new RepairItemPouchInventory(stack, 18), EasyRepairItems.REPAIR_ITEM_POUCH_II.get());
        event.registerItem(Capabilities.ItemHandler.ITEM, (stack, context) -> new RepairItemPouchInventory(stack, 27), EasyRepairItems.REPAIR_ITEM_POUCH_III.get());
    }
}
