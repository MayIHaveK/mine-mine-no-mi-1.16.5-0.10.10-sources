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
/*    */ import xyz.pixelatedw.mineminenomi.abilities.ryubrachiosaurus.BrachiosaurusHeavyPointAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;
/*    */ import xyz.pixelatedw.mineminenomi.api.morph.MorphModel;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilities;
/*    */ import xyz.pixelatedw.mineminenomi.items.AkumaNoMiItem;
/*    */ import xyz.pixelatedw.mineminenomi.models.morphs.BrachiosaurusHeavyModel;
/*    */ 
/*    */ public class BrachiosaurusHeavyMorphInfo extends MorphInfo {
/* 22 */   private static final EntitySize STANDING_SIZE = EntitySize.func_220314_b(1.3F, 3.2F);
/*    */   
/* 23 */   private static final EntitySize CROUCHING_SIZE = EntitySize.func_220314_b(1.3F, 3.0F);
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public MorphModel getModel() {
/* 29 */     return new BrachiosaurusHeavyModel();
/*    */   }
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public void preRenderCallback(LivingEntity entity, MatrixStack matrixStack, float partialTickTime) {
/* 36 */     float scale = 1.6F;
/* 37 */     matrixStack.func_227862_a_(scale, scale, scale);
/*    */   }
/*    */   
/*    */   public AkumaNoMiItem getDevilFruit() {
/* 43 */     return ModAbilities.RYU_RYU_NO_MI_BRACHIOSAURUS;
/*    */   }
/*    */   
/*    */   public String getForm() {
/* 49 */     return "brachiosaurus_heavy";
/*    */   }
/*    */   
/*    */   public String getDisplayName() {
/* 55 */     return BrachiosaurusHeavyPointAbility.INSTANCE.getUnlocalizedName();
/*    */   }
/*    */   
/*    */   public double getEyeHeight() {
/* 61 */     return 3.5D;
/*    */   }
/*    */   
/*    */   public float getShadowSize() {
/* 67 */     return 1.3F;
/*    */   }
/*    */   
/*    */   public boolean canMount() {
/* 73 */     return false;
/*    */   }
/*    */   
/*    */   public Map<Pose, EntitySize> getSizes() {
/* 79 */     return (Map<Pose, EntitySize>)ImmutableMap.builder()
/* 80 */       .put(Pose.STANDING, STANDING_SIZE)
/* 81 */       .put(Pose.CROUCHING, CROUCHING_SIZE)
/* 82 */       .build();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */