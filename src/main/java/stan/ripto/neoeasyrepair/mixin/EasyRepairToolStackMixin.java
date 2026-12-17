package stan.ripto.neoeasyrepair.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.StatsNBT;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;
import slimeknights.tconstruct.library.tools.stat.ToolStats;
import stan.ripto.neoeasyrepair.util.repair.ToolRepairHandler;

@Mixin(value = ToolStack.class, remap = false)
public abstract class EasyRepairToolStackMixin implements IToolStackView {
    @SuppressWarnings("NullableProblems")
    @Shadow
    @Override
    public abstract StatsNBT getStats();

    @Shadow
    @Override
    public abstract boolean isBroken();

    @Inject(method = "setDamage(I)V", at = @At("HEAD"), cancellable = true)
    private void setDamageOrRepair(int damage, CallbackInfo ci) {
        int durability = this.getStats().getInt(ToolStats.DURABILITY);
        if (damage >= durability && !this.isBroken()
                && ToolRepairHandler.tryRepair(this)) {
            ci.cancel();
        }
        // When repair fails or the tool is not breaking, NeoTinkers handles
        // the normal damage update and synchronizes its data component.
    }
}
