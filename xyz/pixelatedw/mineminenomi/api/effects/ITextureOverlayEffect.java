/*    */ package xyz.pixelatedw.mineminenomi.api.effects;
/*    */ 
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModRenderTypes;
/*    */ 
/*    */ public interface ITextureOverlayEffect {
/*    */   ResourceLocation getBodyTexture(int paramInt1, int paramInt2);
/*    */   
/*    */   default ResourceLocation getViewTexture(int duration, int amplifier) {
/* 13 */     return getBodyTexture(duration, amplifier);
/*    */   }
/*    */   
/*    */   default float[] getOverlayColor() {
/* 17 */     return new float[] { 1.0F, 1.0F, 1.0F, 1.0F };
/*    */   }
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   default RenderType getRenderType() {
/* 22 */     return ModRenderTypes.TRANSPARENT_COLOR;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */