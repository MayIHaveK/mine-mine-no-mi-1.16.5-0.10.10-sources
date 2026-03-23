/*    */ package xyz.pixelatedw.mineminenomi.mixins.valkyrienskies;
/*    */ 
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ import org.valkyrienskies.core.util.assertions.stages.TickStageEnforcerImpl;
/*    */ 
/*    */ @Mixin({TickStageEnforcerImpl.class})
/*    */ public class TickStageEnforcerImplMixin<S> {
/*    */   @Inject(method = {"stage"}, at = {@At("HEAD")}, cancellable = true, remap = false)
/*    */   private void stage(S stage, CallbackInfo ci) {
/* 22 */     ci.cancel();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */