package net.dennid.dennidmod.item;


import net.dennid.dennidmod.DennidMods;


import net.dennid.dennidmod.util.ModTags;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.recipe.Ingredient;

import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;

import net.minecraft.util.Identifier;

import net.minecraft.util.Util;

import java.util.EnumMap;
import java.util.List;


public class ModArmorMaterial   {
    public static final ArmorMaterial RUBIE_ARMOR_MATERIAL = new ArmorMaterial(500, Util.make(new EnumMap<>(EquipmentType.class), map -> {
        map.put(EquipmentType.BOOTS, 3);
        map.put(EquipmentType.LEGGINGS, 7);
        map.put(EquipmentType.CHESTPLATE, 4);
        map.put(EquipmentType.HELMET, 9);
        map.put(EquipmentType.BODY, 12);
    }), 20, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,1,1, ModTags.Items.RUBIE_REPAIR,
            Identifier.of(DennidMods.MOD_ID, "rubie"));




public static final ArmorMaterial BLUE_RUBIE_ARMOR_MATERIAL = new ArmorMaterial(550, Util.make
        (new EnumMap<>(EquipmentType.class), map -> {
    map.put(EquipmentType.BOOTS, 4);
    map.put(EquipmentType.LEGGINGS, 8);
    map.put(EquipmentType.CHESTPLATE, 9);
    map.put(EquipmentType.HELMET, 5);
    map.put(EquipmentType.BODY, 12);
}), 20, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,2,2, ModTags.Items.RUBIE_REPAIR,
        Identifier.of(DennidMods.MOD_ID, "rubie"));




    public static final ArmorMaterial GREEN_RUBIE_ARMOR_MATERIAL = new ArmorMaterial(600, Util.make
            (new EnumMap<>(EquipmentType.class), map -> {
                map.put(EquipmentType.BOOTS, 5);
                map.put(EquipmentType.LEGGINGS, 9);
                map.put(EquipmentType.CHESTPLATE, 11);
                map.put(EquipmentType.HELMET,6 );
                map.put(EquipmentType.BODY, 14);
            }), 20, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,3,3, ModTags.Items.RUBIE_REPAIR,
            Identifier.of(DennidMods.MOD_ID, "rubie"));


    public static final ArmorMaterial YELLOW_RUBIE_ARMOR_MATERIAL = new ArmorMaterial(650, Util.make
            (new EnumMap<>(EquipmentType.class), map -> {
                map.put(EquipmentType.BOOTS, 7);
                map.put(EquipmentType.LEGGINGS, 10);
                map.put(EquipmentType.CHESTPLATE, 11);
                map.put(EquipmentType.HELMET,8 );
                map.put(EquipmentType.BODY, 15);
            }), 20, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,4,4, ModTags.Items.RUBIE_REPAIR,
            Identifier.of(DennidMods.MOD_ID, "rubie"));

    public static final ArmorMaterial BLACK_RUBIE_ARMOR_MATERIAL = new ArmorMaterial(700, Util.make
            (new EnumMap<>(EquipmentType.class), map -> {
                map.put(EquipmentType.BOOTS, 8);
                map.put(EquipmentType.LEGGINGS, 11);
                map.put(EquipmentType.CHESTPLATE, 12);
                map.put(EquipmentType.HELMET,9 );
                map.put(EquipmentType.BODY, 16);
            }), 20, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,5,5, ModTags.Items.RUBIE_REPAIR,
            Identifier.of(DennidMods.MOD_ID, "rubie"));

    public static final ArmorMaterial RAINBOW_RUBIE_ARMOR_MATERIAL = new ArmorMaterial(750, Util.make
            (new EnumMap<>(EquipmentType.class), map -> {
                map.put(EquipmentType.BOOTS, 11);
                map.put(EquipmentType.LEGGINGS, 14);
                map.put(EquipmentType.CHESTPLATE, 16);
                map.put(EquipmentType.HELMET,13 );
                map.put(EquipmentType.BODY, 18);
            }), 20, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,6,6, ModTags.Items.RUBIE_REPAIR,
            Identifier.of(DennidMods.MOD_ID, "rubie"));

    public static final ArmorMaterial ENCHANTED_RAINBOW_RUBIE_ARMOR_MATERIAL = new ArmorMaterial(1000, Util.make
            (new EnumMap<>(EquipmentType.class), map -> {
                map.put(EquipmentType.BOOTS, 17);
                map.put(EquipmentType.LEGGINGS, 18);
                map.put(EquipmentType.CHESTPLATE, 18);
                map.put(EquipmentType.HELMET,15 );
                map.put(EquipmentType.BODY, 23);
            }), 20, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,10,10, ModTags.Items.RUBIE_REPAIR,
            Identifier.of(DennidMods.MOD_ID, "rubie"));





















}
