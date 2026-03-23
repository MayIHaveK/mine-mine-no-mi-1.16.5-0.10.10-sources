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
/*    */ import net.minecraft.loot.functions.SetNBT;
/*    */ import net.minecraft.nbt.CompoundNBT;
/*    */ import net.minecraft.nbt.INBT;
/*    */ import net.minecraft.util.IItemProvider;
/*    */ import org.apache.commons.lang3.tuple.Pair;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.ChallengeCore;
/*    */ import xyz.pixelatedw.mineminenomi.data.conditions.FirstCompletionRewardCondition;
/*    */ import xyz.pixelatedw.mineminenomi.data.functions.UnlockChallengesFunction;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModArmors;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModChallenges;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModWeapons;
/*    */ 
/*    */ public class JangoReward {
/* 20 */   public static final CompoundNBT HAT_NBT = createBicorneNbt();
/*    */   
/*    */   private static CompoundNBT createBicorneNbt() {
/* 22 */     CompoundNBT nbt = new CompoundNBT();
/* 23 */     CompoundNBT display = new CompoundNBT();
/* 24 */     display.func_74768_a("color", 3364244);
/* 25 */     nbt.func_218657_a("display", (INBT)display);
/* 26 */     return nbt;
/*    */   }
/*    */   
/* 29 */   private static final LootPool.Builder HARD_MODE = LootPool.func_216096_a()
/* 30 */     .name("mineminenomi:hard_mode")
/* 31 */     .func_216046_a((IRandomRange)ConstantRange.func_215835_a(1))
/* 32 */     .func_212840_b_(FirstCompletionRewardCondition.builder())
/* 33 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)Items.field_190931_a)
/* 34 */       .func_212841_b_((ILootFunction.IBuilder)UnlockChallengesFunction.builder((ChallengeCore)ModChallenges.JANGO_HARD.get())));
/*    */   
/* 36 */   private static final LootPool.Builder ITEMS = LootPool.func_216096_a()
/* 37 */     .name("mineminenomi:items")
/* 38 */     .func_216046_a((IRandomRange)ConstantRange.func_215835_a(1))
/* 39 */     .func_216045_a((LootEntry.Builder)EmptyLootEntry.func_216167_a()
/* 40 */       .func_216086_a(88))
/* 41 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModWeapons.CHAKRAM.get())
/* 42 */       .func_216086_a(2))
/* 43 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.WIDE_BRIM_HAT.get())
/* 44 */       .func_212841_b_((ILootFunction.IBuilder)SetNBT.func_215952_a(HAT_NBT))
/* 45 */       .func_216086_a(5))
/* 46 */     .func_216045_a((LootEntry.Builder)ItemLootEntry.func_216168_a((IItemProvider)ModArmors.HEART_GLASSES.get())
/* 47 */       .func_216086_a(5));
/*    */   
/*    */   public static Pair<String, LootTable.Builder>[] getTables() {
/* 50 */     LootTable.Builder rewards = LootTable.func_216119_b()
/* 51 */       .func_216040_a(HARD_MODE)
/* 52 */       .func_216040_a(ITEMS);
/* 54 */     return new Pair[] { Pair.of("rewards", rewards) };
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */