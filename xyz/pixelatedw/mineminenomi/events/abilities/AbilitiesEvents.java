/*     */ package xyz.pixelatedw.mineminenomi.events.abilities;
/*     */ 
/*     */ import com.google.common.base.Predicates;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.entity.player.ClientPlayerEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.entity.ai.attributes.ModifiableAttributeInstance;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Food;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.play.server.SMountEntityPacket;
/*     */ import net.minecraft.network.play.server.SSetPassengersPacket;
/*     */ import net.minecraft.potion.Effect;
/*     */ import net.minecraft.potion.EffectInstance;
/*     */ import net.minecraft.util.DamageSource;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.vector.Vector3d;
/*     */ import net.minecraft.world.server.ServerWorld;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import net.minecraftforge.client.event.InputEvent;
/*     */ import net.minecraftforge.common.MinecraftForge;
/*     */ import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
/*     */ import net.minecraftforge.event.entity.item.ItemTossEvent;
/*     */ import net.minecraftforge.event.entity.living.LivingDeathEvent;
/*     */ import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
/*     */ import net.minecraftforge.event.entity.living.LivingEvent;
/*     */ import net.minecraftforge.event.entity.living.PotionEvent;
/*     */ import net.minecraftforge.event.entity.player.PlayerEvent;
/*     */ import net.minecraftforge.event.entity.player.PlayerInteractEvent;
/*     */ import net.minecraftforge.eventbus.api.Event;
/*     */ import net.minecraftforge.eventbus.api.EventPriority;
/*     */ import net.minecraftforge.eventbus.api.SubscribeEvent;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.KnockdownAbility;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.RideableAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.ContinuousAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IChangeDamageSourceAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IFallDamageBlockingAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IHitAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IOnDamageTakenAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.PotionPassiveAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AbilityComponentKey;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AnimeScreamComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.BowTriggerComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ChargeComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ConsumptionComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.DamageTakenComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.HitTriggerComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ItemSpawnComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.PauseTickComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.SlotDecorationComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.SwingTriggerComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.damagesource.AbilityDamageSource;
/*     */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceType;
/*     */ import xyz.pixelatedw.mineminenomi.api.events.HitTriggerEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.events.WyLivingAttackEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.events.WyLivingDamageEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.events.WyLivingHurtEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.events.ability.EquipAbilityEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.HakiHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.ItemsHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.poi.INotoriousTarget;
/*     */ import xyz.pixelatedw.mineminenomi.commands.TestCommand;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.animation.AnimationDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.ChallengesDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.IChallengesData;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.devilfruit.DevilFruitCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.gcd.GCDCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.haki.HakiDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.haki.IHakiData;
/*     */ import xyz.pixelatedw.mineminenomi.events.BountyEvents;
/*     */ import xyz.pixelatedw.mineminenomi.events.CombatModeEvents;
/*     */ import xyz.pixelatedw.mineminenomi.events.EffectsEvents;
/*     */ import xyz.pixelatedw.mineminenomi.events.POIHandler;
/*     */ import xyz.pixelatedw.mineminenomi.events.StatsGainEvents;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModDamageSource;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEntityPredicates;
/*     */ import xyz.pixelatedw.mineminenomi.packets.client.ability.components.CSwingTriggerPacket;
/*     */ import xyz.pixelatedw.mineminenomi.renderers.layers.AuraLayer;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyDebug;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ @net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid = "mineminenomi")
/*     */ public class AbilitiesEvents {
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   @SubscribeEvent
/*     */   public static void onEquipAbility(EquipAbilityEvent event) {
/* 103 */     IAbility ability = event.getAbility();
/* 105 */     ability.getComponent(ModAbilityKeys.COOLDOWN).ifPresent(component -> {
/* 106 */           component.addStartEvent(AuraLayer::addAbilityIcon);
/* 107 */           component.addEndEvent(AuraLayer::addAbilityIcon);
/*     */         });
/* 110 */     ability.getComponent(ModAbilityKeys.CHARGE).ifPresent(component -> {
/* 111 */           component.addStartEvent(AuraLayer::addAbilityIcon);
/* 112 */           component.addEndEvent(AuraLayer::addAbilityIcon);
/*     */         });
/* 115 */     ability.getComponent(ModAbilityKeys.CONTINUOUS).ifPresent(component -> {
/* 116 */           component.addStartEvent(AuraLayer::addAbilityIcon);
/* 117 */           component.addEndEvent(AuraLayer::addAbilityIcon);
/*     */         });
/* 120 */     ability.getComponent(ModAbilityKeys.ANIME_SCREAM).ifPresent(component -> 
/* 121 */         component.setupDefaultScreams(ability));
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
/* 127 */     LivingEntity entity = event.getEntityLiving();
/* 129 */     if (!entity.func_70089_S())
/*     */       return; 
/* 133 */     IAbilityData ablProps = AbilityDataCapability.get(entity);
/* 134 */     IEntityStats statsProps = EntityStatsCapability.get(entity);
/* 136 */     if (ablProps == null)
/*     */       return; 
/* 141 */     GCDCapability.tickGCD(event.getEntityLiving());
/* 142 */     if (GCDCapability.isOnGCD(entity) && GCDCapability.getGCD(entity).getKey() <= 0)
/* 143 */       for (IAbility ability : ablProps.getEquippedAndPassiveAbilities())
/* 144 */         ability.getComponent(ModAbilityKeys.SLOT_DECORATION).ifPresent(comp -> comp.resetDecoration());  
/* 148 */     if (!entity.field_70170_p.field_72995_K && statsProps.getInvulnerableTime() > 0)
/* 149 */       statsProps.alterInvulnerableTime(-1); 
/* 152 */     if (!entity.field_70170_p.field_72995_K)
/* 153 */       statsProps.tickLastAttack(); 
/* 156 */     if (entity.field_70170_p.field_72995_K)
/* 157 */       AnimationDataCapability.get(entity).tickAnimations(); 
/* 160 */     if (entity instanceof PlayerEntity) {
/* 161 */       PlayerEntity player = (PlayerEntity)event.getEntityLiving();
/* 162 */       WyDebug.showTPSInChat(player);
/* 164 */       if (!entity.field_70170_p.field_72995_K) {
/* 165 */         IChallengesData challengeProps = ChallengesDataCapability.get(player);
/* 166 */         challengeProps.tickInvitations();
/* 168 */         handleSleeping(player);
/*     */       } 
/*     */     } 
/* 172 */     for (IAbility ability : ablProps.getEquippedAndPassiveAbilities()) {
/*     */       try {
/* 174 */         ability.tick(entity);
/* 176 */       } catch (Exception e) {
/* 177 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/* 182 */     for (ItemStack stack : ItemsHelper.getAllInventoryItems(entity)) {
/* 183 */       if (stack.func_77942_o() && stack.func_77978_p().func_74779_i("spawnedByAbility") != null) {
/* 184 */         ResourceLocation rs = new ResourceLocation(stack.func_77978_p().func_74779_i("spawnedByAbility"));
/* 185 */         AbilityCore<?> core = AbilityCore.get(rs);
/* 187 */         if (core == null)
/*     */           continue; 
/* 191 */         IAbility abl = AbilityDataCapability.get(entity).getEquippedAbility((AbilityCore)core);
/* 193 */         if (abl == null)
/*     */           return; 
/* 197 */         if (abl.hasComponent(ModAbilityKeys.ITEM_SPAWN) && !((ItemSpawnComponent)abl.getComponent(ModAbilityKeys.ITEM_SPAWN).get()).isActive())
/* 198 */           stack.func_190918_g(stack.func_77976_d()); 
/*     */       } 
/*     */     } 
/* 203 */     if (entity.field_70173_aa % 10 == 0)
/* 204 */       for (EffectInstance inst : (Iterable<EffectInstance>)entity.func_70651_bq())
/* 205 */         EffectsEvents.Common.trySpreadProximityEffect(entity, inst);  
/* 209 */     TestCommand.runAllAbilityTests(entity);
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onPlayerDies(LivingDeathEvent event) {
/* 215 */     LivingEntity living = event.getEntityLiving();
/* 216 */     DamageSource source = event.getSource();
/* 217 */     Entity directEntity = source.func_76364_f();
/* 218 */     Entity trueEntity = source.func_76346_g();
/* 220 */     LivingEntity attacker = null;
/* 222 */     if (directEntity != null && directEntity instanceof LivingEntity) {
/* 223 */       attacker = (LivingEntity)directEntity;
/* 225 */     } else if (trueEntity != null && trueEntity instanceof LivingEntity) {
/* 226 */       attacker = (LivingEntity)trueEntity;
/*     */     } 
/* 249 */     if (!living.field_70170_p.field_72995_K && living instanceof INotoriousTarget)
/* 250 */       POIHandler.killNotoriousTarget((ServerWorld)living.field_70170_p, (INotoriousTarget)living); 
/* 253 */     StatsGainEvents.giveStats(living, source);
/* 254 */     BountyEvents.onBountyKilled(event);
/* 255 */     StatsGainEvents.removeIssuedBounty(living);
/* 257 */     if (event.getEntityLiving() instanceof PlayerEntity) {
/* 258 */       PlayerEntity player = (PlayerEntity)event.getEntityLiving();
/* 260 */       IAbilityData ablProps = AbilityDataCapability.get((LivingEntity)player);
/* 262 */       if (ablProps == null)
/*     */         return; 
/*     */     } 
/* 307 */     AbilityHelper.disableAbilities(living, 10, (Predicate<IAbility>)Predicates.alwaysTrue());
/*     */   }
/*     */   
/*     */   @SubscribeEvent(priority = EventPriority.HIGHEST)
/*     */   public static void onEntityAttackEvent(WyLivingHurtEvent event) {
/* 312 */     if (event.getEntityLiving() != null && !(event.getEntityLiving()).field_70170_p.field_72995_K) {
/* 313 */       LivingEntity entity = event.getEntityLiving();
/* 315 */       Entity attacker = event.getSource().func_76346_g();
/* 317 */       DamageSource damageSource = event.getSource();
/* 319 */       IAbilityData ablProps = AbilityDataCapability.get(entity);
/* 320 */       IEntityStats props = EntityStatsCapability.get(entity);
/* 322 */       float amount = event.getAmount();
/* 324 */       if (ablProps == null)
/*     */         return; 
/* 345 */       if (entity.func_70644_a((Effect)ModEffects.UNCONSCIOUS.get()) && amount <= 1.0F) {
/* 346 */         event.setCanceled(true);
/*     */         return;
/*     */       } 
/* 350 */       if (attacker instanceof LivingEntity) {
/* 351 */         props.setInCombatCache((LivingEntity)attacker);
/* 353 */         IAbilityData attackerProps = AbilityDataCapability.get((LivingEntity)attacker);
/* 355 */         boolean isFatalHit = (entity.func_110143_aJ() - amount <= 0.0F);
/* 357 */         if (isFatalHit) {
/* 358 */           boolean isKnockdownActive = false;
/* 359 */           if (attackerProps != null) {
/* 361 */             KnockdownAbility abl = attackerProps.<KnockdownAbility>getPassiveAbility(KnockdownAbility.INSTANCE);
/* 362 */             if (abl != null)
/* 364 */               isKnockdownActive = !((PauseTickComponent)abl.getComponent(ModAbilityKeys.PAUSE_TICK).get()).isPaused(); 
/*     */           } 
/* 368 */           if (isKnockdownActive) {
/* 382 */             if (attackerProps != null && damageSource instanceof ModDamageSource)
/* 383 */               for (IAbility abl : attackerProps.getEquippedAbilitiesWith(new AbilityComponentKey[] { ModAbilityKeys.HIT_TRIGGER })) {
/* 384 */                 HitTriggerComponent comp = abl.<HitTriggerComponent>getComponent(ModAbilityKeys.HIT_TRIGGER).get();
/* 386 */                 if (comp.getResult() == HitTriggerComponent.HitResult.HIT) {
/* 387 */                   boolean result = comp.onHit((LivingEntity)attacker, entity, (ModDamageSource)damageSource);
/* 389 */                   if (!result)
/* 390 */                     event.setCanceled(true); 
/*     */                 } 
/* 394 */                 HitTriggerEvent.Post postTryHitEvent = new HitTriggerEvent.Post((LivingEntity)attacker, entity, amount, (ModDamageSource)damageSource, abl);
/* 396 */                 MinecraftForge.EVENT_BUS.post((Event)postTryHitEvent);
/*     */               }  
/* 400 */             entity.func_195064_c(new EffectInstance((Effect)ModEffects.UNCONSCIOUS.get(), 1800, 1));
/* 401 */             entity.func_70606_j(5.0F);
/* 402 */             entity.func_70066_B();
/* 403 */             event.setCanceled(true);
/*     */             return;
/*     */           } 
/*     */         } 
/*     */       } 
/* 409 */       if (attacker instanceof PlayerEntity) {
/* 410 */         PlayerEntity player = (PlayerEntity)attacker;
/* 412 */         IAbilityData attackerAbilityProps = AbilityDataCapability.get((LivingEntity)player);
/* 414 */         if (attackerAbilityProps == null)
/*     */           return; 
/* 418 */         boolean entityPunch = (damageSource.func_76346_g() == player && (damageSource.func_76355_l().equalsIgnoreCase("player") || (damageSource instanceof ModDamageSource && ((ModDamageSource)damageSource).isFistDamage())));
/* 419 */         boolean meleeProjectile = (damageSource.func_76364_f() instanceof xyz.pixelatedw.mineminenomi.entities.projectiles.AbilityProjectileEntity && damageSource instanceof AbilityDamageSource && ((AbilityDamageSource)damageSource).isFistDamage());
/* 421 */         double lastAttackThreshold = 8.0D;
/* 422 */         ModifiableAttributeInstance attackSpeedAttr = player.func_110148_a(Attributes.field_233825_h_);
/* 423 */         if (attackSpeedAttr != null && !player.func_184614_ca().func_190926_b()) {
/* 424 */           double attackSpeed = attackSpeedAttr.func_111125_b() - attackSpeedAttr.func_111126_e();
/* 425 */           lastAttackThreshold = attackSpeed * 4.0D;
/* 426 */           lastAttackThreshold = Math.max(lastAttackThreshold, 8.0D);
/*     */         } 
/* 433 */         int lastAttackTime = player.field_70173_aa - player.func_142013_aG();
/* 435 */         if ((entityPunch || meleeProjectile) && (double)lastAttackTime >= lastAttackThreshold) {
/* 437 */           Predicate<IAbility> hitAbilityCheck = a -> (a instanceof IHitAbility && ((IHitAbility)a).isActive(player));
/* 440 */           float piercing = 0.0F;
/* 442 */           for (IAbility ability : attackerAbilityProps.getEquippedAbilities(hitAbilityCheck)) {
/* 443 */             DamageSource punchSource = ((IHitAbility)ability).getDamageSource(player, null);
/* 444 */             if (punchSource instanceof ModDamageSource)
/* 445 */               piercing += ((AbilityDamageSource)punchSource).getPierce(); 
/*     */           } 
/* 449 */           piercing = MathHelper.func_76131_a(piercing, 0.0F, 1.0F);
/* 451 */           boolean bonusApplied = false;
/* 453 */           for (IAbility ability : attackerAbilityProps.getEquippedAbilities(hitAbilityCheck)) {
/* 454 */             float damage = ((IHitAbility)ability).hitEntity(player, entity);
/* 456 */             ModDamageSource modDamageSource = ((IHitAbility)ability).getDamageSource(player, null);
/* 458 */             boolean isTargetLogia = DevilFruitCapability.get(entity).isLogia();
/* 459 */             boolean isHardeningActive = HakiHelper.hasHardeningActive((LivingEntity)player);
/* 460 */             boolean isDamageBypassingLogia = (modDamageSource instanceof ModDamageSource && modDamageSource.isBypassingLogia());
/* 461 */             boolean canDamageLogias = (!isTargetLogia || (isTargetLogia && (isHardeningActive || isDamageBypassingLogia)));
/* 463 */             if (modDamageSource instanceof ModDamageSource)
/* 464 */               modDamageSource.setPiercing(piercing); 
/* 467 */             if (!canDamageLogias)
/*     */               continue; 
/* 471 */             if (damage < 0.0F) {
/* 472 */               event.setCanceled(true);
/*     */               break;
/*     */             } 
/* 477 */             if (damage > 0.0F) {
/* 478 */               entity.field_70737_aN = entity.field_70172_ad = 0;
/* 480 */               if (((IHitAbility)ability).isStoppingAfterHit() && ability instanceof ContinuousAbility)
/* 481 */                 ((ContinuousAbility)ability).stopContinuity(player); 
/* 484 */               if (!bonusApplied) {
/* 486 */                 damage = ((AbilityDamageSource)modDamageSource).getBonusDamage(damage) * (float)EntityStatsCapability.get((LivingEntity)player).getDamageMultiplier();
/* 487 */                 bonusApplied = true;
/*     */               } 
/* 490 */               entity.func_70097_a((DamageSource)modDamageSource, damage);
/* 492 */               event.setCanceled(true);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/* 541 */       float damageTaken = handleDamageTakenComponents(entity, damageSource, event.getAmount(), DamageTakenComponent.DamageState.HURT);
/* 543 */       event.setAmount(damageTaken);
/* 545 */       if (event.getAmount() <= 0.0F)
/* 546 */         event.setCanceled(true); 
/*     */     } 
/*     */   }
/*     */   
/*     */   @SubscribeEvent(priority = EventPriority.HIGHEST)
/*     */   public static void onEntityAttackEvent(WyLivingAttackEvent event) {
/* 553 */     DamageSource damageSource = event.getSource();
/* 555 */     LivingEntity sourceOwner = (damageSource.func_76346_g() instanceof LivingEntity) ? (LivingEntity)damageSource.func_76346_g() : null;
/* 556 */     LivingEntity entity = event.getEntityLiving();
/* 560 */     if (entity != null && !entity.field_70170_p.field_72995_K) {
/* 561 */       IEntityStats entityStatsProps = EntityStatsCapability.get(entity);
/* 563 */       if (entityStatsProps.getInvulnerableTime() > 0) {
/* 564 */         event.setCanceled(true);
/*     */         return;
/*     */       } 
/* 569 */       IAbilityData ablProps = AbilityDataCapability.get(entity);
/* 571 */       if (ablProps == null)
/*     */         return; 
/* 580 */       if (event.getSource() == ModDamageSource.DEVILS_CURSE)
/*     */         return; 
/* 585 */       ModDamageSource punchSource = null;
/* 586 */       if (sourceOwner instanceof PlayerEntity) {
/* 587 */         PlayerEntity playerOwner = (PlayerEntity)sourceOwner;
/* 589 */         Predicate<IAbility> hitAbilityCheck = a -> (a instanceof IHitAbility && ((IHitAbility)a).isActive(playerOwner));
/* 591 */         for (IAbility ability : AbilityDataCapability.get(sourceOwner).getEquippedAbilities(hitAbilityCheck))
/* 592 */           punchSource = ((IHitAbility)ability).getDamageSource(playerOwner, punchSource); 
/*     */       } 
/* 596 */       if (entity instanceof PlayerEntity)
/* 597 */         for (IAbility ability : ablProps.getEquippedAndPassiveAbilities()) {
/* 599 */           if (ability instanceof IOnDamageTakenAbility && ability.canUse(entity).isSuccess()) {
/* 600 */             boolean result = ((IOnDamageTakenAbility)ability).isDamageTaken(entity, (punchSource == null) ? damageSource : (DamageSource)punchSource, event.getAmount());
/* 602 */             if (!result) {
/* 603 */               event.setCanceled(true);
/*     */               break;
/*     */             } 
/*     */           } 
/* 608 */           if (ability instanceof IFallDamageBlockingAbility && damageSource == DamageSource.field_76379_h && ability.canUse(entity).isSuccess()) {
/* 609 */             boolean blockFallDamage = !((IFallDamageBlockingAbility)ability).hasFallDamage();
/* 610 */             if (blockFallDamage) {
/* 611 */               entity.field_70143_R = 0.0F;
/* 612 */               ((IFallDamageBlockingAbility)ability).resetFallDamage(entity);
/* 613 */               event.setCanceled(true);
/*     */               break;
/*     */             } 
/*     */           } 
/*     */         }  
/* 622 */       if (event.getSource().func_76346_g() instanceof PlayerEntity && (
/* 623 */         event.getSource().func_76355_l().equals("player") || event.getSource().func_76355_l().equals("mob")) && event.getAmount() > 0.0F) {
/* 624 */         PlayerEntity attacker = (PlayerEntity)event.getSource().func_76346_g();
/* 626 */         ablProps = AbilityDataCapability.get((LivingEntity)attacker);
/* 628 */         if (ablProps == null)
/*     */           return; 
/* 632 */         for (IAbility ability : ablProps.getEquippedAbilities()) {
/* 633 */           if (ability == null)
/*     */             continue; 
/*     */           try {
/* 638 */             if (ability instanceof IChangeDamageSourceAbility) {
/* 639 */               IChangeDamageSourceAbility abl = (IChangeDamageSourceAbility)ability;
/* 640 */               if (abl.isSourceChangeEnabled()) {
/* 641 */                 boolean sameGroup = ModEntityPredicates.getFriendlyFactions((LivingEntity)attacker).test(entity);
/* 642 */                 if (sameGroup)
/*     */                   return; 
/* 646 */                 double strength = attacker.func_110148_a(Attributes.field_233823_f_).func_111126_e();
/* 647 */                 if (strength == 0.0D)
/*     */                   return; 
/* 651 */                 float damage = (float)((double)abl.damageToEntityWithSource(attacker, entity) * (double)event.getAmount() / strength);
/* 652 */                 DamageSource source = abl.getSourceToUse(attacker);
/* 653 */                 boolean damaged = true;
/* 659 */                 if (entity.field_70172_ad == 0 || abl.cancelsOriginalDamage()) {
/* 660 */                   damaged = entity.func_70097_a(source, damage);
/* 661 */                   entity.field_70737_aN = entity.field_70172_ad = 0;
/*     */                 } 
/* 664 */                 if (!damaged || abl.cancelsOriginalDamage())
/* 665 */                   event.setCanceled(true); 
/*     */               } 
/*     */             } 
/* 670 */           } catch (Exception e) {
/* 671 */             e.printStackTrace();
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onEntityAttackEvent(WyLivingDamageEvent event) {
/* 681 */     if (event.getEntityLiving() == null)
/*     */       return; 
/* 685 */     LivingEntity entity = event.getEntityLiving();
/* 686 */     DamageSource source = event.getSource();
/* 688 */     if (entity.field_70170_p.field_72995_K)
/*     */       return; 
/* 692 */     if (entity instanceof PlayerEntity) {
/* 693 */       boolean isFlying = ((PlayerEntity)entity).field_71075_bZ.field_75100_b;
/* 694 */       if (isFlying && source instanceof ModDamageSource && ((ModDamageSource)source).hasType(SourceType.BULLET))
/* 695 */         AbilityHelper.setDeltaMovement((Entity)entity, Vector3d.field_186680_a); 
/*     */     } 
/* 700 */     float damageTaken = handleDamageTakenComponents(entity, source, event.getAmount(), DamageTakenComponent.DamageState.DAMAGE);
/* 702 */     event.setAmount(damageTaken);
/* 704 */     if (event.getAmount() <= 0.0F)
/* 705 */       event.setCanceled(true); 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onPlayarLogsOut(PlayerEvent.PlayerLoggedOutEvent event) {
/* 711 */     if ((event.getPlayer()).field_70170_p.field_72995_K)
/*     */       return; 
/* 715 */     PlayerEntity player = event.getPlayer();
/* 717 */     IAbilityData props = AbilityDataCapability.get((LivingEntity)player);
/* 719 */     if (props == null)
/*     */       return; 
/* 723 */     for (IAbility ability : props.getEquippedAbilities()) {
/* 724 */       if (ability == null);
/*     */     } 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onPotionEvent(PotionEvent.PotionApplicableEvent event) {
/* 744 */     if (!(event.getEntityLiving() instanceof PlayerEntity))
/*     */       return; 
/* 748 */     PlayerEntity player = (PlayerEntity)event.getEntityLiving();
/* 750 */     IAbilityData props = AbilityDataCapability.get((LivingEntity)player);
/* 752 */     if (props == null)
/*     */       return; 
/* 756 */     for (IAbility ability : props.getEquippedAndPassiveAbilities()) {
/*     */       try {
/* 758 */         if (ability instanceof PotionPassiveAbility) {
/* 759 */           boolean applied = ((PotionPassiveAbility)ability).check(player, event.getPotionEffect());
/* 760 */           if (applied) {
/* 761 */             event.setResult(Event.Result.ALLOW);
/*     */             continue;
/*     */           } 
/* 764 */           event.setResult(Event.Result.DENY);
/*     */         } 
/* 768 */       } catch (Exception e) {
/* 769 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onEntityStoppedUsingBow(LivingEntityUseItemEvent.Stop event) {
/* 776 */     if (ItemsHelper.isBow(event.getItem())) {
/* 777 */       IAbilityData props = AbilityDataCapability.get(event.getEntityLiving());
/* 779 */       for (IAbility abl : props.getEquippedAbilities()) {
/* 780 */         Optional<BowTriggerComponent> opt = abl.getComponent(ModAbilityKeys.BOW_TRIGGER);
/* 781 */         if (opt.isPresent() && opt.get().tryShoot(event.getEntityLiving()) && 
/* 782 */           !event.isCanceled())
/* 783 */           event.setCanceled(true); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onItemTossed(ItemTossEvent event) {
/* 810 */     ItemStack stack = event.getEntityItem().func_92059_d();
/* 811 */     if (stack != null && !stack.func_190926_b() && stack.func_77942_o() && stack.func_77978_p().func_74767_n("spawnedByAbility"))
/* 812 */       event.setCanceled(true); 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onEntityClick(PlayerInteractEvent.EntityInteract event) {
/* 818 */     if (event.getWorld().func_201670_d())
/*     */       return; 
/* 822 */     if (event.getHand() == Hand.OFF_HAND)
/*     */       return; 
/* 826 */     if (event.getTarget() instanceof LivingEntity) {
/* 827 */       if (event.getTarget() instanceof PlayerEntity) {
/* 828 */         boolean bool = CombatModeEvents.Common.tryLeashTarget(event.getPlayer(), (PlayerEntity)event.getTarget());
/* 829 */         if (bool) {
/* 830 */           event.setCanceled(true);
/*     */           return;
/*     */         } 
/*     */       } 
/* 835 */       boolean flag = CombatModeEvents.Common.tryPickupTarget(event.getPlayer(), (LivingEntity)event.getTarget());
/* 836 */       if (flag) {
/* 837 */         event.setCanceled(true);
/*     */         return;
/*     */       } 
/*     */     } 
/* 842 */     if (event.getTarget() instanceof PlayerEntity)
/* 843 */       startRidingZoan(event.getPlayer(), (PlayerEntity)event.getTarget()); 
/*     */   }
/*     */   
/*     */   public static void startRidingZoan(PlayerEntity player, PlayerEntity mount) {
/* 848 */     IAbilityData abilityProps = AbilityDataCapability.get((LivingEntity)mount);
/* 850 */     if (abilityProps == null)
/*     */       return; 
/* 854 */     boolean hasRideable = (abilityProps.getPassiveAbilities(RideableAbility.class::isInstance).stream().filter(abl -> abl.canUse((LivingEntity)mount).isSuccess()).count() > 0L);
/* 855 */     if (hasRideable) {
/* 856 */       player.func_184220_m((Entity)mount);
/* 857 */       ((ServerWorld)player.field_70170_p).func_72863_F().func_217216_a((Entity)player, new SMountEntityPacket((Entity)player, (Entity)mount));
/* 858 */       ((ServerWorld)player.field_70170_p).func_72863_F().func_217216_a((Entity)player, new SSetPassengersPacket((Entity)mount));
/*     */     } 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onItemUsed(LivingEntityUseItemEvent.Finish event) {
/* 864 */     LivingEntity entity = event.getEntityLiving();
/* 866 */     IAbilityData abilityProps = AbilityDataCapability.get(entity);
/* 868 */     if (abilityProps == null)
/*     */       return; 
/* 872 */     ItemStack itemStack = event.getItem();
/* 874 */     if (itemStack.func_222117_E()) {
/* 875 */       Food food = itemStack.func_77973_b().func_219967_s();
/* 877 */       int nutrition = food.func_221466_a();
/* 879 */       float saturationModifier = food.func_221469_b();
/* 881 */       for (IAbility abl : abilityProps.getEquippedAndPassiveAbilities())
/* 882 */         abl.getComponent(ModAbilityKeys.CONSUMPTION).ifPresent(component -> 
/* 883 */             component.tryConsumption(entity, nutrition, saturationModifier)); 
/*     */     } 
/*     */   }
/*     */   
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   @SubscribeEvent
/*     */   public static void onMouseClicked(InputEvent.ClickInputEvent event) {
/* 892 */     if (event.getHand() == Hand.MAIN_HAND) {
/* 893 */       Minecraft mc = Minecraft.func_71410_x();
/* 895 */       ClientPlayerEntity player = mc.field_71439_g;
/* 897 */       IAbilityData abilityProps = AbilityDataCapability.get((LivingEntity)player);
/* 899 */       if (abilityProps == null)
/*     */         return; 
/* 903 */       if (event.shouldSwingHand() && event.isAttack() && !player.func_184838_M() && (double)player.func_184825_o(0.0F) >= 1.0D)
/* 904 */         for (IAbility abl : abilityProps.getEquippedAndPassiveAbilities())
/* 905 */           abl.getComponent(ModAbilityKeys.SWING_TRIGGER).ifPresent(component -> 
/* 906 */               WyNetwork.sendToServer(new CSwingTriggerPacket((LivingEntity)player, abl)));  
/*     */     } 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onPlayerLeavesWorld(PlayerEvent.PlayerLoggedOutEvent event) {
/* 915 */     if (!(event.getEntity()).field_70170_p.field_72995_K) {
/* 916 */       IAbilityData props = AbilityDataCapability.get((LivingEntity)event.getPlayer());
/* 917 */       for (IAbility ability : props.getEquippedAbilities())
/* 918 */         AbilityHelper.emergencyStopAbility((LivingEntity)event.getPlayer(), ability); 
/*     */     } 
/*     */   }
/*     */   
/*     */   @SubscribeEvent
/*     */   public static void onChangeDimension(EntityTravelToDimensionEvent event) {
/* 925 */     if (event.getEntity() instanceof LivingEntity) {
/* 926 */       LivingEntity entity = (LivingEntity)event.getEntity();
/* 927 */       IAbilityData props = AbilityDataCapability.get(entity);
/* 932 */       for (IAbility abl : props.getEquippedAbilities())
/* 933 */         AbilityHelper.emergencyStopAbility(entity, abl); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static float handleDamageTakenComponents(LivingEntity entity, DamageSource source, float amount, DamageTakenComponent.DamageState state) {
/* 939 */     IAbilityData props = (IAbilityData)AbilityDataCapability.getLazy(entity).orElse(null);
/* 941 */     if (props == null)
/* 942 */       return amount; 
/* 945 */     Set<IAbility> abilities = props.getEquippedAndPassiveAbilities(core -> core.hasComponent(ModAbilityKeys.DAMAGE_TAKEN));
/* 947 */     for (IAbility ability : abilities) {
/* 949 */       boolean isOutOfBodyDamage = (ability instanceof xyz.pixelatedw.mineminenomi.api.abilities.OutOfBodyAbility && source.equals(ModDamageSource.OUT_OF_BODY));
/* 951 */       if (isOutOfBodyDamage)
/* 952 */         return amount; 
/* 955 */       DamageTakenComponent damageTakenComponent = ability.<DamageTakenComponent>getComponent(ModAbilityKeys.DAMAGE_TAKEN).get();
/* 957 */       amount = damageTakenComponent.checkDamageTaken(entity, source, amount, state);
/*     */     } 
/* 960 */     return amount;
/*     */   }
/*     */   
/*     */   public static void handleSleeping(PlayerEntity player) {
/* 964 */     if (!WyHelper.isInCombat((LivingEntity)player) && player.func_70608_bn()) {
/* 965 */       IHakiData hakiData = HakiDataCapability.get((LivingEntity)player);
/* 966 */       int restoreAmount = (int)((double)(hakiData.getMaxHakiExp() * 140.0F) / 100.0D);
/* 967 */       hakiData.setHakiOveruse(hakiData.getHakiOveruse() - restoreAmount);
/*     */     } 
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */