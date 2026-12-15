package stan.ripto.neoeasyrepair.recipe;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;

public class EasyRepairRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, TinkersEasyRepair.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<PouchUpgradeRecipe>> POUCH =
            SERIALIZERS.register("pouch_upgrade", PouchUpgradeRecipe.Serializer::new);

    public static void register(IEventBus bus) {
        SERIALIZERS.register(bus);
    }
}
