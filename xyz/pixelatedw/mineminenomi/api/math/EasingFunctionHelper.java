/*     */ package xyz.pixelatedw.mineminenomi.api.math;
/*     */ 
/*     */ public class EasingFunctionHelper {
/*     */   public static float easeInOutQuad(Float x) {
/*   6 */     return easeInQuad(x) * (1.0F - x) + easeOutQuad(x) * x;
/*     */   }
/*     */   
/*     */   public static float easeOutQuad(Float x) {
/*  10 */     return (float)(1.0D - Math.pow((double)(1.0F - x), 2.0D));
/*     */   }
/*     */   
/*     */   public static float easeInQuad(Float x) {
/*  14 */     return x * x;
/*     */   }
/*     */   
/*     */   public static float easeOutCubic(Float x) {
/*  18 */     return (float)(1.0D - Math.pow((double)(1.0F - x), 3.0D));
/*     */   }
/*     */   
/*     */   public static float easeInCubic(Float x) {
/*  22 */     return x * x * x;
/*     */   }
/*     */   
/*     */   public static float easeInOutCubic(Float x) {
/*  26 */     return (float)(((double)x < 0.5D) ? (double)(4.0F * x * x * x) : (1.0D - Math.pow((double)(-2.0F * x + 2.0F), 3.0D) / 2.0D));
/*     */   }
/*     */   
/*     */   public static float easeOutSine(Float x) {
/*  30 */     return (float)Math.sin((double)x * Math.PI / 2.0D);
/*     */   }
/*     */   
/*     */   public static float easeInSine(Float x) {
/*  34 */     return (float)(1.0D - Math.cos((double)x * Math.PI / 2.0D));
/*     */   }
/*     */   
/*     */   public static float easeInOutSine(Float x) {
/*  38 */     return (float)(-(Math.cos(Math.PI * (double)x) - 1.0D) / 2.0D);
/*     */   }
/*     */   
/*     */   public static float easeInBack(Float x) {
/*  42 */     float y1 = 1.70158F;
/*  43 */     float y2 = y1 + 1.0F;
/*  44 */     return y2 * x * x * x - y1 * x * x;
/*     */   }
/*     */   
/*     */   public static float easeOutBack(Float x) {
/*  48 */     float y1 = 1.70158F;
/*  49 */     float y2 = y1 + 1.0F;
/*  50 */     return (float)(1.0D + (double)y2 * Math.pow((double)(x - 1.0F), 3.0D) + (double)y1 * Math.pow((double)(x - 1.0F), 2.0D));
/*     */   }
/*     */   
/*     */   public static float easeInOutBack(Float x) {
/*  54 */     float y1 = 1.70158F;
/*  55 */     float y2 = y1 + 1.525F;
/*  56 */     return (float)(((double)x < 0.5D) ? (Math.pow((double)(2.0F * x), 2.0D) * (double)((y2 + 1.0F) * 2.0F * x - y2) / 2.0D) : ((Math.pow((double)(2.0F * x - 2.0F), 2.0D) * (double)((y2 + 1.0F) * (x * 2.0F - 2.0F) + y2) + 2.0D) / 2.0D));
/*     */   }
/*     */   
/*     */   public static float easeInElastic(Float x) {
/*  60 */     float y = 2.0943952F;
/*  61 */     return (float)((x == 0.0F) ? 0.0D : ((x == 1.0F) ? 1.0D : (-Math.pow(2.0D, (double)(10.0F * x - 10.0F)) * Math.sin(((double)(x * 10.0F) - 10.75D) * (double)y))));
/*     */   }
/*     */   
/*     */   public static float easeOutElastic(Float x) {
/*  65 */     float y = 2.0943952F;
/*  66 */     return (float)((x == 0.0F) ? 0.0D : ((x == 1.0F) ? 1.0D : (Math.pow(2.0D, (double)(-10.0F * x)) * Math.sin(((double)(x * 10.0F) - 0.75D) * (double)y) + 1.0D)));
/*     */   }
/*     */   
/*     */   public static float easeInOutElastic(Float x) {
/*  70 */     float y = 1.3962634F;
/*  71 */     return 
/*     */       
/*  74 */       (float)((x == 0.0F) ? 0.0D : ((x == 1.0F) ? 1.0D : (((double)x < 0.5D) ? (-(Math.pow(2.0D, (double)(20.0F * x - 10.0F)) * Math.sin(((double)(20.0F * x) - 11.125D) * (double)y)) / 2.0D) : (Math.pow(2.0D, (double)(-20.0F * x + 10.0F)) * Math.sin(((double)(20.0F * x) - 11.125D) * (double)y) / 2.0D + 1.0D))));
/*     */   }
/*     */   
/*     */   public static float easeInBounce(Float x) {
/*  78 */     return easeOutBounce(Float.valueOf(1.0F - x));
/*     */   }
/*     */   
/*     */   public static float easeOutBounce(Float x) {
/*  82 */     float n = 7.5625F;
/*  83 */     float d = 2.75F;
/*  85 */     if (x < 1.0F / d)
/*  86 */       return n * x * x; 
/*  88 */     if (x < 2.0F / d)
/*  89 */       return (float)((double)(n * (x = x - 1.5F / d) * x) + 0.75D); 
/*  91 */     if ((double)x < 2.5D / (double)d)
/*  92 */       return (float)((double)(n * (x = x - 2.25F / d) * x) + 0.9375D); 
/*  95 */     return (float)((double)(n * (x = x - 2.625F / d) * x) + 0.984375D);
/*     */   }
/*     */   
/*     */   public static float easeInOutBounce(Float x) {
/* 100 */     return ((double)x < 0.5D) ? ((1.0F - easeOutBounce(Float.valueOf(1.0F - 2.0F * x))) / 2.0F) : ((1.0F + easeOutBounce(Float.valueOf(2.0F * x - 1.0F))) / 2.0F);
/*     */   }
/*     */   
/*     */   public static float easeAbsoluteSine(Float x) {
/* 104 */     return (float)Math.abs(Math.sin((double)x));
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */