/*    */ package xyz.pixelatedw.mineminenomi.quests.objectives;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.DamageSource;
/*    */ import xyz.pixelatedw.mineminenomi.api.ISweep;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.AbilityDamageSource;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.ItemsHelper;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*    */ 
/*    */ public class SharedHitChecks {
/*    */   public static final HitEntityObjective.ICheckHit HAS_SWORD;
/*    */   
/*    */   public static final HitEntityObjective.ICheckHit HAS_BOW;
/*    */   
/*    */   static {
/* 13 */     HAS_SWORD = ((player, target, source, amount) -> {
/* 15 */         ItemStack heldItem = player.func_184614_ca();
/* 16 */         return ItemsHelper.isSword(heldItem);
/*    */       });
/* 19 */     HAS_BOW = ((player, target, source, amount) -> {
/* 21 */         ItemStack heldItem = player.func_184614_ca();
/* 22 */         return ItemsHelper.isBow(heldItem);
/*    */       });
/*    */   }
/*    */   
/*    */   public static final HitEntityObjective.ICheckHit IS_KICKING = (player, target, source, amount) -> {
/* 27 */       ItemStack heldItem = player.func_184614_ca();
/* 28 */       return (heldItem.func_190926_b() && EntityStatsCapability.get((LivingEntity)player).isBlackLeg());
/*    */     };
/*    */   
/* 33 */   public static final HitEntityObjective.ICheckHit SWEEP_ATTACK_CHECK = (player, target, source, amount) -> ((ISweep)source).isSweeping();
/*    */   
/*    */   public static final HitEntityObjective.ICheckHit checkAbilitySource(AbilityCore ability) {
/* 38 */     return (player, target, source, amount) -> 
/*    */       
/* 40 */       (source instanceof AbilityDamageSource && ((AbilityDamageSource)source).getAbilitySource().equals(ability));
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */