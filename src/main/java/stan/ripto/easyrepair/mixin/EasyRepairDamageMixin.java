package stan.ripto.easyrepair.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;
import stan.ripto.easyrepair.util.repair.ToolRepairHandler;

@Mixin(value = ToolDamageUtil.class, remap = false)
public class EasyRepairDamageMixin {
    @Inject(method = "directDamage(Lslimeknights/tconstruct/library/tools/nbt/IToolStackView;ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;)Z",
            at = @At("RETURN"), cancellable = true)
    private static void onDamage(IToolStackView tool, int amount, LivingEntity entity, ItemStack stack,
                                 CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ() && entity instanceof ServerPlayer player && tool instanceof ToolStack toolStack
                && toolStack.isBroken() && ToolRepairHandler.tryRepair(player, toolStack)) {
            cir.setReturnValue(toolStack.isBroken());
        }
    }
}
