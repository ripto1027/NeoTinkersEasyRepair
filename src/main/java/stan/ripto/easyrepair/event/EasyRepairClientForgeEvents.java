package stan.ripto.easyrepair.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import stan.ripto.easyrepair.TinkersEasyRepair;
import stan.ripto.easyrepair.key.EasyRepairKeyMappings;
import stan.ripto.easyrepair.network.PouchInventoryOpenPacket;

@EventBusSubscriber(modid = TinkersEasyRepair.MOD_ID, value = Dist.CLIENT)
public class EasyRepairClientForgeEvents {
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
