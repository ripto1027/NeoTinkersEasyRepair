package stan.ripto.neoeasyrepair.item;

import stan.ripto.neoeasyrepair.menu.provider.RepairItemPouchIMenuProvider;
import stan.ripto.neoeasyrepair.util.PouchTier;

public class RepairItemPouchI extends AbstractPouchItem<RepairItemPouchIMenuProvider> {
    public RepairItemPouchI() {
        super(new Properties().stacksTo(1), RepairItemPouchIMenuProvider::new, PouchTier.I.getSize());
    }
}
