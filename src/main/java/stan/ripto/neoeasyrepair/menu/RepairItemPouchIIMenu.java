package stan.ripto.neoeasyrepair.menu;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import stan.ripto.neoeasyrepair.util.PouchTier;

public class RepairItemPouchIIMenu extends AbstractPouchMenu {
    public RepairItemPouchIIMenu(int containerId, Inventory playerInventory, ItemStack pouch) {
        super(EasyRepairMenus.REPAIR_ITEM_POUCH_II.get(), containerId, playerInventory, pouch, PouchTier.II);
    }

    public RepairItemPouchIIMenu(int containerId, Inventory playerInventory, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInventory, ItemStack.STREAM_CODEC.decode(buf));
    }
}
