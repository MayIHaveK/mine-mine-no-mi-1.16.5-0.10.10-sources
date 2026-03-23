/*    */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.kage;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.MobEntity;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.kage.BrickBatAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.GoalUtil;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.ai.AbilityWrapperGoal;
/*    */ 
/*    */ public class BrickBatWrapperGoal extends AbilityWrapperGoal<MobEntity, BrickBatAbility> {
/*    */   private LivingEntity target;
/*    */   
/* 12 */   private double distance = 15.0D;
/*    */   
/*    */   public BrickBatWrapperGoal(MobEntity entity) {
/* 15 */     super(entity, BrickBatAbility.INSTANCE);
/*    */   }
/*    */   
/*    */   public boolean canUseWrapper() {
/* 20 */     if (!GoalUtil.hasAliveTarget(this.entity))
/* 21 */       return false; 
/* 24 */     this.target = this.entity.func_70638_az();
/* 26 */     if (this.entity.func_70068_e((Entity)this.target) > this.distance * this.distance)
/* 27 */       return false; 
/* 30 */     return true;
/*    */   }
/*    */   
/*    */   public boolean canContinueToUseWrapper() {
/* 35 */     if (this.entity.func_70068_e((Entity)this.target) > this.distance * this.distance)
/* 36 */       return false; 
/* 38 */     return true;
/*    */   }
/*    */   
/*    */   public void startWrapper() {}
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