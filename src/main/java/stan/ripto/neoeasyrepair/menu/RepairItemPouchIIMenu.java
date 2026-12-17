package stan.ripto.neoeasyrepair.menu;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import stan.ripto.neoeasyrepair.util.PouchTier;

public class RepairItemPouchIIMenu extends AbstractPouchMenu {
    public RepairItemPouchIIMenu(int containerId, Inventory playerInventory, ItemStack pouch) {
        super(EasyRepairMenus.REPAIR_ITEM_POUCH_II.get(), containerId, playerInventory, pouch, PouchTier.II);
    }

    public RepairItemPouchIIMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, ItemStack.EMPTY);
    }
}
