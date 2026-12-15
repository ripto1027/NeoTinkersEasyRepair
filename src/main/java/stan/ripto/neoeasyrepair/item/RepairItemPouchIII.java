package stan.ripto.neoeasyrepair.item;

import stan.ripto.neoeasyrepair.menu.provider.RepairItemPouchIIIMenuProvider;
import stan.ripto.neoeasyrepair.util.PouchTier;

public class RepairItemPouchIII extends AbstractPouchItem<RepairItemPouchIIIMenuProvider> {
    public RepairItemPouchIII() {
        super(new Properties().stacksTo(1), RepairItemPouchIIIMenuProvider::new, PouchTier.III.getSize());
    }
}
