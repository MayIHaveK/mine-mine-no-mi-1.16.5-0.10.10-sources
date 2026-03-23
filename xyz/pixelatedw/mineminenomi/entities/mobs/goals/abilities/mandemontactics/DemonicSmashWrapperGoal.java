/*    */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.mandemontactics;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.MobEntity;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.mandemontactics.DemonicSmashAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.GoalUtil;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.ai.AbilityWrapperGoal;
/*    */ 
/*    */ public class DemonicSmashWrapperGoal extends AbilityWrapperGoal<MobEntity, DemonicSmashAbility> {
/*    */   private LivingEntity target;
/*    */   
/* 11 */   private double minDistance = 10.0D;
/*    */   
/*    */   public DemonicSmashWrapperGoal(MobEntity entity) {
/* 14 */     super(entity, DemonicSmashAbility.INSTANCE);
/*    */   }
/*    */   
/*    */   public boolean canUseWrapper() {
/* 19 */     if (!GoalUtil.hasAliveTarget(this.entity))
/* 20 */       return false; 
/* 23 */     this.target = this.entity.func_70638_az();
/* 25 */     if (!GoalUtil.canSee(this.entity, this.target))
/* 26 */       return false; 
/* 29 */     if (GoalUtil.isOutsideDistance((LivingEntity)this.entity, this.target, this.minDistance))
/* 30 */       return false; 
/* 33 */     return true;
/*    */   }
/*    */   
/*    */   public boolean canContinueToUseWrapper() {
/* 38 */     return true;
/*    */   }
/*    */   
/*    */   public void startWrapper() {
/* 43 */     GoalUtil.lookAtEntity(this.entity, (Entity)this.target);
/*    */   }
/*    */   
/*    */   public void tickWrapper() {
/* 48 */     GoalUtil.lookAtEntity(this.entity, (Entity)this.target);
/*    */   }
/*    */   
/*    */   public void stopWrapper() {}
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */