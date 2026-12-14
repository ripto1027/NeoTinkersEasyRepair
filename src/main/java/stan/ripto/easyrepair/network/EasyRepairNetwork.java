package stan.ripto.easyrepair.network;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import stan.ripto.easyrepair.TinkersEasyRepair;

@EventBusSubscriber(modid = TinkersEasyRepair.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class EasyRepairNetwork {
    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(PouchInventoryOpenPacket.TYPE, PouchInventoryOpenPacket.STREAM_CODEC, PouchInventoryOpenPacket::handle);
    }
}
