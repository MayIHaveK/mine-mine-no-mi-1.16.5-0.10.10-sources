/*    */ package xyz.pixelatedw.mineminenomi.datagen.loottables.rewards;
/*    */ 
/*    */ import net.minecraft.loot.ConstantRange;
/*    */ import net.minecraft.loot.EmptyLootEntry;
/*    */ import net.minecraft.loot.IRandomRange;
/*    */ import net.minecraft.loot.ItemLootEntry;
/*    */ import net.minecraft.loot.LootEntry;
/*    */ import net.minecraft.loot.LootPool;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.util.IItemProvider;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModWeapons;
/*    */ 
/*    */ public class GinHardReward {
/* 13 */   private static final LootPool.Builder ITEMS = LootPool.func_216096_a()
/* 14 */     .name("mineminenomi:items")
/* 15 */     .func_216046_a((IRandomRange)ConstantRange.func_215835_a(1))
/* 16 */     .func_216045_a((LootEntry.Builder)EmptyLootEntry.func_216167_a()
/* 17 */       .func_216086_a(95))
/* 18 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModWeapons.TONFA.get())
/* 19 */       .func_216086_a(5));
/*    */   
/*    */   public static Pair<String, LootTable.Builder>[] getTables() {
/* 22 */     LootTable.Builder rewards = LootTable.func_216119_b()
/* 23 */       .func_216040_a(ITEMS);
/* 25 */     return new Pair[] { Pair.of("rewards", rewards) };
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */