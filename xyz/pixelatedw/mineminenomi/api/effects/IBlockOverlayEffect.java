/*   */ package xyz.pixelatedw.mineminenomi.api.effects;
/*   */ 
/*   */ import net.minecraft.block.Block;
/*   */ 
/*   */ public interface IBlockOverlayEffect {
/*   */   Block getBlockOverlay(int paramInt1, int paramInt2);
/*   */   
/*   */   default float[] getOverlayColor() {
/* 9 */     return new float[] { 1.0F, 1.0F, 1.0F, 1.0F };
/*   */   }
/*   */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */