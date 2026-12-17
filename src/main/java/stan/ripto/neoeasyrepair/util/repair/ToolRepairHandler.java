package stan.ripto.neoeasyrepair.util.repair;

import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import slimeknights.tconstruct.common.SoundUtils;
import slimeknights.tconstruct.common.Sounds;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ModDataNBT;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;
import stan.ripto.neoeasyrepair.datagen.client.lang.TranslateKeys;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ToolRepairHandler {
    private static final ResourceLocation OWNER = ResourceLocation.fromNamespaceAndPath(TinkersEasyRepair.MOD_ID, "owner");

    public static void rememberOwner(IToolStackView tool, ServerPlayer player) {
        ModDataNBT data = tool.getPersistentData();
        Optional<UUID> owner = getOwner(data);
        if (!owner.equals(Optional.of(player.getUUID()))) {
            data.put(OWNER, NbtUtils.createUUID(player.getUUID()));
        }
    }

    public static boolean tryRepair(ToolStack tool) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null || !server.isSameThread()) return false;

        Optional<UUID> owner = getOwner(tool.getPersistentData());
        if (owner.isEmpty()) return false;

        ServerPlayer player = server.getPlayerList().getPlayer(owner.get());
        return player != null && tryRepair(player, tool);
    }

    private static Optional<UUID> getOwner(ModDataNBT data) {
        return data.get(OWNER, (tag, key) -> tag.hasUUID(key)
                ? Optional.of(tag.getUUID(key))
                : Optional.empty());
    }

    private static boolean tryRepair(ServerPlayer player, ToolStack tool) {
        List<ItemStack> pouches = RepairHelper.findPouches(player);
        if (pouches.isEmpty()) return false;

        Item lastMaterial = null;
        for (ItemStack pouch : pouches) {
            IItemHandler handler = pouch.getCapability(Capabilities.ItemHandler.ITEM);
            if (handler == null) continue;
            for (int slot = handler.getSlots() - 1; slot >= 0 && tool.getDamage() > 0; slot--) {
                ItemStack stack = handler.getStackInSlot(slot);
                if (stack.isEmpty()) continue;
                float perItem = RepairHelper.getRepairPerItem(tool,
                        RepairHelper.getBaseRepairAmount(stack, tool));
                if (!Float.isFinite(perItem) || perItem <= 0) continue;
                int count = Math.min(stack.getCount(), (int) Math.ceil(tool.getDamage() / perItem));
                if (count <= 0) continue;
                ItemStack consumed = handler.extractItem(slot, count, false);
                if (consumed.isEmpty()) continue;
                int repair = Math.min(tool.getDamage(), (int) Math.ceil(consumed.getCount() * perItem));
                ToolDamageUtil.repair(tool, repair);
                lastMaterial = consumed.getItem();
            }
            if (tool.getDamage() == 0) break;
        }

        if (lastMaterial == null) {
            player.sendSystemMessage(Component.translatable(TranslateKeys.POUCH_EMPTY_MESSAGE));
            return false;
        }

        SoundUtils.playSoundForAll(player, Sounds.SAW.getSound(), 0.8f, 0.8f + 0.4f * player.getRandom().nextFloat());
        final Item material = lastMaterial;
        boolean remaining = pouches.stream().anyMatch(pouch -> {
            IItemHandler handler = pouch.getCapability(Capabilities.ItemHandler.ITEM);
            if (handler == null) return false;
            for (int slot = 0; slot < handler.getSlots(); slot++) {
                if (handler.getStackInSlot(slot).is(material)) return true;
            }
            return false;
        });
        if (!remaining) player.sendSystemMessage(Component.translatable(TranslateKeys.REPAIR_MATERIAL_EMPTY_MESSAGE));
        return !tool.isBroken();
    }
}
