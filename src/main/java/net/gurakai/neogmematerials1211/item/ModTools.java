package net.gurakai.neogmematerials1211.item;

import net.gurakai.neogmematerials1211.NeoGMEMaterials;
import net.gurakai.neogmematerials1211.item.custom.ChiselItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.gurakai.neogmematerials1211.item.ModCreativeTabs.addToItems;

public class ModTools {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NeoGMEMaterials.MOD_ID);

    //Chisels

        public static final DeferredItem<Item> BISMUTH_CHISEL = addToItems(ITEMS.register("bismuth_chisel",
            () -> new ChiselItem(new Item.Properties()
                    .durability(32)
            )));

        //Bows

    //Bows

    //Swords

    //Shovels

    //PickAxes

    //Hoes

    //Flint and Steel Alternatives

    //

    public static void register(IEventBus eventBus) {ITEMS.register(eventBus);}


}
