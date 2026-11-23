package net.gurakai.neogmematerials1211.item;

import net.gurakai.neogmematerials1211.NeoGMEMaterials;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.gurakai.neogmematerials1211.item.ModCreativeTabs.addToItems;

public class ModArmor {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NeoGMEMaterials.MOD_ID);

    //Chestplate

    //Helmet

    //Boots

    //Leggings

    //Materials

    public static final DeferredItem<Item> WOOL_PADDING = addToItems(ITEMS.register("wool_padding",
            () -> new Item(new Item.Properties()
                    .rarity(Rarity.COMMON)
            )));

    public static void register(IEventBus eventBus) {ITEMS.register(eventBus);}


}
