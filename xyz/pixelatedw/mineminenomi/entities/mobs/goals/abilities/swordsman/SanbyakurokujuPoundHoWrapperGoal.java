/*    */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.swordsman;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.MobEntity;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.swordsman.SanbyakurokujuPoundHoAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.GoalUtil;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.ai.AbilityWrapperGoal;
/*    */ 
/*    */ public class SanbyakurokujuPoundHoWrapperGoal extends AbilityWrapperGoal<MobEntity, SanbyakurokujuPoundHoAbility> {
/*    */   private LivingEntity target;
/*    */   
/* 11 */   private double distance = 5.0D;
/*    */   
/*    */   public SanbyakurokujuPoundHoWrapperGoal(MobEntity entity) {
/* 14 */     super(entity, SanbyakurokujuPoundHoAbility.INSTANCE);
/*    */   }
/*    */   
/*    */   public boolean canUseWrapper() {
/* 19 */     if (!GoalUtil.hasAliveTarget(this.entity))
/* 20 */       return false; 
/* 23 */     this.target = this.entity.func_70638_az();
/* 25 */     if (GoalUtil.isWithinDistance((LivingEntity)this.entity, this.target, this.distance))
/* 26 */       return false; 
/* 29 */     return true;
/*    */   }
/*    */   
/*    */   public boolean canContinueToUseWrapper() {
/* 34 */     return true;
/*    */   }
/*    */   
/*    */   public void startWrapper() {}
/*    */   
/*    */   public void tickWrapper() {
/* 43 */     GoalUtil.lookAtEntity(this.entity, (Entity)this.target);
/*    */   }
/*    */   
/*    */   public void stopWrapper() {}
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */