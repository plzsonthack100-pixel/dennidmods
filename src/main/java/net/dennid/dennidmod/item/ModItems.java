package net.dennid.dennidmod.item;

import net.dennid.dennidmod.DennidMods;
import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.FoodComponents;
import net.minecraft.item.*;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Identifier;

public class ModItems {
   private static Item registermoditems(String name, Item item){
       return Registry.register(Registries.ITEM , Identifier.of(DennidMods.MOD_ID, name), item);

   }
   public static Item IHATEJAVA(String name, Item item){
       return Registry.register(Registries.ITEM , Identifier.of(DennidMods.MOD_ID, name), item);

   }

   public static Item RUBIE = registermoditems("rubie", new  Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rubie")))));
   public static Item BLACKR = registermoditems("blackr", new  Item(new Item.Settings().fireproof().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "blackr")))));
   public static Item BLUER = registermoditems("bluer", new  Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "bluer")))));
    public static Item GREENR = registermoditems("greenr", new  Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "greenr")))));
    public static Item RAINBOWR = registermoditems("rainbowr", new  Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rainbowr"))).fireproof()));
    public static Item RYELLOW = registermoditems("ryellow", new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "ryellow")))));
    public static Item SOUVLAKI = registermoditems("souvlaki", new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "souvlaki")))
            .food(new FoodComponent.Builder().nutrition(10).saturationModifier(12).build())));
    public static Item GUROS = IHATEJAVA("gyros", new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "gyros"))).food(new FoodComponent.Builder().nutrition(5)
            .saturationModifier(5).build()
    )));
    public static Item POT = IHATEJAVA("cut_potato", new Item(new Item.Settings().food(FoodComponents.BAKED_POTATO).registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "cut_potato")))));
    public static Item PIT = IHATEJAVA("pita", new Item(new Item.Settings().food(FoodComponents.SWEET_BERRIES).registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "pita")))));
    public static Item CHISEL = IHATEJAVA("chisel", new ChiselItem(new Item.Settings().maxDamage(80).registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "chisel")))));
    public static Item ENRRUBIE = registermoditems("enchanted_rainbow_rubie", new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie")))));


    public static Item RUBIE_PIC = registermoditems("rubie_pickaxe", new PickaxeItem(ModToolMaterials.RUBIE,4
            , -2.4f, new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rubie_pickaxe")))
           ));


    public static Item RUBIE_SWO = IHATEJAVA("rubie_sword", new SwordItem(ModToolMaterials.RUBIE, 3, -2.1f,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rubie_sword")))));


    public static Item RUBIE_AXE = IHATEJAVA("rubie_axe", new AxeItem(ModToolMaterials.RUBIE,5, -2.60f,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rubie_axe")))));


    public static Item BLUE_RUBIE_PIC = IHATEJAVA("blue_rubie_pickaxe", new PickaxeItem(ModToolMaterials.RUBIE,5,2.5f,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "blue_rubie_pickaxe")))
         ));


    public static Item BLUE_RUBIE_AXE = IHATEJAVA("blue_rubie_axe", new AxeItem(ModToolMaterials.BRUBIE, 6, -2.5f, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "blue_rubie_axe")))));


    public static Item BLUE_RUBIE_SWO = IHATEJAVA("blue_rubie_sword", new SwordItem(ModToolMaterials.BRUBIE, 3.9f, -1.99f, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "blue_rubie_sword")))));



    public static Item GREEN_RUBIE_PIC = IHATEJAVA("green_rubie_pickaxe", new PickaxeItem(ModToolMaterials.GRUBIE, 4, -2.2f, new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "green_rubie_pickaxe")))));


public static Item GREEN_RUBIE_SWORD = IHATEJAVA("green_rubie_sword", new SwordItem(ModToolMaterials.GRUBIE,5, 1.8f, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "green_rubie_sword")))));



    public static Item GREEN_RUBIE_AXE = IHATEJAVA("green_rubie_axe", new AxeItem(ModToolMaterials.GRUBIE,6, -2.6f ,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "green_rubie_axe")))));



    public static Item YELLOW_RUBIE_PIC = IHATEJAVA("yellow_rubie_pickaxe", new PickaxeItem(ModToolMaterials.YRUBIE,4, -2.0f, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_pickaxe")))));


    public static Item YELLOW_RUBIE_SWORD = IHATEJAVA("yellow_rubie_sword", new SwordItem(ModToolMaterials.YRUBIE,6, -1.70f, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_sword")))));


    public static Item YELLOW_RUBIE_AXE = IHATEJAVA("yellow_rubie_axe", new AxeItem(ModToolMaterials.YRUBIE, 7, -2.3f,new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_axe")))));


    public static Item BLACK_RUBIE_PIC = IHATEJAVA("black_rubie_pickaxe", new PickaxeItem(ModToolMaterials.BBRUBIE,5, -1.90f,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "black_rubie_pickaxe")))));


    public static Item BLACK_RUBIE_SWORD = IHATEJAVA("black_rubie_sword", new SwordItem(ModToolMaterials.BBRUBIE, 5, -1.90f,new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "black_rubie_sword")))));



    public static Item BLACK_RUBIE_AXE = IHATEJAVA("black_rubie_axe", new AxeItem(ModToolMaterials.BBRUBIE,  8, -2.1f,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "black_rubie_axe")))));


    public static Item RAIBOW_RUBIE_AXE = IHATEJAVA("rainow_rubie_axe", new AxeItem(ModToolMaterials.RRUBIE,  8, -2.1f,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM,
                    Identifier.of(DennidMods.MOD_ID, "rainow_rubie_axe")))));


    public static Item RAINBOW_RUBIE_SWORD = IHATEJAVA("rainbow_rubie_sword", new SwordItem(ModToolMaterials.RRUBIE,5, -1.50f,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_sword")))));


    public static Item RAINBOW_RUBIE_PIC = IHATEJAVA("rainbow_rubie_pickaxe", new PickaxeItem(ModToolMaterials.RRUBIE,3, -1.90f,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_pickaxe")))));


    public static Item ENRAINBOW_RUBIE_PIC = IHATEJAVA("enchanted_rainbow_rubie_pickaxe", new PickaxeItem(ModToolMaterials.ENRRUBIE,-3, -1.50f, new Item.Settings().
            registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_pickaxe")))));


    public static Item ENRAINBOW_RUBIE_AXE = IHATEJAVA("enchanted_rainbow_rubie_axe", new PickaxeItem(ModToolMaterials.ENRRUBIE,-2, -1.50f,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_axe")))));


    public static Item ENRAINBOW_RUBIE_SWORD = IHATEJAVA("enchanted_rainbow_rubie_sword", new PickaxeItem(ModToolMaterials.ENRRUBIE,-1, 10000,
            new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_sword")))));





    public static Item RUBIE_HELMET = IHATEJAVA("rubie_helmet", new ArmorItem(ModArmorMaterial.RUBIE_ARMOR_MATERIAL,
            EquipmentType.HELMET, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM,
            Identifier.of(DennidMods.MOD_ID, "rubie_helmet")))));


    public static Item RUBIE_CHESTPLATE = IHATEJAVA("rubie_chestplate", new ArmorItem(ModArmorMaterial.RUBIE_ARMOR_MATERIAL,
            EquipmentType.CHESTPLATE, new Item.Settings().registryKey((RegistryKey.of(RegistryKeys.ITEM,
            Identifier.of(DennidMods.MOD_ID, "rubie_chestplate"))))));


    public static Item RUBIE_LEGGINGS = IHATEJAVA("rubie_leggings", new ArmorItem(ModArmorMaterial.RUBIE_ARMOR_MATERIAL,
            EquipmentType.LEGGINGS, new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rubie_leggings")))));


    public static Item RUBIE_BOOTS = IHATEJAVA("rubie_boots", new ArmorItem(ModArmorMaterial.RUBIE_ARMOR_MATERIAL,
            EquipmentType.BOOTS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rubie_boots")))));


    public static Item BLUERUBIE_HELMET = IHATEJAVA("blue_rubie_helmet", new ArmorItem(ModArmorMaterial.BLUE_RUBIE_ARMOR_MATERIAL,
            EquipmentType.HELMET, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "blue_rubie_helmet")))));


    public static Item BLUERUBIE_CHESTPLATE = IHATEJAVA("blue_rubie_chestplate", new ArmorItem(ModArmorMaterial.BLUE_RUBIE_ARMOR_MATERIAL,
            EquipmentType.CHESTPLATE, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "blue_rubie_chestplate")))));
    public static Item BLUERUBIE_LEGGINGS = IHATEJAVA("blue_rubie_leggings", new ArmorItem(ModArmorMaterial.BLUE_RUBIE_ARMOR_MATERIAL,
            EquipmentType.LEGGINGS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "blue_rubie_leggings")))));
    public static Item BLUERUBIE_BOOTS = IHATEJAVA("blue_rubie_boots", new ArmorItem(ModArmorMaterial.BLUE_RUBIE_ARMOR_MATERIAL,
            EquipmentType.BOOTS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "blue_rubie_boots")))));
    public static Item GREENRUBIE_HELMET = IHATEJAVA("green_rubie_helmet", new ArmorItem(ModArmorMaterial.GREEN_RUBIE_ARMOR_MATERIAL,
            EquipmentType.HELMET, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "green_rubie_helmet")))));
    public static Item GREENRUBIE_CHESTPLATE = IHATEJAVA("green_rubie_chestplate", new ArmorItem(ModArmorMaterial.GREEN_RUBIE_ARMOR_MATERIAL,
            EquipmentType.CHESTPLATE, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "green_rubie_chestplate")))));
    public static Item GREENRUBIE_LEGGINGS = IHATEJAVA("green_rubie_leggings", new ArmorItem(ModArmorMaterial.GREEN_RUBIE_ARMOR_MATERIAL,
            EquipmentType.LEGGINGS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "green_rubie_leggings")))));
    public static Item GREENRUBIE_BOOTS = IHATEJAVA("green_rubie_boots", new ArmorItem(ModArmorMaterial.GREEN_RUBIE_ARMOR_MATERIAL,
            EquipmentType.BOOTS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "green_rubie_boots")))));

    public static Item YELLOWRUBIE_HELMET = IHATEJAVA("yellow_rubie_helmet", new ArmorItem(ModArmorMaterial.YELLOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.HELMET, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_helmet")))));
    public static Item YELLOWRUBIE_CHESTPLATE = IHATEJAVA("yellow_rubie_chestplate", new ArmorItem(ModArmorMaterial.YELLOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.CHESTPLATE, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_chestplate")))));
    public static Item YELLOWRUBIE_LEGGINGS = IHATEJAVA("yellow_rubie_leggings", new ArmorItem(ModArmorMaterial.YELLOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.LEGGINGS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_leggings")))));
    public static Item YELLOWRUBIE_BOOTS = IHATEJAVA("yellow_rubie_boots", new ArmorItem(ModArmorMaterial.YELLOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.BOOTS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "yellow_rubie_chestplate")))));
    public static Item BLACKRUBIE_HELMET = IHATEJAVA("black_rubie_helmet", new ArmorItem(ModArmorMaterial.BLACK_RUBIE_ARMOR_MATERIAL,
            EquipmentType.HELMET, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "black_rubie_helmet")))));
    public static Item BLACKRUBIE_CHESTPLATE = IHATEJAVA("black_rubie_chestplate", new ArmorItem(ModArmorMaterial.BLACK_RUBIE_ARMOR_MATERIAL,
            EquipmentType.CHESTPLATE, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "black_rubie_chestplate")))));
    public static Item BLACKRUBIE_LEGGINGS = IHATEJAVA("black_rubie_leggings", new ArmorItem(ModArmorMaterial.BLACK_RUBIE_ARMOR_MATERIAL,
            EquipmentType.LEGGINGS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "black_rubie_leggings")))));
    public static Item BLACKRUBIE_BOOTS = IHATEJAVA("black_rubie_boots", new ArmorItem(ModArmorMaterial.BLACK_RUBIE_ARMOR_MATERIAL,
            EquipmentType.BOOTS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "black_rubie_boots")))));
    public static Item RAINBOW_RUBIE_HELMET = IHATEJAVA("rainbow_rubie_helmet", new ArmorItem(ModArmorMaterial.RAINBOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.HELMET, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_helmet")))));
    public static Item RAINBOW_RUBIE_CHESTPLATE = IHATEJAVA("rainbow_rubie_chestplate", new ArmorItem(ModArmorMaterial.RAINBOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.CHESTPLATE, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_chestplate")))));
    public static Item RAINBOW_RUBIE_LEGGINGS = IHATEJAVA("rainbow_rubie_leggings", new ArmorItem(ModArmorMaterial.RAINBOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.LEGGINGS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_leggings")))));
    public static Item RAINBOW_RUBIE_BOOTS = IHATEJAVA("rainbow_rubie_boots", new ArmorItem(ModArmorMaterial.RAINBOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.BOOTS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_boots")))));
    public static Item ENCHANTED_RAINBOW_RUBIE_HELMET = IHATEJAVA("enchanted_rainbow_rubie_helmet", new ArmorItem(ModArmorMaterial.ENCHANTED_RAINBOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.HELMET, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_helmet")))));
    public static Item ENCHANTED_RAINBOW_RUBIE_CHESTPLATE = IHATEJAVA("enchanted_rainbow_rubie_chestplate", new ArmorItem(ModArmorMaterial.ENCHANTED_RAINBOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.CHESTPLATE, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_chestplate")))));
    public static Item ENCHANTED_RAINBOW_RUBIE_LEGGINGS = IHATEJAVA("enchanted_rainbow_rubie_leggings", new ArmorItem(ModArmorMaterial.ENCHANTED_RAINBOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.LEGGINGS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_leggings")))));
    public static Item ENCHANTED_RAINBOW_RUBIE_BOOTS = IHATEJAVA( "enchanted_rainbow_rubie_boots", new ArmorItem(ModArmorMaterial.RAINBOW_RUBIE_ARMOR_MATERIAL,
            EquipmentType.BOOTS, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie_boots")))));





    public static void register(){


       };
   }









