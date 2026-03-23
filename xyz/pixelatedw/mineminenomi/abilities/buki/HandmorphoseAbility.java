/*    */ package xyz.pixelatedw.mineminenomi.abilities.buki;
/*    */ 
/*    */ import java.lang.invoke.SerializedLambda;
/*    */ import java.util.Arrays;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.PunchTriggerAbility;
/*    */ 
/*    */ public class HandmorphoseAbility extends PunchTriggerAbility {
/* 12 */   public static final AbilityCore<HandmorphoseAbility> INSTANCE = new AbilityCore.Builder<HandmorphoseAbility>("Handmorphose", AbilityCategory.DEVIL_FRUITS, HandmorphoseAbility::new)
/* 13 */     .build();
/*    */   
/*    */   public HandmorphoseAbility(AbilityCore<HandmorphoseAbility> core) {
/* 17 */     super(core);
/* 19 */     this.onStartContinuityEvent = this::onStartContinuity;
/* 20 */     this.duringContinuityEvent = this::duringContinuityEvent;
/* 21 */     this.beforeContinuityStopEvent = this::beforeContinuityStopEvent;
/* 23 */     stopAfterUsage(false);
/* 24 */     this.onSwingEvent = this::onSwingEvent;
/*    */   }
/*    */   
/*    */   private boolean onSwingEvent(PlayerEntity player) {
/* 29 */     return true;
/*    */   }
/*    */   
/*    */   private boolean beforeContinuityStopEvent(PlayerEntity player) {
/* 34 */     return true;
/*    */   }
/*    */   
/*    */   private void duringContinuityEvent(PlayerEntity playerEntity, int i) {}
/*    */   
/*    */   private boolean onStartContinuity(PlayerEntity player) {
/* 42 */     return true;
/*    */   }
/*    */   
/*    */   public enum Mode {
/* 47 */     SWORD, CANNON, REVOLVER;
/*    */     
/*    */     public Mode getNext() {
/* 53 */       return ((long)ordinal() == Arrays.<Mode>stream(values()).count() - 1L) ? SWORD : values()[ordinal() + 1];
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */