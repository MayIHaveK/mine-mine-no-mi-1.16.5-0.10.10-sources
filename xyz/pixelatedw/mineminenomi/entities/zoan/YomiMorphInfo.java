/*    */ package xyz.pixelatedw.mineminenomi.entities.zoan;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.blaze3d.matrix.MatrixStack;
/*    */ import java.util.Map;
/*    */ import net.minecraft.entity.EntitySize;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.Pose;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;
/*    */ import xyz.pixelatedw.mineminenomi.api.morph.MorphModel;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilities;
/*    */ import xyz.pixelatedw.mineminenomi.items.AkumaNoMiItem;
/*    */ import xyz.pixelatedw.mineminenomi.models.morphs.YomiModel;
/*    */ 
/*    */ public class YomiMorphInfo extends MorphInfo {
/* 21 */   private static final EntitySize STANDING_SIZE = EntitySize.func_220314_b(0.6F, 1.8F);
/*    */   
/* 22 */   private static final EntitySize CROUCHING_SIZE = EntitySize.func_220314_b(0.6F, 1.5F);
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public MorphModel getModel() {
/* 28 */     return new YomiModel();
/*    */   }
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public void preRenderCallback(LivingEntity entity, MatrixStack matrixStack, float partialTickTime) {
/* 35 */     matrixStack.func_227862_a_(0.98F, 0.98F, 0.98F);
/*    */   }
/*    */   
/*    */   public AkumaNoMiItem getDevilFruit() {
/* 41 */     return ModAbilities.YOMI_YOMI_NO_MI;
/*    */   }
/*    */   
/*    */   public String getForm() {
/* 47 */     return "yomi_skeleton";
/*    */   }
/*    */   
/*    */   public String getDisplayName() {
/* 53 */     return "Yomi";
/*    */   }
/*    */   
/*    */   public double getEyeHeight() {
/* 59 */     return 1.74D;
/*    */   }
/*    */   
/*    */   public float getShadowSize() {
/* 65 */     return 0.5F;
/*    */   }
/*    */   
/*    */   public Map<Pose, EntitySize> getSizes() {
/* 71 */     return (Map<Pose, EntitySize>)ImmutableMap.builder()
/* 72 */       .put(Pose.STANDING, STANDING_SIZE)
/* 73 */       .put(Pose.CROUCHING, CROUCHING_SIZE)
/* 74 */       .build();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */