/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.DamageOverTimeEffect;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModDamageSource;
/*    */ 
/*    */ public class TokudaiCandlePoisonEffect extends DamageOverTimeEffect {
/*    */   public TokudaiCandlePoisonEffect() {
/*  9 */     super(ModDamageSource.POISON, 10.0F, 30);
/* 10 */     setDamageFunction(amp -> {
/* 11 */           if (amp <= 0)
/* 12 */             amp = 1; 
/* 14 */           return getBaseDamage() * (float)amp;
/*    */         });
/*    */   }
/*    */   
/*    */   public boolean isLingering() {
/* 20 */     return true;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */