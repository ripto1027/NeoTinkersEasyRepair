package stan.ripto.neoeasyrepair.util.repair;

import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

public final class RepairItemData {
    private RepairItemData() {}
    public static float getRepairPerItem(ToolStack tool, float repairPerItem) {
        if (!Float.isFinite(repairPerItem) || repairPerItem <= 0) return 0;
        for (ModifierEntry entry : tool.getModifierList()) {
            repairPerItem = entry.getHook(ModifierHooks.REPAIR_FACTOR).getRepairFactor(tool, entry, repairPerItem);
            if (!Float.isFinite(repairPerItem) || repairPerItem <= 0) return 0;
        }
        return repairPerItem;
    }
}
