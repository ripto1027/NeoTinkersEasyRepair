package stan.ripto.neoeasyrepair.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import stan.ripto.neoeasyrepair.menu.RepairItemPouchIIMenu;
import stan.ripto.neoeasyrepair.util.PouchTier;

public class RepairItemPouchIIScreen extends AbstractPouchScreen<RepairItemPouchIIMenu> {
    public RepairItemPouchIIScreen(RepairItemPouchIIMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, PouchTier.II);
    }
}
