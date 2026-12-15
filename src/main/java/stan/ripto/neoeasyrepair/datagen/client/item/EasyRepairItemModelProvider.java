package stan.ripto.neoeasyrepair.datagen.client.item;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;
import stan.ripto.neoeasyrepair.item.EasyRepairItems;

public class EasyRepairItemModelProvider extends ItemModelProvider {
    public EasyRepairItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, TinkersEasyRepair.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(EasyRepairItems.REPAIR_ITEM_POUCH_I.get());
        basicItem(EasyRepairItems.REPAIR_ITEM_POUCH_II.get());
        basicItem(EasyRepairItems.REPAIR_ITEM_POUCH_III.get());
    }
}
