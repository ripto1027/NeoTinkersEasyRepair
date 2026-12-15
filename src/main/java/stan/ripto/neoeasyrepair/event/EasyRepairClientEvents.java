package stan.ripto.neoeasyrepair.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;
import stan.ripto.neoeasyrepair.key.EasyRepairKeyMappings;
import stan.ripto.neoeasyrepair.menu.EasyRepairMenus;
import stan.ripto.neoeasyrepair.network.PouchInventoryOpenPacket;
import stan.ripto.neoeasyrepair.screen.RepairItemPouchIScreen;
import stan.ripto.neoeasyrepair.screen.RepairItemPouchIIScreen;
import stan.ripto.neoeasyrepair.screen.RepairItemPouchIIIScreen;

@EventBusSubscriber(modid = TinkersEasyRepair.MOD_ID, value = Dist.CLIENT)
public class EasyRepairClientEvents {
    @SubscribeEvent
    public static void onRegisterScreens(RegisterMenuScreensEvent event) {
        event.register(EasyRepairMenus.REPAIR_ITEM_POUCH_I.get(), RepairItemPouchIScreen::new);
        event.register(EasyRepairMenus.REPAIR_ITEM_POUCH_II.get(), RepairItemPouchIIScreen::new);
        event.register(EasyRepairMenus.REPAIR_ITEM_POUCH_III.get(), RepairItemPouchIIIScreen::new);
    }

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(EasyRepairKeyMappings.OPEN_POUCH_INVENTORY);
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (EasyRepairKeyMappings.OPEN_POUCH_INVENTORY.consumeClick()) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && !(mc.screen instanceof InventoryScreen)) {
                PacketDistributor.sendToServer(new PouchInventoryOpenPacket());
            }
        }
    }
}
