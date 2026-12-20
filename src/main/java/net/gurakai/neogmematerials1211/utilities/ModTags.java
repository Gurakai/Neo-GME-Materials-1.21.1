package net.gurakai.neogmematerials1211.utilities;

import net.gurakai.neogmematerials1211.NeoGMEMaterials;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Blocks{

//        private static final TagKey<Block> PLACEHOLDEER = createTag("PLACEHOLDEER");

        private static TagKey<Block> createTag(String name)  {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(NeoGMEMaterials.MOD_ID, name));
        }

    }

    public static class Items {

        private static final TagKey<Item> TRANSFORMABLE_ITEMS = createTag("transformable_items");

        private static TagKey<Item> createTag(String name)  {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(NeoGMEMaterials.MOD_ID, name));

        }
    }
}
