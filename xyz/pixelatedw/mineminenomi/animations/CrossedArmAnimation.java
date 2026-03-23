/*    */ package xyz.pixelatedw.mineminenomi.animations;
/*    */ 
/*    */ import net.minecraft.client.renderer.entity.model.BipedModel;
/*    */ import net.minecraft.client.renderer.model.ModelRenderer;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.HandSide;
/*    */ import xyz.pixelatedw.mineminenomi.api.animations.Animation;
/*    */ import xyz.pixelatedw.mineminenomi.api.animations.AnimationId;
/*    */ 
/*    */ public class CrossedArmAnimation extends Animation<LivingEntity, BipedModel> {
/* 11 */   private HandSide side = HandSide.RIGHT;
/*    */   
/*    */   public CrossedArmAnimation(AnimationId<CrossedArmAnimation> animId, HandSide side) {
/* 14 */     super(animId);
/* 15 */     this.side = side;
/* 16 */     setAnimationAngles(this::angles);
/*    */   }
/*    */   
/*    */   public void angles(LivingEntity player, BipedModel model, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 20 */     ModelRenderer arm = model.field_178723_h;
/* 21 */     int sideMod = 1;
/* 22 */     if (this.side.equals(HandSide.LEFT)) {
/* 23 */       arm = model.field_178724_i;
/* 24 */       sideMod = -1;
/*    */     } 
/* 26 */     arm.field_78795_f = -1.2415929F;
/* 27 */     arm.field_78796_g = 1.2F * (float)sideMod;
/* 28 */     arm.field_78808_h = 0.8F * (float)sideMod;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */