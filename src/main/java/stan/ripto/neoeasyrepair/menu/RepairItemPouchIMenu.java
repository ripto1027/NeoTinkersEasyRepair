package stan.ripto.neoeasyrepair.menu;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import stan.ripto.neoeasyrepair.util.PouchTier;

public class RepairItemPouchIMenu extends AbstractPouchMenu {
    public RepairItemPouchIMenu(int containerId, Inventory playerInventory, ItemStack pouch) {
        super(EasyRepairMenus.REPAIR_ITEM_POUCH_I.get(), containerId, playerInventory, pouch, PouchTier.I);
    }

    public RepairItemPouchIMenu(int containerId, Inventory playerInventory) {
        this(containerId, playerInventory, ItemStack.EMPTY);
    }
}
