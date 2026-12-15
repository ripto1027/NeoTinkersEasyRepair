package stan.ripto.neoeasyrepair.menu;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import stan.ripto.neoeasyrepair.TinkersEasyRepair;

public class EasyRepairMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, TinkersEasyRepair.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<RepairItemPouchIMenu>> REPAIR_ITEM_POUCH_I = register("repair_item_pouch_i", RepairItemPouchIMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<RepairItemPouchIIMenu>> REPAIR_ITEM_POUCH_II = register("repair_item_pouch_ii", RepairItemPouchIIMenu::new);
    public static final DeferredHolder<MenuType<?>, MenuType<RepairItemPouchIIIMenu>> REPAIR_ITEM_POUCH_III = register("repair_item_pouch_iii", RepairItemPouchIIIMenu::new);

    public static <T extends AbstractContainerMenu> DeferredHolder<MenuType<?>, MenuType<T>> register(String name, IContainerFactory<T> factory) {
        return MENUS.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus bus) {
        MENUS.register(bus);
    }
}
