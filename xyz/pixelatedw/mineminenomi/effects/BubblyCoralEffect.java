/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import net.minecraft.potion.EffectType;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.IColorOverlayEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class BubblyCoralEffect extends ModEffect implements IColorOverlayEffect {
/*    */   public BubblyCoralEffect() {
/* 10 */     super(EffectType.NEUTRAL, WyHelper.hexToRGB("#000000").getRGB());
/*    */   }
/*    */   
/*    */   public boolean shouldUpdateClient() {
/* 15 */     return true;
/*    */   }
/*    */   
/*    */   public float[] getBodyOverlayColor(int duration, int amplifier) {
/* 20 */     return new float[] { 0.0F, 0.41F, 0.58F, 0.11F };
/*    */   }
/*    */   
/*    */   public boolean isBlockingRotations() {
/* 25 */     return false;
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 30 */     return false;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */