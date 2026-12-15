package stan.ripto.neoeasyrepair.event;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import slimeknights.tconstruct.library.recipe.TinkerRecipeTypes;
import slimeknights.tconstruct.library.recipe.material.MaterialRecipe;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = TinkersEasyRepair.MOD_ID)
public class EasyRepairServerStartingEvent {
    private static final Set<Item> REPAIR_ITEMS = new HashSet<>();

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        REPAIR_ITEMS.clear();
        RecipeManager manager = event.getServer().getRecipeManager();
        List<RecipeHolder<MaterialRecipe>> materialRecipes = manager.getAllRecipesFor(TinkerRecipeTypes.MATERIAL.get());

        for (RecipeHolder<MaterialRecipe> holder : materialRecipes) {
            MaterialRecipe recipe = holder.value();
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
