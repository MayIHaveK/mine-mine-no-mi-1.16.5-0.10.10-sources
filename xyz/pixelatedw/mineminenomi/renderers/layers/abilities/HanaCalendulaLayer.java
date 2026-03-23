/*    */ package xyz.pixelatedw.mineminenomi.renderers.layers.abilities;
/*    */ 
/*    */ import com.mojang.blaze3d.matrix.MatrixStack;
/*    */ import net.minecraft.client.entity.player.AbstractClientPlayerEntity;
/*    */ import net.minecraft.client.renderer.IRenderTypeBuffer;
/*    */ import net.minecraft.client.renderer.RenderType;
/*    */ import net.minecraft.client.renderer.entity.IEntityRenderer;
/*    */ import net.minecraft.client.renderer.entity.layers.LayerRenderer;
/*    */ import net.minecraft.client.renderer.entity.model.EntityModel;
/*    */ import net.minecraft.client.renderer.texture.OverlayTexture;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.hana.VeinteFleurCalendulaAbility;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModRenderTypes;
/*    */ import xyz.pixelatedw.mineminenomi.models.abilities.HanaCalendulaModel;
/*    */ 
/*    */ public class HanaCalendulaLayer<T extends LivingEntity, M extends EntityModel<T>> extends LayerRenderer<T, M> {
/* 21 */   private HanaCalendulaModel model = new HanaCalendulaModel();
/*    */   
/*    */   public HanaCalendulaLayer(IEntityRenderer renderer) {
/* 24 */     super(renderer);
/*    */   }
/*    */   
/*    */   public void render(MatrixStack matrixStack, IRenderTypeBuffer buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
/* 30 */     IAbilityData abilityData = AbilityDataCapability.get(entity);
/* 31 */     if (abilityData == null)
/*    */       return; 
/* 35 */     VeinteFleurCalendulaAbility ability = abilityData.<VeinteFleurCalendulaAbility>getEquippedAbility(VeinteFleurCalendulaAbility.INSTANCE);
/* 36 */     boolean hasAbility = (ability != null && ability.isContinuous());
/* 38 */     if (hasAbility) {
/* 39 */       ResourceLocation skin = ((AbstractClientPlayerEntity)entity).func_110306_p();
/* 40 */       RenderType renderType = ModRenderTypes.getZoanRenderType(skin);
/* 41 */       this.model.field_228270_o_ = entity.func_213453_ef();
/* 42 */       this.model.func_225597_a_(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
/* 43 */       this.model.func_225598_a_(matrixStack, buffer.getBuffer(renderType), packedLight, OverlayTexture.field_229196_a_, 1.0F, 1.0F, 1.0F, 1.0F);
/*    */     } 
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */