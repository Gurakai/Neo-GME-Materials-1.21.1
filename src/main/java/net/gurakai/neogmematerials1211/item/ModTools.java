package net.gurakai.neogmematerials1211.item;

import net.gurakai.neogmematerials1211.NeoGMEMaterials;
import net.gurakai.neogmematerials1211.item.custom.ChiselItem;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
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

    //Swords

    //Shovels

    //PickAxes

    //Hoes

    //Flint and Steel Alternatives

    public static final DeferredItem<Item> FIRE_STARTER_ADVANCED = addToItems(ITEMS.register("fire_starter_advanced",
            () -> new FlintAndSteelItem(new Item.Properties()
                    .durability(512)
                    .rarity(Rarity.UNCOMMON)
            )));

    public static final DeferredItem<Item> FIRE_STARTER_ADVANCED_SUBASSEMBLY = addToItems(ITEMS.register("fire_starter_advanced_subassembly",
            () -> new Item(new Item.Properties()
                    .rarity(Rarity.UNCOMMON)
            )));

    public static final DeferredItem<Item> FIRE_STARTER_PRIMITIVE = addToItems(ITEMS.register("fire_starter_primitive",
            () -> new FlintAndSteelItem(new Item.Properties()
                    .durability(4)
                    .rarity(Rarity.UNCOMMON)
            )));

    public static void register(IEventBus eventBus) {ITEMS.register(eventBus);}


}
