/*    */ package xyz.pixelatedw.mineminenomi.renderers.abilities.doku;
/*    */ 
/*    */ import com.mojang.blaze3d.matrix.MatrixStack;
/*    */ import java.awt.Color;
/*    */ import net.minecraft.client.renderer.IRenderTypeBuffer;
/*    */ import net.minecraft.client.renderer.culling.ClippingHelper;
/*    */ import net.minecraft.client.renderer.entity.EntityRenderer;
/*    */ import net.minecraft.client.renderer.entity.EntityRendererManager;
/*    */ import net.minecraft.client.renderer.entity.model.EntityModel;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import net.minecraft.util.math.vector.Vector3f;
/*    */ import net.minecraftforge.fml.client.registry.IRenderFactory;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.AbilityProjectileEntity;
/*    */ import xyz.pixelatedw.mineminenomi.entities.projectiles.doku.VenomRoadProjectile;
/*    */ import xyz.pixelatedw.mineminenomi.models.abilities.CubeModel;
/*    */ import xyz.pixelatedw.mineminenomi.models.entities.projectiles.HydraModel;
/*    */ import xyz.pixelatedw.mineminenomi.renderers.abilities.StretchingProjectileRenderer;
/*    */ 
/*    */ public class VenomRoadRenderer<M extends EntityModel<VenomRoadProjectile>> extends StretchingProjectileRenderer<VenomRoadProjectile, M> {
/* 22 */   private static final ResourceLocation TEXTURE = new ResourceLocation("mineminenomi", "textures/models/projectiles/hydra_full.png");
/*    */   
/* 23 */   private static final Color NORMAL_COLOR = new Color(255, 255, 255, 100);
/*    */   
/* 24 */   private static final Color DEMON_COLOR = new Color(255, 0, 0, 100);
/*    */   
/* 25 */   private static final Vector3f NORMAL_SCALE = new Vector3f(5.5F, 5.5F, 5.5F);
/*    */   
/* 26 */   private static final Vector3f DEMON_SCALE = new Vector3f(7.5F, 7.5F, 7.5F);
/*    */   
/*    */   public VenomRoadRenderer(EntityRendererManager renderManager, M model) {
/* 29 */     super(renderManager, model, new CubeModel());
/* 31 */     setTexture(TEXTURE);
/* 32 */     setDetails(false);
/*    */   }
/*    */   
/*    */   public boolean shouldRender(VenomRoadProjectile pLivingEntity, ClippingHelper pCamera, double pCamX, double pCamY, double pCamZ) {
/* 37 */     return true;
/*    */   }
/*    */   
/*    */   public void render(VenomRoadProjectile entity, float entityYaw, float partialTicks, MatrixStack matrixStack, IRenderTypeBuffer buffer, int packedLight) {
/* 42 */     super.render(entity, entityYaw, partialTicks, matrixStack, buffer, packedLight);
/* 43 */     setDetails(entity.isDemonMode());
/*    */   }
/*    */   
/*    */   private void setDetails(boolean flag) {
/* 47 */     if (flag) {
/* 48 */       setColor(DEMON_COLOR);
/* 49 */       setScale(DEMON_SCALE);
/* 50 */       setStretchScale((double)DEMON_SCALE.func_195899_a(), (double)DEMON_SCALE.func_195900_b(), 8.0D);
/*    */     } else {
/* 53 */       setColor(NORMAL_COLOR);
/* 54 */       setScale(NORMAL_SCALE);
/* 55 */       setStretchScale((double)NORMAL_SCALE.func_195899_a(), (double)NORMAL_SCALE.func_195900_b(), 8.0D);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static class Factory implements IRenderFactory<VenomRoadProjectile> {
/*    */     public VenomRoadRenderer createRenderFor(EntityRendererManager manager) {
/* 62 */       return new VenomRoadRenderer(manager, new HydraModel<>());
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */