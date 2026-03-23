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
/*    */ import xyz.pixelatedw.mineminenomi.abilities.nekoleopard.LeopardWalkPointAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;
/*    */ import xyz.pixelatedw.mineminenomi.api.morph.MorphModel;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilities;
/*    */ import xyz.pixelatedw.mineminenomi.items.AkumaNoMiItem;
/*    */ import xyz.pixelatedw.mineminenomi.models.morphs.LeopardWalkModel;
/*    */ 
/*    */ public class LeopardWalkMorphInfo extends MorphInfo {
/* 22 */   private static final EntitySize STANDING_SIZE = EntitySize.func_220314_b(1.0F, 1.3F);
/*    */   
/* 23 */   private static final EntitySize CROUCHING_SIZE = EntitySize.func_220314_b(1.0F, 1.1F);
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   public MorphModel getModel() {
/* 29 */     return new LeopardWalkModel();
/*    */   }
/*    */   
/*    */   public void preRenderCallback(LivingEntity entity, MatrixStack matrixStack, float partialTickTime) {}
/*    */   
/*    */   public AkumaNoMiItem getDevilFruit() {
/* 41 */     return ModAbilities.NEKO_NEKO_NO_MI_LEOPARD;
/*    */   }
/*    */   
/*    */   public String getForm() {
/* 47 */     return "leopard_walk";
/*    */   }
/*    */   
/*    */   public String getDisplayName() {
/* 53 */     return LeopardWalkPointAbility.INSTANCE.getUnlocalizedName();
/*    */   }
/*    */   
/*    */   public double getEyeHeight() {
/* 59 */     return 1.3D;
/*    */   }
/*    */   
/*    */   public float getShadowSize() {
/* 65 */     return 0.9F;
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