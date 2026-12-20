package net.gurakai.neogmematerials1211.datagen;

import net.gurakai.neogmematerials1211.block.ModBlocks;
import net.gurakai.neogmematerials1211.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {


    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {

        dropSelf(ModBlocks.BISMUTH_BLOCK.get());
        dropSelf(ModBlocks.GURALLOY_INGOT_BLOCK.get());
        dropSelf(ModBlocks.INVAR_INGOT_BLOCK.get());
        dropSelf(ModBlocks.SILVER_INGOT_BLOCK.get());
        dropSelf(ModBlocks.NICKEL_INGOT_BLOCK.get());
        dropSelf(ModBlocks.MAGIC_INFUSER.get());
        dropSelf(ModBlocks.PLATINUM_INGOT_BLOCK.get());
        dropSelf(ModBlocks.RED_SILVARIUM_INGOT_BLOCK.get());
        dropSelf(ModBlocks.THE_RAREST_STEAK_BLOCK.get());

        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE.get());
        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE_2.get());
        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE_3.get());
        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE_4.get());
        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE_5.get());
        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE_6.get());
        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE_7.get());
        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE_8.get());
        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE_9.get());
        dropSelf(ModBlocks.COMPRESSED_COBBLESTONE_SINGULARITY.get());

        add(ModBlocks.BISMUTH_ORE.get(),
                block -> createMultipleOreDrops(ModBlocks.BISMUTH_ORE.get(), ModItems.BISMUTH_RAW.get(),1,2));
        add(ModBlocks.BISMUTH_DEEPSLATE_ORE.get(),
                block -> createMultipleOreDrops(ModBlocks.BISMUTH_DEEPSLATE_ORE.get(), ModItems.BISMUTH_RAW.get(),2,4));

        add(ModBlocks.SILVER_ORE.get(),
                block -> createOreDrop(ModBlocks.SILVER_ORE.get(),ModItems.SILVER_RAW.get()));
        add(ModBlocks.SILVER_DEEPSLATE_ORE.get(),
                block -> createOreDrop(ModBlocks.SILVER_DEEPSLATE_ORE.get(),ModItems.SILVER_RAW.get()));

        add(ModBlocks.NICKEL_ORE.get(),
                block -> createOreDrop(ModBlocks.NICKEL_ORE.get(),ModItems.NICKEL_RAW.get()));
        add(ModBlocks.NICKEL_DEEPSLATE_ORE.get(),
                block -> createMultipleOreDrops(ModBlocks.NICKEL_DEEPSLATE_ORE.get(),ModItems.NICKEL_RAW.get(),1,2));

    }

    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
