package stan.ripto.neoeasyrepair.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;
import stan.ripto.neoeasyrepair.util.PouchTier;

@SuppressWarnings("NullableProblems")
public class PouchUpgradeRecipe implements CraftingRecipe {
    private final PouchTier tier;
    private final NonNullList<Ingredient> ingredients;

    public PouchUpgradeRecipe(PouchTier tier) {
        if (tier == PouchTier.I) throw new IllegalArgumentException("Invalid upgrade tier");
        this.tier = tier;
        ingredients = NonNullList.withSize(9, Ingredient.EMPTY);
        for (int slot : new int[]{1, 3, 5, 7}) ingredients.set(slot, tier.getAroundIngredient());
        ingredients.set(4, tier.getCenterIngredient());
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        if (input.width() != 3 || input.height() != 3) return false;
        for (int i = 0; i < 9; i++) {
            if (!ingredients.get(i).test(input.getItem(i))) return false;
        }
        return true;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        ItemStack result = getResultItem(registries);
        IItemHandler source = input.getItem(4).getCapability(Capabilities.ItemHandler.ITEM);
        IItemHandler target = result.getCapability(Capabilities.ItemHandler.ITEM);
        if (source == null || !(target instanceof IItemHandlerModifiable writable)) return ItemStack.EMPTY;
        for (int i = 0; i < source.getSlots(); i++) {
            writable.setStackInSlot(i, source.getStackInSlot(i).copy());
        }
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) { return width >= 3 && height >= 3; }
    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) { return new ItemStack(tier.getPouch()); }
    @Override
    public RecipeSerializer<?> getSerializer() { return EasyRepairRecipeSerializers.POUCH.get(); }
    @Override
    public String getGroup() { return tier.getName(); }
    @Override
    public CraftingBookCategory category() { return CraftingBookCategory.EQUIPMENT; }
    @Override
    public NonNullList<Ingredient> getIngredients() { return ingredients; }

    public static class Serializer implements RecipeSerializer<PouchUpgradeRecipe> {
        private static final MapCodec<PouchUpgradeRecipe> CODEC = Codec.STRING
                .xmap(name -> new PouchUpgradeRecipe(PouchTier.valueOf(name)), recipe -> recipe.tier.name())
                .fieldOf("tier");
        private static final StreamCodec<RegistryFriendlyByteBuf, PouchUpgradeRecipe> STREAM_CODEC =
                ByteBufCodecs.STRING_UTF8.map(name -> new PouchUpgradeRecipe(PouchTier.valueOf(name)), recipe -> recipe.tier.name()).cast();
        @Override
        public MapCodec<PouchUpgradeRecipe> codec() { return CODEC; }
        @Override
        public StreamCodec<RegistryFriendlyByteBuf, PouchUpgradeRecipe> streamCodec() { return STREAM_CODEC; }
    }
}
