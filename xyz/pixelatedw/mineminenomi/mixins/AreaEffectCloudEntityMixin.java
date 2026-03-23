/*    */ package xyz.pixelatedw.mineminenomi.mixins;
/*    */ 
/*    */ import net.minecraft.entity.AreaEffectCloudEntity;
/*    */ import net.minecraft.potion.EffectInstance;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ILingeringEffect;
/*    */ 
/*    */ @Mixin({AreaEffectCloudEntity.class})
/*    */ public class AreaEffectCloudEntityMixin {
/*    */   @Inject(method = {"addEffect"}, at = {@At("HEAD")}, cancellable = true)
/*    */   public void addEffect(EffectInstance effect, CallbackInfo ci) {
/* 15 */     if (effect.func_188419_a() instanceof ILingeringEffect && !((ILingeringEffect)effect.func_188419_a()).isLingering())
/* 16 */       ci.cancel(); 
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */