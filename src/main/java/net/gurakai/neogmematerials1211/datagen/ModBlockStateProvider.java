package net.gurakai.neogmematerials1211.datagen;

import net.gurakai.neogmematerials1211.NeoGMEMaterials;
import net.gurakai.neogmematerials1211.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, NeoGMEMaterials.MOD_ID, exFileHelper);
    }
//This is for simple blocks that just need a basic block and item model
    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.BISMUTH_BLOCK);
        blockWithItem(ModBlocks.BISMUTH_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.BISMUTH_ORE);
        blockWithItem(ModBlocks.GURALLOY_INGOT_BLOCK);
        blockWithItem(ModBlocks.INVAR_INGOT_BLOCK);
        blockWithItem(ModBlocks.NICKEL_INGOT_BLOCK);
        blockWithItem(ModBlocks.SILVER_INGOT_BLOCK);
        blockWithItem(ModBlocks.RED_SILVARIUM_INGOT_BLOCK);
        blockWithItem(ModBlocks.MAGIC_INFUSER);
        blockWithItem(ModBlocks.PLATINUM_INGOT_BLOCK);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE_2);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE_3);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE_4);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE_5);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE_6);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE_7);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE_8);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE_9);
        blockWithItem(ModBlocks.COMPRESSED_COBBLESTONE_SINGULARITY);
        blockWithItem(ModBlocks.THE_RAREST_STEAK_BLOCK);
        blockWithItem(ModBlocks.SILVER_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.SILVER_ORE);
        blockWithItem(ModBlocks.NICKEL_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.NICKEL_ORE);

    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
