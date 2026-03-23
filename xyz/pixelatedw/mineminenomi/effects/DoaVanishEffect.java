/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.IColorOverlayEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ILinkedEffect;
/*    */ 
/*    */ public class DoaVanishEffect extends VanishEffect implements ILinkedEffect, IColorOverlayEffect {
/*  7 */   private static final float[] OVERLAY_COLOR = new float[] { 0.2F, 0.68F, 0.53F, 0.5F };
/*    */   
/*    */   public boolean shouldUpdateClient() {
/* 11 */     return true;
/*    */   }
/*    */   
/*    */   public boolean disableParticles() {
/* 16 */     return true;
/*    */   }
/*    */   
/*    */   public float[] getBodyOverlayColor(int duration, int amplifier) {
/* 21 */     return OVERLAY_COLOR;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */