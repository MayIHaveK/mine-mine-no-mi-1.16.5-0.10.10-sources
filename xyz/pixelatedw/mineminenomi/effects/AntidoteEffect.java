/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.potion.Effect;
/*    */ import net.minecraft.potion.EffectInstance;
/*    */ import net.minecraft.potion.EffectType;
/*    */ import net.minecraft.potion.Effects;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class AntidoteEffect extends ModEffect {
/*    */   public AntidoteEffect() {
/* 17 */     super(EffectType.BENEFICIAL, WyHelper.hexToRGB("#000000").getRGB());
/*    */   }
/*    */   
/*    */   public boolean func_76397_a(int duration, int amplifier) {
/* 22 */     return true;
/*    */   }
/*    */   
/*    */   public void func_76394_a(LivingEntity entity, int amplifier) {
/* 27 */     if (entity.field_70170_p.field_72995_K)
/*    */       return; 
/* 31 */     int time = entity.func_70660_b(this).func_76459_b();
/* 32 */     if (time % 10 == 0) {
/* 34 */       Collection<EffectInstance> effects = entity.func_70651_bq();
/* 35 */       Collection<Effect> toRemove = new ArrayList<>();
/* 37 */       for (EffectInstance inst : effects) {
/* 38 */         if (isImmuneTo(inst.func_188419_a()))
/* 39 */           toRemove.add(inst.func_188419_a()); 
/*    */       } 
/* 43 */       for (Effect eff : toRemove)
/* 44 */         entity.func_195063_d(eff); 
/*    */     } 
/*    */   }
/*    */   
/*    */   private boolean isImmuneTo(Effect effect) {
/* 50 */     if (effect == Effects.field_76440_q || effect == Effects.field_76431_k || effect == Effects.field_76436_u || effect == Effects.field_76438_s || effect == Effects.field_76437_t || effect == 
/* 51 */       ModEffects.HUNGER.get())
/* 52 */       return true; 
/* 54 */     return false;
/*    */   }
/*    */   
/*    */   public boolean isLingering() {
/* 59 */     return true;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */