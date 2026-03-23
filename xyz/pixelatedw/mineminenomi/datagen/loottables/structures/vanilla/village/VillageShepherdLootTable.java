/*    */ package xyz.pixelatedw.mineminenomi.datagen.loottables.structures.vanilla.village;
/*    */ 
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.ConstantRange;
/*    */ import net.minecraft.loot.IRandomRange;
/*    */ import net.minecraft.loot.ItemLootEntry;
/*    */ import net.minecraft.loot.LootEntry;
/*    */ import net.minecraft.loot.LootPool;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.util.IItemProvider;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModArmors;
/*    */ 
/*    */ public class VillageShepherdLootTable {
/* 12 */   private static final LootPool.Builder ITEMS = LootPool.func_216096_a()
/* 13 */     .name("mineminenomi:items")
/* 14 */     .func_216046_a((IRandomRange)ConstantRange.func_215835_a(1))
/* 15 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ItemStack.field_190927_a.func_77973_b())
/* 16 */       .func_216086_a(90))
/* 17 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.STRAW_HAT.get())
/* 18 */       .func_216086_a(10));
/*    */   
/*    */   public static LootTable.Builder getPool() {
/* 21 */     return LootTable.func_216119_b()
/* 22 */       .func_216040_a(ITEMS);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */