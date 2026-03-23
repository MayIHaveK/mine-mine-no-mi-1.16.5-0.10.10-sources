/*    */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.bomu;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.MobEntity;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.bomu.NoseFancyCannonAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.GoalUtil;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.ai.AbilityWrapperGoal;
/*    */ 
/*    */ public class NoseFancyCannonWrapperGoal extends AbilityWrapperGoal<MobEntity, NoseFancyCannonAbility> {
/*    */   private LivingEntity target;
/*    */   
/* 12 */   private double distance = 30.0D;
/*    */   
/*    */   public NoseFancyCannonWrapperGoal(MobEntity entity) {
/* 15 */     super(entity, NoseFancyCannonAbility.INSTANCE);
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
/* 35 */     return false;
/*    */   }
/*    */   
/*    */   public void startWrapper() {
/* 40 */     GoalUtil.lookAtEntity(this.entity, (Entity)this.target);
/*    */   }
/*    */   
/*    */   public void tickWrapper() {}
/*    */   
/*    */   public void stopWrapper() {}
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */