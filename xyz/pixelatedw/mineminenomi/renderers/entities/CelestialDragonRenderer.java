/*    */ package xyz.pixelatedw.mineminenomi.renderers.entities;
/*    */ 
/*    */ import com.mojang.blaze3d.matrix.MatrixStack;
/*    */ import net.minecraft.client.renderer.IRenderTypeBuffer;
/*    */ import net.minecraft.client.renderer.entity.EntityRenderer;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererManager;
/*    */ import net.minecraft.client.renderer.entity.IEntityRenderer;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.MobEntity;
/*    */ import net.minecraftforge.fml.client.registry.IRenderFactory;
/*    */ import xyz.pixelatedw.mineminenomi.entities.mobs.worldgov.CelestialDragonEntity;
/*    */ import xyz.pixelatedw.mineminenomi.models.entities.mobs.humanoids.HumanoidModel;
/*    */ import xyz.pixelatedw.mineminenomi.renderers.layers.CelestialDragonSlaveRideLayer;
/*    */ import xyz.pixelatedw.mineminenomi.renderers.layers.armor.CelestialDragonWigLayer;
/*    */ 
/*    */ public class CelestialDragonRenderer extends HumanoidRenderer<CelestialDragonEntity, HumanoidModel<CelestialDragonEntity>> {
/*    */   public CelestialDragonRenderer(EntityRendererManager manager) {
/* 16 */     super(manager, new HumanoidModel<>());
/* 18 */     func_177094_a(new CelestialDragonWigLayer((IEntityRenderer)this));
/* 19 */     func_177094_a(new CelestialDragonSlaveRideLayer((IEntityRenderer)this));
/*    */   }
/*    */   
/*    */   public void render(CelestialDragonEntity entity, float entityYaw, float partialTicks, MatrixStack matrixStack, IRenderTypeBuffer buffer, int packedLight) {
/* 24 */     super.func_225623_a_(entity, entityYaw, partialTicks, matrixStack, buffer, packedLight);
/*    */   }
/*    */   
/*    */   protected void setupRotations(CelestialDragonEntity entity, MatrixStack matrixStack, float ageInTicks, float rotationYaw, float partialTicks) {
/* 29 */     ((HumanoidModel)this.field_77045_g).field_217113_d = entity.isRidingSlave();
/* 30 */     super.setupRotations(entity, matrixStack, ageInTicks, rotationYaw, partialTicks);
/*    */   }
/*    */   
/*    */   public static class Factory implements IRenderFactory {
/*    */     public EntityRenderer createRenderFor(EntityRendererManager manager) {
/* 36 */       return new CelestialDragonRenderer(manager);
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */