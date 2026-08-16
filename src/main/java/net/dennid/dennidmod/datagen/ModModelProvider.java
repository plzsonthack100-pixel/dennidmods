package net.dennid.dennidmod.datagen;

import net.dennid.dennidmod.DennidMods;
import net.dennid.dennidmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.equipment.EquipmentModel;
import net.minecraft.util.Identifier;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
    itemModelGenerator.registerArmor(ModItems.RUBIE_HELMET, Identifier.of(DennidMods.MOD_ID, "rubie_helmet"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
            "rubie_helmet")).build(), EquipmentSlot.HEAD);
        itemModelGenerator.registerArmor(ModItems.RUBIE_CHESTPLATE, Identifier.of(DennidMods.MOD_ID, "rubie_chestplate"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "rubie_chestplate")).build(), EquipmentSlot.CHEST);
        itemModelGenerator.registerArmor(ModItems.RUBIE_LEGGINGS, Identifier.of(DennidMods.MOD_ID, "rubie_leggings"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "rubie_leggings")).build(), EquipmentSlot.LEGS);
        itemModelGenerator.registerArmor(ModItems.RUBIE_BOOTS, Identifier.of(DennidMods.MOD_ID, "rubie_boots"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "rubie_boots")).build(), EquipmentSlot.FEET);
        itemModelGenerator.registerArmor(ModItems.BLUERUBIE_HELMET, Identifier.of(DennidMods.MOD_ID, "blue_rubie_helmet"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "blue_rubie_helmet")).build(), EquipmentSlot.HEAD);
        itemModelGenerator.registerArmor(ModItems.BLUERUBIE_CHESTPLATE, Identifier.of(DennidMods.MOD_ID, "blue_rubie_chestplate"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "blue_rubie_chestplate")).build(), EquipmentSlot.CHEST);
        itemModelGenerator.registerArmor(ModItems.BLUERUBIE_LEGGINGS, Identifier.of(DennidMods.MOD_ID, "blue_rubie_leggings"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "blue_rubie_leggings")).build(), EquipmentSlot.LEGS);
        itemModelGenerator.registerArmor(ModItems.BLUERUBIE_BOOTS, Identifier.of(DennidMods.MOD_ID, "blue_rubie_boots"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "blue_rubie_boots")).build(), EquipmentSlot.FEET);

        itemModelGenerator.registerArmor(ModItems.GREENRUBIE_HELMET, Identifier.of(DennidMods.MOD_ID, "green_rubie_helmet"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "green_rubie_helmet")).build(), EquipmentSlot.HEAD);
        itemModelGenerator.registerArmor(ModItems.GREENRUBIE_CHESTPLATE, Identifier.of(DennidMods.MOD_ID, "green_rubie_chestplate"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "green_rubie_chestplate")).build(), EquipmentSlot.CHEST);
        itemModelGenerator.registerArmor(ModItems.GREENRUBIE_LEGGINGS, Identifier.of(DennidMods.MOD_ID, "green_rubie_leggings"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "green_rubie_leggings")).build(), EquipmentSlot.LEGS);
        itemModelGenerator.registerArmor(ModItems.GREENRUBIE_BOOTS, Identifier.of(DennidMods.MOD_ID, "green_rubie_boots"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "green_rubie_boots")).build(), EquipmentSlot.FEET);

        itemModelGenerator.registerArmor(ModItems.YELLOWRUBIE_HELMET, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_helmet"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "yellow_rubie_helmet")).build(), EquipmentSlot.HEAD);
        itemModelGenerator.registerArmor(ModItems.YELLOWRUBIE_CHESTPLATE, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_chestplate"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "yellow_rubie_chestplate")).build(), EquipmentSlot.CHEST);
        itemModelGenerator.registerArmor(ModItems.YELLOWRUBIE_LEGGINGS, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_leggings"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "yellow_rubie_leggings")).build(), EquipmentSlot.LEGS);
        itemModelGenerator.registerArmor(ModItems.YELLOWRUBIE_BOOTS, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_boots"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "yellow_rubie_boots")).build(), EquipmentSlot.FEET);

        itemModelGenerator.registerArmor(ModItems.BLACKRUBIE_HELMET, Identifier.of(DennidMods.MOD_ID, "black_rubie_helmet"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "black_rubie_helmet")).build(), EquipmentSlot.HEAD);
        itemModelGenerator.registerArmor(ModItems.BLACKRUBIE_CHESTPLATE, Identifier.of(DennidMods.MOD_ID, "black_rubie_chestplate"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "black_rubie_chestplate")).build(), EquipmentSlot.CHEST);
        itemModelGenerator.registerArmor(ModItems.BLACKRUBIE_LEGGINGS, Identifier.of(DennidMods.MOD_ID, "black_rubie_leggings"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "black_rubie_leggings")).build(), EquipmentSlot.LEGS);
        itemModelGenerator.registerArmor(ModItems.BLACKRUBIE_BOOTS, Identifier.of(DennidMods.MOD_ID, "black_rubie_boots"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "black_rubie_boots")).build(), EquipmentSlot.FEET);

        itemModelGenerator.registerArmor(ModItems.RAINBOW_RUBIE_HELMET, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_helmet"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "rainbow_rubie_helmet")).build(), EquipmentSlot.HEAD);
        itemModelGenerator.registerArmor(ModItems.RAINBOW_RUBIE_CHESTPLATE, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_chestplate"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_chestplate")).build(), EquipmentSlot.CHEST);
        itemModelGenerator.registerArmor(ModItems.RAINBOW_RUBIE_LEGGINGS, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_leggings"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_leggings")).build(), EquipmentSlot.LEGS);
        itemModelGenerator.registerArmor(ModItems.RAINBOW_RUBIE_BOOTS, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_boots"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "rainbow_rubie_boots")).build(), EquipmentSlot.FEET);

        itemModelGenerator.registerArmor(ModItems.ENCHANTED_RAINBOW_RUBIE_HELMET, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_helmet"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "rainbow_rubie_helmet")).build(), EquipmentSlot.HEAD);
        itemModelGenerator.registerArmor(ModItems.ENCHANTED_RAINBOW_RUBIE_CHESTPLATE, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_chestplate"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_chestplate")).build(), EquipmentSlot.CHEST);
        itemModelGenerator.registerArmor(ModItems.ENCHANTED_RAINBOW_RUBIE_LEGGINGS, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_leggings"), EquipmentModel.builder()
                .addHumanoidLayers(Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_leggings")).build(), EquipmentSlot.LEGS);
        itemModelGenerator.registerArmor(ModItems.ENCHANTED_RAINBOW_RUBIE_BOOTS, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_boots"), EquipmentModel.builder().addHumanoidLayers(Identifier.of(DennidMods.MOD_ID,
                "enchanted_rainbow_rubie_boots")).build(), EquipmentSlot.FEET);







    }
}
