/*     */ package xyz.pixelatedw.mineminenomi.api.entities;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Collectors;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.command.arguments.EntityAnchorArgument;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityPredicate;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MobEntity;
/*     */ import net.minecraft.entity.ai.brain.memory.MemoryModuleType;
/*     */ import net.minecraft.entity.passive.TameableEntity;
/*     */ import net.minecraft.util.Direction;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.BlockRayTraceResult;
/*     */ import net.minecraft.util.math.RayTraceContext;
/*     */ import net.minecraft.util.math.RayTraceResult;
/*     */ import net.minecraft.util.math.vector.Vector3d;
/*     */ import net.minecraft.world.IBlockReader;
/*     */ import net.minecraft.world.IWorld;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.TargetHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.util.TargetsPredicate;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.gcd.GCDCapability;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ public class GoalUtil {
/*  33 */   private static final EntityPredicate VISIBLE_TARGET_IN_RANGE = new EntityPredicate().func_221013_a(16.0D);
/*     */   
/*  34 */   private static final EntityPredicate ALIVE_TARGET = new EntityPredicate().func_221014_c().func_221010_e();
/*     */   
/*  35 */   private static final TargetsPredicate NEARBY_TARGETS_PREDICATE = new TargetsPredicate().testEnemyFaction().testSimpleInView();
/*     */   
/*     */   public static boolean lastHurtCheckBefore(LivingEntity entity, int time) {
/*  41 */     if (entity.func_142015_aE() <= 0)
/*  42 */       return false; 
/*  45 */     IEntityStats props = EntityStatsCapability.get(entity);
/*  46 */     if (props == null)
/*  47 */       return false; 
/*  50 */     long timestamp = props.getLastAttackTimestamp();
/*  51 */     if (entity.field_70170_p.func_82737_E() <= timestamp + (long)time)
/*  52 */       return true; 
/*  55 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean lastHurtCheckAfter(LivingEntity entity, int time) {
/*  62 */     if (entity.func_142015_aE() <= 0)
/*  63 */       return false; 
/*  66 */     IEntityStats props = EntityStatsCapability.get(entity);
/*  67 */     if (props == null)
/*  68 */       return false; 
/*  71 */     long timestamp = props.getLastAttackTimestamp();
/*  72 */     if (entity.field_70170_p.func_82737_E() <= timestamp + (long)time)
/*  73 */       return false; 
/*  76 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean canMove(LivingEntity entity) {
/*  83 */     if (!AbilityHelper.canUseMomentumAbilities(entity))
/*  84 */       return false; 
/*  87 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean shouldMove(MobEntity entity) {
/*  94 */     if (!canMove((LivingEntity)entity))
/*  95 */       return false; 
/*  98 */     if (hasAliveTarget(entity))
/*  99 */       return true; 
/* 102 */     if (entity.func_70661_as().func_75505_d() != null)
/* 103 */       return true; 
/* 106 */     return false;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public static void startGCD(LivingEntity entity) {
/* 111 */     GCDCapability.startGCD(entity);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public static boolean isGCDActive(LivingEntity entity) {
/* 116 */     return GCDCapability.isOnGCD(entity);
/*     */   }
/*     */   
/*     */   public static List<LivingEntity> getNearbyVisibleEntities(LivingEntity entity, double distance, @Nullable Predicate<Entity> predicate) {
/* 120 */     return (List<LivingEntity>)WyHelper.getNearbyLiving(entity.func_213303_ch(), (IWorld)entity.field_70170_p, distance, predicate).stream().filter(target -> (target != entity && VISIBLE_TARGET_IN_RANGE.func_221015_a(entity, target))).collect(Collectors.toList());
/*     */   }
/*     */   
/*     */   public static boolean hasAliveOwner(TameableEntity entity) {
/* 124 */     LivingEntity owner = entity.func_70902_q();
/* 125 */     if (owner == null || !owner.func_70089_S())
/* 126 */       return false; 
/* 128 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean hasAliveTarget(MobEntity entity) {
/* 132 */     LivingEntity target = entity.func_70638_az();
/* 133 */     if (target == null || !target.func_70089_S())
/* 134 */       return false; 
/* 136 */     return ALIVE_TARGET.func_221015_a((LivingEntity)entity, target);
/*     */   }
/*     */   
/*     */   public static boolean isAtSameHeight(LivingEntity entity, LivingEntity target, double variation) {
/* 140 */     return (Math.abs((entity.func_213303_ch().func_178788_d(target.func_213303_ch())).field_72448_b) < 1.0D + variation);
/*     */   }
/*     */   
/*     */   public static boolean isOutsideDistance(LivingEntity entity, LivingEntity target, double distance) {
/* 144 */     return (entity.func_70068_e((Entity)target) > distance * distance);
/*     */   }
/*     */   
/*     */   public static boolean isWithinDistance(LivingEntity entity, LivingEntity target, double distance) {
/* 148 */     return (entity.func_70068_e((Entity)target) <= distance * distance);
/*     */   }
/*     */   
/*     */   public static boolean isWithinMeleeAttackRange(LivingEntity entity, LivingEntity target, float bonus) {
/* 152 */     double d0 = entity.func_70092_e(target.func_226277_ct_(), target.func_226278_cu_(), target.func_226281_cx_());
/* 153 */     double d1 = (double)(entity.func_213311_cf() * 2.0F * entity.func_213311_cf() * 2.0F + target.func_213311_cf());
/* 154 */     d1 += (double)bonus;
/* 155 */     return (d0 <= d1);
/*     */   }
/*     */   
/*     */   public static boolean isWithinMeleeAttackRange(LivingEntity entity, LivingEntity target) {
/* 159 */     double d0 = entity.func_70092_e(target.func_226277_ct_(), target.func_226278_cu_(), target.func_226281_cx_());
/* 160 */     double d1 = (double)(entity.func_213311_cf() * 2.0F * entity.func_213311_cf() * 2.0F + target.func_213311_cf());
/* 161 */     return (d0 <= d1);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public static <E extends LivingEntity & IGoalMemoriesEntity> boolean isOtherTargetMuchFurtherAwayThanCurrentAttackTarget(E entity, LivingEntity target, double distance) {
/* 166 */     Optional<LivingEntity> optional = ((IGoalMemoriesEntity)entity).getMemory(MemoryModuleType.field_234103_o_);
/* 167 */     if (!optional.isPresent())
/* 168 */       return false; 
/* 171 */     double d0 = entity.func_195048_a(optional.get().func_213303_ch());
/* 172 */     double d1 = entity.func_195048_a(target.func_213303_ch());
/* 173 */     return (d1 > d0 + distance * distance);
/*     */   }
/*     */   
/*     */   public static boolean canSee(MobEntity entity, LivingEntity target) {
/* 178 */     return entity.func_70635_at().func_75522_a((Entity)target);
/*     */   }
/*     */   
/*     */   public static boolean isVisibleFrom(LivingEntity entity, Entity target, Vector3d lookVec) {
/* 182 */     Vector3d targetVec = new Vector3d(target.func_226277_ct_(), target.func_226280_cw_(), target.func_226281_cx_());
/* 183 */     if (target.field_70170_p != entity.field_70170_p || targetVec.func_72436_e(lookVec) > 16384.0D)
/* 184 */       return false; 
/* 186 */     return (entity.field_70170_p.func_217299_a(new RayTraceContext(lookVec, targetVec, RayTraceContext.BlockMode.COLLIDER, RayTraceContext.FluidMode.NONE, (Entity)entity)).func_216346_c() == RayTraceResult.Type.MISS);
/*     */   }
/*     */   
/*     */   public static boolean isEntityInView(LivingEntity entity, Entity target) {
/* 190 */     return TargetHelper.isEntityInView(entity, target, 60.0F);
/*     */   }
/*     */   
/*     */   public static LivingEntity getNearestTarget(LivingEntity entity, Optional<LivingEntity> optionalTarget, LivingEntity target) {
/* 194 */     return !optionalTarget.isPresent() ? target : getTargetNearestMe(entity, optionalTarget.get(), target);
/*     */   }
/*     */   
/*     */   public static LivingEntity getTargetNearestMe(LivingEntity entity, LivingEntity target1, LivingEntity target2) {
/* 198 */     Vector3d target1Position = target1.func_213303_ch();
/* 199 */     Vector3d target2Position = target2.func_213303_ch();
/* 200 */     return (entity.func_195048_a(target1Position) < entity.func_195048_a(target2Position)) ? target1 : target2;
/*     */   }
/*     */   
/*     */   public static void lookAt(MobEntity entity, Vector3d position) {
/* 204 */     entity.func_200602_a(EntityAnchorArgument.Type.EYES, position);
/*     */   }
/*     */   
/*     */   public static void lookAtEachOther(MobEntity entity1, MobEntity entity2) {
/* 208 */     lookAtEntity(entity1, (Entity)entity2);
/* 209 */     lookAtEntity(entity2, (Entity)entity1);
/*     */   }
/*     */   
/*     */   public static void lookAtEntity(MobEntity entity, @Nullable Entity target) {
/* 213 */     if (target == null)
/*     */       return; 
/* 216 */     entity.func_200602_a(EntityAnchorArgument.Type.EYES, target.func_213303_ch().func_72441_c(0.0D, (double)target.func_70047_e(), 0.0D));
/*     */   }
/*     */   
/*     */   public static boolean hasEnoughTargetsAround(MobEntity entity, int minEnemies, float distance) {
/* 221 */     List<LivingEntity> targets = TargetHelper.getEntitiesInArea((LivingEntity)entity, (double)distance, NEARBY_TARGETS_PREDICATE, new Class<?>[0]);
/* 222 */     int confirmedTargets = 0;
/* 223 */     for (LivingEntity target : targets) {
/* 224 */       if (target != null && target.func_70089_S() && entity.func_70068_e((Entity)target) <= (double)(distance * distance) && canSee(entity, target))
/* 225 */         confirmedTargets++; 
/* 227 */       if (confirmedTargets >= minEnemies)
/* 228 */         return true; 
/*     */     } 
/* 231 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean hasHealthAbovePercentage(LivingEntity entity, double percentage) {
/* 235 */     return ((double)entity.func_110143_aJ() >= WyHelper.percentage(percentage, (double)entity.func_110138_aP()));
/*     */   }
/*     */   
/*     */   public static boolean hasHealthUnderPercentage(LivingEntity entity, double percentage) {
/* 239 */     return ((double)entity.func_110143_aJ() < WyHelper.percentage(percentage, (double)entity.func_110138_aP()));
/*     */   }
/*     */   
/*     */   public static boolean hasSolidBlockAbove(LivingEntity entity) {
/* 243 */     if (entity instanceof MobEntity) {
/* 244 */       LivingEntity target = ((MobEntity)entity).func_70638_az();
/* 245 */       int checkDist = (int)Math.min((target.func_213303_ch().func_178788_d(entity.func_213303_ch())).field_72448_b, 5.0D);
/* 246 */       if (checkDist > 1)
/* 247 */         for (int i = 1; i < checkDist; i++) {
/* 248 */           BlockPos abovePos = entity.func_233580_cy_().func_177981_b(i);
/* 249 */           BlockState above = entity.field_70170_p.func_180495_p(abovePos);
/* 250 */           if (!above.func_196958_f() && above.func_224755_d((IBlockReader)entity.field_70170_p, abovePos, Direction.DOWN))
/* 251 */             return true; 
/*     */         }  
/*     */     } else {
/* 257 */       BlockPos abovePos = entity.func_233580_cy_().func_177984_a();
/* 258 */       BlockState above = entity.field_70170_p.func_180495_p(abovePos);
/* 259 */       if (!above.func_196958_f() && above.func_224755_d((IBlockReader)entity.field_70170_p, abovePos, Direction.DOWN))
/* 260 */         return true; 
/*     */     } 
/* 264 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean hasBlockInFace(LivingEntity entity) {
/* 268 */     Vector3d start = entity.func_213303_ch().func_72441_c(0.0D, (double)entity.func_70047_e(), 0.0D);
/* 269 */     Direction dir = entity.func_174811_aO();
/* 270 */     Vector3d end = start.func_72441_c((double)dir.func_82601_c(), 0.0D, (double)dir.func_82599_e());
/* 271 */     BlockRayTraceResult result = entity.field_70170_p.func_217299_a(new RayTraceContext(start, end, RayTraceContext.BlockMode.COLLIDER, RayTraceContext.FluidMode.NONE, null));
/* 272 */     if (result == null || result.func_216346_c() == RayTraceResult.Type.MISS)
/* 273 */       return false; 
/* 276 */     return true;
/*     */   }
/*     */   
/*     */   public static int getFrontWallHeight(LivingEntity entity) {
/* 280 */     Vector3d start = entity.func_174824_e(1.0F);
/* 281 */     Vector3d end = start.func_178787_e(entity.func_70040_Z());
/* 283 */     BlockRayTraceResult result = entity.field_70170_p.func_217299_a(new RayTraceContext(start, end, RayTraceContext.BlockMode.COLLIDER, RayTraceContext.FluidMode.NONE, null));
/* 284 */     if (result == null || result.func_216346_c() == RayTraceResult.Type.MISS)
/* 285 */       return 0; 
/* 288 */     Direction dir = result.func_216354_b().func_176734_d();
/* 290 */     int blocks = 0;
/* 291 */     for (int i = 0; i < 4; i++) {
/* 292 */       BlockPos pos = result.func_216350_a().func_177981_b(i);
/* 293 */       BlockState state = entity.field_70170_p.func_180495_p(pos);
/* 294 */       if (state.func_224755_d((IBlockReader)entity.field_70170_p, pos, dir))
/* 295 */         blocks++; 
/*     */     } 
/* 299 */     return blocks;
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */