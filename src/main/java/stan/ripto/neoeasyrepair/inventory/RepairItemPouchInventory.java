package stan.ripto.neoeasyrepair.inventory;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ComponentItemHandler;
import stan.ripto.neoeasyrepair.util.EasyRepairUtils;

public class RepairItemPouchInventory extends ComponentItemHandler {
    public RepairItemPouchInventory(ItemStack pouch, int size) {
        super(pouch, DataComponents.CONTAINER, size);
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return EasyRepairUtils.isRepairMaterial(stack.getItem());
    }
}
