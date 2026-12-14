package stan.ripto.easyrepair.event;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.ForgeAdvancementProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import stan.ripto.easyrepair.TinkersEasyRepair;
import stan.ripto.easyrepair.datagen.client.item.EasyRepairItemModelProvider;
import stan.ripto.easyrepair.datagen.client.lang.EasyRepairLanguageProvider;
import stan.ripto.easyrepair.datagen.server.advancement.EasyRepairAdvancementProvider;
import stan.ripto.easyrepair.datagen.server.curios.EasyRepairCuriosDataProvider;
import stan.ripto.easyrepair.datagen.server.recipe.EasyRepairRecipeProvider;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = TinkersEasyRepair.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class EasyRepairCommonModEvents {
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
        gen.addProvider(event.includeServer(), new ForgeAdvancementProvider(output, provider, helper, List.of(new EasyRepairAdvancementProvider())));
    }

}
