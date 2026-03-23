/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import net.minecraft.potion.EffectType;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ITextureOverlayEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ITransmisibleByTouchEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModResources;
/*    */ 
/*    */ public class OilCoveredEffect extends ModEffect implements ITextureOverlayEffect, ITransmisibleByTouchEffect {
/*    */   public OilCoveredEffect() {
/* 14 */     super(EffectType.NEUTRAL, 0);
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 19 */     return false;
/*    */   }
/*    */   
/*    */   public boolean shouldUpdateClient() {
/* 24 */     return true;
/*    */   }
/*    */   
/*    */   public float[] getOverlayColor() {
/* 30 */     return new float[] { 0.0F, 0.0F, 0.0F, 1.0F };
/*    */   }
/*    */   
/*    */   public ResourceLocation getBodyTexture(int duration, int amplifier) {
/* 36 */     return ModResources.FROSTBITE_3;
/*    */   }
/*    */   
/*    */   public boolean isTransmisibleByTouch() {
/* 41 */     return true;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */