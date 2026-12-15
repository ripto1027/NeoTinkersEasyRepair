package stan.ripto.neoeasyrepair.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;

public class EasyRepairItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, TinkersEasyRepair.MOD_ID);

    public static final DeferredHolder<Item, Item> REPAIR_ITEM_POUCH_I = ITEMS.register("repair_item_pouch_i", RepairItemPouchI::new);
    public static final DeferredHolder<Item, Item> REPAIR_ITEM_POUCH_II = ITEMS.register("repair_item_pouch_ii", RepairItemPouchII::new);
    public static final DeferredHolder<Item, Item> REPAIR_ITEM_POUCH_III = ITEMS.register("repair_item_pouch_iii", RepairItemPouchIII::new);

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
