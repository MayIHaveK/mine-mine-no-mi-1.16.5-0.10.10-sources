/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import net.minecraft.potion.EffectInstance;
/*    */ import net.minecraft.potion.EffectType;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ 
/*    */ public class HeatEggTempoEffect extends ModEffect {
/*    */   public HeatEggTempoEffect() {
/* 10 */     super(EffectType.BENEFICIAL, 0);
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 15 */     return false;
/*    */   }
/*    */   
/*    */   public boolean shouldRender(EffectInstance effect) {
/* 20 */     return true;
/*    */   }
/*    */   
/*    */   public boolean shouldRenderHUD(EffectInstance effect) {
/* 25 */     return true;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */