package net.dennid.dennidmod.datagen;

import net.dennid.dennidmod.item.ModItems;
import net.dennid.dennidmod.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;

import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.RUBIE_HELMET)
                .add(ModItems.RUBIE_CHESTPLATE).add(ModItems.RUBIE_LEGGINGS).add(ModItems.RUBIE_BOOTS)
        .add(ModItems.BLUERUBIE_CHESTPLATE)
                .add(ModItems.BLUERUBIE_LEGGINGS).add(ModItems.BLUERUBIE_HELMET).add(ModItems.BLUERUBIE_HELMET).add(ModItems.GREENRUBIE_HELMET)
                .add(ModItems.GREENRUBIE_CHESTPLATE).add(ModItems.GREENRUBIE_BOOTS).add(ModItems.GREENRUBIE_LEGGINGS).add(ModItems.YELLOWRUBIE_LEGGINGS).add(ModItems.YELLOWRUBIE_HELMET).add(ModItems.BLUERUBIE_HELMET).add(ModItems.GREENRUBIE_HELMET)
                .add(ModItems.YELLOWRUBIE_CHESTPLATE).add(ModItems.YELLOWRUBIE_BOOTS).add(ModItems.YELLOWRUBIE_LEGGINGS).add(ModItems.BLACKRUBIE_LEGGINGS).add(ModItems.BLACKRUBIE_HELMET).add(ModItems.BLACKRUBIE_HELMET).add(ModItems.BLACKRUBIE_HELMET)
                .add(ModItems.YELLOWRUBIE_CHESTPLATE).add(ModItems.BLACKRUBIE_BOOTS).add(ModItems.BLACKRUBIE_LEGGINGS).add(ModItems.RAINBOW_RUBIE_HELMET)
                .add(ModItems.RAINBOW_RUBIE_CHESTPLATE).add(ModItems.RAINBOW_RUBIE_BOOTS).add(ModItems.RAINBOW_RUBIE_LEGGINGS).add(ModItems.ENCHANTED_RAINBOW_RUBIE_HELMET)
                .add(ModItems.ENCHANTED_RAINBOW_RUBIE_CHESTPLATE).add(ModItems.ENCHANTED_RAINBOW_RUBIE_LEGGINGS).add(ModItems.ENCHANTED_RAINBOW_RUBIE_BOOTS);
getOrCreateTagBuilder(ModTags.Items.RUBIE_REPAIR).add(ModItems.RUBIE);

    }
}