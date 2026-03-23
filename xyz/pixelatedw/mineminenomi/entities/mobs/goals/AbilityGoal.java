/*    */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals;
/*    */ 
/*    */ import net.minecraft.entity.ai.goal.Goal;
/*    */ import net.minecraft.entity.ai.goal.PrioritizedGoal;
/*    */ import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;
/*    */ 
/*    */ @Deprecated
/*    */ public abstract class AbilityGoal<T extends OPEntity> extends Goal {
/*    */   protected T entity;
/*    */   
/*    */   public AbilityGoal(T entity) {
/* 11 */     this.entity = entity;
/*    */   }
/*    */   
/*    */   public boolean func_75250_a() {
/* 16 */     if (isChargingAbility())
/* 17 */       return false; 
/* 20 */     if (isOtherAbilityRunning())
/* 21 */       return false; 
/* 24 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isOtherAbilityRunning() {
/* 28 */     return this.entity.field_70714_bg.func_220888_c().anyMatch(g -> (g.func_220772_j() instanceof AbilityGoal && !(g.func_220772_j() instanceof IParallelGoal)));
/*    */   }
/*    */   
/*    */   public boolean isChargingAbility() {
/* 32 */     return this.entity.field_70714_bg.func_220888_c().anyMatch(g -> (g.func_220772_j() instanceof ChargingGoal && !(g.func_220772_j() instanceof IParallelGoal) && ((ChargingGoal)
/* 33 */         g.func_220772_j()).isCharging()));
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */