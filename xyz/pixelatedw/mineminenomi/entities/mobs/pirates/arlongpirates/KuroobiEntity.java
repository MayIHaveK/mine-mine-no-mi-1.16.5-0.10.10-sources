/*     */ package xyz.pixelatedw.mineminenomi.entities.mobs.pirates.arlongpirates;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MobEntity;
/*     */ import net.minecraft.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.entity.ai.attributes.AttributeModifierMap;
/*     */ import net.minecraft.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.entity.ai.controller.MovementController;
/*     */ import net.minecraft.entity.ai.goal.LookAtGoal;
/*     */ import net.minecraft.entity.ai.goal.LookRandomlyGoal;
/*     */ import net.minecraft.entity.ai.goal.NearestAttackableTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.OpenDoorGoal;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.pathfinding.GroundPathNavigator;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraftforge.common.ForgeMod;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.brawler.ChargedPunchAbility;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.brawler.HakaiHoAbility;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.brawler.SuplexAbility;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.fishmankarate.FishmanPassiveBonusesAbility;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.fishmankarate.KachiageHaisokuAbility;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.fishmankarate.SamehadaShoteiAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityUseResult;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AbilityComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AnimationComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.BonusOperation;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ChargeComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.DealDamageComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.GrabEntityComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.challenges.InProgressChallenge;
/*     */ import xyz.pixelatedw.mineminenomi.api.challenges.OPBossEntity;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ai.NPCPhase;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.revenge.DeadzoneRevengeCheck;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.revenge.PhysicalHitRevengeCheck;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.revenge.RevengeMeter;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.world.ExtendedWorldData;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.ai.controllers.HumanoidSwimMoveController;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.DashDodgeProjectilesGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.DashDodgeTargetGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.FactionHurtByTargetGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.ImprovedMeleeAttackGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.JumpOutOfHoleGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.SprintTowardsTargetGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.AlwaysActiveAbilityWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.TakedownKickWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.blackleg.AntiMannerKickCourseWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.blackleg.PartyTableKickCourseWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.brawler.ChargedPunchWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.brawler.HakaiHoWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.brawler.SpinningBrawlWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.brawler.SuplexWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.KachiageHaisokuWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.KarakusagawaraSeikenWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.SamehadaShoteiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.haki.BusoshokuHakiFullbodyHardeningWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.haki.BusoshokuHakiInternalDestructionWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.phases.SimplePhase;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAnimations;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAttributes;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEntities;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEntityPredicates;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModNPCGroups;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModValues;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ public class KuroobiEntity extends OPBossEntity<KuroobiEntity> {
/*  70 */   private static final UUID STANDARD_SUPLEX_COOLDOWN_UUID = UUID.fromString("91faa9f6-2082-4c39-acee-bd1468241742");
/*     */   
/*  71 */   private static final UUID HARD_SAMEHADA_COOLDOWN_UUID = UUID.fromString("de69810e-d16f-49d6-8951-240215fe6582");
/*     */   
/*  72 */   private static final UUID HARD_SAMEHADA_DAMAGE_UUID = UUID.fromString("56963b0c-5966-482e-b023-e439905e5146");
/*     */   
/*  73 */   private static final UUID HARD_CHARGED_PUNCH_CHARGING_UUID = UUID.fromString("4e9fd1ef-fce7-4ee5-b6c9-0b15142599b6");
/*     */   
/*     */   private RevengeMeter revengeMeter;
/*     */   
/*     */   private MovementController groundMovementController;
/*     */   
/*     */   private MovementController waterMovementController;
/*     */   
/*     */   private NPCPhase<KuroobiEntity> groundPhase;
/*     */   
/*     */   private NPCPhase<KuroobiEntity> waterPhase;
/*     */   
/*     */   public KuroobiEntity(EntityType type, World world) {
/*  84 */     super(type, world);
/*     */   }
/*     */   
/*     */   public KuroobiEntity(InProgressChallenge challenge) {
/*  88 */     super((EntityType)ModEntities.KUROOBI.get(), challenge);
/*     */   }
/*     */   
/*     */   public void initBoss() {
/*  93 */     this.revengeMeter = new RevengeMeter((LivingEntity)this, 100, 1);
/*  95 */     this.groundMovementController = new MovementController((MobEntity)this);
/*  96 */     this.waterMovementController = new HumanoidSwimMoveController((MobEntity)this);
/*  98 */     this.groundPhase = new SimplePhase<>("Ground Phase", this);
/*  99 */     this.waterPhase = new SimplePhase<>("Water Phase", this, this::startWaterPhaseEvent, this::stopWaterPhaseEvent);
/* 101 */     this.entityStats.setFaction(ModValues.PIRATE);
/* 102 */     this.entityStats.setRace(ModValues.FISHMAN);
/* 103 */     this.entityStats.setFightingStyle(ModValues.BRAWLER);
/* 105 */     ExtendedWorldData worldData = ExtendedWorldData.get();
/* 107 */     worldData.addTemporaryCrewMember(ModNPCGroups.ARLONG_PIRATES, (LivingEntity)this);
/* 109 */     func_110148_a((Attribute)ModAttributes.TOUGHNESS.get()).func_111128_a(2.0D);
/* 110 */     func_110148_a((Attribute)ModAttributes.STEP_HEIGHT.get()).func_111128_a(1.0D);
/* 113 */     getRevengeMeter().addCheck(new PhysicalHitRevengeCheck(2));
/* 114 */     getRevengeMeter().addCheck(new DeadzoneRevengeCheck(10));
/* 117 */     ((GroundPathNavigator)func_70661_as()).func_179688_b(true);
/* 119 */     this.field_70714_bg.func_75776_a(0, new OpenDoorGoal((MobEntity)this, true));
/* 120 */     this.field_70714_bg.func_75776_a(0, new JumpOutOfHoleGoal((MobEntity)this));
/* 121 */     this.field_70714_bg.func_75776_a(3, new LookAtGoal((MobEntity)this, PlayerEntity.class, 8.0F));
/* 122 */     this.field_70714_bg.func_75776_a(3, new LookRandomlyGoal((MobEntity)this));
/* 124 */     Predicate<Entity> factionScope = ModEntityPredicates.getEnemyFactions((LivingEntity)this).and(ModEntityPredicates.IS_ENTITY_HARMLESS.negate());
/* 125 */     Predicate<Entity> invisibleCheck = factionScope.and(ModEntityPredicates.IS_INVISIBLE.negate());
/* 127 */     this.field_70715_bh.func_75776_a(1, new FactionHurtByTargetGoal(this, factionScope, new Class<?>[0]));
/* 128 */     this.field_70715_bh.func_75776_a(2, new NearestAttackableTargetGoal((MobEntity)this, MobEntity.class, 10, true, true, invisibleCheck));
/* 129 */     this.field_70715_bh.func_75776_a(2, new NearestAttackableTargetGoal((MobEntity)this, PlayerEntity.class, 10, true, true, invisibleCheck));
/* 131 */     KachiageHaisokuWrapperGoal kachiageWrapper = new KachiageHaisokuWrapperGoal((MobEntity)this);
/* 132 */     kachiageWrapper.getAbility().addCanUseCheck((entity, ability) -> {
/* 133 */           ChargedPunchAbility abl = AbilityDataCapability.get(entity).<ChargedPunchAbility>getEquippedAbility(ChargedPunchAbility.INSTANCE);
/* 134 */           if (abl != null && abl.isCharging())
/* 135 */             return AbilityUseResult.fail(null); 
/* 137 */           return AbilityUseResult.success();
/*     */         });
/* 139 */     kachiageWrapper.getAbility().getComponent(ModAbilityKeys.DAMAGE).ifPresent(comp -> {
/* 140 */           if (this.waterPhase.isActive(this)) {
/* 141 */             LivingEntity lastHit = comp.getLastTarget();
/* 142 */             if (lastHit != null)
/* 143 */               AbilityHelper.setDeltaMovement((Entity)lastHit, (func_213322_ci()).field_72450_a, -2.0D, (func_213322_ci()).field_72449_c); 
/*     */           } 
/*     */         });
/* 148 */     ChargedPunchWrapperGoal chargedPunchWrapper = new ChargedPunchWrapperGoal((MobEntity)this);
/* 149 */     ((ChargedPunchAbility)chargedPunchWrapper.getAbility()).addCanUseCheck((entity, ability) -> {
/* 150 */           KachiageHaisokuAbility kachiage = AbilityDataCapability.get(entity).<KachiageHaisokuAbility>getEquippedAbility(KachiageHaisokuAbility.INSTANCE);
/* 151 */           SamehadaShoteiAbility samehada = AbilityDataCapability.get(entity).<SamehadaShoteiAbility>getEquippedAbility(SamehadaShoteiAbility.INSTANCE);
/* 152 */           if (kachiage != null && kachiage.isContinuous())
/* 153 */             return AbilityUseResult.fail(null); 
/* 155 */           if (samehada != null && samehada.isContinuous())
/* 156 */             return AbilityUseResult.fail(null); 
/* 158 */           return AbilityUseResult.success();
/*     */         });
/* 161 */     SamehadaShoteiWrapperGoal samehadaWrapper = new SamehadaShoteiWrapperGoal((MobEntity)this);
/* 163 */     KarakusagawaraSeikenWrapperGoal karakusagawaraWrapper = new KarakusagawaraSeikenWrapperGoal((MobEntity)this);
/* 164 */     karakusagawaraWrapper.getAbility().getComponent(ModAbilityKeys.COOLDOWN).ifPresent(comp -> 
/* 165 */         comp.startCooldown((LivingEntity)this, 100.0F));
/* 168 */     SuplexWrapperGoal suplexWrapper = new SuplexWrapperGoal((MobEntity)this);
/* 169 */     ((SuplexAbility)suplexWrapper.getAbility()).addCanUseCheck((entity, ability) -> {
/* 170 */           SamehadaShoteiAbility abl = AbilityDataCapability.get(entity).<SamehadaShoteiAbility>getEquippedAbility(SamehadaShoteiAbility.INSTANCE);
/* 171 */           if (abl != null && abl.isContinuous())
/* 172 */             return AbilityUseResult.fail(null); 
/* 174 */           return AbilityUseResult.success();
/*     */         });
/* 176 */     ((SuplexAbility)suplexWrapper.getAbility()).getComponent(ModAbilityKeys.CHARGE).ifPresent(comp -> 
/* 177 */         comp.addTickEvent(90, (entity, ability) -> {
/* 178 */             if (!this.waterPhase.isActive(this) || comp.getChargePercentage() < 0.8F)
/*     */               return; 
/* 182 */             LivingEntity target = ((SuplexAbility)suplexWrapper.getAbility()).getComponent(ModAbilityKeys.GRAB).flatMap(grabComp -> Optional.ofNullable(grabComp.getGrabbedEntity())).orElse(null);
/* 183 */             if (target != null)
/* 184 */               AbilityHelper.setDeltaMovement((Entity)this, func_213322_ci().func_72441_c(0.0D, -1.3D, 0.0D)); 
/*     */           }));
/* 191 */     this.field_70714_bg.func_75776_a(0, new AlwaysActiveAbilityWrapperGoal<>((MobEntity)this, FishmanPassiveBonusesAbility.INSTANCE));
/* 192 */     this.field_70714_bg.func_75776_a(1, new ImprovedMeleeAttackGoal(this, 1.0D, true));
/* 194 */     this.groundPhase.addGoal(1, new SprintTowardsTargetGoal((MobEntity)this));
/* 195 */     this.groundPhase.addGoal(3, new TakedownKickWrapperGoal((MobEntity)this));
/* 196 */     this.groundPhase.addGoal(3, suplexWrapper);
/* 197 */     this.groundPhase.addGoal(4, samehadaWrapper);
/* 198 */     this.groundPhase.addGoal(4, chargedPunchWrapper);
/* 199 */     this.groundPhase.addGoal(4, kachiageWrapper);
/* 200 */     this.groundPhase.addGoal(5, karakusagawaraWrapper);
/* 202 */     this.waterPhase.addGoal(0, new DashDodgeTargetGoal((MobEntity)this, 120.0F, 5.0F));
/* 203 */     this.waterPhase.addGoal(0, new DashDodgeProjectilesGoal((MobEntity)this, 100.0F, 2.25F));
/* 204 */     this.waterPhase.addGoal(3, suplexWrapper);
/* 205 */     this.waterPhase.addGoal(4, chargedPunchWrapper);
/* 206 */     this.waterPhase.addGoal(4, kachiageWrapper);
/* 207 */     this.waterPhase.addGoal(5, karakusagawaraWrapper);
/* 209 */     getPhaseManager().setPhase(this.groundPhase);
/* 211 */     if (getChallengeInfo().isDifficultyStandard()) {
/* 212 */       this.entityStats.setDoriki(2000.0D);
/* 213 */       func_110148_a((Attribute)ModAttributes.GCD.get()).func_111128_a(40.0D);
/* 214 */       func_110148_a((Attribute)ModAttributes.PUNCH_DAMAGE.get()).func_111128_a(2.0D);
/* 215 */       func_110148_a((Attribute)ForgeMod.SWIM_SPEED.get()).func_111128_a(3.0D);
/* 216 */       func_110148_a((Attribute)ModAttributes.FAUX_PROTECTION.get()).func_111128_a(4.0D);
/* 218 */       getRevengeMeter().addCheck(new DeadzoneRevengeCheck(5));
/* 220 */       karakusagawaraWrapper.getAbility().addCanUseCheck((entity, ability) -> {
/* 221 */             if ((double)entity.func_110143_aJ() <= WyHelper.percentage(30.0D, (double)entity.func_110138_aP()))
/* 222 */               return AbilityUseResult.success(); 
/* 224 */             return AbilityUseResult.fail(null);
/*     */           });
/* 227 */       ((SuplexAbility)suplexWrapper.getAbility()).getComponent(ModAbilityKeys.COOLDOWN).ifPresent(comp -> 
/* 228 */           comp.getBonusManager().addBonus(STANDARD_SUPLEX_COOLDOWN_UUID, "Standard Suplex Cooldown Bonus", BonusOperation.ADD, 40.0F));
/*     */     } else {
/* 232 */       this.entityStats.setDoriki(10000.0D);
/* 233 */       this.hakiCapability.setBusoshokuHakiExp(100.0F);
/* 234 */       this.hakiCapability.setKenbunshokuHakiExp(100.0F);
/* 235 */       func_110148_a((Attribute)ModAttributes.GCD.get()).func_111128_a(20.0D);
/* 236 */       func_110148_a((Attribute)ModAttributes.PUNCH_DAMAGE.get()).func_111128_a(5.0D);
/* 237 */       func_110148_a(Attributes.field_233823_f_).func_111128_a(5.0D);
/* 238 */       func_110148_a((Attribute)ModAttributes.TOUGHNESS.get()).func_111128_a(7.0D);
/* 239 */       func_110148_a(Attributes.field_233818_a_).func_111128_a(350.0D);
/* 240 */       func_110148_a(Attributes.field_233826_i_).func_111128_a(20.0D);
/* 241 */       func_110148_a(Attributes.field_233827_j_).func_111128_a(8.0D);
/* 242 */       func_110148_a((Attribute)ForgeMod.SWIM_SPEED.get()).func_111128_a(5.0D);
/* 243 */       func_110148_a((Attribute)ModAttributes.FAUX_PROTECTION.get()).func_111128_a(16.0D);
/* 245 */       getRevengeMeter().addCheck(new DeadzoneRevengeCheck(10));
/* 247 */       samehadaWrapper.getAbility().getComponent(ModAbilityKeys.COOLDOWN).ifPresent(comp -> 
/* 248 */           comp.getBonusManager().addBonus(HARD_SAMEHADA_COOLDOWN_UUID, "Hard Samehada Cooldown Bonus", BonusOperation.MUL, 0.75F));
/* 251 */       samehadaWrapper.getAbility().getComponent(ModAbilityKeys.DAMAGE).ifPresent(comp -> 
/* 252 */           comp.getBonusManager().addBonus(HARD_SAMEHADA_DAMAGE_UUID, "Hard Samehada Damage Bonus", BonusOperation.MUL, 2.0F));
/* 255 */       ((ChargedPunchAbility)chargedPunchWrapper.getAbility()).getComponent(ModAbilityKeys.CHARGE).ifPresent(comp -> 
/* 256 */           comp.getMaxChargeBonusManager().addBonus(HARD_CHARGED_PUNCH_CHARGING_UUID, "Hard Charged Punch Charging Bonus", BonusOperation.MUL, 0.5F));
/* 259 */       HakaiHoWrapperGoal hakaiHoWrapper = new HakaiHoWrapperGoal((MobEntity)this);
/* 260 */       ((HakaiHoAbility)hakaiHoWrapper.getAbility()).getComponent(ModAbilityKeys.COOLDOWN).ifPresent(comp -> 
/* 261 */           comp.startCooldown((LivingEntity)this, 100.0F));
/* 263 */       ((HakaiHoAbility)hakaiHoWrapper.getAbility()).getComponent(ModAbilityKeys.DAMAGE).ifPresent(comp -> {
/* 264 */             if (this.waterPhase.isActive(this)) {
/* 265 */               LivingEntity lastHit = comp.getLastTarget();
/* 266 */               if (lastHit != null)
/* 267 */                 AbilityHelper.setDeltaMovement((Entity)lastHit, (func_213322_ci()).field_72450_a, -2.0D, (func_213322_ci()).field_72449_c); 
/*     */             } 
/*     */           });
/* 272 */       AntiMannerKickCourseWrapperGoal antiMannerWrapper = new AntiMannerKickCourseWrapperGoal((MobEntity)this);
/* 273 */       AnimationComponent antiMannerAnimationComp = new AnimationComponent(antiMannerWrapper.getAbility());
/* 274 */       antiMannerWrapper.getAbility().addComponents(antiMannerAnimationComp);
/* 275 */       antiMannerWrapper.getAbility().getComponent(ModAbilityKeys.COOLDOWN).ifPresent(comp -> 
/* 276 */           comp.startCooldown((LivingEntity)this, 120.0F));
/* 278 */       antiMannerWrapper.getAbility().getComponent(ModAbilityKeys.DAMAGE).ifPresent(comp -> {
/* 279 */             if (this.waterPhase.isActive(this)) {
/* 280 */               LivingEntity lastHit = comp.getLastTarget();
/* 281 */               if (lastHit != null) {
/* 282 */                 antiMannerAnimationComp.start((LivingEntity)this, ModAnimations.TAKEDOWN_KICK, 7);
/* 283 */                 AbilityHelper.setDeltaMovement((Entity)lastHit, (func_213322_ci()).field_72450_a, -2.0D, (func_213322_ci()).field_72449_c);
/*     */               } 
/*     */             } 
/*     */           });
/* 289 */       this.field_70714_bg.func_75776_a(0, new BusoshokuHakiInternalDestructionWrapperGoal((MobEntity)this));
/* 290 */       this.field_70714_bg.func_75776_a(0, new BusoshokuHakiFullbodyHardeningWrapperGoal((MobEntity)this));
/* 292 */       this.groundPhase.addGoal(3, new PartyTableKickCourseWrapperGoal((MobEntity)this));
/* 293 */       this.groundPhase.addGoal(3, antiMannerWrapper);
/* 294 */       this.groundPhase.addGoal(3, hakaiHoWrapper);
/* 295 */       this.groundPhase.addGoal(3, new SpinningBrawlWrapperGoal((MobEntity)this));
/* 297 */       this.waterPhase.addGoal(3, antiMannerWrapper);
/* 298 */       this.waterPhase.addGoal(3, hakaiHoWrapper);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static AttributeModifierMap.MutableAttribute createAttributes() {
/* 303 */     return OPEntity.createAttributes()
/* 304 */       .func_233815_a_(Attributes.field_233819_b_, 60.0D)
/* 305 */       .func_233815_a_(Attributes.field_233821_d_, 0.28999999165534973D)
/* 306 */       .func_233815_a_(Attributes.field_233823_f_, 3.0D)
/* 307 */       .func_233815_a_(Attributes.field_233818_a_, 250.0D)
/* 308 */       .func_233815_a_(Attributes.field_233820_c_, 0.2D);
/*     */   }
/*     */   
/*     */   public void func_70071_h_() {
/* 313 */     super.func_70071_h_();
/* 314 */     if (!this.field_70170_p.field_72995_K && func_70089_S()) {
/* 315 */       getRevengeMeter().tick();
/* 317 */       if (func_70090_H()) {
/* 318 */         getPhaseManager().setPhase(this.waterPhase);
/*     */       } else {
/* 321 */         getPhaseManager().setPhase(this.groundPhase);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void startWaterPhaseEvent(KuroobiEntity entity) {
/* 327 */     this.field_70765_h = this.waterMovementController;
/*     */   }
/*     */   
/*     */   private void stopWaterPhaseEvent(KuroobiEntity entity) {
/* 331 */     this.field_70765_h = this.groundMovementController;
/*     */   }
/*     */   
/*     */   public RevengeMeter getRevengeMeter() {
/* 336 */     return this.revengeMeter;
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */