package stan.ripto.neoeasyrepair.event;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;
import stan.ripto.neoeasyrepair.datagen.client.item.EasyRepairItemModelProvider;
import stan.ripto.neoeasyrepair.datagen.client.lang.EasyRepairLanguageProvider;
import stan.ripto.neoeasyrepair.datagen.server.advancement.EasyRepairAdvancementProvider;
import stan.ripto.neoeasyrepair.datagen.server.curios.EasyRepairCuriosDataProvider;
import stan.ripto.neoeasyrepair.datagen.server.recipe.EasyRepairRecipeProvider;
import stan.ripto.neoeasyrepair.inventory.RepairItemPouchInventory;
import stan.ripto.neoeasyrepair.item.EasyRepairItems;
import stan.ripto.neoeasyrepair.network.PouchInventoryOpenPacket;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = TinkersEasyRepair.MOD_ID)
public class EasyRepairCommonEvents {
    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.registerItem(Capabilities.ItemHandler.ITEM,
                (stack, context) -> new RepairItemPouchInventory(stack, 9),
                EasyRepairItems.REPAIR_ITEM_POUCH_I.get());
        event.registerItem(Capabilities.ItemHandler.ITEM,
                (stack, context) -> new RepairItemPouchInventory(stack, 18),
                EasyRepairItems.REPAIR_ITEM_POUCH_II.get());
        event.registerItem(Capabilities.ItemHandler.ITEM,
                (stack, context) -> new RepairItemPouchInventory(stack, 27),
                EasyRepairItems.REPAIR_ITEM_POUCH_III.get());
    }

    @SubscribeEvent
    public static void onRegisterPayloadHandlers(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(
                PouchInventoryOpenPacket.TYPE,
                PouchInventoryOpenPacket.STREAM_CODEC,
                PouchInventoryOpenPacket::handle
        );
    }

    @SubscribeEvent
    public static void onBuildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(EasyRepairItems.REPAIR_ITEM_POUCH_I.get());
            event.accept(EasyRepairItems.REPAIR_ITEM_POUCH_II.get());
            event.accept(EasyRepairItems.REPAIR_ITEM_POUCH_III.get());
        }
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput output = gen.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();

        gen.addProvider(event.includeClient(), new EasyRepairItemModelProvider(output, helper));
        gen.addProvider(event.includeClient(), new EasyRepairLanguageProvider.ENUS(output));
        gen.addProvider(event.includeClient(), new EasyRepairLanguageProvider.JAJP(output));
        gen.addProvider(event.includeServer(), new EasyRepairRecipeProvider(output, provider));
        gen.addProvider(event.includeServer(), new EasyRepairCuriosDataProvider(output, helper, provider));
        gen.addProvider(event.includeServer(), new AdvancementProvider(output, provider, helper, List.of(new EasyRepairAdvancementProvider())));
    }
}
