/*     */ package xyz.pixelatedw.mineminenomi.init;
/*     */ 
/*     */ import com.google.common.base.Predicates;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.function.Predicate;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityClassification;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.passive.OcelotEntity;
/*     */ import net.minecraft.entity.passive.TameableEntity;
/*     */ import net.minecraft.entity.passive.horse.AbstractHorseEntity;
/*     */ import net.minecraft.util.EntityPredicates;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.server.ServerWorld;
/*     */ import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.challenges.InProgressChallenge;
/*     */ import xyz.pixelatedw.mineminenomi.api.crew.Crew;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ICommandReceiver;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.MobsHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.StructuresHelper;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.data.world.ChallengesWorldData;
/*     */ import xyz.pixelatedw.mineminenomi.data.world.ExtendedWorldData;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.ability.ITamableEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.animals.KungFuDugongEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.animals.YagaraBullEntity;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ public class ModEntityPredicates {
/*  43 */   public static final Predicate<Entity> ENTITY_EXISTS = entity -> (entity != null);
/*     */   
/*  44 */   public static final Predicate<Entity> IS_ALIVE_AND_SURVIVAL = ENTITY_EXISTS.and(EntityPredicates.field_188444_d).and(EntityPredicates.field_94557_a);
/*     */   
/*     */   public static final Predicate<Entity> IS_ENTITY_HARMLESS = target -> {
/*  46 */       EntityClassification classification = target.func_200600_R().func_220339_d();
/*  48 */       if (classification.equals(EntityClassification.WATER_AMBIENT) || classification.equals(EntityClassification.AMBIENT))
/*  49 */         return true; 
/*  52 */       if (target instanceof net.minecraft.entity.passive.AnimalEntity || target instanceof net.minecraft.entity.passive.AmbientEntity || target instanceof net.minecraft.entity.passive.fish.AbstractFishEntity || target instanceof net.minecraft.entity.passive.GolemEntity)
/*  53 */         return true; 
/*  56 */       if (target instanceof net.minecraft.entity.passive.SquidEntity || target instanceof xyz.pixelatedw.mineminenomi.entities.WantedPosterPackageEntity)
/*  57 */         return true; 
/*  60 */       return false;
/*     */     };
/*     */   
/*  63 */   public static final Predicate<Entity> IS_INVISIBLE = target -> target.func_82150_aj();
/*     */   
/*     */   public static final Predicate<Entity> TARGET_HAS_ISSUED_BOUNTY;
/*     */   
/*     */   static {
/*  66 */     TARGET_HAS_ISSUED_BOUNTY = (targetEntity -> {
/*  67 */         if (!(targetEntity instanceof LivingEntity))
/*  68 */           return false; 
/*  71 */         LivingEntity target = (LivingEntity)targetEntity;
/*  72 */         ExtendedWorldData worldData = ExtendedWorldData.get();
/*  73 */         IEntityStats targetProps = EntityStatsCapability.get(target);
/*  75 */         if (targetProps.isPirate() || targetProps.isRevolutionary() || targetProps.isBandit()) {
/*  77 */           if (StructuresHelper.isInsideModStructure((ServerWorld)target.field_70170_p, target.func_233580_cy_(), StructuresHelper.StructureFaction.MARINE))
/*  78 */             return true; 
/*  83 */           if (target instanceof net.minecraft.entity.player.PlayerEntity && target.func_130014_f_().func_175659_aa().func_151525_a() <= Difficulty.NORMAL.func_151525_a() && 
/*  84 */             !worldData.hasIssuedBounty(target))
/*  85 */             return false; 
/*     */         } 
/*  89 */         return true;
/*     */       });
/*     */   }
/*     */   
/*     */   public static Predicate<Entity> canBeSeenBy(LivingEntity entity) {
/*  93 */     return IS_ALIVE_AND_SURVIVAL.and(target -> entity.func_70685_l(target));
/*     */   }
/*     */   
/*     */   public static Predicate<Entity> canSee(LivingEntity entity) {
/*  97 */     return IS_ALIVE_AND_SURVIVAL.and(target -> (target instanceof LivingEntity) ? ((LivingEntity)target).func_70685_l((Entity)entity) : false);
/*     */   }
/*     */   
/*     */   public static Predicate<Entity> hasTargetWithinDistance(LivingEntity entity, float distance) {
/* 101 */     return canSee(entity).and(EntityPredicates.func_188443_a((entity.func_213303_ch()).field_72450_a, (entity.func_213303_ch()).field_72448_b, (entity.func_213303_ch()).field_72449_c, (double)distance));
/*     */   }
/*     */   
/*     */   public static Predicate<Entity> canBeTamed() {
/* 105 */     return target -> {
/* 106 */         if (target instanceof TameableEntity || target instanceof AbstractHorseEntity || target instanceof OcelotEntity || target instanceof KungFuDugongEntity || target instanceof YagaraBullEntity || target instanceof ICommandReceiver)
/* 108 */           return true; 
/* 110 */         return false;
/*     */       };
/*     */   }
/*     */   
/*     */   public static Predicate<Entity> isTamedBy(@Nullable LivingEntity tamer) {
/* 115 */     return target -> {
/* 116 */         if (tamer == null)
/* 117 */           return false; 
/* 120 */         if (!canBeTamed().test(target))
/* 121 */           return false; 
/* 124 */         if (target instanceof TameableEntity)
/* 125 */           return (((TameableEntity)target).func_70902_q() != null && ((TameableEntity)target).func_70902_q().equals(tamer)); 
/* 128 */         if (target instanceof AbstractHorseEntity)
/* 129 */           return (((AbstractHorseEntity)target).func_184780_dh() != null && ((AbstractHorseEntity)target).func_184780_dh().equals(tamer.func_110124_au())); 
/* 132 */         if (target instanceof OcelotEntity) {
/* 133 */           Method method = ObfuscationReflectionHelper.findMethod(OcelotEntity.class, "func_213530_dX", new Class<?>[0]);
/*     */           try {
/* 135 */             method.setAccessible(true);
/* 136 */             boolean isTrusting = (Boolean)method.invoke(target);
/* 137 */             return isTrusting;
/* 139 */           } catch (Exception e) {
/* 140 */             e.printStackTrace();
/*     */           } 
/*     */         } 
/* 144 */         if (target instanceof YagaraBullEntity)
/* 145 */           return (((YagaraBullEntity)target).func_70902_q() != null && ((YagaraBullEntity)target).func_70902_q().equals(tamer)); 
/* 148 */         if (target instanceof KungFuDugongEntity)
/* 149 */           return (((KungFuDugongEntity)target).func_70902_q() != null && ((KungFuDugongEntity)target).func_70902_q().equals(tamer)); 
/* 152 */         if (target instanceof ITamableEntity) {
/* 153 */           ITamableEntity tamableEntity = (ITamableEntity)target;
/* 154 */           return (tamableEntity.getOwnerIfAlive() != null && tamableEntity.getOwner().equals(tamer));
/*     */         } 
/* 157 */         if (target instanceof ICommandReceiver && ((ICommandReceiver)target).canReceiveCommandFrom(tamer))
/* 158 */           return true; 
/* 161 */         return false;
/*     */       };
/*     */   }
/*     */   
/*     */   public static Predicate<Entity> getEnemyFactions(LivingEntity entity) {
/* 168 */     if (entity == null)
/* 169 */       return (Predicate<Entity>)Predicates.alwaysTrue(); 
/* 172 */     return targetEntity -> {
/* 173 */         if (targetEntity == null)
/* 174 */           return false; 
/* 177 */         if (!(targetEntity instanceof LivingEntity))
/* 178 */           return false; 
/* 181 */         if (entity == targetEntity)
/* 182 */           return false; 
/* 185 */         LivingEntity target = (LivingEntity)targetEntity;
/* 187 */         if (entity.field_70170_p instanceof ServerWorld && WyHelper.isInChallengeDimension(entity.field_70170_p)) {
/* 188 */           InProgressChallenge challenge = ChallengesWorldData.get().getInProgressChallengeFor((ServerWorld)entity.field_70170_p);
/* 189 */           if (challenge != null) {
/* 190 */             if (entity instanceof ITamableEntity) {
/* 191 */               ITamableEntity tameable = (ITamableEntity)entity;
/* 192 */               if (tameable.getOwner() != null) {
/* 193 */                 if (challenge.getGroup().contains(tameable.getOwner()) && !challenge.getGroup().contains(target))
/* 194 */                   return true; 
/* 197 */                 if (challenge.getEnemies().contains(tameable.getOwner()) && !challenge.getEnemies().contains(target))
/* 198 */                   return true; 
/*     */               } 
/*     */             } 
/* 203 */             if (challenge.getGroup().contains(entity) && !challenge.getGroup().contains(target))
/* 204 */               return true; 
/* 207 */             if (challenge.getEnemies().contains(entity) && !challenge.getEnemies().contains(target))
/* 208 */               return true; 
/*     */           } 
/* 212 */           return false;
/*     */         } 
/* 215 */         if (target.func_184207_aI() && target.func_184179_bs() != null && 
/* 216 */           getFriendlyFactions(entity).test(target.func_184179_bs()))
/* 217 */           return false; 
/* 234 */         boolean isSpectating = !EntityPredicates.field_180132_d.test(target);
/* 235 */         if (isSpectating)
/* 236 */           return false; 
/* 239 */         IEntityStats livingProps = EntityStatsCapability.get(entity);
/* 240 */         IEntityStats targetProps = EntityStatsCapability.get(target);
/* 242 */         if (livingProps.isRogue() || targetProps.isRogue())
/* 243 */           return true; 
/* 247 */         if (isTamedBy(entity).test(target))
/* 248 */           return false; 
/* 252 */         if (canBeTamed().test(entity) && isTamedBy(MobsHelper.getTamer(entity)).test(target))
/* 253 */           return false; 
/* 256 */         ExtendedWorldData worldData = ExtendedWorldData.get();
/* 258 */         if (livingProps.isPirate() && targetProps.isPirate()) {
/* 261 */           if (entity instanceof xyz.pixelatedw.mineminenomi.entities.mobs.pirates.AbstractPirateEntity && target instanceof xyz.pixelatedw.mineminenomi.entities.mobs.pirates.AbstractPirateEntity)
/* 262 */             return false; 
/* 265 */           if (entity instanceof OPEntity && target instanceof OPEntity && (
/* 266 */             (OPEntity)entity).getCrew().equals(((OPEntity)target).getCrew()))
/* 267 */             return false; 
/* 271 */           if (worldData != null) {
/* 272 */             Crew livingCrew = worldData.getCrewWithMember(entity.func_110124_au());
/* 273 */             if (livingCrew == null)
/* 274 */               return true; 
/* 277 */             Crew targetCrew = worldData.getCrewWithMember(target.func_110124_au());
/* 278 */             if (targetCrew == null)
/* 279 */               return true; 
/* 282 */             return !livingCrew.equals(targetCrew);
/*     */           } 
/*     */         } 
/* 286 */         boolean isCivilian = (target instanceof net.minecraft.entity.merchant.villager.AbstractVillagerEntity || targetProps.isCivilian());
/* 288 */         if ((livingProps.isMarine() || livingProps.isBountyHunter()) && (
/* 289 */           targetProps.isMarine() || targetProps.isBountyHunter() || isCivilian))
/* 290 */           return false; 
/* 294 */         if (livingProps.isRevolutionary() && (
/* 295 */           targetProps.isRevolutionary() || isCivilian))
/* 296 */           return false; 
/* 300 */         if (livingProps.isBandit())
/* 302 */           if (targetProps.isBandit())
/* 303 */             return false;  
/* 307 */         return true;
/*     */       };
/*     */   }
/*     */   
/*     */   public static Predicate<Entity> getFriendlyFactions(LivingEntity entity) {
/* 312 */     return getEnemyFactions(entity).negate();
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */