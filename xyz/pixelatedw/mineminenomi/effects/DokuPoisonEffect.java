/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.DamageOverTimeEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ITransmisibleByTouchEffect;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModDamageSource;
/*    */ 
/*    */ public class DokuPoisonEffect extends DamageOverTimeEffect implements ITransmisibleByTouchEffect {
/*    */   public DokuPoisonEffect() {
/* 10 */     super(ModDamageSource.POISON, 10.0F, 20);
/* 11 */     setDamageFunction(a -> getBaseDamage() + (float)a);
/*    */   }
/*    */   
/*    */   public boolean isTransmisibleByTouch() {
/* 16 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isLingering() {
/* 21 */     return true;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */