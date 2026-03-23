package xyz.pixelatedw.mineminenomi.api.quests.objectives;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.ItemStack;

public interface IEquipItemObjective {
  boolean checkEquippedItem(PlayerEntity paramPlayerEntity, ItemStack paramItemStack);
  
  boolean checkSlot(EquipmentSlotType paramEquipmentSlotType);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */