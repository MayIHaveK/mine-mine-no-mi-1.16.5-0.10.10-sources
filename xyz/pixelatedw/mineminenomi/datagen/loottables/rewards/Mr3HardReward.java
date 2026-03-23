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
/*    */ import xyz.pixelatedw.mineminenomi.init.ModArmors;
/*    */ 
/*    */ public class Mr3HardReward {
/* 13 */   private static final LootPool.Builder ITEMS = LootPool.func_216096_a()
/* 14 */     .name("mineminenomi:items")
/* 15 */     .func_216046_a((IRandomRange)ConstantRange.func_215835_a(1))
/* 16 */     .func_216045_a((LootEntry.Builder)EmptyLootEntry.func_216167_a()
/* 17 */       .func_216086_a(94))
/* 18 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.MR3_GLASSES.get())
/* 19 */       .func_216086_a(2))
/* 20 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.MR3_CHEST.get())
/* 21 */       .func_216086_a(2))
/* 22 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.MR3_FEET.get())
/* 23 */       .func_216086_a(2))
/* 24 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.MR3_LEGS.get())
/* 25 */       .func_216086_a(2));
/*    */   
/*    */   public static Pair<String, LootTable.Builder>[] getTables() {
/* 28 */     LootTable.Builder rewards = LootTable.func_216119_b()
/* 29 */       .func_216040_a(ITEMS);
/* 31 */     return new Pair[] { Pair.of("rewards", rewards) };
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */