/*    */ package xyz.pixelatedw.mineminenomi.animations;
/*    */ 
/*    */ import net.minecraft.client.renderer.entity.model.BipedModel;
/*    */ import net.minecraft.client.renderer.model.ModelRenderer;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.HandSide;
/*    */ import xyz.pixelatedw.mineminenomi.api.animations.Animation;
/*    */ import xyz.pixelatedw.mineminenomi.api.animations.AnimationId;
/*    */ 
/*    */ public class RaiseArmAnimation extends Animation<LivingEntity, BipedModel> {
/* 11 */   private HandSide side = HandSide.RIGHT;
/*    */   
/*    */   public RaiseArmAnimation(AnimationId<RaiseArmAnimation> animId, HandSide side) {
/* 14 */     super(animId);
/* 15 */     this.side = side;
/* 16 */     setAnimationAngles(this::angles);
/*    */   }
/*    */   
/*    */   public void angles(LivingEntity player, BipedModel model, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 20 */     ModelRenderer arm = model.field_178723_h;
/* 22 */     if (this.side.equals(HandSide.LEFT))
/* 23 */       arm = model.field_178724_i; 
/* 26 */     arm.field_78795_f = model.field_178723_h.field_78795_f * 0.5F - 3.1415927F;
/* 27 */     arm.field_78796_g = 0.0F;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */