package stan.ripto.neoeasyrepair.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;
import stan.ripto.neoeasyrepair.item.AbstractPouchItem;
import stan.ripto.neoeasyrepair.util.repair.RepairHelper;

import java.util.List;

public record PouchInventoryOpenPacket() implements CustomPacketPayload {
    public static final Type<PouchInventoryOpenPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(TinkersEasyRepair.MOD_ID, "open_pouch"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PouchInventoryOpenPacket> STREAM_CODEC =
            StreamCodec.unit(new PouchInventoryOpenPacket());

    @SuppressWarnings("NullableProblems")
    @Override
    public Type<PouchInventoryOpenPacket> type() {
        return TYPE;
    }

    @SuppressWarnings("unused")
    public static void handle(PouchInventoryOpenPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player) || player.isSpectator()) return;
            List<ItemStack> pouches = RepairHelper.findPouches(player);
            if (pouches.isEmpty()) return;
            ItemStack stack = pouches.getFirst();
            if (stack.getItem() instanceof AbstractPouchItem<?> pouch) {
                pouch.openMenu(player.serverLevel(), player, stack);
            }
        });
    }
}
