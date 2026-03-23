/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import net.minecraft.potion.EffectType;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class SeismicBubbleEffect extends ModEffect {
/*    */   public SeismicBubbleEffect() {
/*  9 */     super(EffectType.NEUTRAL, WyHelper.hexToRGB("#FFFFFF").getRGB());
/*    */   }
/*    */   
/*    */   public boolean shouldUpdateClient() {
/* 14 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 19 */     return false;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */