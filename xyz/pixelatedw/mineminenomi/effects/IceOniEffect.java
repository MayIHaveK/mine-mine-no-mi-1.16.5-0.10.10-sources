/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.potion.Effect;
/*    */ import net.minecraft.potion.EffectInstance;
/*    */ import net.minecraft.potion.EffectType;
/*    */ import net.minecraft.potion.Effects;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.IColorOverlayEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ITransmisibleByProximityEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class IceOniEffect extends ModEffect implements IColorOverlayEffect, ITransmisibleByProximityEffect {
/*    */   public IceOniEffect() {
/* 17 */     super(EffectType.HARMFUL, WyHelper.hexToRGB("#000000").getRGB());
/*    */   }
/*    */   
/*    */   public boolean shouldRender(EffectInstance effect) {
/* 22 */     return true;
/*    */   }
/*    */   
/*    */   public boolean shouldRenderHUD(EffectInstance effect) {
/* 27 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 32 */     return false;
/*    */   }
/*    */   
/*    */   public boolean func_76397_a(int duration, int amplifier) {
/* 37 */     return true;
/*    */   }
/*    */   
/*    */   public void func_76394_a(LivingEntity entity, int amplifier) {
/* 42 */     if (entity.field_70170_p.field_72995_K)
/*    */       return; 
/* 46 */     int time = entity.func_70660_b(this).func_76459_b();
/* 48 */     if (time % 10 == 0) {
/* 49 */       if (!entity.func_70644_a(Effects.field_76420_g))
/* 50 */         entity.func_195064_c(new EffectInstance(Effects.field_76420_g, entity.func_70660_b(this).func_76459_b(), 0)); 
/* 53 */       if (!entity.func_70644_a((Effect)ModEffects.SCALING_FROSTBITE.get()))
/* 54 */         entity.func_195064_c(new EffectInstance((Effect)ModEffects.SCALING_FROSTBITE.get(), entity.func_70660_b(this).func_76459_b(), 0)); 
/*    */     } 
/* 58 */     if (time < 20)
/* 59 */       entity.func_195064_c(new EffectInstance((Effect)ModEffects.ICE_ONI_ANTIBODY.get(), 840, 0)); 
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public float[] getBodyOverlayColor(int duration, int amplifier) {
/* 66 */     return null;
/*    */   }
/*    */   
/*    */   public float[] getViewOverlayColor(int duration, int amplifier) {
/* 72 */     return new float[] { 0.0F, 0.0F, 0.0F, 0.5F };
/*    */   }
/*    */   
/*    */   public boolean isTransmisibleByProximity() {
/* 77 */     return true;
/*    */   }
/*    */   
/*    */   public float poximityTransmisionDistance() {
/* 82 */     return 2.0F;
/*    */   }
/*    */   
/*    */   public boolean isLingering() {
/* 87 */     return true;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */