package stan.ripto.easyrepair.tab;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import stan.ripto.easyrepair.TinkersEasyRepair;
import stan.ripto.easyrepair.datagen.client.lang.TranslateKeys;
import stan.ripto.easyrepair.item.EasyRepairItems;

public class EasyRepairTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TinkersEasyRepair.MOD_ID);

    public static void register(IEventBus bus) {
        TABS.register("tinkers_easy_repair_tab", () -> {
            return CreativeModeTab.builder()
                    // .title(Component.literal("Tinkers' Easy Repair"))
                    .title(Component.translatable(TranslateKeys.CREATIVE_MODE_TAB))
                    .icon(EasyRepairItems.REPAIR_ITEM_POUCH_I.get()::getDefaultInstance)
                    .displayItems((param, output) -> {
                        output.accept(EasyRepairItems.REPAIR_ITEM_POUCH_I.get());
                        output.accept(EasyRepairItems.REPAIR_ITEM_POUCH_II.get());
                        output.accept(EasyRepairItems.REPAIR_ITEM_POUCH_III.get());
                    })
                    .build();
        });

        TABS.register(bus);
        bus.addListener(EasyRepairTabs::onBuildCreativeModeTabContents);
    }
    private static void onBuildCreativeModeTabContents(net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(net.minecraft.world.item.CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(EasyRepairItems.REPAIR_ITEM_POUCH_I.get());
            event.accept(EasyRepairItems.REPAIR_ITEM_POUCH_II.get());
            event.accept(EasyRepairItems.REPAIR_ITEM_POUCH_III.get());
        }
    }
}
