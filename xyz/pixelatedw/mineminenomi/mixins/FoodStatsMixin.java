/*    */ package xyz.pixelatedw.mineminenomi.mixins;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.FoodStats;
/*    */ import org.spongepowered.asm.mixin.Mixin;
/*    */ import org.spongepowered.asm.mixin.Shadow;
/*    */ import org.spongepowered.asm.mixin.injection.At;
/*    */ import org.spongepowered.asm.mixin.injection.Inject;
/*    */ import org.spongepowered.asm.mixin.injection.ModifyArg;
/*    */ import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/*    */ 
/*    */ @Mixin({FoodStats.class})
/*    */ public class FoodStatsMixin {
/*    */   @Shadow
/*    */   private float field_75126_c;
/*    */   
/*    */   @Shadow
/*    */   private float field_75125_b;
/*    */   
/*    */   @ModifyArg(method = {"tick"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/util/FoodStats;addExhaustion(F)V"), index = 0)
/*    */   public float changeExhaustion(float value) {
/* 22 */     return Math.max(value / 2.0F, 0.1F);
/*    */   }
/*    */   
/*    */   @Inject(method = {"tick"}, at = {@At("HEAD")})
/*    */   public void changeSaturation(PlayerEntity player, CallbackInfo info) {
/* 27 */     if (this.field_75126_c > 4.0F && this.field_75125_b > 0.0F)
/* 29 */       this.field_75125_b = 1.0F + Math.max(this.field_75125_b - 0.75F, 0.0F); 
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */