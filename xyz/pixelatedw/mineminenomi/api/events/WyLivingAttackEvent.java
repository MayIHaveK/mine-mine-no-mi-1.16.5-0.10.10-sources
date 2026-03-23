/*    */ package xyz.pixelatedw.mineminenomi.api.events;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.DamageSource;
/*    */ import net.minecraftforge.event.entity.living.LivingEvent;
/*    */ import net.minecraftforge.eventbus.api.Cancelable;
/*    */ 
/*    */ @Cancelable
/*    */ public class WyLivingAttackEvent extends LivingEvent {
/*    */   private DamageSource source;
/*    */   
/*    */   private float amount;
/*    */   
/*    */   public WyLivingAttackEvent(LivingEntity entity, DamageSource source, float amount) {
/* 15 */     super(entity);
/* 17 */     this.source = source;
/* 18 */     this.amount = amount;
/*    */   }
/*    */   
/*    */   public DamageSource getSource() {
/* 22 */     return this.source;
/*    */   }
/*    */   
/*    */   public void setSource(DamageSource source) {
/* 26 */     this.source = source;
/*    */   }
/*    */   
/*    */   public float getAmount() {
/* 30 */     return this.amount;
/*    */   }
/*    */   
/*    */   public void setAmount(float amount) {
/* 34 */     this.amount = amount;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */