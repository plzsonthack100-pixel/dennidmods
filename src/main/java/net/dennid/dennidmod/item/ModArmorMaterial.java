package net.dennid.dennidmod.item;

import com.google.gson.annotations.Until;
import net.dennid.dennidmod.DennidMods;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorItem.Type;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ArmorMaterials;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class ModArmorMaterial   {
    public static final RegistryEntry<ArmorMaterial> RUBIE_ARMOR_MATERIAL = ram("rubie",
            () -> new ArmorMaterial(Util.make(new EnumMap<>(Type.class),
                    map -> {
                map.put(Type.BOOTS, 3);
                map.put(Type.LEGGINGS, 7);
                map.put(Type.HELMET, 4);
                map.put(Type.CHESTPLATE, 9);
                map.put(Type.BODY, 12);


                    }), 20, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, () -> Ingredient.ofItems(ModItems.RUBIE),
                    List.of(new ArmorMaterial.Layer(Identifier.of(DennidMods.MOD_ID, "rubie"))), 0, 0 ));
    public static final RegistryEntry<ArmorMaterial> BLUE_RUBIE_ARMOR_MATERIAL = ram("bluer",
            () -> new ArmorMaterial(Util.make(new EnumMap<>(Type.class),
                    map -> {
                        map.put(Type.BOOTS, 4);
                        map.put(Type.LEGGINGS, 8);
                        map.put(Type.HELMET, 5);
                        map.put(Type.CHESTPLATE, 9);
                        map.put(Type.BODY, 12);


                    }), 25, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, () -> Ingredient.ofItems(ModItems.BLUER),
                    List.of(new ArmorMaterial.Layer(Identifier.of(DennidMods.MOD_ID, "bluer"))), 0, 0 ));
    public static final RegistryEntry<ArmorMaterial> GREEN_RUBIE_ARMOR_MATERIAL = ram("greenr",
            () -> new ArmorMaterial(Util.make(new EnumMap<>(Type.class),
                    map -> {
                        map.put(Type.BOOTS, 5);
                        map.put(Type.LEGGINGS, 9);
                        map.put(Type.HELMET, 6);
                        map.put(Type.CHESTPLATE, 11);
                        map.put(Type.BODY, 14);


                    }), 25, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, () -> Ingredient.ofItems(ModItems.GREENR),
                    List.of(new ArmorMaterial.Layer(Identifier.of(DennidMods.MOD_ID, "greenr"))), 0, 0 ));
    public static final RegistryEntry<ArmorMaterial> YELLOW_RUBIE_ARMOR_MATERIAL = ram("ryellow",
            () -> new ArmorMaterial(Util.make(new EnumMap<>(Type.class),
                    map -> {
                        map.put(Type.BOOTS, 7);
                        map.put(Type.LEGGINGS, 10);
                        map.put(Type.HELMET, 8);
                        map.put(Type.CHESTPLATE, 11);
                        map.put(Type.BODY, 15);


                    }), 25, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, () -> Ingredient.ofItems(ModItems.RYELLOW),
                    List.of(new ArmorMaterial.Layer(Identifier.of(DennidMods.MOD_ID, "ryellow"))), 0, 0 ));
    public static final RegistryEntry<ArmorMaterial> BLACK_RUBIE_ARMOR_MATERIAL = ram("blackr",
            () -> new ArmorMaterial(Util.make(new EnumMap<>(Type.class),
                    map -> {
                        map.put(Type.BOOTS, 8);
                        map.put(Type.LEGGINGS, 11);
                        map.put(Type.HELMET, 9);
                        map.put(Type.CHESTPLATE, 12);
                        map.put(Type.BODY, 16);


                    }), 25, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, () -> Ingredient.ofItems(ModItems.BLACKR),
                    List.of(new ArmorMaterial.Layer(Identifier.of(DennidMods.MOD_ID, "rainbowr"))), 0, 0 ));
    public static final RegistryEntry<ArmorMaterial> RAINBOW_RUBIE_ARMOR_MATERIAL = ram("rainbowr",
            () -> new ArmorMaterial(Util.make(new EnumMap<>(Type.class),
                    map -> {
                        map.put(Type.BOOTS, 11);
                        map.put(Type.LEGGINGS, 14);
                        map.put(Type.HELMET, 13);
                        map.put(Type.CHESTPLATE, 16);
                        map.put(Type.BODY, 18);


                    }), 25, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, () -> Ingredient.ofItems(ModItems.RAINBOWR),
                    List.of(new ArmorMaterial.Layer(Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie"))), 0, 0 ));public static final RegistryEntry<ArmorMaterial> ENCHANTED_RAINBOW_RUBIE_ARMOR_MATERIAL = ram("enchanted_rainbow_rubie",
            () -> new ArmorMaterial(Util.make(new EnumMap<>(Type.class),
                    map -> {
                        map.put(Type.BOOTS, 15);
                        map.put(Type.LEGGINGS, 17);
                        map.put(Type.HELMET, 15);
                        map.put(Type.CHESTPLATE, 18);
                        map.put(Type.BODY, 20);


                    }), 25, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, () -> Ingredient.ofItems(ModItems.RAINBOWR),
                    List.of(new ArmorMaterial.Layer(Identifier.of(DennidMods.MOD_ID, "enchanted_rainbow_rubie"))), 0, 0 ));













    public static RegistryEntry<ArmorMaterial> ram(String name, Supplier<ArmorMaterial> m){
return Registry.registerReference(Registries.ARMOR_MATERIAL, Identifier.of(DennidMods.MOD_ID, name), m.get());
    }
}
