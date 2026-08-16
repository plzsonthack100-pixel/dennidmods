package net.dennid.dennidmod.item;

import com.google.common.base.Suppliers;
import net.dennid.dennidmod.util.ModTags;
import net.minecraft.block.Block;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;

import java.util.Objects;
import java.util.function.Supplier;

public class ModToolMaterials  {
public static final ToolMaterial RUBIE = new ToolMaterial(ModTags.Blocks.INCORECT, 1861, 8.60f, 3.50f, 22, ModTags.Items.RUBIE_REPAIR);
    public static final ToolMaterial BRUBIE = new ToolMaterial(ModTags.Blocks.INCORECT, 1991, 9.0F, 4.50F, 25, ModTags.Items.RUBIE_REPAIR);
    public static final ToolMaterial GRUBIE = new ToolMaterial(ModTags.Blocks.INCORECT, 2000, 10.0F,  4.60F, 27, ModTags.Items.RUBIE_REPAIR);
    public static final ToolMaterial YRUBIE = new ToolMaterial(ModTags.Blocks.INCORECT, 2100, 11.0F,  5.00F, 30, ModTags.Items.RUBIE_REPAIR);
    public static final ToolMaterial BBRUBIE = new ToolMaterial(ModTags.Blocks.INCORECT, 2200, 12.0F,  6.00F, 33, ModTags.Items.RUBIE_REPAIR);
    public static final ToolMaterial RRUBIE = new ToolMaterial(ModTags.Blocks.INCORECT, 2300, 13.0F,  7.00F, 36, ModTags.Items.RUBIE_REPAIR);
    public static final ToolMaterial ENRRUBIE = new ToolMaterial(ModTags.Blocks.INCORECT, 99999999, 17.0F,  10.00F, 69, ModTags.Items.RUBIE_REPAIR);


}
