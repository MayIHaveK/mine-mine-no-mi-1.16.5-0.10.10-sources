/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import net.minecraft.potion.EffectInstance;
/*    */ import net.minecraft.potion.EffectType;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ 
/*    */ public class LaunchedEffect extends ModEffect {
/*    */   public LaunchedEffect() {
/*  9 */     super(EffectType.NEUTRAL, 0);
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 14 */     return false;
/*    */   }
/*    */   
/*    */   public boolean shouldRender(EffectInstance effect) {
/* 19 */     return true;
/*    */   }
/*    */   
/*    */   public boolean shouldRenderHUD(EffectInstance effect) {
/* 24 */     return true;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */