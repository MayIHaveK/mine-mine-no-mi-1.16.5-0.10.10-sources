/*    */ package xyz.pixelatedw.mineminenomi.api.effects;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ 
/*    */ public interface IColorOverlayEffect {
/*    */   @Nullable
/*    */   float[] getBodyOverlayColor(int paramInt1, int paramInt2);
/*    */   
/*    */   @Nullable
/*    */   default float[] getViewOverlayColor(int duration, int amplifier) {
/* 11 */     return getBodyOverlayColor(duration, amplifier);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */