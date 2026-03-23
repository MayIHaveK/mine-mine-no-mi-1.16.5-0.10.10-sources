/*     */ package xyz.pixelatedw.mineminenomi.models.entities.mobs.humanoids;
/*     */ 
/*     */ import com.mojang.blaze3d.matrix.MatrixStack;
/*     */ import com.mojang.blaze3d.vertex.IVertexBuilder;
/*     */ import net.minecraft.client.renderer.entity.model.BipedModel;
/*     */ import net.minecraft.client.renderer.model.ModelRenderer;
/*     */ import net.minecraft.entity.CreatureEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.inventory.EquipmentSlotType;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.util.HandSide;
/*     */ import net.minecraft.util.math.vector.Quaternion;
/*     */ import net.minecraft.util.math.vector.Vector3f;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModWeapons;
/*     */ 
/*     */ @OnlyIn(Dist.CLIENT)
/*     */ public class HumanoidModel<T extends CreatureEntity> extends BipedModel<T> {
/*  20 */   private ItemStack heldItem = ItemStack.field_190927_a;
/*     */   
/*     */   private int animation;
/*     */   
/*     */   public HumanoidModel() {
/*  24 */     this(64, 64);
/*     */   }
/*     */   
/*     */   public HumanoidModel(int texWidth, int texHeight) {
/*  28 */     super(0.0F, 0.0F, texWidth, texHeight);
/*  29 */     this.field_178720_f.field_78806_j = false;
/*     */   }
/*     */   
/*     */   public void func_225598_a_(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
/*  34 */     super.func_225598_a_(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
/*  39 */     super.func_225597_a_((LivingEntity)entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
/*  41 */     this.animation = 0;
/*  42 */     if (entity instanceof OPEntity)
/*  43 */       this.animation = ((OPEntity)entity).getAnimation(); 
/*  45 */     this.heldItem = entity.func_184614_ca();
/*  47 */     if (this.animation > 0)
/*  48 */       if (this.animation == OPEntity.Animation.SENRIKU_HOLDING.ordinal()) {
/*  49 */         (func_187074_a(HandSide.LEFT)).field_78795_f = (func_187074_a(HandSide.LEFT)).field_78795_f * 0.5F - 0.31415927F;
/*  50 */         (func_187074_a(HandSide.LEFT)).field_78796_g = 0.0F;
/*  52 */       } else if (this.animation == OPEntity.Animation.SENRIKU_POINTING.ordinal()) {
/*  53 */         this.field_178723_h.field_78796_g = 0.3F + this.field_78116_c.field_78796_g - 0.4F;
/*  54 */         this.field_178724_i.field_78796_g = 0.8F + this.field_78116_c.field_78796_g;
/*  55 */         this.field_178723_h.field_78795_f = -1.5707964F + this.field_78116_c.field_78795_f;
/*  56 */         this.field_178724_i.field_78795_f = -1.5707964F + this.field_78116_c.field_78795_f;
/*  58 */       } else if (this.animation == OPEntity.Animation.FLINTLOCK_POINTING.ordinal()) {
/*  59 */         HandSide side = (entity.func_184582_a(EquipmentSlotType.MAINHAND).func_77973_b() == ModWeapons.FLINTLOCK.get()) ? HandSide.RIGHT : HandSide.LEFT;
/*  60 */         HandSide opposide = (entity.func_184582_a(EquipmentSlotType.MAINHAND).func_77973_b() == ModWeapons.FLINTLOCK.get()) ? HandSide.LEFT : HandSide.RIGHT;
/*  61 */         (func_187074_a(side)).field_78796_g = -0.1F + this.field_78116_c.field_78796_g - 0.4F;
/*  62 */         (func_187074_a(opposide)).field_78796_g = 0.5F + this.field_78116_c.field_78796_g;
/*  63 */         (func_187074_a(side)).field_78795_f = -1.5707964F + this.field_78116_c.field_78795_f;
/*  64 */         (func_187074_a(opposide)).field_78795_f = -1.5707964F + this.field_78116_c.field_78795_f;
/*  66 */       } else if (this.animation == OPEntity.Animation.BAZOOKA_HOLDING.ordinal()) {
/*  67 */         this.field_178723_h.field_78796_g = 1.2F;
/*  68 */         this.field_178724_i.field_78796_g = 0.8F;
/*  69 */         this.field_178723_h.field_78795_f = -2.243995F;
/*  70 */         this.field_178724_i.field_78795_f = -1.7453294F;
/*     */       }  
/*     */   }
/*     */   
/*     */   public void setupAttackAnimation(T entity, float ageInTicks) {
/*  88 */     super.func_230486_a_((LivingEntity)entity, ageInTicks);
/*     */   }
/*     */   
/*     */   public void func_225599_a_(HandSide side, MatrixStack matrixStack) {
/*  93 */     super.func_225599_a_(side, matrixStack);
/*  95 */     if (this.animation == OPEntity.Animation.FLINTLOCK_POINTING.ordinal()) {
/*  96 */       matrixStack.func_227861_a_(0.3D, 0.15D, 0.0D);
/*  97 */       matrixStack.func_227863_a_(new Quaternion(Vector3f.field_229183_f_, 20.0F, true));
/*  99 */     } else if (this.animation == OPEntity.Animation.SENRIKU_HOLDING.ordinal()) {
/* 100 */       matrixStack.func_227861_a_(-0.3D, 0.7D, 0.0D);
/* 101 */       matrixStack.func_227863_a_(new Quaternion(Vector3f.field_229181_d_, -75.0F, true));
/* 102 */       matrixStack.func_227863_a_(new Quaternion(Vector3f.field_229179_b_, -90.0F, true));
/* 104 */     } else if (this.animation == OPEntity.Animation.SENRIKU_POINTING.ordinal()) {
/* 105 */       matrixStack.func_227861_a_(0.05D, 0.15D, 0.0D);
/* 106 */       matrixStack.func_227863_a_(new Quaternion(Vector3f.field_229179_b_, 5.0F, true));
/* 108 */     } else if (this.animation == OPEntity.Animation.BAZOOKA_HOLDING.ordinal()) {
/* 109 */       matrixStack.func_227861_a_(-0.1D, -0.15D, -0.25D);
/* 110 */       matrixStack.func_227863_a_(new Quaternion(Vector3f.field_229179_b_, 35.0F, true));
/* 111 */       matrixStack.func_227863_a_(new Quaternion(Vector3f.field_229183_f_, -75.0F, true));
/* 112 */       matrixStack.func_227862_a_(1.25F, 1.25F, 1.25F);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
/* 127 */     modelRenderer.field_78795_f = x;
/* 128 */     modelRenderer.field_78796_g = y;
/* 129 */     modelRenderer.field_78808_h = z;
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */