package net.gurakai.neogmematerials1211.datagen;

import net.gurakai.neogmematerials1211.NeoGMEMaterials;
import net.gurakai.neogmematerials1211.item.*;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, NeoGMEMaterials.MOD_ID, existingFileHelper);
    }
//This is for basic items that don't have special models
    @Override
    protected void registerModels() {
        basicItem(ModItems.BISMUTH.get());
        basicItem(ModItems.BISMUTH_RAW.get());

        basicItem(ModItems.CERNICIUM_AMALGAM.get());
        basicItem(ModItems.PLATINUM_HYDRODISULFIDE.get());
        basicItem(ModItems.GLOWVARIUM_AMALGAM.get());

        basicItem(ModItems.PLATINUM_DUST.get());
        basicItem(ModItems.PLATINUM_INGOT.get());
        basicItem(ModItems.PLATINUM_NUGGET.get());

        basicItem(ModItems.GURALLOY_APPLE.get());

        basicItem(ModItems.GURALLOY_NUGGET.get());
        basicItem(ModItems.GURALLOY_AMALGAM.get());
        basicItem(ModItems.GURALLOY_INGOT.get());

        basicItem(ModItems.INVAR_AMALGAM.get());
        basicItem(ModItems.INVAR_INGOT.get());
        basicItem(ModItems.INVAR_NUGGET.get());

        basicItem(ModItems.LUMINIUM_AMALGAM.get());
        basicItem(ModItems.LUMINIUM_INGOT.get());
        basicItem(ModItems.LUMINIUM_NUGGET.get());

        basicItem(ModItems.NICKEL_RAW.get());
        basicItem(ModItems.NICKEL_INGOT.get());
        basicItem(ModItems.NICKEL_NUGGET.get());
        basicItem(ModItems.NICKEL_PULVERIZED.get());

        basicItem(ModItems.SILVER_INGOT.get());
        basicItem(ModItems.SILVER_NUGGET.get());
        basicItem(ModItems.SILVER_PULVERIZED.get());
        basicItem(ModItems.SILVER_RAW.get());

        basicItem(ModItems.RED_SILVARIUM_AMALGAM.get());
        basicItem(ModItems.RED_SILVARIUM_INGOT.get());
        basicItem(ModItems.RED_SILVARIUM_NUGGET.get());

        basicItem(ModItems.RESONANT_PLATINARIUM_AMALGAM.get());
        basicItem(ModItems.RESONANT_PLATINARIUM_INGOT.get());
        basicItem(ModItems.RESONANT_PLATINARIUM_NUGGET.get());

        basicItem(ModArmor.WOOL_PADDING.get());

        basicItem(ModFuels.BLUEFIRE.get());
        basicItem(ModFuels.STARLIGHT.get());
        basicItem(ModFuels.STARLIGHT_ASHES.get());

        basicItem(ModTools.BISMUTH_CHISEL.get());
        basicItem(ModTools.FIRE_STARTER_ADVANCED.get());
        basicItem(ModTools.FIRE_STARTER_ADVANCED_SUBASSEMBLY.get());
        basicItem(ModTools.FIRE_STARTER_PRIMITIVE.get());


    }


}
