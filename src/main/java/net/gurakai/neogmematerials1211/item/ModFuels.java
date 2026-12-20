package net.gurakai.neogmematerials1211.item;

import net.gurakai.neogmematerials1211.NeoGMEMaterials;
import net.gurakai.neogmematerials1211.item.custom.DurableFuelItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Map;

import static net.gurakai.neogmematerials1211.item.ModCreativeTabs.addToItems;



public class ModFuels {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NeoGMEMaterials.MOD_ID);

    public static final DeferredItem<Item> BLUEFIRE = addToItems(ITEMS.register("bluefire",
            () -> new Item(new Item.Properties())));

    public static final DeferredItem<Item> STARLIGHT_ASHES = addToItems(ITEMS.register("starlight_ashes",
            () -> new Item(new Item.Properties())));

    public static final DeferredItem<Item> STARLIGHT = addToItems(ITEMS.register("starlight",
            () -> new DurableFuelItem(new Item.Properties()
                    .durability(10)
                    .setNoRepair(),
                    200
            )));


    public static void register(IEventBus eventBus) {ITEMS.register(eventBus);}

}
