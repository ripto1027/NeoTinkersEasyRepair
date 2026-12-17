package stan.ripto.neoeasyrepair.menu;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerCopySlot;
import net.neoforged.neoforge.items.ItemStackHandler;
import slimeknights.tconstruct.library.recipe.material.MaterialRecipe;
import slimeknights.tconstruct.library.recipe.material.MaterialRecipeCache;
import slimeknights.tconstruct.library.tools.part.IRepairKitItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import stan.ripto.neoeasyrepair.util.PouchTier;

@SuppressWarnings("NullableProblems")
public abstract class AbstractPouchMenu extends AbstractContainerMenu {
    private static final int SLOT_COLUMN_COUNT = 9;
    private static final int PLAYER_INV_ROW_COUNT = 3;
    private static final int SLOT_LENGTH = 18;
    private static final int INVENTORY_X_BASE = 8;
    private static final int POUCH_SLOTS_Y_BASE = 16;
    private static final int PLAYER_INV_Y_BASE = 30;
    private static final int HOTBAR_Y_BASE = 88;

    protected final ItemStack pouch;
    protected final PouchTier tier;
    protected final int playerInvMoveInt;

    public AbstractPouchMenu(
            @Nullable MenuType<?> menuType,
            int containerId,
            Inventory playerInventory,
            ItemStack pouch,
            PouchTier tier
    ) {
        super(menuType, containerId);
        this.pouch = pouch;
        this.tier = tier;
        this.playerInvMoveInt = this.tier.getRows() * SLOT_LENGTH;

        IItemHandler handler;
        if (playerInventory.player.level().isClientSide()) {
            handler = new ItemStackHandler(tier.getSize()) {
                @Override
                public boolean isItemValid(int slot, ItemStack stack) {
                    return !stack.isEmpty() && stack.canFitInsideContainerItems()
                            && (stack.getItem() instanceof IRepairKitItem
                            || MaterialRecipeCache.findRecipe(stack) != MaterialRecipe.EMPTY);
                }
            };
        } else {
            handler = pouch.getCapability(Capabilities.ItemHandler.ITEM);
            if (handler == null || handler.getSlots() != tier.getSize()) {
                throw new IllegalStateException("Missing or invalid pouch inventory");
            }
        }
        this.setupPouchSlots(handler);
        this.addPlayerInventory(playerInventory);
    }

    private void setupPouchSlots(IItemHandler handler) {
        for (int r = 0; r < this.tier.getRows(); ++r) {
            for (int c = 0; c < SLOT_COLUMN_COUNT; ++c) {
                int index = c + r * SLOT_COLUMN_COUNT;
                this.addSlot(new ItemHandlerCopySlot(handler, index,
                        INVENTORY_X_BASE + c * SLOT_LENGTH, POUCH_SLOTS_Y_BASE + r * SLOT_LENGTH) {
                    @Override
                    public boolean mayPlace(@NotNull ItemStack stack) {
                        return !stack.isEmpty() && handler.isItemValid(index, stack);
                    }
                });
            }
        }
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for(int r = 0; r < PLAYER_INV_ROW_COUNT; ++r) {
            for(int c = 0; c < SLOT_COLUMN_COUNT; ++c) {
                this.addSlot(new Slot(
                        playerInventory,
                        c + (r + 1) * SLOT_COLUMN_COUNT,
                        INVENTORY_X_BASE + c * SLOT_LENGTH,
                        PLAYER_INV_Y_BASE + this.playerInvMoveInt + r * SLOT_LENGTH
                ));
            }
        }

        for(int c = 0; c < SLOT_COLUMN_COUNT; ++c) {
            this.addSlot(new Slot(
                    playerInventory,
                    c,
                    INVENTORY_X_BASE + c * SLOT_LENGTH,
                    HOTBAR_Y_BASE + this.playerInvMoveInt
            ));
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack stack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem() && slot.mayPickup(player) && slot.getItem() != pouch) {
            ItemStack stack1 = slot.getItem();
            stack = stack1.copy();
            if (index < this.tier.getSize()) {
                if (!this.moveItemStackTo(stack1, this.tier.getSize(), this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(stack1, 0, this.tier.getSize(), false)) {
                return ItemStack.EMPTY;
            }

            if (stack1.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return stack;
    }

    @Override
    public boolean stillValid(Player player) {
        if (player.level().isClientSide) return true;
        return player instanceof net.minecraft.server.level.ServerPlayer serverPlayer
                && stan.ripto.neoeasyrepair.util.repair.RepairHelper.findPouches(serverPlayer).stream().anyMatch(stack -> stack == pouch);
    }
}
