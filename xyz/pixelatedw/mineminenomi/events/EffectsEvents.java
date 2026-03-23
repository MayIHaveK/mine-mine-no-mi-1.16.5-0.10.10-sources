/*     */ package xyz.pixelatedw.mineminenomi.events;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.entity.player.ClientPlayerEntity;
/*     */ import net.minecraft.client.settings.PointOfView;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.PotionEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.play.server.SRemoveEntityEffectPacket;
/*     */ import net.minecraft.potion.Effect;
/*     */ import net.minecraft.potion.EffectInstance;
/*     */ import net.minecraft.potion.PotionUtils;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.util.DamageSource;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.EntityRayTraceResult;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.RayTraceResult;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.client.event.EntityViewRenderEvent;
/*     */ import net.minecraftforge.client.event.InputEvent;
/*     */ import net.minecraftforge.client.event.RenderHandEvent;
/*     */ import net.minecraftforge.client.event.RenderLivingEvent;
/*     */ import net.minecraftforge.event.entity.EntityMountEvent;
/*     */ import net.minecraftforge.event.entity.ProjectileImpactEvent;
/*     */ import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
/*     */ import net.minecraftforge.event.entity.living.PotionEvent;
/*     */ import net.minecraftforge.event.entity.player.PlayerEvent;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.haki.KenbunshokuHakiAuraAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.ExplosionAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.effects.IBindHandsEffect;
/*     */ import xyz.pixelatedw.mineminenomi.api.effects.IBreakableEffect;
/*     */ import xyz.pixelatedw.mineminenomi.api.effects.IChangeSwingSpeedEffect;
/*     */ import xyz.pixelatedw.mineminenomi.api.effects.IDisableAbilitiesEffect;
/*     */ import xyz.pixelatedw.mineminenomi.api.effects.IIgnoreMilkEffect;
/*     */ import xyz.pixelatedw.mineminenomi.api.effects.IScreenShaderEffect;
/*     */ import xyz.pixelatedw.mineminenomi.api.effects.ITransmisibleByProximityEffect;
/*     */ import xyz.pixelatedw.mineminenomi.api.effects.ITransmisibleByTouchEffect;
/*     */ import xyz.pixelatedw.mineminenomi.api.effects.IVanishEffect;
/*     */ import xyz.pixelatedw.mineminenomi.api.events.EntityCarryEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.events.PotionAfterAddedEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.events.WyLivingHurtEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.HakiHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.TargetHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.util.TargetsPredicate;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.effects.GuardingEffect;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModDamageSource;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModItems;
/*     */ import xyz.pixelatedw.mineminenomi.mixins.EffectInstanceMixin;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SAddScreenShaderPacket;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SRemoveScreenShaderPacket;
/*     */ import xyz.pixelatedw.mineminenomi.particles.effects.CommonExplosionParticleEffect;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class EffectsEvents {
/*     */   @net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid = "mineminenomi")
/*     */   public static class Common {
/*     */     public static void launchedCollision(LivingEntity entity) {
/*  80 */       if (entity.func_70644_a((Effect)ModEffects.LAUNCHED.get()) && (
/*  81 */         entity.field_70123_F || entity.field_70124_G)) {
/*  82 */         if (!entity.field_70170_p.func_180495_p(entity.func_233580_cy_().func_177977_b()).func_196958_f())
/*  84 */           entity.func_70097_a(DamageSource.field_76379_h, 10.0F); 
/*  86 */         entity.func_195063_d((Effect)ModEffects.LAUNCHED.get());
/*     */       } 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onMountEffects(EntityMountEvent event) {
/*  93 */       if (event.getEntityBeingMounted() instanceof LivingEntity) {
/*  94 */         LivingEntity entity = (LivingEntity)event.getEntityBeingMounted();
/*  95 */         if (event.isMounting()) {
/*  96 */           tryLinkEffectsWithPassangers(entity);
/*     */         } else {
/*  99 */           tryUnlinkEffectsWithPassangers(entity);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onCarryEffects(EntityCarryEvent event) {
/* 106 */       if (event.isCarrying()) {
/* 107 */         tryLinkEffectsWithPassangers(event.getEntityLiving());
/*     */       } else {
/* 110 */         tryUnlinkEffectsWithPassangers(event.getEntityLiving());
/*     */       } 
/*     */     }
/*     */     
/*     */     private static void tryUnlinkEffectsWithPassangers(LivingEntity entity) {
/* 115 */       for (EffectInstance effect : (Iterable<EffectInstance>)entity.func_70651_bq()) {
/* 116 */         if (effect.func_188419_a() instanceof xyz.pixelatedw.mineminenomi.api.effects.ILinkedEffect) {
/* 117 */           for (Entity passanger : (Iterable<Entity>)entity.func_184188_bt()) {
/* 118 */             if (passanger != null && passanger.func_70089_S() && passanger instanceof LivingEntity)
/* 119 */               ((LivingEntity)passanger).func_195063_d(effect.func_188419_a()); 
/*     */           } 
/* 123 */           IEntityStats props = EntityStatsCapability.get(entity);
/* 124 */           if (props.isCarrying())
/* 125 */             props.getCarry().func_195063_d(effect.func_188419_a()); 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     private static void tryLinkEffectsWithPassangers(LivingEntity entity) {
/* 132 */       for (EffectInstance effect : (Iterable<EffectInstance>)entity.func_70651_bq()) {
/* 133 */         boolean isTransmisibleByTouch = (effect.func_188419_a() instanceof ITransmisibleByTouchEffect && ((ITransmisibleByTouchEffect)effect.func_188419_a()).isTransmisibleByTouch());
/* 134 */         boolean isLinked = effect.func_188419_a() instanceof xyz.pixelatedw.mineminenomi.api.effects.ILinkedEffect;
/* 136 */         if (isTransmisibleByTouch || isLinked) {
/* 137 */           EffectInstance newEffect = new EffectInstance(effect.func_188419_a(), effect.func_76459_b(), effect.func_76458_c(), effect.func_82720_e(), effect.func_188418_e(), effect.func_205348_f());
/* 139 */           for (Entity passanger : (Iterable<Entity>)entity.func_184188_bt()) {
/* 140 */             if (passanger != null && passanger.func_70089_S() && passanger instanceof LivingEntity)
/* 141 */               ((LivingEntity)passanger).func_195064_c(newEffect); 
/*     */           } 
/* 145 */           IEntityStats props = EntityStatsCapability.get(entity);
/* 146 */           if (props.isCarrying())
/* 147 */             props.getCarry().func_195064_c(newEffect); 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void projectileImpactEvent(ProjectileImpactEvent.Throwable event) {
/* 155 */       if (event.getRayTraceResult().func_216346_c() == RayTraceResult.Type.ENTITY) {
/* 156 */         EntityRayTraceResult entityHit = (EntityRayTraceResult)event.getRayTraceResult();
/* 157 */         if (entityHit.func_216348_a() instanceof LivingEntity && event.getThrowable() instanceof PotionEntity) {
/* 158 */           ItemStack potion = ((PotionEntity)event.getThrowable()).func_184543_l();
/* 159 */           List<EffectInstance> effects = PotionUtils.func_185189_a(potion);
/* 161 */           if (effects.isEmpty()) {
/* 162 */             LivingEntity entity = (LivingEntity)entityHit.func_216348_a();
/* 163 */             entity.func_195064_c(new EffectInstance((Effect)ModEffects.WET.get(), 60, 0, false, false));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onItemConsumed(LivingEntityUseItemEvent.Finish event) {
/* 171 */       if (!event.getItem().func_190926_b() && event.getEntityLiving().func_70644_a((Effect)ModEffects.DEHYDRATION.get())) {
/* 172 */         Item item = event.getItem().func_77973_b();
/* 173 */         boolean isWaterBottle = (PotionUtils.func_185191_c(event.getItem()) == Potions.field_185230_b);
/* 174 */         if (item == Items.field_151117_aB || item == ModItems.COLA.get() || item == ModItems.ULTRA_COLA.get() || isWaterBottle) {
/* 175 */           EffectInstance inst = event.getEntityLiving().func_70660_b((Effect)ModEffects.DEHYDRATION.get());
/* 177 */           if (inst.func_76458_c() == 0) {
/* 178 */             event.getEntityLiving().func_195063_d((Effect)ModEffects.DEHYDRATION.get());
/*     */           } else {
/* 181 */             int newAmp = inst.func_76458_c() - 1;
/* 182 */             ((EffectInstanceMixin)inst).setAmplifier(newAmp);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onPotionAdded(PotionAfterAddedEvent event) {
/* 190 */       LivingEntity entity = event.getEntityLiving();
/* 191 */       EffectInstance inst = event.getPotionEffect();
/* 193 */       if (inst.func_188419_a() instanceof IDisableAbilitiesEffect) {
/* 194 */         Predicate<IAbility> check = ((IDisableAbilitiesEffect)inst.func_188419_a()).getDisabledAbilities();
/* 195 */         AbilityHelper.disableAbilities(entity, inst.func_76459_b(), check);
/*     */       } 
/* 198 */       tryLinkEffectsWithPassangers(entity);
/* 200 */       trySpreadProximityEffect(entity, inst);
/* 202 */       applyScreenShader(entity, inst);
/*     */     }
/*     */     
/*     */     public static void applyScreenShader(LivingEntity entity, EffectInstance inst) {
/* 206 */       if (!entity.field_70170_p.field_72995_K && entity instanceof net.minecraft.entity.player.ServerPlayerEntity && inst.func_188419_a() instanceof IScreenShaderEffect)
/* 207 */         WyNetwork.sendTo(new SAddScreenShaderPacket(((IScreenShaderEffect)inst.func_188419_a()).getScreenShader()), (PlayerEntity)entity); 
/*     */     }
/*     */     
/*     */     public static void trySpreadProximityEffect(LivingEntity entity, EffectInstance inst) {
/* 212 */       if (inst.func_188419_a() instanceof ITransmisibleByProximityEffect && ((ITransmisibleByProximityEffect)inst.func_188419_a()).isTransmisibleByProximity()) {
/* 213 */         float distance = ((ITransmisibleByProximityEffect)inst.func_188419_a()).poximityTransmisionDistance();
/* 214 */         List<LivingEntity> targets = TargetHelper.getEntitiesInArea(entity, (double)distance, TargetsPredicate.EVERYTHING, new Class<?>[] { LivingEntity.class });
/* 215 */         for (LivingEntity target : targets) {
/* 216 */           if (!target.func_70644_a(inst.func_188419_a())) {
/* 217 */             EffectInstance newEffect = new EffectInstance(inst.func_188419_a().getEffect(), inst.func_76459_b(), inst.func_76458_c(), inst.func_82720_e(), inst.func_188418_e(), inst.func_205348_f());
/* 218 */             target.func_195064_c(newEffect);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onPotionExpires(PotionEvent.PotionExpiryEvent event) {
/* 226 */       LivingEntity entity = event.getEntityLiving();
/* 227 */       EffectInstance effect = event.getPotionEffect();
/* 229 */       if (effect == null)
/*     */         return; 
/* 233 */       if (effect.func_188419_a() == ModEffects.DRUNK.get()) {
/* 234 */         IEntityStats props = EntityStatsCapability.get(entity);
/* 235 */         entity.func_70097_a((DamageSource)ModDamageSource.STORED_DAMAGE, props.getStoredDamage());
/* 236 */         props.setStoredDamage(0.0F);
/*     */       } 
/* 239 */       if (effect.func_188419_a() instanceof IDisableAbilitiesEffect) {
/* 240 */         Predicate<IAbility> check = ((IDisableAbilitiesEffect)effect.func_188419_a()).getDisabledAbilities();
/* 241 */         AbilityHelper.enableAbilities(entity, check);
/*     */       } 
/* 244 */       tryUnlinkEffectsWithPassangers(entity);
/* 246 */       removeScreenShader(entity, effect);
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onPotionRemoved(PotionEvent.PotionRemoveEvent event) {
/* 251 */       LivingEntity entity = event.getEntityLiving();
/* 252 */       EffectInstance effect = event.getPotionEffect();
/* 254 */       if (entity.func_184600_cs() == null)
/*     */         return; 
/* 258 */       boolean isMilkBucket = (entity.func_184586_b(entity.func_184600_cs()).func_77973_b() == Items.field_151117_aB);
/* 260 */       if (isMilkBucket && 
/* 261 */         event.getPotion() instanceof IIgnoreMilkEffect && !((IIgnoreMilkEffect)event.getPotion()).isRemoveable())
/* 262 */         event.setCanceled(true); 
/* 266 */       if (effect == null)
/*     */         return; 
/* 270 */       if (effect.func_188419_a() instanceof IDisableAbilitiesEffect) {
/* 271 */         Predicate<IAbility> check = ((IDisableAbilitiesEffect)effect.func_188419_a()).getDisabledAbilities();
/* 272 */         AbilityHelper.enableAbilities(entity, check);
/*     */       } 
/* 275 */       tryUnlinkEffectsWithPassangers(entity);
/* 277 */       removeScreenShader(entity, effect);
/*     */     }
/*     */     
/*     */     public static void removeScreenShader(LivingEntity entity, EffectInstance inst) {
/* 281 */       if (!entity.field_70170_p.field_72995_K && entity instanceof net.minecraft.entity.player.ServerPlayerEntity && inst.func_188419_a() instanceof IScreenShaderEffect)
/* 282 */         WyNetwork.sendTo(new SRemoveScreenShaderPacket(((IScreenShaderEffect)inst.func_188419_a()).getScreenShader()), (PlayerEntity)entity); 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onPlayerBreakSpeed(PlayerEvent.BreakSpeed event) {
/* 288 */       PlayerEntity player = event.getPlayer();
/* 290 */       float newSpeed = event.getOriginalSpeed();
/* 292 */       for (EffectInstance effectInstance : (Iterable<EffectInstance>)player.func_70651_bq()) {
/* 293 */         if (effectInstance.func_188419_a() instanceof IChangeSwingSpeedEffect) {
/* 294 */           float swingSpeedModifier = ((IChangeSwingSpeedEffect)effectInstance.func_188419_a()).swingSpeedModifier(effectInstance.func_76459_b(), effectInstance.func_76458_c());
/* 295 */           newSpeed /= swingSpeedModifier;
/*     */         } 
/*     */       } 
/* 299 */       if (HakiHelper.hasImbuingActive((LivingEntity)player))
/* 300 */         newSpeed += 5.0F; 
/* 303 */       if (newSpeed != event.getOriginalSpeed())
/* 304 */         event.setNewSpeed(newSpeed); 
/*     */     }
/*     */     
/*     */     public static float applyBreakableEffectDamage(Entity sourceEntity, LivingEntity target, float amount, List<Effect> breakableEffects) {
/* 309 */       float highestMultiplier = 1.0F;
/* 311 */       if (sourceEntity != null)
/* 319 */         for (Effect effect : breakableEffects) {
/* 320 */           if (effect != null && effect instanceof IBreakableEffect && target.func_70644_a(effect)) {
/* 321 */             target.func_195063_d(effect);
/* 323 */             float currentMultiplier = ((IBreakableEffect)effect.getEffect()).getBreakingMultiplier();
/* 325 */             if (currentMultiplier > highestMultiplier)
/* 326 */               highestMultiplier = currentMultiplier; 
/*     */           } 
/*     */         }  
/* 332 */       return amount * highestMultiplier;
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onEntityHurt(WyLivingHurtEvent event) {
/* 337 */       LivingEntity entity = event.getEntityLiving();
/* 339 */       for (EffectInstance effectInstance : (Iterable<EffectInstance>)entity.func_70651_bq()) {
/* 340 */         if (effectInstance.func_188419_a() instanceof xyz.pixelatedw.mineminenomi.effects.FragileEffect)
/* 341 */           event.setAmount(event.getAmount() * (1.0F + 0.16F * (float)(effectInstance.func_76458_c() + 1))); 
/* 344 */         if (effectInstance.func_188419_a() instanceof GuardingEffect) {
/* 345 */           GuardingEffect instance = (GuardingEffect)effectInstance.func_188419_a();
/* 347 */           if (instance.useOnlySources && !instance.acceptableSources.contains(event.getSource().func_76355_l()))
/*     */             return; 
/* 351 */           if (event.getSource().func_151517_h())
/*     */             return; 
/* 355 */           if (instance.reduceSpeedAfterHit) {
/* 356 */             entity.getClass();
/* 356 */             entity.func_195064_c(new EffectInstance((Effect)ModEffects.MOVEMENT_BLOCKED.get(), 20 / 2, 1, false, false));
/*     */           } 
/* 359 */           float power = ((float)effectInstance.func_76458_c() + 1.0F) * 2.5F;
/* 361 */           power *= event.getSource().func_76363_c() ? 0.8F : 1.0F;
/* 363 */           if (event.getAmount() < power) {
/* 364 */             AbilityHelper.setDeltaMovement((Entity)entity, 0.0D, 0.0D, 0.0D);
/* 366 */             event.setAmount(0.0F);
/* 367 */             event.setCanceled(true);
/*     */           } else {
/* 369 */             event.setAmount(event.getAmount() - power);
/*     */           } 
/*     */           return;
/*     */         } 
/*     */       } 
/* 394 */       Iterator<EffectInstance> iter = entity.func_70651_bq().iterator();
/* 395 */       while (iter.hasNext()) {
/* 396 */         EffectInstance effectInstance = iter.next();
/* 398 */         if (effectInstance.func_188419_a() == ModEffects.OIL_COVERED.get() && event.getSource().func_76347_k()) {
/* 399 */           ExplosionAbility explosion = AbilityHelper.newExplosion((Entity)entity, entity.field_70170_p, entity.func_226277_ct_(), entity.func_226278_cu_(), entity.func_226281_cx_(), 4.0F);
/* 401 */           explosion.setStaticDamage(40.0F);
/* 402 */           explosion.setFireAfterExplosion(true);
/* 403 */           explosion.setSmokeParticles(new CommonExplosionParticleEffect(4));
/* 404 */           explosion.doExplosion();
/* 406 */           iter.remove();
/* 408 */           entity.func_184102_h().func_184103_al().func_148543_a(null, (entity.func_213303_ch()).field_72450_a, (entity.func_213303_ch()).field_72448_b, (entity.func_213303_ch()).field_72449_c, 100.0D, entity.func_130014_f_().func_234923_W_(), new SRemoveEntityEffectPacket(entity.func_145782_y(), (Effect)ModEffects.OIL_COVERED.get()));
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   @net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid = "mineminenomi", value = {Dist.CLIENT})
/*     */   public static class Client {
/*     */     @SubscribeEvent
/*     */     public static void onEntityRendered(RenderLivingEvent.Pre event) {
/* 419 */       Minecraft mc = Minecraft.func_71410_x();
/* 421 */       ClientPlayerEntity clientPlayer = mc.field_71439_g;
/* 423 */       boolean isAuraHakiActive = false;
/* 425 */       IAbilityData abilityProps = AbilityDataCapability.get((LivingEntity)clientPlayer);
/* 427 */       if (abilityProps != null) {
/* 428 */         KenbunshokuHakiAuraAbility auraHaki = abilityProps.<KenbunshokuHakiAuraAbility>getEquippedAbility(KenbunshokuHakiAuraAbility.INSTANCE);
/* 430 */         isAuraHakiActive = (auraHaki != null && auraHaki.isContinuous());
/*     */       } 
/* 433 */       LivingEntity entity = event.getEntity();
/* 435 */       Iterator<EffectInstance> iter = entity.func_70651_bq().iterator();
/* 437 */       while (iter.hasNext()) {
/* 438 */         EffectInstance eff = iter.next();
/* 440 */         if (eff.func_76459_b() <= 0)
/* 441 */           iter.remove(); 
/* 444 */         if (eff.func_188419_a() instanceof IVanishEffect && ((IVanishEffect)eff.func_188419_a()).isVanished(entity, eff.func_76459_b(), eff.func_76458_c()) && (!isAuraHakiActive || entity == clientPlayer)) {
/* 445 */           event.setCanceled(true);
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onMouseClicked(InputEvent.ClickInputEvent event) {
/* 454 */       if (event.getHand() == Hand.MAIN_HAND) {
/* 456 */         Minecraft mc = Minecraft.func_71410_x();
/* 458 */         ClientPlayerEntity clientPlayerEntity = mc.field_71439_g;
/* 460 */         clientPlayerEntity.func_70651_bq().stream().map(EffectInstance::func_188419_a).filter(IBindHandsEffect.class::isInstance).filter(eff -> ((IBindHandsEffect)eff).isBlockingSwings()).forEach(eff -> {
/* 462 */               event.setCanceled(true);
/* 463 */               event.setSwingHand(false);
/*     */             });
/*     */       } 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onHandRendering(RenderHandEvent event) {
/* 471 */       if (event.getHand() != Hand.MAIN_HAND)
/*     */         return; 
/* 475 */       Minecraft mc = Minecraft.func_71410_x();
/* 477 */       ClientPlayerEntity clientPlayerEntity = mc.field_71439_g;
/* 479 */       if (clientPlayerEntity.func_70644_a((Effect)ModEffects.NO_HANDS.get()))
/* 480 */         event.setCanceled(true); 
/*     */     }
/*     */     
/*     */     @SubscribeEvent
/*     */     public static void onShocked(EntityViewRenderEvent.CameraSetup event) {
/* 487 */       Minecraft mc = Minecraft.func_71410_x();
/* 489 */       ClientPlayerEntity clientPlayerEntity = mc.field_71439_g;
/* 490 */       IEntityStats props = EntityStatsCapability.get((LivingEntity)clientPlayerEntity);
/* 492 */       if (props != null && props.hasCameraPinned()) {
/* 493 */         props.tickCameraPin();
/* 494 */         float pitch = props.getCameraRotations()[0];
/* 495 */         float yaw = props.getCameraRotations()[1];
/* 497 */         if (props.hasCameraPitchClamped())
/* 498 */           pitch = MathHelper.func_76131_a(((PlayerEntity)clientPlayerEntity).field_70125_A % 360.0F, props.getCameraInitialPitch() - props.getCameraMaxPitch(), props.getCameraInitialPitch() + props.getCameraMaxPitch()); 
/* 501 */         if (props.hasCameraYawClamped())
/* 502 */           yaw = MathHelper.func_76131_a(((PlayerEntity)clientPlayerEntity).field_70177_z % 360.0F, props.getCameraInitialYaw() - props.getCameraMaxYaw(), props.getCameraInitialYaw() + props.getCameraMaxYaw()); 
/* 505 */         ((PlayerEntity)clientPlayerEntity).field_70177_z = yaw;
/* 506 */         ((PlayerEntity)clientPlayerEntity).field_70126_B = yaw;
/* 507 */         ((PlayerEntity)clientPlayerEntity).field_70125_A = pitch;
/* 508 */         ((PlayerEntity)clientPlayerEntity).field_70127_C = pitch;
/* 509 */         if (mc.field_71474_y.func_243230_g() == PointOfView.FIRST_PERSON) {
/* 510 */           event.setYaw(yaw);
/* 511 */           event.setPitch(pitch);
/*     */         } 
/*     */       } 
/* 515 */       if (!clientPlayerEntity.func_70644_a((Effect)ModEffects.DIZZY.get()))
/*     */         return; 
/* 519 */       if (clientPlayerEntity.func_70660_b((Effect)ModEffects.DIZZY.get()).func_76459_b() <= 0) {
/* 521 */         clientPlayerEntity.func_195063_d((Effect)ModEffects.DIZZY.get());
/*     */         return;
/*     */       } 
/* 525 */       if (mc.field_71474_y.func_243230_g() == PointOfView.FIRST_PERSON)
/* 527 */         event.setRoll((float)Math.sin((double)(((PlayerEntity)clientPlayerEntity).field_70173_aa % 100))); 
/*     */     }
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */