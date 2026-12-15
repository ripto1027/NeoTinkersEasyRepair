package stan.ripto.neoeasyrepair.menu;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import stan.ripto.neoeasyrepair.util.PouchTier;

public class RepairItemPouchIIIMenu extends AbstractPouchMenu {
    public RepairItemPouchIIIMenu(int containerId, Inventory playerInventory, ItemStack pouch) {
        super(EasyRepairMenus.REPAIR_ITEM_POUCH_III.get(), containerId, playerInventory, pouch, PouchTier.III);
    }

    public RepairItemPouchIIIMenu(int containerId, Inventory playerInventory, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInventory, ItemStack.STREAM_CODEC.decode(buf));
    }
}
