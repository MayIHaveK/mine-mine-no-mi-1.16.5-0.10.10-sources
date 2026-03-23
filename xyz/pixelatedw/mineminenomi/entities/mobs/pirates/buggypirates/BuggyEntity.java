/*     */ package xyz.pixelatedw.mineminenomi.entities.mobs.pirates.buggypirates;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntitySize;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MobEntity;
/*     */ import net.minecraft.entity.Pose;
/*     */ import net.minecraft.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.entity.ai.attributes.AttributeModifierMap;
/*     */ import net.minecraft.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.inventory.EquipmentSlotType;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.nbt.CompoundNBT;
/*     */ import net.minecraft.nbt.INBT;
/*     */ import net.minecraft.nbt.ListNBT;
/*     */ import net.minecraft.potion.Effect;
/*     */ import net.minecraft.util.IItemProvider;
/*     */ import net.minecraft.util.math.vector.Vector3d;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraftforge.api.distmarker.Dist;
/*     */ import net.minecraftforge.api.distmarker.OnlyIn;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.SlashDamageImmunityAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityUseResult;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.BonusOperation;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ProjectileComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.challenges.InProgressChallenge;
/*     */ import xyz.pixelatedw.mineminenomi.api.challenges.OPBossEntity;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.GoalUtil;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ai.NPCPhase;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.revenge.DeadzoneRevengeCheck;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.revenge.RevengeMeter;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.revenge.TargetFlyStallingRevengeCheck;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.revenge.TargetRunningAwayRevengeCheck;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.MobsHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.TargetHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.util.TargetsPredicate;
/*     */ import xyz.pixelatedw.mineminenomi.data.world.ExtendedWorldData;
/*     */ import xyz.pixelatedw.mineminenomi.entities.BombEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.ClimbOutOfHoleGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.DashDodgeProjectilesGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.DashDodgeTargetGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.ImprovedMeleeAttackGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.AlwaysActiveAbilityWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.BombThrowWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.bara.BaraBaraCarWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.bara.BaraBaraFestivalWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.bara.BaraBaraHoWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.bara.BaraSplitWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.haki.BusoshokuHakiFullbodyHardeningWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.haki.BusoshokuHakiInternalDestructionWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.haki.KenbunshokuHakiFutureSightWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.buggy.BuggyDashGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.buggy.BuggyPhaseSwitcherGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.buggy.BuggyRunningGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.phases.SimplePhase;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAbilities;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModArmors;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAttributes;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEntities;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModNPCGroups;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModValues;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ public class BuggyEntity extends OPBossEntity<BuggyEntity> {
/*     */   private static final byte BARA_RESET_EVENT = 100;
/*     */   
/*     */   private static final byte BARA_HO_EVENT = 101;
/*     */   
/*     */   private static final byte BARA_SPLIT_EVENT = 102;
/*     */   
/*     */   private static final byte BARA_FESTIVAL_EVENT = 103;
/*     */   
/*     */   private static final byte BARA_CAR_START_EVENT = 104;
/*     */   
/*     */   private static final byte BARA_CAR_END_EVENT = 105;
/*     */   
/*     */   private static final byte FIREWORKS_EVENT = 110;
/*     */   
/*  75 */   private static final CompoundNBT FIREWORKS_TAG = createFireworksTag();
/*     */   
/*  76 */   private static final UUID BARA_CAR_COOLDOWN_UUID = UUID.fromString("1d375261-e119-484c-8df3-c92da926cd6c");
/*     */   
/*  78 */   public int clientCarState = 0;
/*     */   
/*  79 */   public int clientState = 0;
/*     */   
/*  80 */   private int clientTick = 0;
/*     */   
/*  81 */   private boolean tickClient = false;
/*     */   
/*  83 */   private NPCPhase<BuggyEntity> normalPhase = new SimplePhase<>("Normal Phase", this);
/*     */   
/*  84 */   private NPCPhase<BuggyEntity> carPhase = new SimplePhase<>("Car Phase", this);
/*     */   
/*  86 */   private final RevengeMeter kitingMeter = new RevengeMeter((LivingEntity)this, 100, 0);
/*     */   
/*     */   private BaraBaraFestivalWrapperGoal baraFestivalWrapper;
/*     */   
/*     */   private BaraBaraCarWrapperGoal baraCarWrapper;
/*     */   
/*  91 */   private boolean splitBombs = false;
/*     */   
/*     */   public BuggyEntity(EntityType type, World world) {
/*  94 */     super(type, world);
/*     */   }
/*     */   
/*     */   public BuggyEntity(InProgressChallenge challenge) {
/*  98 */     super((EntityType)ModEntities.BUGGY.get(), challenge);
/*     */   }
/*     */   
/*     */   public void initBoss() {
/* 103 */     ItemStack capeStack = new ItemStack((IItemProvider)ModArmors.PIRATE_CAPTAIN_CAPE.get());
/* 104 */     capeStack.func_190925_c("display").func_74768_a("color", 16146690);
/* 106 */     ItemStack bicorneStack = ((Item)ModArmors.BICORNE.get()).func_190903_i();
/* 107 */     bicorneStack.func_190925_c("display").func_74768_a("color", 13459968);
/* 109 */     func_184201_a(EquipmentSlotType.HEAD, bicorneStack);
/* 110 */     func_184201_a(EquipmentSlotType.CHEST, capeStack);
/*     */   }
/*     */   
/*     */   public void initStats() {
/* 115 */     ExtendedWorldData worldData = ExtendedWorldData.get();
/* 117 */     this.entityStats.setFaction(ModValues.PIRATE);
/* 118 */     this.entityStats.setRace(ModValues.HUMAN);
/* 119 */     this.devilFruitData.setDevilFruit(ModAbilities.BARA_BARA_NO_MI);
/* 121 */     worldData.addTemporaryCrewMember(ModNPCGroups.BUGGY_PIRATES, (LivingEntity)this);
/* 123 */     func_110148_a((Attribute)ModAttributes.TOUGHNESS.get()).func_111128_a(2.0D);
/* 125 */     if (getChallengeInfo().isDifficultyStandard()) {
/* 126 */       this.entityStats.setDoriki(2000.0D);
/* 127 */       func_110148_a((Attribute)ModAttributes.GCD.get()).func_111128_a(40.0D);
/* 128 */       func_110148_a((Attribute)ModAttributes.PUNCH_DAMAGE.get()).func_111128_a(4.0D);
/* 129 */       func_110148_a((Attribute)ModAttributes.FAUX_PROTECTION.get()).func_111128_a(4.0D);
/*     */     } else {
/* 132 */       this.entityStats.setDoriki(10000.0D);
/* 133 */       this.hakiCapability.setBusoshokuHakiExp(100.0F);
/* 134 */       this.hakiCapability.setKenbunshokuHakiExp(100.0F);
/* 135 */       func_110148_a((Attribute)ModAttributes.GCD.get()).func_111128_a(20.0D);
/* 136 */       func_110148_a((Attribute)ModAttributes.TOUGHNESS.get()).func_111128_a(4.0D);
/* 137 */       func_110148_a((Attribute)ModAttributes.PUNCH_DAMAGE.get()).func_111128_a(4.0D);
/* 138 */       func_110148_a(Attributes.field_233818_a_).func_111128_a(300.0D);
/* 139 */       func_110148_a(Attributes.field_233826_i_).func_111128_a(10.0D);
/* 140 */       func_110148_a(Attributes.field_233827_j_).func_111128_a(8.0D);
/* 141 */       func_110148_a((Attribute)ModAttributes.FAUX_PROTECTION.get()).func_111128_a(16.0D);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void initGoals() {
/* 148 */     MobsHelper.addBasicNPCGoals(this);
/* 150 */     BaraBaraHoWrapperGoal baraHoWrapper = new BaraBaraHoWrapperGoal((MobEntity)this);
/* 151 */     baraHoWrapper.getAbility().getComponent(ModAbilityKeys.COOLDOWN).ifPresent(comp -> {
/* 152 */           comp.addStartEvent((e, a) -> {
/* 153 */                 this.field_70170_p.func_72960_a((Entity)this, (byte)101);
/* 154 */                 this.clientTick = 20;
/* 155 */                 this.tickClient = true;
/*     */               });
/* 158 */           comp.addTickEvent((e, a) -> {
/* 159 */                 if (this.tickClient && 
/* 160 */                   this.clientTick-- <= 0) {
/* 161 */                   this.field_70170_p.func_72960_a((Entity)this, (byte)100);
/* 162 */                   this.tickClient = false;
/*     */                 } 
/*     */               });
/*     */         });
/* 167 */     baraHoWrapper.getAbility().getComponent(ModAbilityKeys.PROJECTILE).ifPresent(comp -> 
/* 168 */         comp.addAfterShootEvent(100, e -> 
/* 169 */           this.field_70170_p.func_72960_a((Entity)this, (byte)100)));
/* 173 */     this.baraFestivalWrapper = new BaraBaraFestivalWrapperGoal((MobEntity)this);
/* 174 */     this.baraFestivalWrapper.getAbility().addTickEvent((e, a) -> {
/* 175 */           LivingEntity target = func_70638_az();
/* 176 */           if (target != null) {
/* 177 */             boolean hasRecentHit = (func_142015_aE() > 0 && this.field_70170_p.func_82737_E() - (long)func_142015_aE() > 100L);
/* 178 */             boolean hasEnemyNearby = GoalUtil.isWithinDistance((LivingEntity)this, target, 5.0D);
/* 179 */             if (hasRecentHit && hasEnemyNearby) {
/* 180 */               this.baraFestivalWrapper.getAbility().switchModeToShield((LivingEntity)this);
/*     */             } else {
/* 182 */               this.baraFestivalWrapper.getAbility().switchModeToAttack((LivingEntity)this);
/*     */             } 
/*     */           } 
/*     */         });
/* 186 */     this.baraFestivalWrapper.getAbility().getComponent(ModAbilityKeys.CONTINUOUS).ifPresent(comp -> {
/* 187 */           comp.addStartEvent((e, a) -> 
/* 188 */               this.field_70170_p.func_72960_a((Entity)this, (byte)103));
/* 191 */           comp.addEndEvent((e, a) -> 
/* 192 */               this.field_70170_p.func_72960_a((Entity)this, (byte)100));
/*     */         });
/* 196 */     BaraSplitWrapperGoal baraSplitWrapper = new BaraSplitWrapperGoal((MobEntity)this);
/* 197 */     baraSplitWrapper.getAbility().addCanUseCheck((e, a) -> {
/* 198 */           if (GoalUtil.isOutsideDistance((LivingEntity)this, func_70638_az(), 20.0D))
/* 199 */             return AbilityUseResult.fail(null); 
/* 201 */           return AbilityUseResult.success();
/*     */         });
/* 203 */     baraSplitWrapper.getAbility().getComponent(ModAbilityKeys.CONTINUOUS).ifPresent(this::setBaraSplitLogic);
/* 205 */     BombThrowWrapperGoal bombThrowWrapper = new BombThrowWrapperGoal((MobEntity)this);
/* 206 */     bombThrowWrapper.getAbility().getComponent(ModAbilityKeys.COOLDOWN).ifPresent(comp -> 
/* 207 */         comp.getBonusManager().addBonus(BARA_CAR_COOLDOWN_UUID, "Bara Car Cooldown Bonus", BonusOperation.MUL, 0.5F));
/* 210 */     this.baraCarWrapper = new BaraBaraCarWrapperGoal((MobEntity)this);
/*     */     Predicate<LivingEntity> canDash = entity -> {
/* 213 */         if (this.baraCarWrapper.getAbility().isContinuous())
/* 214 */           return false; 
/* 217 */         if (baraSplitWrapper.getAbility().isContinuous())
/* 218 */           return false; 
/* 221 */         return true;
/*     */       };
/* 224 */     this.kitingMeter.addCheck(new TargetFlyStallingRevengeCheck(1));
/* 225 */     this.kitingMeter.addCheck(new TargetRunningAwayRevengeCheck(10, 10.0F));
/* 226 */     this.kitingMeter.addCheck(new DeadzoneRevengeCheck(5));
/* 228 */     this.field_70714_bg.func_75776_a(0, new ClimbOutOfHoleGoal((MobEntity)this));
/* 229 */     this.field_70714_bg.func_75776_a(0, new BuggyPhaseSwitcherGoal(this));
/* 230 */     this.field_70714_bg.func_75776_a(0, new AlwaysActiveAbilityWrapperGoal<>((MobEntity)this, SlashDamageImmunityAbility.BARA_INSTANCE));
/* 232 */     this.normalPhase.addGoal(0, new BuggyRunningGoal(this, 1.5D));
/* 233 */     this.normalPhase.addGoal(1, new ImprovedMeleeAttackGoal(this, 1.0D, true));
/* 234 */     this.normalPhase.addGoal(2, baraHoWrapper);
/* 235 */     this.normalPhase.addGoal(2, this.baraFestivalWrapper);
/* 236 */     this.normalPhase.addGoal(2, bombThrowWrapper);
/* 237 */     this.normalPhase.addGoal(3, baraSplitWrapper);
/* 239 */     this.carPhase.addGoal(0, new BuggyRunningGoal(this, 2.5D));
/* 242 */     this.carPhase.addGoal(2, bombThrowWrapper);
/* 245 */     getPhaseManager().setPhase(this.normalPhase);
/* 247 */     if (getChallengeInfo().isDifficultyStandard()) {
/* 248 */       this.normalPhase.addGoal(1, new DashDodgeTargetGoal((MobEntity)this, 500.0F, 2.0F).setCanUseTest(canDash));
/* 249 */       this.normalPhase.addGoal(1, new DashDodgeProjectilesGoal((MobEntity)this, 500.0F, 2.0F).setCanUseTest(canDash));
/* 251 */       this.carPhase.addGoal(0, new BuggyDashGoal(this, 2.5D, 10.0F));
/*     */     } else {
/* 253 */       this.field_70714_bg.func_75776_a(0, new KenbunshokuHakiFutureSightWrapperGoal((MobEntity)this));
/* 254 */       this.field_70714_bg.func_75776_a(0, new BusoshokuHakiInternalDestructionWrapperGoal((MobEntity)this));
/* 255 */       this.field_70714_bg.func_75776_a(0, new BusoshokuHakiFullbodyHardeningWrapperGoal((MobEntity)this));
/* 257 */       this.normalPhase.addGoal(1, new DashDodgeTargetGoal((MobEntity)this, 250.0F, 3.0F).setCanUseTest(canDash));
/* 258 */       this.normalPhase.addGoal(1, new DashDodgeProjectilesGoal((MobEntity)this, 250.0F, 3.0F).setCanUseTest(canDash));
/* 260 */       this.carPhase.addGoal(0, new BuggyDashGoal(this, 5.0D, 25.0F));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static AttributeModifierMap.MutableAttribute createAttributes() {
/* 265 */     return OPEntity.createAttributes()
/* 266 */       .func_233815_a_(Attributes.field_233819_b_, 30.0D)
/* 267 */       .func_233815_a_(Attributes.field_233821_d_, 0.30000001192092896D)
/* 268 */       .func_233815_a_(Attributes.field_233823_f_, 2.0D)
/* 269 */       .func_233815_a_(Attributes.field_233818_a_, 200.0D)
/* 270 */       .func_233815_a_(Attributes.field_233826_i_, 2.0D);
/*     */   }
/*     */   
/*     */   public EntitySize func_213305_a(Pose pose) {
/* 275 */     if (isCarPhaseActive() || this.clientCarState == 1)
/* 276 */       return EntitySize.func_220311_c(1.3F, 0.9F); 
/* 279 */     return super.func_213305_a(pose);
/*     */   }
/*     */   
/*     */   public void func_70071_h_() {
/* 284 */     this.field_70143_R = 0.0F;
/* 286 */     super.func_70071_h_();
/* 288 */     if (!this.field_70170_p.field_72995_K)
/* 289 */       this.kitingMeter.tick(); 
/* 292 */     if (isCarPhaseActive() || this.clientCarState == 1)
/* 293 */       func_213323_x_(); 
/*     */   }
/*     */   
/*     */   @OnlyIn(Dist.CLIENT)
/*     */   public void func_70103_a(byte id) {
/* 300 */     switch (id) {
/*     */       case 110:
/* 302 */         this.field_70170_p.func_92088_a(func_226277_ct_(), func_226278_cu_(), func_226281_cx_(), 0.0D, 0.0D, 0.0D, FIREWORKS_TAG);
/*     */         break;
/*     */       case 100:
/*     */       case 101:
/*     */       case 102:
/*     */       case 103:
/* 308 */         this.clientState = id - 100;
/*     */         break;
/*     */       case 104:
/* 311 */         this.clientState = 4;
/* 312 */         this.clientCarState = 1;
/*     */         break;
/*     */       case 105:
/* 315 */         this.clientState = 4;
/* 316 */         this.clientCarState = -1;
/*     */         break;
/*     */     } 
/* 319 */     super.func_70103_a(id);
/*     */   }
/*     */   
/*     */   private static CompoundNBT createFireworksTag() {
/* 323 */     CompoundNBT fireworkData = new CompoundNBT();
/* 324 */     ListNBT explosionList = new ListNBT();
/* 326 */     CompoundNBT explosion1Data = new CompoundNBT();
/* 327 */     explosion1Data.func_74768_a("Type", 1);
/* 328 */     explosion1Data.func_74757_a("Flicker", true);
/* 329 */     explosion1Data.func_74783_a("Colors", new int[] { 16351261, 11546150 });
/* 330 */     explosion1Data.func_74783_a("FadeColors", new int[] { 16701501, 16383998 });
/* 332 */     CompoundNBT explosion2Data = new CompoundNBT();
/* 333 */     explosion2Data.func_74768_a("Type", 4);
/* 334 */     explosion2Data.func_74757_a("Trail", true);
/* 335 */     explosion2Data.func_74783_a("Colors", new int[] { 16701501, 16383998 });
/* 337 */     explosionList.add(explosion1Data);
/* 338 */     explosionList.add(explosion2Data);
/* 339 */     fireworkData.func_218657_a("Explosions", (INBT)explosionList);
/* 340 */     return fireworkData;
/*     */   }
/*     */   
/*     */   public boolean shouldRun() {
/* 344 */     boolean isCarActive = getPhaseManager().isCurrentPhase(this.carPhase);
/* 345 */     if (isCarActive)
/* 346 */       return true; 
/* 349 */     boolean isFestivalActive = this.baraFestivalWrapper.getAbility().getComponent(ModAbilityKeys.CONTINUOUS).map(comp -> comp.isContinuous()).orElse(Boolean.valueOf(false));
/* 350 */     boolean isFestivalAttackMode = this.baraFestivalWrapper.getAbility().isAttackMode();
/* 351 */     if (isFestivalActive && isFestivalAttackMode)
/* 352 */       return true; 
/* 355 */     return false;
/*     */   }
/*     */   
/*     */   private void setBaraSplitLogic(ContinuousComponent comp) {
/* 359 */     comp.addStartEvent(101, (e, a) -> {
/* 360 */           this.splitBombs = false;
/* 362 */           this.field_70170_p.func_72960_a((Entity)this, (byte)102);
/* 364 */           func_195063_d((Effect)ModEffects.MOVEMENT_BLOCKED.get());
/* 365 */           AbilityHelper.setDeltaMovement((Entity)this, 0.0D, 1.5D, 0.0D);
/* 367 */           List<LivingEntity> targets = TargetHelper.getEntitiesInArea((LivingEntity)this, 3.0D, TargetsPredicate.DEFAULT_AREA_CHECK, new Class<?>[] { LivingEntity.class });
/* 368 */           for (LivingEntity target : targets) {
/* 369 */             Vector3d speed = func_70040_Z().func_216372_d(2.5D, 1.0D, 2.5D);
/* 370 */             AbilityHelper.setDeltaMovement((Entity)target, speed.field_72450_a, 0.25D, speed.field_72449_c);
/*     */           } 
/*     */         });
/* 374 */     comp.addTickEvent((e, a) -> {
/* 375 */           if (this.splitBombs || comp.getContinueTime() < 20.0F)
/*     */             return; 
/* 379 */           boolean hasSecondWave = false;
/* 380 */           int radius = 3;
/* 381 */           int bombs = 4;
/* 383 */           if (isDifficultyHardOrAbove()) {
/* 384 */             bombs = 12;
/* 385 */             radius = 5;
/* 386 */             hasSecondWave = true;
/* 387 */           } else if ((double)func_110143_aJ() < WyHelper.percentage(40.0D, (double)func_110138_aP())) {
/* 388 */             bombs = 8;
/*     */           } 
/* 391 */           if (bombs <= 0)
/*     */             return; 
/* 395 */           if (hasSecondWave)
/* 396 */             for (double d = 0.0D; d <= 6.283185307179586D; d += Math.PI / ((double)bombs / 2.0D)) {
/* 397 */               double x = (double)radius / 2.0D * Math.cos(d) + WyHelper.randomDouble() / 5.0D;
/* 398 */               double z = (double)radius / 2.0D * Math.sin(d) + WyHelper.randomDouble() / 5.0D;
/* 400 */               Vector3d pos = func_213303_ch().func_178787_e(new Vector3d(x, (func_213303_ch()).field_72448_b, z));
/* 401 */               Vector3d dirVec = func_213303_ch().func_178788_d(pos).func_72432_b().func_216372_d(7.5D, 1.0D, 7.5D);
/* 403 */               BombEntity bomb = new BombEntity(this.field_70170_p, (LivingEntity)this);
/* 404 */               bomb.setExplodeOnImpact();
/* 405 */               bomb.func_70012_b((func_213303_ch()).field_72450_a + x, (func_213303_ch()).field_72448_b, (func_213303_ch()).field_72449_c + z, (float)func_70681_au().nextInt(360), (float)func_70681_au().nextInt(360));
/* 406 */               AbilityHelper.setDeltaMovement((Entity)bomb, -dirVec.field_72450_a, 1.0D, -dirVec.field_72449_c);
/* 407 */               this.field_70170_p.func_217376_c((Entity)bomb);
/*     */             }  
/* 411 */           for (double phi = 0.0D; phi <= 6.283185307179586D; phi += Math.PI / (double)bombs) {
/* 412 */             double x = (double)radius * Math.cos(phi) + WyHelper.randomDouble() / 5.0D;
/* 413 */             double z = (double)radius * Math.sin(phi) + WyHelper.randomDouble() / 5.0D;
/* 415 */             Vector3d pos = func_213303_ch().func_178787_e(new Vector3d(x, (func_213303_ch()).field_72448_b, z));
/* 416 */             Vector3d dirVec = func_213303_ch().func_178788_d(pos).func_72432_b().func_216372_d(7.5D, 1.0D, 7.5D);
/* 418 */             BombEntity bomb = new BombEntity(this.field_70170_p, (LivingEntity)this);
/* 419 */             bomb.setExplodeOnImpact();
/* 420 */             bomb.func_70012_b((func_213303_ch()).field_72450_a + x, (func_213303_ch()).field_72448_b, (func_213303_ch()).field_72449_c + z, (float)func_70681_au().nextInt(360), (float)func_70681_au().nextInt(360));
/* 421 */             AbilityHelper.setDeltaMovement((Entity)bomb, -dirVec.field_72450_a, 1.0D, -dirVec.field_72449_c);
/* 422 */             this.field_70170_p.func_217376_c((Entity)bomb);
/*     */           } 
/* 425 */           this.field_70170_p.func_72960_a((Entity)this, (byte)110);
/* 426 */           this.splitBombs = true;
/*     */         });
/* 429 */     comp.addEndEvent((e, a) -> 
/* 430 */         this.field_70170_p.func_72960_a((Entity)this, (byte)100));
/*     */   }
/*     */   
/*     */   public void startNormalPhase() {
/* 435 */     getPhaseManager().setPhase(this.normalPhase);
/* 436 */     this.field_70170_p.func_72960_a((Entity)this, (byte)105);
/*     */   }
/*     */   
/*     */   public void startCarPhase() {
/* 440 */     getPhaseManager().setPhase(this.carPhase);
/* 441 */     this.field_70170_p.func_72960_a((Entity)this, (byte)104);
/* 442 */     this.kitingMeter.reduceRevengeValue(-10);
/*     */   }
/*     */   
/*     */   public boolean isNormalPhaseActive() {
/* 446 */     return this.normalPhase.isActive(this);
/*     */   }
/*     */   
/*     */   public boolean isCarPhaseActive() {
/* 450 */     if (this.carPhase == null)
/* 451 */       return false; 
/* 453 */     return this.carPhase.isActive(this);
/*     */   }
/*     */   
/*     */   public float getKitingMeterCompletion() {
/* 457 */     return this.kitingMeter.getRevengePercentage();
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */