package net.dennid.dennidmod.OTJS;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.ClickType;

public class ShadowClones extends Item {
    public ShadowClones(Settings settings) {
        super(settings);
    }

    @Override
    public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
        System.out.println("It works!!");
        return super.onClicked(stack, otherStack, slot, clickType, player, cursorStackReference);
    }
}
