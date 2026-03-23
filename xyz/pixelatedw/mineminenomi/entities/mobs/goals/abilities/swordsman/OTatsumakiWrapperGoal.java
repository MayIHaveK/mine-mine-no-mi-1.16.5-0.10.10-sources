/*    */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.swordsman;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.MobEntity;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.swordsman.OTatsumakiAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.GoalUtil;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.ai.AbilityWrapperGoal;
/*    */ 
/*    */ public class OTatsumakiWrapperGoal extends AbilityWrapperGoal<MobEntity, OTatsumakiAbility> {
/*    */   private LivingEntity target;
/*    */   
/* 12 */   private double distance = 6.0D;
/*    */   
/*    */   public OTatsumakiWrapperGoal(MobEntity entity) {
/* 15 */     super(entity, OTatsumakiAbility.INSTANCE);
/*    */   }
/*    */   
/*    */   public boolean canUseWrapper() {
/* 20 */     if (!GoalUtil.hasAliveTarget(this.entity))
/* 21 */       return false; 
/* 24 */     this.target = this.entity.func_70638_az();
/* 26 */     if (GoalUtil.isOutsideDistance((LivingEntity)this.entity, this.target, this.distance))
/* 27 */       return false; 
/* 30 */     return true;
/*    */   }
/*    */   
/*    */   public boolean canContinueToUseWrapper() {
/* 35 */     if (!GoalUtil.hasAliveTarget(this.entity))
/* 36 */       return false; 
/* 39 */     if (GoalUtil.isOutsideDistance((LivingEntity)this.entity, this.target, this.distance + 2.0D))
/* 40 */       return false; 
/* 43 */     return true;
/*    */   }
/*    */   
/*    */   public void startWrapper() {}
/*    */   
/*    */   public void tickWrapper() {
/* 52 */     GoalUtil.lookAtEntity(this.entity, (Entity)this.target);
/*    */   }
/*    */   
/*    */   public void stopWrapper() {}
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */