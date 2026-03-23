/*    */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.sniper;
/*    */ 
/*    */ import net.minecraft.entity.MobEntity;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.sniper.RenpatsuNamariBoshiAbility;
/*    */ 
/*    */ public class RenpatsuNamariBoshiWrapperGoal extends ChargeSniperAbilityGoal<MobEntity, RenpatsuNamariBoshiAbility> {
/*    */   public RenpatsuNamariBoshiWrapperGoal(MobEntity entity) {
/*  9 */     super(entity, RenpatsuNamariBoshiAbility.INSTANCE, 40);
/*    */   }
/*    */   
/*    */   public RenpatsuNamariBoshiWrapperGoal(MobEntity entity, int chargeup) {
/* 13 */     super(entity, RenpatsuNamariBoshiAbility.INSTANCE, chargeup);
/*    */   }
/*    */   
/*    */   public boolean canUseWrapper() {
/* 18 */     if (!super.canUseWrapper())
/* 19 */       return false; 
/* 22 */     return true;
/*    */   }
/*    */   
/*    */   public boolean canContinueToUseWrapper() {
/* 27 */     return super.canContinueToUseWrapper();
/*    */   }
/*    */   
/*    */   public void startWrapper() {
/* 32 */     super.startWrapper();
/*    */   }
/*    */   
/*    */   public void tickWrapper() {
/* 37 */     super.tickWrapper();
/*    */   }
/*    */   
/*    */   public void stopWrapper() {
/* 42 */     super.stopWrapper();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */