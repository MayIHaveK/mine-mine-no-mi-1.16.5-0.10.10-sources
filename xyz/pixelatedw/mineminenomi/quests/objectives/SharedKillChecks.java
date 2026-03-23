/*    */ package xyz.pixelatedw.mineminenomi.quests.objectives;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.DamageSource;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.damagesource.AbilityDamageSource;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.ItemsHelper;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModItems;
/*    */ 
/*    */ public class SharedKillChecks {
/*    */   public static final KillEntityObjective.ICheckKill HAS_SWORD;
/*    */   
/*    */   public static final KillEntityObjective.ICheckKill HAS_BOW;
/*    */   
/*    */   public static final KillEntityObjective.ICheckKill HAS_EMPTY_HAND;
/*    */   
/*    */   static {
/* 13 */     HAS_SWORD = ((player, target, source) -> {
/* 15 */         ItemStack heldItem = player.func_184614_ca();
/* 16 */         return ItemsHelper.isSword(heldItem);
/*    */       });
/* 19 */     HAS_BOW = ((player, target, source) -> {
/* 21 */         ItemStack heldItem = player.func_184614_ca();
/* 22 */         return ItemsHelper.isBow(heldItem);
/*    */       });
/* 25 */     HAS_EMPTY_HAND = ((player, target, source) -> {
/* 27 */         ItemStack heldItem = player.func_184614_ca();
/* 28 */         return heldItem.func_190926_b();
/*    */       });
/*    */   }
/*    */   
/*    */   public static final KillEntityObjective.ICheckKill IS_KICKING = (player, target, source) -> {
/* 33 */       ItemStack heldItem = player.func_184614_ca();
/* 34 */       return (heldItem.func_190926_b() && EntityStatsCapability.get((LivingEntity)player).isBlackLeg());
/*    */     };
/*    */   
/*    */   public static final KillEntityObjective.ICheckKill HAS_CANNON_BALL;
/*    */   
/*    */   static {
/* 37 */     HAS_CANNON_BALL = ((player, target, source) -> {
/* 39 */         ItemStack heldItem = player.func_184614_ca();
/* 40 */         return (heldItem.func_77973_b() == ModItems.CANNON_BALL.get());
/*    */       });
/*    */   }
/*    */   
/* 43 */   public static final KillEntityObjective.ICheckKill HAS_BRALWER_HAND_CHECK = HAS_EMPTY_HAND.or(HAS_CANNON_BALL);
/*    */   
/* 47 */   public static final KillEntityObjective.ICheckKill AIRBORNE_ENEMY_CHECK = (player, target, source) -> (!target.func_233570_aj_() && !target.func_70090_H());
/*    */   
/*    */   @Deprecated
/* 56 */   public static final KillEntityObjective.ICheckKill PLAYER_RUNNING_CHECK = (player, target, source) -> player.func_70051_ag();
/*    */   
/*    */   public static final KillEntityObjective.ICheckKill CRITICAL_KILL_CHECK;
/*    */   
/*    */   static {
/* 59 */     CRITICAL_KILL_CHECK = ((player, target, source) -> {
/* 61 */         boolean criticalFlag = (player.field_70143_R > 0.0F && !player.func_233570_aj_() && !player.func_70617_f_() && !player.func_70090_H() && !player.func_184218_aH());
/* 62 */         return criticalFlag;
/*    */       });
/*    */   }
/*    */   
/* 67 */   public static final KillEntityObjective.ICheckKill ON_FIRE_ENEMY_CHECK = (player, target, source) -> (target.func_223314_ad() > 0);
/*    */   
/* 72 */   public static final KillEntityObjective.ICheckKill ON_FIRE_PLAYER_CHECK = (player, target, source) -> (player.func_223314_ad() > 0);
/*    */   
/*    */   public static final KillEntityObjective.ICheckKill checkAbilitySource(AbilityCore ability) {
/* 77 */     return (player, target, source) -> 
/*    */       
/* 79 */       (source instanceof AbilityDamageSource && ((AbilityDamageSource)source).getAbilitySource().equals(ability));
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */