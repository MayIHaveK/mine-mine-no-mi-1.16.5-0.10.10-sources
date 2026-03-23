/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.attributes.Attribute;
/*    */ import net.minecraft.entity.ai.attributes.AttributeModifier;
/*    */ import net.minecraft.entity.ai.attributes.Attributes;
/*    */ import net.minecraft.potion.Effect;
/*    */ import net.minecraft.potion.EffectInstance;
/*    */ import net.minecraft.util.DamageSource;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import net.minecraftforge.common.ForgeMod;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.DamageOverTimeEffect;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ITextureOverlayEffect;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAttributes;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModDamageSource;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModResources;
/*    */ import xyz.pixelatedw.mineminenomi.mixins.EffectInstanceMixin;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class ScalingFrostbiteEffect extends DamageOverTimeEffect implements ITextureOverlayEffect {
/* 19 */   private static final ModDamageSource FROSTBITE_DAMAGE = (ModDamageSource)new ModDamageSource("frostbite").setPiercing(1.0F).func_151518_m().func_82726_p();
/*    */   
/*    */   public ScalingFrostbiteEffect() {
/* 22 */     super((DamageSource)FROSTBITE_DAMAGE, 1.0F, 40);
/* 24 */     func_220304_a(Attributes.field_233821_d_, "11147784-f615-47da-a28c-20c721cf5e9f", -0.03999999910593033D, AttributeModifier.Operation.MULTIPLY_TOTAL)
/* 25 */       .func_220304_a((Attribute)ModAttributes.JUMP_HEIGHT.get(), "6bd1439e-f380-47a6-806b-6864093a1c32", -0.05000000074505806D, AttributeModifier.Operation.MULTIPLY_TOTAL)
/* 26 */       .func_220304_a((Attribute)ForgeMod.SWIM_SPEED.get(), "f84aa019-b1b1-496e-a03a-249eaafe039e", -0.05000000074505806D, AttributeModifier.Operation.MULTIPLY_TOTAL)
/* 27 */       .func_220304_a(Attributes.field_233825_h_, "d23c3332-a0bf-4dde-80e1-1a6b936caf41", -0.03999999910593033D, AttributeModifier.Operation.MULTIPLY_TOTAL);
/*    */   }
/*    */   
/*    */   public boolean shouldUpdateClient() {
/* 32 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 37 */     return false;
/*    */   }
/*    */   
/*    */   public void func_76394_a(LivingEntity entity, int amplifier) {
/* 42 */     if (entity.field_70170_p.field_72995_K)
/*    */       return; 
/* 46 */     super.func_76394_a(entity, amplifier);
/* 48 */     EffectInstance instance = entity.func_70660_b(this);
/* 50 */     int duration = instance.func_76459_b();
/* 52 */     if (duration % 120 == 0) {
/* 53 */       int amplifierAmount = instance.func_76458_c();
/* 55 */       ((EffectInstanceMixin)instance).setAmplifier(amplifierAmount + 1);
/* 57 */       WyHelper.sendApplyEffectToAllNearby(entity, entity.func_213303_ch(), 100, instance);
/*    */     } 
/* 60 */     if (amplifier > 10) {
/* 61 */       entity.func_195064_c(new EffectInstance((Effect)ModEffects.FROZEN.get(), duration, 0));
/* 62 */       entity.func_195063_d(this);
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean isBlockingRotations() {
/* 69 */     return false;
/*    */   }
/*    */   
/*    */   public ResourceLocation getBodyTexture(int duration, int amplifier) {
/* 75 */     if (amplifier < 2)
/* 76 */       return ModResources.FROSTBITE_1; 
/* 78 */     if (amplifier >= 2 && amplifier < 4)
/* 79 */       return ModResources.FROSTBITE_2; 
/* 81 */     if (amplifier >= 4 && amplifier < 6)
/* 82 */       return ModResources.FROSTBITE_3; 
/* 84 */     if (amplifier >= 6 && amplifier < 8)
/* 85 */       return ModResources.FROSTBITE_4; 
/* 88 */     return ModResources.FROSTBITE_5;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */