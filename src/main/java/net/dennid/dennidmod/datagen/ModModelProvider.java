package net.dennid.dennidmod.datagen;

import net.dennid.dennidmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.item.ArmorItem;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
    itemModelGenerator.registerArmor(((ArmorItem) ModItems.RUBIE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RUBIE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RUBIE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RUBIE_BOOTS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.BLUERUBIE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.BLUERUBIE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.BLUERUBIE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.BLUERUBIE_BOOTS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.GREENRUBIE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.GREENRUBIE_BOOTS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.GREENRUBIE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.GREENRUBIE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.YELLOWRUBIE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.YELLOWRUBIE_BOOTS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.YELLOWRUBIE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.YELLOWRUBIE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.BLACKRUBIE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.BLACKRUBIE_BOOTS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.BLACKRUBIE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.BLACKRUBIE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.YELLOWRUBIE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RAINBOW_RUBIE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RAINBOW_RUBIE_BOOTS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RAINBOW_RUBIE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.RAINBOW_RUBIE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.ENCHANTED_RAINBOW_RUBIE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.ENCHANTED_RAINBOW_RUBIE_BOOTS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.ENCHANTED_RAINBOW_RUBIE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.ENCHANTED_RAINBOW_RUBIE_HELMET));
    }
}
