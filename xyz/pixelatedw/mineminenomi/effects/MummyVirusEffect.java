/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.potion.Effect;
/*    */ import net.minecraft.potion.EffectInstance;
/*    */ import net.minecraft.potion.EffectType;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.IColorOverlayEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ITransmisibleByProximityEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class MummyVirusEffect extends ModEffect implements IColorOverlayEffect, ITransmisibleByProximityEffect {
/*    */   public MummyVirusEffect() {
/* 16 */     super(EffectType.HARMFUL, WyHelper.hexToRGB("#000000").getRGB());
/*    */   }
/*    */   
/*    */   public boolean func_76397_a(int duration, int amplifier) {
/* 21 */     return true;
/*    */   }
/*    */   
/*    */   public void func_76394_a(LivingEntity entity, int amplifier) {
/* 26 */     if (entity.field_70170_p.field_72995_K)
/*    */       return; 
/* 30 */     int time = entity.func_70660_b(this).func_76459_b();
/* 31 */     if (time % 10 == 0) {
/* 32 */       if (!entity.func_70644_a((Effect)ModEffects.HUNGER.get()))
/* 33 */         entity.func_195064_c(new EffectInstance((Effect)ModEffects.HUNGER.get(), 20, 0)); 
/* 36 */       if (!entity.func_70644_a((Effect)ModEffects.BLEEDING.get()))
/* 37 */         entity.func_195064_c(new EffectInstance((Effect)ModEffects.BLEEDING.get(), 20, 0)); 
/*    */     } 
/* 41 */     if (time < 20)
/* 42 */       entity.func_195064_c(new EffectInstance((Effect)ModEffects.MUMMY_VIRUS_ANTIBODY.get(), 840, 0)); 
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public float[] getBodyOverlayColor(int duration, int amplifier) {
/* 49 */     return null;
/*    */   }
/*    */   
/*    */   public float[] getViewOverlayColor(int duration, int amplifier) {
/* 55 */     return new float[] { 0.0F, 0.0F, 0.0F, 0.5F };
/*    */   }
/*    */   
/*    */   public boolean isTransmisibleByProximity() {
/* 60 */     return true;
/*    */   }
/*    */   
/*    */   public float poximityTransmisionDistance() {
/* 65 */     return 2.0F;
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 70 */     return false;
/*    */   }
/*    */   
/*    */   public boolean isLingering() {
/* 75 */     return true;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */