package stan.ripto.neoeasyrepair.item;

import stan.ripto.neoeasyrepair.menu.provider.RepairItemPouchIIMenuProvider;
import stan.ripto.neoeasyrepair.util.PouchTier;

public class RepairItemPouchII extends AbstractPouchItem<RepairItemPouchIIMenuProvider> {
    public RepairItemPouchII() {
        super(new Properties().stacksTo(1), RepairItemPouchIIMenuProvider::new, PouchTier.II.getSize());
    }
}
