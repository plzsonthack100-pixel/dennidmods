package net.dennid.dennidmod.block;


import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.dennid.dennidmod.DennidMods;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block RRUBIE_BLOCK = RegisterBM("red_rubie_block", new Block(AbstractBlock.Settings.create().strength(0.707f).requiresTool().
            sounds(BlockSoundGroup.AMETHYST_BLOCK).registryKey(RegistryKey.of(RegistryKeys.BLOCK,Identifier.of(DennidMods.MOD_ID, "red_rubie_block" )))
            ));

    public static final Block RRUBIE = RegisterBM("rainbow_rubie_block", new Block(AbstractBlock.Settings.copy(RRUBIE_BLOCK).registryKey(RegistryKey.of(RegistryKeys.BLOCK,Identifier.of(DennidMods.MOD_ID, "rainbow_rubie_block" )))));


    public static final Block GBLOCK= RegisterBM("god_block", new GodsBlock(AbstractBlock.Settings.create().strength(0.70f).requiresTool().registryKey(RegistryKey.of(RegistryKeys.BLOCK,Identifier.of(DennidMods.MOD_ID, "god_block" )))));
    public static void RMB(){

        DennidMods.LOGGER.info("Registring blocks for " + DennidMods.MOD_ID);



    }
    private static Block RegisterBM(String name,Block block){
        RBI(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(DennidMods.MOD_ID, name), block);

    }
    private static void RBI(String name, Block block){
        Registry.register(Registries.ITEM, Identifier.of(DennidMods.MOD_ID, name),
                new BlockItem(block, new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DennidMods.MOD_ID, name)))));

    }


}
