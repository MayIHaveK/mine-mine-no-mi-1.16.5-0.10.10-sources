/*    */ package xyz.pixelatedw.mineminenomi.datagen.loottables.rewards;
/*    */ 
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.loot.ConstantRange;
/*    */ import net.minecraft.loot.EmptyLootEntry;
/*    */ import net.minecraft.loot.IRandomRange;
/*    */ import net.minecraft.loot.ItemLootEntry;
/*    */ import net.minecraft.loot.LootEntry;
/*    */ import net.minecraft.loot.LootPool;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.loot.functions.ILootFunction;
/*    */ import net.minecraft.util.IItemProvider;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.ChallengeCore;
/*    */ import xyz.pixelatedw.mineminenomi.data.conditions.FirstCompletionRewardCondition;
/*    */ import xyz.pixelatedw.mineminenomi.data.functions.UnlockChallengesFunction;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModArmors;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModChallenges;
/*    */ 
/*    */ public class Mr3Reward {
/* 17 */   private static final LootPool.Builder HARD_MODE = LootPool.func_216096_a()
/* 18 */     .name("mineminenomi:hard_mode")
/* 19 */     .func_216046_a((IRandomRange)ConstantRange.func_215835_a(1))
/* 20 */     .func_212840_b_(FirstCompletionRewardCondition.builder())
/* 21 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)Items.field_190931_a)
/* 22 */       .func_212841_b_((ILootFunction.IBuilder)UnlockChallengesFunction.builder((ChallengeCore)ModChallenges.MR_3_HARD.get())));
/*    */   
/* 24 */   private static final LootPool.Builder ITEMS = LootPool.func_216096_a()
/* 25 */     .name("mineminenomi:items")
/* 26 */     .func_216046_a((IRandomRange)ConstantRange.func_215835_a(1))
/* 27 */     .func_216045_a((LootEntry.Builder)EmptyLootEntry.func_216167_a()
/* 28 */       .func_216086_a(80))
/* 29 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.MR3_GLASSES.get())
/* 30 */       .func_216086_a(5))
/* 31 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.MR3_CHEST.get())
/* 32 */       .func_216086_a(5))
/* 33 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.MR3_FEET.get())
/* 34 */       .func_216086_a(5))
/* 35 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.MR3_LEGS.get())
/* 36 */       .func_216086_a(5));
/*    */   
/*    */   public static Pair<String, LootTable.Builder>[] getTables() {
/* 39 */     LootTable.Builder rewards = LootTable.func_216119_b()
/* 40 */       .func_216040_a(HARD_MODE)
/* 41 */       .func_216040_a(ITEMS);
/* 43 */     return new Pair[] { Pair.of("rewards", rewards) };
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */