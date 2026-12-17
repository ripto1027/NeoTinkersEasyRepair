package stan.ripto.neoeasyrepair.event;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import slimeknights.tconstruct.library.recipe.material.MaterialRecipe;
import slimeknights.tconstruct.library.recipe.material.MaterialRecipeCache;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;

import java.util.HashSet;
import java.util.Set;

@EventBusSubscriber(modid = TinkersEasyRepair.MOD_ID)
public class EasyRepairServerStartingEvent {
    private static final Set<Item> REPAIR_ITEMS = new HashSet<>();

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        REPAIR_ITEMS.clear();
        for (MaterialRecipe recipe : MaterialRecipeCache.getAllRecipes()) {
            ItemStack[] stacks = recipe.getIngredient().getItems();
            for (ItemStack stack : stacks) {
                REPAIR_ITEMS.add(stack.getItem());
            }
        }
    }

    public static Set<Item> getRepairItems() {
        return REPAIR_ITEMS;
    }
}
