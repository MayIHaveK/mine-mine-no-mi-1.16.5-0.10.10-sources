package xyz.pixelatedw.mineminenomi.api.quests.objectives;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;

public interface IObtainItemObjective {
  boolean checkItem(ItemStack paramItemStack);
  
  int checkItems(ArrayList<ItemStack> paramArrayList);
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */