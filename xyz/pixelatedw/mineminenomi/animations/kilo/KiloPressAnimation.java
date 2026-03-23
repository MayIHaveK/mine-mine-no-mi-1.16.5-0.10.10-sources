/*    */ package xyz.pixelatedw.mineminenomi.animations.kilo;
/*    */ 
/*    */ import com.mojang.blaze3d.matrix.MatrixStack;
/*    */ import net.minecraft.client.renderer.IRenderTypeBuffer;
/*    */ import net.minecraft.client.renderer.entity.model.BipedModel;
/*    */ import net.minecraft.client.renderer.model.ItemCameraTransforms;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.HandSide;
/*    */ import net.minecraft.util.math.vector.Vector3f;
/*    */ import xyz.pixelatedw.mineminenomi.api.animations.Animation;
/*    */ import xyz.pixelatedw.mineminenomi.api.animations.AnimationId;
/*    */ 
/*    */ public class KiloPressAnimation extends Animation<LivingEntity, BipedModel> {
/*    */   public KiloPressAnimation(AnimationId<KiloPressAnimation> animId) {
/* 18 */     super(animId);
/* 19 */     setAnimationAngles(this::angles);
/* 20 */     setAnimationHeldItem(this::heldItem);
/*    */   }
/*    */   
/*    */   public void angles(LivingEntity entity, BipedModel model, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/* 24 */     model.field_178723_h.field_78795_f = (float)Math.toRadians(200.0D);
/* 25 */     model.field_178723_h.field_78796_g = 0.0F;
/* 27 */     model.field_178724_i.field_78795_f = (float)Math.toRadians(220.0D);
/* 28 */     model.field_178724_i.field_78796_g = (float)Math.toRadians(-20.0D);
/* 29 */     model.field_178724_i.field_78808_h = (float)Math.toRadians(-50.0D);
/* 31 */     model.field_178721_j.field_78795_f = (float)Math.toRadians(-90.0D);
/* 32 */     model.field_178721_j.field_78796_g = (float)Math.toRadians(10.0D);
/* 34 */     model.field_178722_k.field_78795_f = (float)Math.toRadians(-90.0D);
/* 35 */     model.field_178722_k.field_78796_g = (float)Math.toRadians(-10.0D);
/*    */   }
/*    */   
/*    */   public void heldItem(LivingEntity entity, ItemStack stack, ItemCameraTransforms.TransformType transformType, HandSide handSide, MatrixStack matrixStack, IRenderTypeBuffer renderBuffer, int packedLight) {
/* 39 */     matrixStack.func_227861_a_(0.0D, -0.2D, -0.05D);
/* 40 */     matrixStack.func_227863_a_(Vector3f.field_229179_b_.func_229187_a_(-65.0F));
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */