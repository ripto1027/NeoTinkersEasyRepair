package stan.ripto.neoeasyrepair.util.repair;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.fml.ModList;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.recipe.TinkerRecipeTypes;
import slimeknights.tconstruct.library.recipe.material.MaterialRecipe;
import slimeknights.tconstruct.library.tools.definition.module.material.MaterialRepairToolHook;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;
import slimeknights.tconstruct.library.tools.part.IRepairKitItem;
import stan.ripto.neoeasyrepair.item.AbstractPouchItem;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepairHelper {
    public static List<ItemStack> findPouches(ServerPlayer player) {
        List<ItemStack> pouches = new ArrayList<>();
        if (ModList.get().isLoaded("curios")) {
            CuriosApi.getCuriosInventory(player).ifPresent(inv -> {
                for (SlotResult slot : inv.findCurios("pouch")) {
                    ItemStack stack = slot.stack();
                    if (isPouch(stack)) pouches.add(stack);
                }
            });
        }
        for (ItemStack stack : player.getInventory().items) {
            if (isPouch(stack)) pouches.add(stack);
        }
        return pouches;
    }

    private static boolean isPouch(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof AbstractPouchItem<?>;
    }

    public static float getBaseRepairAmount(ItemStack stack, ServerLevel level, ToolStack tool) {
        if (stack.getItem() instanceof IRepairKitItem kit) {
            MaterialId id = kit.getMaterial(stack).getId();
            if (!MaterialRepairToolHook.canRepairWith(tool, id)) return 0;
            return MaterialRepairToolHook.repairAmount(tool, id) * kit.getRepairAmount() / MaterialRecipe.INGOTS_PER_REPAIR;
        }
        Optional<RecipeHolder<MaterialRecipe>> match = level.getRecipeManager().getRecipeFor(TinkerRecipeTypes.MATERIAL.get(), () -> stack, level);
        if (match.isEmpty()) return 0;
        MaterialRecipe recipe = match.get().value();
        MaterialId id = recipe.getMaterial().getId();
        if (!MaterialRepairToolHook.canRepairWith(tool, id)) return 0;
        return recipe.scaleRepair(MaterialRepairToolHook.repairAmount(tool, id));
    }

    public static float getRepairPerItem(ToolStack tool, float repairPerItem) {
        if (!Float.isFinite(repairPerItem) || repairPerItem <= 0) return 0;
        for (ModifierEntry entry : tool.getModifierList()) {
            repairPerItem = entry.getHook(ModifierHooks.REPAIR_FACTOR).getRepairFactor(tool, entry, repairPerItem);
            if (!Float.isFinite(repairPerItem) || repairPerItem <= 0) return 0;
        }
        return repairPerItem;
    }
}
