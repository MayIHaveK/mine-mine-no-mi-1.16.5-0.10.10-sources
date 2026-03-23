/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.potion.EffectType;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.IVanishEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ 
/*    */ public class VanishEffect extends ModEffect implements IVanishEffect {
/*    */   public VanishEffect() {
/* 10 */     super(EffectType.BENEFICIAL, 8356754);
/*    */   }
/*    */   
/*    */   public boolean shouldUpdateClient() {
/* 15 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isVanished(LivingEntity entity, int duration, int amplifier) {
/* 20 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 25 */     return false;
/*    */   }
/*    */   
/*    */   public boolean disableParticles() {
/* 30 */     return false;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */