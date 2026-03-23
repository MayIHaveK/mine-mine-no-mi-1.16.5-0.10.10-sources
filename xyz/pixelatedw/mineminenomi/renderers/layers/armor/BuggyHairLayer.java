/*    */ package xyz.pixelatedw.mineminenomi.renderers.layers.armor;
/*    */ 
/*    */ import com.mojang.blaze3d.matrix.MatrixStack;
/*    */ import net.minecraft.client.renderer.IRenderTypeBuffer;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.IEntityRenderer;
/*    */ import net.minecraft.client.renderer.entity.layers.LayerRenderer;
/*    */ import net.minecraft.client.renderer.entity.model.BipedModel;
/*    */ import net.minecraft.client.renderer.texture.OverlayTexture;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import xyz.pixelatedw.mineminenomi.entities.mobs.pirates.buggypirates.BuggyEntity;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModRenderTypes;
/*    */ import xyz.pixelatedw.mineminenomi.models.armors.BuggyHairModel;
/*    */ 
/*    */ public class BuggyHairLayer<T extends LivingEntity, M extends BipedModel<T>> extends LayerRenderer<T, M> {
/* 19 */   private final BuggyHairModel hairModel = new BuggyHairModel();
/*    */   
/* 20 */   private static final ResourceLocation TEXTURE = new ResourceLocation("mineminenomi", "textures/models/armor/buggy_hair.png");
/*    */   
/*    */   public BuggyHairLayer(IEntityRenderer<T, M> renderer) {
/* 23 */     super(renderer);
/*    */   }
/*    */   
/*    */   public void render(MatrixStack matrixStack, IRenderTypeBuffer buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 28 */     if (entity instanceof BuggyEntity && 
/* 29 */       ((BuggyEntity)entity).clientCarState == 1)
/*    */       return; 
/* 34 */     RenderType renderType = ModRenderTypes.getZoanRenderType(TEXTURE);
/* 35 */     ((BipedModel)func_215332_c()).func_217148_a(this.hairModel);
/* 36 */     this.hairModel.func_225597_a_(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
/* 37 */     this.hairModel.func_225598_a_(matrixStack, buffer.getBuffer(renderType), packedLight, OverlayTexture.field_229196_a_, 1.0F, 1.0F, 1.0F, 1.0F);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */