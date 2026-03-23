/*     */ package xyz.pixelatedw.mineminenomi.api.abilities.components;
/*     */ 
/*     */ import com.mojang.blaze3d.matrix.MatrixStack;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.nbt.CompoundNBT;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.RendererHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.math.EasingFunctionHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.util.PriorityEventPool;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModResources;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.ability.components.SChangeAbilitySwitchModePacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class SwitchModeComponent extends AbilityComponent<IAbility> {
/*  20 */   private final PriorityEventPool<ISwitchStateEvent> switchEvents = new PriorityEventPool();
/*     */   
/*  22 */   private boolean switchState = true;
/*     */   
/*  24 */   private boolean playReadyAnim = false;
/*     */   
/*  25 */   private float readyAnim = 0.0F;
/*     */   
/*     */   public SwitchModeComponent(IAbility ability) {
/*  28 */     super(ModAbilityKeys.SWITCH_MODE, ability);
/*     */   }
/*     */   
/*     */   public SwitchModeComponent addSwitchStateEvent(ISwitchStateEvent event) {
/*  32 */     this.switchEvents.addEvent(event);
/*  33 */     return this;
/*     */   }
/*     */   
/*     */   public SwitchModeComponent addSwitchStateEvent(int priority, ISwitchStateEvent event) {
/*  37 */     this.switchEvents.addEvent(priority, event);
/*  38 */     return this;
/*     */   }
/*     */   
/*     */   public void postInit(IAbility ability) {
/*  43 */     ability.getComponent(ModAbilityKeys.SLOT_DECORATION).ifPresent(component -> 
/*  44 */         component.addPostRenderEvent(100, (entity, minecraft, matrix, x, y, partialTicks) -> {
/*  45 */             if (this.playReadyAnim && this.readyAnim <= 0.0F) {
/*  46 */               this.readyAnim = 30.0F;
/*  48 */             } else if (this.playReadyAnim && this.readyAnim > 0.0F) {
/*  49 */               this.readyAnim = (float)((double)this.readyAnim - 1.75D * (double)minecraft.func_193989_ak());
/*  50 */               if (this.readyAnim <= 0.0F) {
/*  51 */                 this.playReadyAnim = false;
/*  53 */               } else if (this.readyAnim > 0.0F) {
/*  54 */                 float anim = this.readyAnim * 0.03F;
/*  55 */                 anim = Math.max(0.0F, anim);
/*  56 */                 float scale = 1.8F * EasingFunctionHelper.easeOutSine(Float.valueOf(anim));
/*  57 */                 float alpha = 1.0F * EasingFunctionHelper.easeOutSine(Float.valueOf(anim));
/*  58 */                 scale = MathHelper.func_76131_a(scale, 1.0F, scale);
/*  59 */                 matrix.func_227860_a_();
/*  60 */                 matrix.func_227861_a_((double)x, (double)y, 1.0D);
/*  61 */                 matrix.func_227861_a_(12.0D, 12.0D, 0.0D);
/*  62 */                 matrix.func_227862_a_(scale, scale, 1.0F);
/*  63 */                 matrix.func_227861_a_(-12.0D, -12.0D, 0.0D);
/*  64 */                 minecraft.func_110434_K().func_110577_a(ModResources.WIDGETS);
/*  65 */                 RendererHelper.drawTexturedModalRect(matrix, 0.0F, 0.0F, 0.0F, 0.0F, 23.0F, 23.0F, -1.0F, 1.0F, 0.95F, 0.0F, alpha);
/*  66 */                 matrix.func_227865_b_();
/*     */               } 
/*     */             } 
/*     */           }));
/*     */   }
/*     */   
/*     */   public void switchState(LivingEntity entity) {
/*  74 */     setSwitchState(entity, !this.switchState);
/*     */   }
/*     */   
/*     */   public void setSwitchState(LivingEntity entity, boolean mode) {
/*  78 */     ensureIsRegistered();
/*  79 */     this.switchState = mode;
/*  80 */     this.playReadyAnim = true;
/*  82 */     this.switchEvents.dispatch(event -> event.switchMode(entity, getAbility()));
/*  84 */     if (entity instanceof ServerPlayerEntity) {
/*  85 */       ServerPlayerEntity player = (ServerPlayerEntity)entity;
/*  86 */       WyNetwork.sendToAllTrackingAndSelf(new SChangeAbilitySwitchModePacket((LivingEntity)player, getAbility(), getSwitchState()), (Entity)player);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean getSwitchState() {
/*  91 */     return this.switchState;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CompoundNBT save() {
/*  97 */     CompoundNBT nbt = super.save();
/*  99 */     nbt.func_74757_a("currentState", this.switchState);
/* 101 */     return nbt;
/*     */   }
/*     */   
/*     */   public void load(CompoundNBT nbt) {
/* 106 */     super.load(nbt);
/* 107 */     this.switchState = nbt.func_74767_n("currentState");
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface ISwitchStateEvent {
/*     */     void switchMode(LivingEntity param1LivingEntity, IAbility param1IAbility);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */