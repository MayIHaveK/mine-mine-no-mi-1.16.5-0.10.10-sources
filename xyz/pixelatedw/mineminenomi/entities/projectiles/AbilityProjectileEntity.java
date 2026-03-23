/*      */ package xyz.pixelatedw.mineminenomi.entities.projectiles;
/*      */ 
/*      */ import java.awt.Color;
/*      */ import java.io.Serializable;
/*      */ import java.lang.invoke.SerializedLambda;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.List;
/*      */ import java.util.Set;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.stream.Collectors;
/*      */ import javax.annotation.Nullable;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.MobEntity;
/*      */ import net.minecraft.entity.Pose;
/*      */ import net.minecraft.entity.projectile.ProjectileEntity;
/*      */ import net.minecraft.entity.projectile.ThrowableEntity;
/*      */ import net.minecraft.fluid.FluidState;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.nbt.CompoundNBT;
/*      */ import net.minecraft.network.IPacket;
/*      */ import net.minecraft.network.PacketBuffer;
/*      */ import net.minecraft.network.datasync.DataParameter;
/*      */ import net.minecraft.network.datasync.DataSerializers;
/*      */ import net.minecraft.network.datasync.EntityDataManager;
/*      */ import net.minecraft.potion.EffectInstance;
/*      */ import net.minecraft.tags.FluidTags;
/*      */ import net.minecraft.tags.ITag;
/*      */ import net.minecraft.util.DamageSource;
/*      */ import net.minecraft.util.Direction;
/*      */ import net.minecraft.util.math.AxisAlignedBB;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.BlockRayTraceResult;
/*      */ import net.minecraft.util.math.EntityRayTraceResult;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.RayTraceContext;
/*      */ import net.minecraft.util.math.RayTraceResult;
/*      */ import net.minecraft.util.math.vector.Vector3d;
/*      */ import net.minecraft.world.IBlockReader;
/*      */ import net.minecraft.world.IWorld;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraftforge.common.MinecraftForge;
/*      */ import net.minecraftforge.entity.PartEntity;
/*      */ import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
/*      */ import net.minecraftforge.fml.network.NetworkHooks;
/*      */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*      */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*      */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*      */ import xyz.pixelatedw.mineminenomi.api.abilities.ExplosionAbility;
/*      */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*      */ import xyz.pixelatedw.mineminenomi.api.damagesource.AbilityDamageSource;
/*      */ import xyz.pixelatedw.mineminenomi.api.damagesource.ModIndirectEntityDamageSource;
/*      */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceElement;
/*      */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceHakiNature;
/*      */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceType;
/*      */ import xyz.pixelatedw.mineminenomi.api.events.ProjectileBlockEvent;
/*      */ import xyz.pixelatedw.mineminenomi.api.events.ProjectileHitEvent;
/*      */ import xyz.pixelatedw.mineminenomi.api.events.ProjectileShootEvent;
/*      */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*      */ import xyz.pixelatedw.mineminenomi.api.helpers.HakiHelper;
/*      */ import xyz.pixelatedw.mineminenomi.api.protection.ProtectedArea;
/*      */ import xyz.pixelatedw.mineminenomi.api.util.Interval;
/*      */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*      */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*      */ import xyz.pixelatedw.mineminenomi.data.world.ProtectedAreasData;
/*      */ import xyz.pixelatedw.mineminenomi.entities.LightningDischargeEntity;
/*      */ import xyz.pixelatedw.mineminenomi.entities.projectiles.bari.BariProjectiles;
/*      */ import xyz.pixelatedw.mineminenomi.events.FactionEvents;
/*      */ import xyz.pixelatedw.mineminenomi.init.ModBlocks;
/*      */ import xyz.pixelatedw.mineminenomi.init.ModDamageSource;
/*      */ import xyz.pixelatedw.mineminenomi.init.ModEntityPredicates;
/*      */ import xyz.pixelatedw.mineminenomi.init.ModTags;
/*      */ import xyz.pixelatedw.mineminenomi.packets.server.entities.SUpdateProjBlockCollisionBox;
/*      */ import xyz.pixelatedw.mineminenomi.packets.server.entities.SUpdateProjEntityCollisionBox;
/*      */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*      */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*      */ 
/*      */ public class AbilityProjectileEntity extends ThrowableEntity implements IEntityAdditionalSpawnData {
/*   84 */   private int maxLife = 64;
/*      */   
/*   85 */   private int knockbackStrength = 0;
/*      */   
/*   87 */   private float damage = 0.1F;
/*      */   
/*   88 */   private float gravity = 1.0E-4F;
/*      */   
/*   89 */   private boolean canPassThroughBlocks = false;
/*      */   
/*   90 */   private boolean canPassThroughEntities = false;
/*      */   
/*      */   @Deprecated
/*   94 */   private boolean canGetStuckInGround = false;
/*      */   
/*   96 */   protected boolean stuckInGround = false;
/*      */   
/*   97 */   private boolean changeHurtTime = false;
/*      */   
/*   98 */   private float armorPiercing = 0.0F;
/*      */   
/*      */   private boolean unavoidable;
/*      */   
/*  100 */   private boolean canHurtThrower = false;
/*      */   
/*  101 */   private boolean isFake = false;
/*      */   
/*  102 */   private boolean hasVelocityRotation = true;
/*      */   
/*  103 */   private boolean canCollideWithEntities = true;
/*      */   
/*  104 */   private boolean canCollideWithBlocks = true;
/*      */   
/*  106 */   private int hurtTime = 10;
/*      */   
/*  107 */   protected boolean entityDamaged = false;
/*      */   
/*  108 */   protected boolean firstEntityImpact = true;
/*      */   
/*  109 */   private boolean applyOnlyOnce = true;
/*      */   
/*  110 */   private List<Integer> targets = new ArrayList<>();
/*      */   
/*  111 */   private int targetResetTime = 20;
/*      */   
/*  113 */   private int blocksAffectedLimit = 4096;
/*      */   
/*  114 */   private int blocksAffected = 0;
/*      */   
/*  116 */   private boolean removeOnBlockLimit = true;
/*      */   
/*  117 */   private boolean hasBlockDestructionLimit = true;
/*      */   
/*  119 */   private SourceHakiNature sourceHakiNature = SourceHakiNature.UNKNOWN;
/*      */   
/*  120 */   private SourceElement sourceElement = SourceElement.NONE;
/*      */   
/*  121 */   private ArrayList<SourceType> sourceTypes = new ArrayList<>();
/*      */   
/*  123 */   private AxisAlignedBB entityCollisionBox = getDefaultBoundingBox();
/*      */   
/*  124 */   private AxisAlignedBB blockCollisionBox = getDefaultBoundingBox();
/*      */   
/*      */   private final Predicate<Entity> entityPredicate;
/*      */   
/*      */   private final Predicate<Entity> collisionPredicate;
/*      */   
/*      */   private final Interval lightningDischargeInterval;
/*      */   
/*      */   @Nullable
/*      */   private AbilityCore<? extends IAbility> parent;
/*      */   
/*  147 */   private static final DataParameter<Integer> OWNER = EntityDataManager.func_187226_a(AbilityProjectileEntity.class, DataSerializers.field_187192_b);
/*      */   
/*  149 */   private static final DataParameter<Integer> LIFE = EntityDataManager.func_187226_a(AbilityProjectileEntity.class, DataSerializers.field_187192_b);
/*      */   
/*  151 */   private static final DataParameter<Boolean> IS_GLOWING = EntityDataManager.func_187226_a(AbilityProjectileEntity.class, DataSerializers.field_187198_h);
/*      */   
/*      */   public IOnEntityImpact onEntityImpactEvent;
/*      */   
/*      */   public IOnBlockImpact onBlockImpactEvent;
/*      */   
/*      */   public IOnTick onTickEvent;
/*      */   
/*      */   @Deprecated
/*      */   public IWithEffects withEffects;
/*      */   
/*      */   private ModDamageSource source;
/*      */   
/*      */   @Deprecated
/*      */   public ModDamageSource bypassingSource;
/*      */   
/*      */   private final ArrayList<Block> ignorableBlocks;
/*      */   
/*      */   public AbilityProjectileEntity(EntityType type, World world) {
/*  173 */     super(type, world);
/*      */     this.entityPredicate = (target -> {
/*      */         if (target == this)
/*      */           return false; 
/*      */         if (target instanceof net.minecraft.entity.item.ExperienceOrbEntity || target instanceof net.minecraft.entity.item.ItemEntity)
/*      */           return false; 
/*      */         if (target instanceof LivingEntity && target.func_241845_aY() && target != getThrower() && ModEntityPredicates.getEnemyFactions(getThrower()).test(target))
/*      */           return ((LivingEntity)target).func_70685_l((Entity)this); 
/*      */         if (target instanceof ProjectileEntity && ((ProjectileEntity)target).func_234616_v_() != null && ((ProjectileEntity)target).func_234616_v_() == getThrower())
/*      */           return false; 
/*      */         return true;
/*      */       });
/*      */     this.collisionPredicate = ModEntityPredicates.IS_ALIVE_AND_SURVIVAL.and(e -> !(e instanceof xyz.pixelatedw.mineminenomi.entities.SphereEntity)).and(this.entityPredicate);
/*      */     this.lightningDischargeInterval = new Interval(10);
/*      */     this.onEntityImpactEvent = (hitEntity -> {
/*      */         if (this.firstEntityImpact)
/*      */           this.onBlockImpactEvent.onImpact(hitEntity.func_233580_cy_()); 
/*      */       });
/*      */     this.onBlockImpactEvent = (hit -> {
/*      */       
/*      */       });
/*      */     this.onTickEvent = (() -> {
/*      */       
/*      */       });
/*      */     this.withEffects = (() -> new EffectInstance[0]);
/*      */     this.ignorableBlocks = new ArrayList<>(Arrays.asList(Blocks.field_196800_gd, Blocks.field_150349_c, Blocks.field_196804_gh, Blocks.field_203198_aQ, Blocks.field_203214_jx, Blocks.field_203215_jy, Blocks.field_203199_aR, Blocks.field_150395_bd, Blocks.field_150488_af, Blocks.field_196555_aI, Blocks.field_196802_gf, (Block)ModBlocks.OPE.get()));
/*      */   }
/*      */   
/*      */   public AbilityProjectileEntity(EntityType type, World world, double x, double y, double z) {
/*  177 */     super(type, x, y, z, world);
/*      */     this.entityPredicate = (target -> {
/*      */         if (target == this)
/*      */           return false; 
/*      */         if (target instanceof net.minecraft.entity.item.ExperienceOrbEntity || target instanceof net.minecraft.entity.item.ItemEntity)
/*      */           return false; 
/*      */         if (target instanceof LivingEntity && target.func_241845_aY() && target != getThrower() && ModEntityPredicates.getEnemyFactions(getThrower()).test(target))
/*      */           return ((LivingEntity)target).func_70685_l((Entity)this); 
/*      */         if (target instanceof ProjectileEntity && ((ProjectileEntity)target).func_234616_v_() != null && ((ProjectileEntity)target).func_234616_v_() == getThrower())
/*      */           return false; 
/*      */         return true;
/*      */       });
/*      */     this.collisionPredicate = ModEntityPredicates.IS_ALIVE_AND_SURVIVAL.and(e -> !(e instanceof xyz.pixelatedw.mineminenomi.entities.SphereEntity)).and(this.entityPredicate);
/*      */     this.lightningDischargeInterval = new Interval(10);
/*      */     this.onEntityImpactEvent = (hitEntity -> {
/*      */         if (this.firstEntityImpact)
/*      */           this.onBlockImpactEvent.onImpact(hitEntity.func_233580_cy_()); 
/*      */       });
/*      */     this.onBlockImpactEvent = (hit -> {
/*      */       
/*      */       });
/*      */     this.onTickEvent = (() -> {
/*      */       
/*      */       });
/*      */     this.withEffects = (() -> new EffectInstance[0]);
/*      */     this.ignorableBlocks = new ArrayList<>(Arrays.asList(Blocks.field_196800_gd, Blocks.field_150349_c, Blocks.field_196804_gh, Blocks.field_203198_aQ, Blocks.field_203214_jx, Blocks.field_203215_jy, Blocks.field_203199_aR, Blocks.field_150395_bd, Blocks.field_150488_af, Blocks.field_196555_aI, Blocks.field_196802_gf, (Block)ModBlocks.OPE.get()));
/*      */   }
/*      */   
/*      */   public AbilityProjectileEntity(EntityType type, World world, LivingEntity thrower) {
/*  181 */     this(type, world, thrower, null);
/*      */   }
/*      */   
/*      */   public AbilityProjectileEntity(EntityType type, World world, LivingEntity thrower, @Nullable Ability parent) {
/*  185 */     this(type, world, thrower, (parent != null) ? parent.getCore() : null);
/*      */   }
/*      */   
/*      */   public AbilityProjectileEntity(EntityType type, World world, LivingEntity thrower, @Nullable AbilityCore<? extends IAbility> parent) {
/*  189 */     this(type, world, thrower, parent, (parent != null) ? parent.getSourceElement() : null, (parent != null) ? parent.getSourceHakiNature() : null, (parent != null) ? parent.getSourceTypes() : null);
/*      */   }
/*      */   
/*      */   public AbilityProjectileEntity(EntityType type, World world, LivingEntity thrower, @Nullable AbilityCore<? extends IAbility> parent, SourceElement sourceElement, SourceHakiNature sourceHakiNature, ArrayList<SourceType> sourceTypes) {
/*  193 */     super(type, thrower, world);
/*      */     this.entityPredicate = (target -> {
/*      */         if (target == this)
/*      */           return false; 
/*      */         if (target instanceof net.minecraft.entity.item.ExperienceOrbEntity || target instanceof net.minecraft.entity.item.ItemEntity)
/*      */           return false; 
/*      */         if (target instanceof LivingEntity && target.func_241845_aY() && target != getThrower() && ModEntityPredicates.getEnemyFactions(getThrower()).test(target))
/*      */           return ((LivingEntity)target).func_70685_l((Entity)this); 
/*      */         if (target instanceof ProjectileEntity && ((ProjectileEntity)target).func_234616_v_() != null && ((ProjectileEntity)target).func_234616_v_() == getThrower())
/*      */           return false; 
/*      */         return true;
/*      */       });
/*      */     this.collisionPredicate = ModEntityPredicates.IS_ALIVE_AND_SURVIVAL.and(e -> !(e instanceof xyz.pixelatedw.mineminenomi.entities.SphereEntity)).and(this.entityPredicate);
/*      */     this.lightningDischargeInterval = new Interval(10);
/*      */     this.onEntityImpactEvent = (hitEntity -> {
/*      */         if (this.firstEntityImpact)
/*      */           this.onBlockImpactEvent.onImpact(hitEntity.func_233580_cy_()); 
/*      */       });
/*      */     this.onBlockImpactEvent = (hit -> {
/*      */       
/*      */       });
/*      */     this.onTickEvent = (() -> {
/*      */       
/*      */       });
/*      */     this.withEffects = (() -> new EffectInstance[0]);
/*      */     this.ignorableBlocks = new ArrayList<>(Arrays.asList(Blocks.field_196800_gd, Blocks.field_150349_c, Blocks.field_196804_gh, Blocks.field_203198_aQ, Blocks.field_203214_jx, Blocks.field_203215_jy, Blocks.field_203199_aR, Blocks.field_150395_bd, Blocks.field_150488_af, Blocks.field_196555_aI, Blocks.field_196802_gf, (Block)ModBlocks.OPE.get()));
/*  195 */     this.maxLife = getLife();
/*  196 */     this.damage = 0.1F;
/*  198 */     setThrower(thrower);
/*  200 */     this.parent = parent;
/*  202 */     if (parent != null) {
/*  203 */       this.sourceElement = sourceElement;
/*  204 */       this.sourceHakiNature = sourceHakiNature;
/*  205 */       this.sourceTypes = sourceTypes;
/*  207 */       this.source = new AbilityDamageSource("ability_projectile", this, parent).setSourceElement(this.sourceElement).setSourceTypes(this.sourceTypes).setHakiNature(this.sourceHakiNature).setProjectile();
/*      */     } else {
/*  209 */       this.source = new ModIndirectEntityDamageSource("ability_projectile", (Entity)this, (Entity)thrower).setProjectile();
/*      */     } 
/*  212 */     this.bypassingSource = new ModIndirectEntityDamageSource("ability_projectile", (Entity)this, (Entity)thrower).setProjectile().setPiercing(1.0F);
/*      */   }
/*      */   
/*      */   public AbilityProjectileEntity(EntityType type, World world, LivingEntity thrower, SourceElement sourceElement, SourceHakiNature sourceHakiNature, SourceType... sourceTypes) {
/*  216 */     super(type, thrower, world);
/*      */     this.entityPredicate = (target -> {
/*      */         if (target == this)
/*      */           return false; 
/*      */         if (target instanceof net.minecraft.entity.item.ExperienceOrbEntity || target instanceof net.minecraft.entity.item.ItemEntity)
/*      */           return false; 
/*      */         if (target instanceof LivingEntity && target.func_241845_aY() && target != getThrower() && ModEntityPredicates.getEnemyFactions(getThrower()).test(target))
/*      */           return ((LivingEntity)target).func_70685_l((Entity)this); 
/*      */         if (target instanceof ProjectileEntity && ((ProjectileEntity)target).func_234616_v_() != null && ((ProjectileEntity)target).func_234616_v_() == getThrower())
/*      */           return false; 
/*      */         return true;
/*      */       });
/*      */     this.collisionPredicate = ModEntityPredicates.IS_ALIVE_AND_SURVIVAL.and(e -> !(e instanceof xyz.pixelatedw.mineminenomi.entities.SphereEntity)).and(this.entityPredicate);
/*      */     this.lightningDischargeInterval = new Interval(10);
/*      */     this.onEntityImpactEvent = (hitEntity -> {
/*      */         if (this.firstEntityImpact)
/*      */           this.onBlockImpactEvent.onImpact(hitEntity.func_233580_cy_()); 
/*      */       });
/*      */     this.onBlockImpactEvent = (hit -> {
/*      */       
/*      */       });
/*      */     this.onTickEvent = (() -> {
/*      */       
/*      */       });
/*      */     this.withEffects = (() -> new EffectInstance[0]);
/*      */     this.ignorableBlocks = new ArrayList<>(Arrays.asList(Blocks.field_196800_gd, Blocks.field_150349_c, Blocks.field_196804_gh, Blocks.field_203198_aQ, Blocks.field_203214_jx, Blocks.field_203215_jy, Blocks.field_203199_aR, Blocks.field_150395_bd, Blocks.field_150488_af, Blocks.field_196555_aI, Blocks.field_196802_gf, (Block)ModBlocks.OPE.get()));
/*  218 */     this.maxLife = getLife();
/*  219 */     this.damage = 0.1F;
/*  221 */     setThrower(thrower);
/*  223 */     this.sourceHakiNature = sourceHakiNature;
/*  224 */     this.sourceTypes = new ArrayList<>(Arrays.asList(sourceTypes));
/*  225 */     this.sourceElement = sourceElement;
/*  226 */     this.source = new ModIndirectEntityDamageSource("ability_projectile", (Entity)this, (Entity)thrower).setSourceElement(this.sourceElement).setSourceTypes(this.sourceTypes).setHakiNature(this.sourceHakiNature).setProjectile();
/*  228 */     this.bypassingSource = new ModIndirectEntityDamageSource("ability_projectile", (Entity)this, (Entity)thrower).setProjectile().setPiercing(1.0F);
/*      */   }
/*      */   
/*      */   private AxisAlignedBB getDefaultBoundingBox() {
/*  238 */     AxisAlignedBB def = super.func_174813_aQ();
/*  240 */     if (def != null)
/*  241 */       return def; 
/*  244 */     return getDimensionsForge(Pose.STANDING).func_242286_a(func_213303_ch());
/*      */   }
/*      */   
/*      */   public AxisAlignedBB func_174813_aQ() {
/*  249 */     if (this.entityCollisionBox == null)
/*  250 */       this.entityCollisionBox = getDefaultBoundingBox(); 
/*  253 */     return new AxisAlignedBB(
/*  254 */         func_226277_ct_() - this.entityCollisionBox.func_216364_b() / 2.0D, 
/*  255 */         func_226278_cu_() - this.entityCollisionBox.func_216360_c() / 2.0D, 
/*  256 */         func_226281_cx_() - this.entityCollisionBox.func_216362_d() / 2.0D, 
/*  257 */         func_226277_ct_() + this.entityCollisionBox.func_216364_b() / 2.0D, 
/*  258 */         func_226278_cu_() + this.entityCollisionBox.func_216360_c() / 2.0D, 
/*  259 */         func_226281_cx_() + this.entityCollisionBox.func_216362_d() / 2.0D);
/*      */   }
/*      */   
/*      */   public void func_234617_x_() {
/*  264 */     if (this.hasVelocityRotation)
/*  265 */       super.func_234617_x_(); 
/*      */   }
/*      */   
/*      */   public void func_70071_h_() {
/*  271 */     super.func_70071_h_();
/*  273 */     if (!this.field_70170_p.field_72995_K) {
/*  274 */       tickDespawn();
/*  276 */       ProtectedArea area = ProtectedAreasData.get(this.field_70170_p).getProtectedArea((int)func_226277_ct_(), (int)func_226278_cu_(), (int)func_226281_cx_());
/*  278 */       if (area != null && !area.canUseAbility(this.parent)) {
/*  279 */         func_70106_y();
/*      */         return;
/*      */       } 
/*  284 */       if (!this.field_70170_p.isAreaLoaded(func_233580_cy_(), 1)) {
/*  285 */         func_70106_y();
/*      */         return;
/*      */       } 
/*  290 */       checkEntityCollision();
/*  291 */       checkBlockCollision();
/*  293 */       if (this.field_70173_aa % getTargetResetTime() == 0)
/*  294 */         clearTargets(); 
/*      */     } 
/*  298 */     this.onTickEvent.onTick();
/*      */   }
/*      */   
/*      */   private void checkEntityCollision() {
/*  302 */     Set<Entity> parentEntities = (Set<Entity>)this.field_70170_p.getPartEntities().stream()
/*  303 */       .map(PartEntity::getParent)
/*  304 */       .collect(Collectors.toSet());
/*  306 */     AxisAlignedBB boundingBox = getEntityCollisionBox();
/*  308 */     Vector3d velocity = func_213322_ci();
/*  309 */     Vector3d startPos = func_213303_ch();
/*  310 */     Vector3d endPos = startPos.func_178787_e(velocity);
/*  312 */     double stepSize = Math.max(boundingBox.func_216364_b(), Math.max(boundingBox.func_216360_c(), boundingBox.func_216362_d()));
/*  314 */     if (stepSize == 0.0D)
/*      */       return; 
/*  318 */     double steps = (velocity.func_72433_c() + 1.0D) / stepSize;
/*  320 */     Vector3d stepDirection = velocity.func_72432_b().func_186678_a(stepSize);
/*  322 */     Vector3d currentPos = startPos;
/*  324 */     for (int i = 0; (double)i < steps; i++) {
/*  325 */       Vector3d nextPos = currentPos.func_178787_e(stepDirection);
/*  327 */       if (Math.abs(currentPos.field_72450_a - nextPos.field_72450_a) > Math.abs(currentPos.field_72450_a - endPos.field_72450_a))
/*  328 */         nextPos = new Vector3d(endPos.field_72450_a, nextPos.field_72448_b, nextPos.field_72449_c); 
/*  331 */       if (Math.abs(currentPos.field_72448_b - nextPos.field_72448_b) > Math.abs(currentPos.field_72448_b - endPos.field_72448_b))
/*  332 */         nextPos = new Vector3d(nextPos.field_72450_a, endPos.field_72448_b, nextPos.field_72449_c); 
/*  335 */       if (Math.abs(currentPos.field_72449_c - nextPos.field_72449_c) > Math.abs(currentPos.field_72449_c - endPos.field_72449_c))
/*  336 */         nextPos = new Vector3d(nextPos.field_72450_a, nextPos.field_72448_b, endPos.field_72449_c); 
/*  339 */       Vector3d from = currentPos.func_178786_a(boundingBox.func_216364_b() / 2.0D, boundingBox.func_216360_c() / 2.0D, boundingBox.func_216362_d() / 2.0D);
/*  340 */       Vector3d to = nextPos.func_72441_c(boundingBox.func_216364_b() / 2.0D, boundingBox.func_216360_c() / 2.0D, boundingBox.func_216362_d() / 2.0D);
/*  343 */       if (this.firstEntityImpact || this.canPassThroughEntities) {
/*  344 */         AxisAlignedBB stepBoundingBox = new AxisAlignedBB(from, to);
/*  346 */         List<Entity> entityList = WyHelper.getNearbyEntities((IWorld)this.field_70170_p, stepBoundingBox, this.collisionPredicate, new Class<?>[] { Entity.class });
/*  348 */         for (Entity target : entityList) {
/*  349 */           if (parentEntities.contains(target))
/*      */             continue; 
/*  353 */           onModHit(new EntityRayTraceResult(target));
/*      */         } 
/*      */       } 
/*  357 */       currentPos = nextPos;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void checkBlockCollision() {
/*  362 */     AxisAlignedBB boundingBox = getBlockCollisionBox();
/*  364 */     Vector3d velocity = func_213322_ci();
/*  365 */     Vector3d startPos = func_213303_ch();
/*  366 */     Vector3d endPos = startPos.func_178787_e(velocity);
/*  368 */     double stepSize = Math.max(boundingBox.func_216364_b(), Math.max(boundingBox.func_216360_c(), boundingBox.func_216362_d()));
/*  370 */     if (stepSize == 0.0D)
/*      */       return; 
/*  374 */     double steps = (velocity.func_72433_c() + 1.0D) / stepSize;
/*  376 */     Vector3d stepDirection = velocity.func_72432_b().func_186678_a(stepSize);
/*  378 */     Vector3d currentPos = startPos;
/*  380 */     for (int i = 0; (double)i < steps; i++) {
/*  381 */       Vector3d nextPos = currentPos.func_178787_e(stepDirection);
/*  383 */       if (Math.abs(currentPos.field_72450_a - nextPos.field_72450_a) > Math.abs(currentPos.field_72450_a - endPos.field_72450_a))
/*  384 */         nextPos = new Vector3d(endPos.field_72450_a, nextPos.field_72448_b, nextPos.field_72449_c); 
/*  387 */       if (Math.abs(currentPos.field_72448_b - nextPos.field_72448_b) > Math.abs(currentPos.field_72448_b - endPos.field_72448_b))
/*  388 */         nextPos = new Vector3d(nextPos.field_72450_a, endPos.field_72448_b, nextPos.field_72449_c); 
/*  391 */       if (Math.abs(currentPos.field_72449_c - nextPos.field_72449_c) > Math.abs(currentPos.field_72449_c - endPos.field_72449_c))
/*  392 */         nextPos = new Vector3d(nextPos.field_72450_a, nextPos.field_72448_b, endPos.field_72449_c); 
/*  395 */       Vector3d from = currentPos.func_178786_a(boundingBox.func_216364_b() / 2.0D, boundingBox.func_216360_c() / 2.0D, boundingBox.func_216362_d() / 2.0D);
/*  396 */       Vector3d to = nextPos.func_72441_c(boundingBox.func_216364_b() / 2.0D, boundingBox.func_216360_c() / 2.0D, boundingBox.func_216362_d() / 2.0D);
/*  398 */       BlockRayTraceResult result = this.field_70170_p.func_217299_a(new RayTraceContext(from, to, RayTraceContext.BlockMode.COLLIDER, RayTraceContext.FluidMode.NONE, (Entity)this));
/*  400 */       if (result.func_216346_c() == RayTraceResult.Type.BLOCK) {
/*  401 */         nextPos = result.func_216347_e();
/*  403 */         onModHit((RayTraceResult)result);
/*      */       } 
/*  406 */       currentPos = nextPos;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void func_234612_a_(Entity thrower, float pX, float pY, float pZ, float velocity, float inaccuracy) {
/*  412 */     inaccuracy = Math.max(inaccuracy, 0.0F);
/*  414 */     ProjectileShootEvent event = new ProjectileShootEvent(this, velocity, inaccuracy);
/*  415 */     if (MinecraftForge.EVENT_BUS.post(event))
/*      */       return; 
/*  419 */     clearTargets();
/*  421 */     if (thrower instanceof MobEntity && ((MobEntity)thrower).func_70638_az() != null) {
/*  422 */       LivingEntity target = ((MobEntity)thrower).func_70638_az();
/*  423 */       float x = (float)(target.func_226277_ct_() - thrower.func_226277_ct_());
/*  424 */       float z = (float)(target.func_226281_cx_() - thrower.func_226281_cx_());
/*  425 */       float angle = (float)Math.toDegrees(Math.atan2((double)x, (double)z));
/*  426 */       pY = -angle;
/*      */     } 
/*  429 */     float f = -MathHelper.func_76126_a(pY * 0.017453292F) * MathHelper.func_76134_b(pX * 0.017453292F);
/*  430 */     float f1 = -MathHelper.func_76126_a((pX + pZ) * 0.017453292F);
/*  431 */     float f2 = MathHelper.func_76134_b(pY * 0.017453292F) * MathHelper.func_76134_b(pX * 0.017453292F);
/*  432 */     func_70186_c((double)f, (double)f1, (double)f2, velocity, inaccuracy);
/*      */   }
/*      */   
/*      */   public void shootFromRotation(float pX, float pY, float pZ, float velocity, float inaccuracy) {
/*  437 */     ProjectileShootEvent event = new ProjectileShootEvent(this, velocity, inaccuracy);
/*  438 */     if (MinecraftForge.EVENT_BUS.post(event))
/*      */       return; 
/*  441 */     clearTargets();
/*  442 */     float f = -MathHelper.func_76126_a(pY * 0.017453292F) * MathHelper.func_76134_b(pX * 0.017453292F);
/*  443 */     float f1 = -MathHelper.func_76126_a((pX + pZ) * 0.017453292F);
/*  444 */     float f2 = MathHelper.func_76134_b(pY * 0.017453292F) * MathHelper.func_76134_b(pX * 0.017453292F);
/*  445 */     func_70186_c((double)f, (double)f1, (double)f2, velocity, inaccuracy);
/*  446 */     AbilityHelper.setDeltaMovement((Entity)this, func_213322_ci());
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public void shoot(Entity thrower, float yRotIn, float xRotIn, float pitchOffset, float velocity, float inaccuracy) {
/*  455 */     func_234612_a_(thrower, yRotIn, xRotIn, pitchOffset, velocity, inaccuracy);
/*      */   }
/*      */   
/*      */   public boolean func_233566_aG_() {
/*  460 */     if (func_70090_H())
/*  461 */       func_71061_d_(); 
/*  463 */     return false;
/*      */   }
/*      */   
/*      */   public void tickDespawn() {
/*  467 */     if (!this.field_70170_p.field_72995_K) {
/*  468 */       if (getLife() <= 0) {
/*  469 */         setLife(getMaxLife());
/*  470 */         func_70106_y();
/*      */         return;
/*      */       } 
/*  474 */       setLife(getLife() - 1);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void onModHit(RayTraceResult hit) {
/*  480 */     if (!func_70089_S())
/*      */       return; 
/*  484 */     if (this.field_70170_p.field_72995_K)
/*      */       return; 
/*  488 */     FluidState fluidState = null;
/*  490 */     if (hit.func_216346_c() == RayTraceResult.Type.ENTITY && this.canCollideWithEntities) {
/*  491 */       EntityRayTraceResult entityHit = (EntityRayTraceResult)hit;
/*  493 */       Entity owner = func_234616_v_();
/*  495 */       if (owner != null && owner instanceof LivingEntity) {
/*  496 */         LivingEntity livingOwner = (LivingEntity)owner;
/*  497 */         if (entityHit.func_216348_a() instanceof PartEntity) {
/*  498 */           PartEntity<? extends Entity> hitEntity = (PartEntity<? extends Entity>)entityHit.func_216348_a();
/*  500 */           if (hitEntity.getParent() == getThrower() && !this.canHurtThrower)
/*      */             return; 
/*  504 */           ProjectileHitEvent event = new ProjectileHitEvent(this, hit);
/*  506 */           if (MinecraftForge.EVENT_BUS.post(event))
/*      */             return; 
/*  510 */           if (!this.entityDamaged && !this.targets.contains(Integer.valueOf(hitEntity.getEntity().func_145782_y())) && hitEntity.getEntity().func_70089_S()) {
/*  511 */             if (this.source == null)
/*  512 */               this.source = new ModIndirectEntityDamageSource("ability_projectile", (Entity)this, (Entity)livingOwner).setProjectile(); 
/*  515 */             if (hitEntity.getParent() instanceof LivingEntity) {
/*  516 */               LivingEntity parent = (LivingEntity)hitEntity.getParent();
/*  518 */               if (!canBlockDamageSource((DamageSource)this.source, parent)) {
/*  519 */                 if (this.armorPiercing > 0.0F) {
/*  520 */                   this.entityDamaged = hitEntity.func_70097_a((DamageSource)this.source, this.damage);
/*  522 */                 } else if (this.damage == 0.0F && this.isFake) {
/*  523 */                   this.entityDamaged = true;
/*      */                 } else {
/*  525 */                   this.entityDamaged = hitEntity.func_70097_a((DamageSource)this.source, this.damage);
/*      */                 } 
/*      */               } else {
/*  529 */                 ItemStack stack = parent.func_184586_b(parent.func_184600_cs());
/*  531 */                 if (stack.func_77973_b() instanceof net.minecraft.item.ShieldItem)
/*  532 */                   stack.func_222118_a((int)(getDamage() + 17.0F), parent, entity -> 
/*  533 */                       entity.func_213334_d(parent.func_184600_cs())); 
/*      */               } 
/*      */             } 
/*      */           } 
/*  540 */           if (this.entityDamaged) {
/*  541 */             if (func_70027_ad())
/*  542 */               hitEntity.func_70015_d(5); 
/*  545 */             if (hitEntity.getParent() instanceof LivingEntity) {
/*  546 */               LivingEntity parent = (LivingEntity)hitEntity.getParent();
/*  548 */               triggerEffects(parent);
/*  550 */               this.onEntityImpactEvent.onImpact(parent);
/*  552 */               this.firstEntityImpact = false;
/*  554 */               if (this.changeHurtTime) {
/*  555 */                 IEntityStats entityStatsProps = EntityStatsCapability.get(parent);
/*  557 */                 entityStatsProps.setInvulnerableTime(this.hurtTime);
/*  559 */                 hitEntity.field_70172_ad = 0;
/*      */               } 
/*      */             } 
/*  563 */             if (this.knockbackStrength > 0) {
/*  564 */               Vector3d v3d = func_213322_ci().func_216372_d(1.0D, 0.0D, 1.0D).func_72432_b().func_186678_a((double)this.knockbackStrength * 0.6D);
/*  566 */               if (v3d.func_189985_c() > 0.0D)
/*  567 */                 hitEntity.func_70024_g(v3d.field_72450_a, 0.1D, v3d.field_72449_c); 
/*      */             } 
/*  571 */             if (!this.canPassThroughEntities) {
/*  572 */               func_70106_y();
/*      */               return;
/*      */             } 
/*  576 */             this.targets.add(Integer.valueOf(entityHit.func_216348_a().func_145782_y()));
/*  577 */             this.entityDamaged = false;
/*      */           } 
/*  580 */         } else if (entityHit.func_216348_a() instanceof LivingEntity) {
/*  581 */           LivingEntity hitEntity = (LivingEntity)entityHit.func_216348_a();
/*  583 */           if (hitEntity == getThrower() && !this.canHurtThrower)
/*      */             return; 
/*  587 */           ProjectileHitEvent event = new ProjectileHitEvent(this, hit);
/*  589 */           if (MinecraftForge.EVENT_BUS.post(event))
/*      */             return; 
/*  593 */           if (this.damage < 0.0F) {
/*  594 */             func_70106_y();
/*      */             return;
/*      */           } 
/*  598 */           if (!this.entityDamaged && !this.targets.contains(Integer.valueOf(hitEntity.getEntity().func_145782_y())) && hitEntity.getEntity().func_70089_S()) {
/*  599 */             if (this.source == null)
/*  600 */               this.source = new ModIndirectEntityDamageSource("ability_projectile", (Entity)this, (Entity)livingOwner).setProjectile(); 
/*  603 */             if (!canBlockDamageSource((DamageSource)this.source, hitEntity)) {
/*  604 */               float damage = (float)((double)this.damage * EntityStatsCapability.get(livingOwner).getDamageMultiplier());
/*  605 */               if (this.armorPiercing > 0.0F) {
/*  606 */                 this.entityDamaged = hitEntity.func_70097_a((DamageSource)this.source, damage);
/*  608 */               } else if (damage == 0.0F && this.isFake) {
/*  609 */                 this.entityDamaged = true;
/*      */               } else {
/*  611 */                 this.entityDamaged = hitEntity.func_70097_a((DamageSource)this.source, damage);
/*      */               } 
/*      */             } else {
/*  615 */               ItemStack stack = hitEntity.func_184586_b(hitEntity.func_184600_cs());
/*  617 */               if (stack.func_77973_b() instanceof net.minecraft.item.ShieldItem)
/*  618 */                 stack.func_222118_a((int)(getDamage() + 17.0F), hitEntity, entity -> 
/*  619 */                     entity.func_213334_d(hitEntity.func_184600_cs())); 
/*      */             } 
/*      */           } 
/*  625 */           if (this.entityDamaged) {
/*  626 */             if (func_70027_ad())
/*  627 */               hitEntity.func_70015_d(5); 
/*  630 */             triggerEffects(hitEntity);
/*  632 */             this.onEntityImpactEvent.onImpact(hitEntity);
/*  634 */             this.firstEntityImpact = false;
/*  653 */             if (this.knockbackStrength > 0) {
/*  654 */               Vector3d v3d = func_213322_ci().func_216372_d(1.0D, 0.0D, 1.0D).func_72432_b().func_186678_a((double)this.knockbackStrength * 0.6D);
/*  656 */               if (v3d.func_189985_c() > 0.0D)
/*  657 */                 hitEntity.func_70024_g(v3d.field_72450_a, 0.1D, v3d.field_72449_c); 
/*      */             } 
/*  661 */             if (this.changeHurtTime) {
/*  662 */               IEntityStats entityStatsProps = EntityStatsCapability.get(hitEntity);
/*  664 */               entityStatsProps.setInvulnerableTime(this.hurtTime);
/*  666 */               hitEntity.field_70172_ad = 0;
/*      */             } 
/*  669 */             if (!this.canPassThroughEntities) {
/*  670 */               func_70106_y();
/*      */               return;
/*      */             } 
/*  674 */             this.targets.add(Integer.valueOf(entityHit.func_216348_a().func_145782_y()));
/*  675 */             this.entityDamaged = false;
/*      */           } 
/*  678 */         } else if (entityHit.func_216348_a() instanceof AbilityProjectileEntity) {
/*  679 */           AbilityProjectileEntity entity = (AbilityProjectileEntity)entityHit.func_216348_a();
/*  681 */           onProjectileCollision(this, entity);
/*      */         } else {
/*  684 */           Entity hitEntity = entityHit.func_216348_a();
/*  686 */           ProjectileHitEvent event = new ProjectileHitEvent(this, hit);
/*  688 */           if (MinecraftForge.EVENT_BUS.post(event))
/*      */             return; 
/*  692 */           if (this.damage < 0.0F) {
/*  693 */             func_70106_y();
/*      */             return;
/*      */           } 
/*  697 */           if (this.source != null)
/*  698 */             this.entityDamaged = hitEntity.func_70097_a((DamageSource)this.source, this.damage); 
/*  701 */           if (this.entityDamaged) {
/*  702 */             if (func_70027_ad())
/*  703 */               hitEntity.func_70015_d(5); 
/*  706 */             this.firstEntityImpact = false;
/*  708 */             if (this.knockbackStrength > 0) {
/*  709 */               Vector3d v3d = func_213322_ci().func_216372_d(1.0D, 0.0D, 1.0D).func_72432_b().func_186678_a((double)this.knockbackStrength * 0.6D);
/*  711 */               if (v3d.func_189985_c() > 0.0D)
/*  712 */                 hitEntity.func_70024_g(v3d.field_72450_a, 0.1D, v3d.field_72449_c); 
/*      */             } 
/*  716 */             if (!this.canPassThroughEntities) {
/*  717 */               func_70106_y();
/*      */               return;
/*      */             } 
/*  721 */             this.targets.add(Integer.valueOf(entityHit.func_216348_a().func_145782_y()));
/*  722 */             this.entityDamaged = false;
/*      */           } 
/*      */         } 
/*      */       } 
/*  727 */     } else if (hit.func_216346_c() == RayTraceResult.Type.BLOCK && this.canCollideWithBlocks) {
/*  728 */       if (this.hasBlockDestructionLimit && this.blocksAffected >= this.blocksAffectedLimit) {
/*  729 */         if (this.removeOnBlockLimit)
/*  730 */           func_70106_y(); 
/*      */         return;
/*      */       } 
/*  736 */       BlockRayTraceResult blockHit = (BlockRayTraceResult)hit;
/*  738 */       fluidState = this.field_70170_p.func_204610_c(blockHit.func_216350_a());
/*  740 */       if (fluidState != null && fluidState.func_206884_a((ITag)FluidTags.field_206959_a) && getParent() != null && getParent().getCategory() == AbilityCategory.DEVIL_FRUITS) {
/*  741 */         func_70106_y();
/*      */         return;
/*      */       } 
/*  746 */       ProjectileHitEvent event = new ProjectileHitEvent(this, hit);
/*  748 */       if (MinecraftForge.EVENT_BUS.post(event))
/*      */         return; 
/*  752 */       BlockState state = this.field_70170_p.func_180495_p(blockHit.func_216350_a());
/*  753 */       if (blockHit.func_216354_b() == null) {
/*  754 */         Direction ownerDirection = (getThrower() != null && getThrower().func_70089_S()) ? getThrower().func_174811_aO() : Direction.UP;
/*  755 */         blockHit = blockHit.func_216351_a(ownerDirection);
/*      */       } 
/*  758 */       if (blockHit.func_216354_b() != null)
/*  759 */         state.func_215690_a(this.field_70170_p, state, blockHit, (ProjectileEntity)this); 
/*  762 */       boolean isVanillaBarrier = (state.func_177230_c() == Blocks.field_180401_cv && !WyHelper.isInChallengeDimension(this.field_70170_p));
/*  763 */       if (!passedThroughIgnorableBlock(blockHit.func_216350_a())) {
/*  764 */         boolean isBariProj = (state.func_177230_c() == ModBlocks.BARRIER.get() && func_200600_R() != BariProjectiles.BARRIERBILITY_STAIRS.get());
/*  766 */         if (isVanillaBarrier || isBariProj || state.func_177230_c().func_203417_a((ITag)ModTags.Blocks.KAIROSEKI)) {
/*  767 */           this.onBlockImpactEvent.onImpact(blockHit.func_216350_a());
/*  768 */           func_70106_y();
/*      */           return;
/*      */         } 
/*  773 */         boolean passThroughBarrier = (state.func_177230_c() == Blocks.field_180401_cv && WyHelper.isInChallengeDimension(this.field_70170_p));
/*  774 */         if (!passThroughBarrier && !this.canPassThroughBlocks) {
/*  775 */           this.onBlockImpactEvent.onImpact(blockHit.func_216350_a());
/*  777 */           boolean isAirBlock = this.field_70170_p.func_175623_d(blockHit.func_216350_a());
/*  778 */           if (!isAirBlock)
/*  779 */             func_70106_y(); 
/*      */         } 
/*  787 */         this.blocksAffected = (int)((float)this.blocksAffected + state.func_185887_b((IBlockReader)this.field_70170_p, blockHit.func_216350_a()));
/*      */       } 
/*      */     } 
/*  791 */     if (getThrower() != null) {
/*  792 */       boolean highlightCheck = (isAffectedByHaki() && HakiHelper.isProjectileHaoshokuInfused((ProjectileEntity)this));
/*  794 */       if (highlightCheck && (fluidState == null || fluidState.func_206888_e()) && this.lightningDischargeInterval.canTick()) {
/*  795 */         Color clientRGB = WyHelper.intToRGB(HakiHelper.getHaoshokuColour(getThrower()), 50);
/*  797 */         LightningDischargeEntity discharge = new LightningDischargeEntity((Entity)this, func_226277_ct_(), func_226278_cu_() + 1.5D, func_226281_cx_(), this.field_70177_z, this.field_70125_A);
/*  799 */         discharge.setAliveTicks(15);
/*  800 */         discharge.setLightningLength(6.0F);
/*  801 */         discharge.setColor(new Color(0, 0, 0, 100));
/*  802 */         discharge.setOutlineColor(clientRGB);
/*  803 */         discharge.setRenderTransparent();
/*  804 */         discharge.setDetails(4);
/*  805 */         discharge.setDensity(4);
/*  806 */         discharge.setSize(getDamage() / 10.0F);
/*  807 */         discharge.setSkipSegments(1);
/*  809 */         (getThrower()).field_70170_p.func_217376_c((Entity)discharge);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void onProjectileCollision(AbilityProjectileEntity owner, AbilityProjectileEntity target) {
/*  815 */     if (!(owner.func_234616_v_() instanceof LivingEntity) || !(target.func_234616_v_() instanceof LivingEntity))
/*      */       return; 
/*  819 */     float ownerDamage = FactionEvents.applyDamageBonus((LivingEntity)owner.func_234616_v_(), owner.getDamageSource(), owner.getDamage());
/*  820 */     float targetDamage = FactionEvents.applyDamageBonus((LivingEntity)target.func_234616_v_(), target.getDamageSource(), target.getDamage());
/*  822 */     boolean isOwnerDamageLarger = (ownerDamage >= targetDamage);
/*  823 */     boolean isTargetDamageLarger = (targetDamage >= ownerDamage);
/*  825 */     if (isOwnerDamageLarger)
/*  826 */       target.func_70106_y(); 
/*  829 */     if (isTargetDamageLarger)
/*  830 */       owner.func_70106_y(); 
/*      */   }
/*      */   
/*      */   public boolean func_241845_aY() {
/*  836 */     return false;
/*      */   }
/*      */   
/*      */   public void addBlockToIgnore(Block... blocks) {
/*  840 */     for (Block block : blocks) {
/*  841 */       if (!this.ignorableBlocks.contains(block))
/*  842 */         this.ignorableBlocks.add(block); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void triggerEffects(LivingEntity hitEntity) {
/*  848 */     if ((this.withEffects.getEffects()).length > 0)
/*  849 */       for (EffectInstance instance : this.withEffects.getEffects())
/*  850 */         hitEntity.func_195064_c(instance);  
/*      */   }
/*      */   
/*      */   public boolean canBlockDamageSource(DamageSource damageSource, LivingEntity target) {
/*  856 */     if (damageSource == null)
/*  857 */       return false; 
/*  860 */     ProjectileBlockEvent event = new ProjectileBlockEvent(damageSource.func_76364_f());
/*  862 */     boolean flag = event.canBlock();
/*  864 */     if (!damageSource.func_76363_c() && target.func_184585_cz() && flag) {
/*  865 */       Vector3d Vector3d2 = damageSource.func_188404_v();
/*  867 */       if (Vector3d2 != null) {
/*  868 */         Vector3d Vector3d = func_70040_Z();
/*  869 */         Vector3d Vector3d1 = Vector3d2.func_178788_d(new Vector3d(target.func_226277_ct_(), target.func_226278_cu_(), target.func_226281_cx_())).func_216371_e().func_72432_b();
/*  871 */         Vector3d1 = new Vector3d(Vector3d1.field_72450_a, 0.0D, Vector3d1.field_72449_c);
/*  873 */         return (Vector3d1.func_72430_b(Vector3d) < 0.0D);
/*      */       } 
/*      */     } 
/*  877 */     return false;
/*      */   }
/*      */   
/*      */   public <T extends ModDamageSource> T getDamageSource() {
/*  881 */     return (T)this.source;
/*      */   }
/*      */   
/*      */   public void setDamageSource(ModDamageSource source) {
/*  885 */     this.source = source;
/*      */   }
/*      */   
/*      */   private boolean passedThroughIgnorableBlock(BlockPos pos) {
/*  889 */     FluidState fluidState = this.field_70170_p.func_204610_c(pos);
/*  891 */     if (!fluidState.func_206888_e())
/*  892 */       return true; 
/*  895 */     return this.ignorableBlocks.contains(this.field_70170_p.func_180495_p(pos).func_177230_c());
/*      */   }
/*      */   
/*      */   public void func_70106_y() {
/*  900 */     super.func_70106_y();
/*      */   }
/*      */   
/*      */   public void func_70037_a(CompoundNBT compound) {
/*  905 */     super.func_70037_a(compound);
/*  907 */     setLife(compound.func_74762_e("life"));
/*  909 */     this.maxLife = compound.func_74762_e("maxLife");
/*  910 */     this.hurtTime = compound.func_74762_e("hurtTime");
/*  911 */     this.knockbackStrength = compound.func_74762_e("knockbackStrength");
/*  912 */     this.damage = compound.func_74760_g("damage");
/*  913 */     this.gravity = compound.func_74760_g("gravity");
/*  914 */     this.hasVelocityRotation = compound.func_74767_n("hasVelocityRotation");
/*  916 */     this.canPassThroughBlocks = compound.func_74767_n("canPassThroughBlocks");
/*  917 */     this.canPassThroughEntities = compound.func_74767_n("canPassThroughEntities");
/*  918 */     this.canGetStuckInGround = compound.func_74767_n("canGetStuckInGround");
/*  919 */     this.changeHurtTime = compound.func_74767_n("changeHurtTime");
/*  920 */     this.armorPiercing = compound.func_74760_g("armorPiercing");
/*  921 */     this.canHurtThrower = compound.func_74767_n("canHurtThrower");
/*  922 */     this.field_70180_af.func_187227_b(OWNER, Integer.valueOf(compound.func_74762_e("ownerUUID")));
/*  923 */     this.sourceElement = SourceElement.values()[compound.func_74762_e("sourceElement")];
/*  924 */     this.sourceHakiNature = SourceHakiNature.values()[compound.func_74762_e("sourceHakiNature")];
/*  926 */     int[] sourceTypesOrdinal = compound.func_74759_k("sourceTypes");
/*  928 */     for (int i = 0; i < sourceTypesOrdinal.length; i++) {
/*  929 */       SourceType sourceType = SourceType.values()[sourceTypesOrdinal[i]];
/*  931 */       if (!this.sourceTypes.contains(sourceType))
/*  932 */         this.sourceTypes.add(sourceType); 
/*      */     } 
/*  936 */     this.canCollideWithEntities = compound.func_74767_n("canCollideWithEntities");
/*  937 */     this.canCollideWithBlocks = compound.func_74767_n("canCollideWithBlocks");
/*  938 */     this.blocksAffectedLimit = compound.func_74762_e("blocksAffectedLimit");
/*  939 */     this.blocksAffected = compound.func_74762_e("blocksAffected");
/*  940 */     this.removeOnBlockLimit = compound.func_74767_n("removeOnBlockLimit");
/*  941 */     this.hasBlockDestructionLimit = compound.func_74767_n("hasBlockDestructionLimit");
/*      */   }
/*      */   
/*      */   public void func_213281_b(CompoundNBT compound) {
/*  946 */     super.func_213281_b(compound);
/*  948 */     compound.func_74768_a("life", getLife());
/*  949 */     compound.func_74768_a("maxLife", this.maxLife);
/*  950 */     compound.func_74768_a("hurtTime", this.hurtTime);
/*  951 */     compound.func_74768_a("knockbackStrength", this.knockbackStrength);
/*  952 */     compound.func_74776_a("damage", this.damage);
/*  953 */     compound.func_74776_a("gravity", this.gravity);
/*  954 */     compound.func_74757_a("hasVelocityRotation", this.hasVelocityRotation);
/*  955 */     compound.func_74757_a("canPassThroughBlocks", this.canPassThroughBlocks);
/*  956 */     compound.func_74757_a("canPassThroughEntities", this.canPassThroughEntities);
/*  957 */     compound.func_74757_a("canGetStuckInGround", this.canGetStuckInGround);
/*  958 */     compound.func_74757_a("changeHurtTime", this.changeHurtTime);
/*  959 */     compound.func_74776_a("armorPiercing", this.armorPiercing);
/*  960 */     compound.func_74757_a("canHurtThrower", this.canHurtThrower);
/*  961 */     compound.func_74768_a("ownerUUID", ((Integer)this.field_70180_af.func_187225_a(OWNER)).intValue());
/*  962 */     compound.func_74768_a("sourceElement", this.sourceElement.ordinal());
/*  963 */     compound.func_74768_a("sourceHakiNature", this.sourceHakiNature.ordinal());
/*  964 */     compound.func_74783_a("sourceTypes", this.sourceTypes.stream().mapToInt(Enum::ordinal).toArray());
/*  965 */     compound.func_74757_a("canCollideWithEntities", this.canCollideWithEntities);
/*  966 */     compound.func_74757_a("canCollideWithBlocks", this.canCollideWithBlocks);
/*  967 */     compound.func_74768_a("blocksAffectedLimit", this.blocksAffectedLimit);
/*  968 */     compound.func_74768_a("blocksAffected", this.blocksAffected);
/*  969 */     compound.func_74757_a("removeOnBlockLimit", this.removeOnBlockLimit);
/*  970 */     compound.func_74757_a("hasBlockDestructionLimit", this.hasBlockDestructionLimit);
/*      */   }
/*      */   
/*      */   protected float func_70185_h() {
/*  976 */     return this.gravity;
/*      */   }
/*      */   
/*      */   public boolean func_180427_aV() {
/*  981 */     return true;
/*      */   }
/*      */   
/*      */   public void clearTargets() {
/*  985 */     this.targets.clear();
/*      */   }
/*      */   
/*      */   public void func_70088_a() {
/*  990 */     this.field_70180_af.func_187214_a(LIFE, Integer.valueOf(64));
/*  991 */     this.field_70180_af.func_187214_a(OWNER, Integer.valueOf(-1));
/*  992 */     this.field_70180_af.func_187214_a(IS_GLOWING, Boolean.valueOf(false));
/*      */   }
/*      */   
/*      */   public IPacket<?> func_213297_N() {
/*  997 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*      */   }
/*      */   
/*      */   public void writeSpawnData(PacketBuffer buffer) {
/* 1009 */     buffer.writeDouble(this.entityCollisionBox.func_216364_b());
/* 1010 */     buffer.writeDouble(this.entityCollisionBox.func_216360_c());
/* 1011 */     buffer.writeDouble(this.entityCollisionBox.func_216362_d());
/* 1012 */     buffer.writeDouble(this.blockCollisionBox.func_216364_b());
/* 1013 */     buffer.writeDouble(this.blockCollisionBox.func_216360_c());
/* 1014 */     buffer.writeDouble(this.blockCollisionBox.func_216362_d());
/* 1015 */     buffer.writeInt(this.maxLife);
/* 1016 */     buffer.writeInt((func_234616_v_() != null) ? func_234616_v_().func_145782_y() : -1);
/* 1017 */     buffer.writeInt(this.sourceElement.ordinal());
/* 1018 */     buffer.writeInt(this.sourceHakiNature.ordinal());
/* 1019 */     buffer.writeInt(this.sourceTypes.size());
/* 1021 */     for (SourceType sourceType : this.sourceTypes)
/* 1022 */       buffer.writeInt(sourceType.ordinal()); 
/* 1025 */     buffer.writeBoolean(this.hasVelocityRotation);
/*      */   }
/*      */   
/*      */   public void readSpawnData(PacketBuffer buffer) {
/* 1030 */     setEntityCollisionSize(buffer.readDouble(), buffer.readDouble(), buffer.readDouble());
/* 1031 */     setBlockCollisionSize(buffer.readDouble(), buffer.readDouble(), buffer.readDouble());
/* 1032 */     this.maxLife = buffer.readInt();
/* 1033 */     func_212361_a(this.field_70170_p.func_73045_a(buffer.readInt()));
/* 1034 */     this.sourceElement = SourceElement.values()[buffer.readInt()];
/* 1035 */     this.sourceHakiNature = SourceHakiNature.values()[buffer.readInt()];
/* 1037 */     int size = buffer.readInt();
/* 1039 */     for (int i = 0; i < size; i++) {
/* 1040 */       SourceType sourceType = SourceType.values()[buffer.readInt()];
/* 1042 */       if (!this.sourceTypes.contains(sourceType))
/* 1043 */         this.sourceTypes.add(sourceType); 
/*      */     } 
/* 1047 */     this.hasVelocityRotation = buffer.readBoolean();
/*      */   }
/*      */   
/*      */   public void setThrower(LivingEntity entity) {
/* 1055 */     this.field_70180_af.func_187227_b(OWNER, Integer.valueOf(entity.func_145782_y()));
/* 1057 */     func_212361_a((Entity)entity);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getThrower() {
/* 1062 */     if (func_234616_v_() instanceof LivingEntity)
/* 1063 */       return (LivingEntity)func_234616_v_(); 
/* 1065 */     return null;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public Entity func_234616_v_() {
/* 1073 */     return (func_184212_Q().func_187225_a(OWNER) != null && this.field_70170_p.func_73045_a(((Integer)func_184212_Q().func_187225_a(OWNER)).intValue()) instanceof LivingEntity) ? this.field_70170_p.func_73045_a(((Integer)func_184212_Q().func_187225_a(OWNER)).intValue()) : super.func_234616_v_();
/*      */   }
/*      */   
/*      */   public void setKnockbackStrength(int knockbackStrength) {
/* 1078 */     this.knockbackStrength = knockbackStrength;
/*      */   }
/*      */   
/*      */   public void setGlowing() {
/* 1083 */     this.field_70180_af.func_187227_b(IS_GLOWING, Boolean.valueOf(true));
/*      */   }
/*      */   
/*      */   public boolean func_225510_bt_() {
/* 1088 */     return (super.func_225510_bt_() || (Boolean)this.field_70180_af.func_187225_a(IS_GLOWING));
/*      */   }
/*      */   
/*      */   public AxisAlignedBB getEntityCollisionBox() {
/* 1092 */     return this.entityCollisionBox;
/*      */   }
/*      */   
/*      */   public void setEntityCollisionSize(double val) {
/* 1096 */     setEntityCollisionSize(val, val, val);
/*      */   }
/*      */   
/*      */   public void setEntityCollisionSize(double x, double y, double z) {
/* 1100 */     this.entityCollisionBox = new AxisAlignedBB(-x / 2.0D, -y / 2.0D, -z / 2.0D, x / 2.0D, y / 2.0D, z / 2.0D);
/* 1102 */     if (!this.field_70170_p.field_72995_K)
/* 1103 */       WyNetwork.sendToAllTrackingAndSelf(new SUpdateProjEntityCollisionBox(func_145782_y(), this.entityCollisionBox.func_216364_b(), this.entityCollisionBox.func_216360_c(), this.entityCollisionBox.func_216362_d()), (Entity)getThrower()); 
/*      */   }
/*      */   
/*      */   public AxisAlignedBB getBlockCollisionBox() {
/* 1108 */     return this.blockCollisionBox;
/*      */   }
/*      */   
/*      */   public void setBlockCollisionSize(double val) {
/* 1112 */     setBlockCollisionSize(val, val, val);
/*      */   }
/*      */   
/*      */   public void setBlockCollisionSize(double x, double y, double z) {
/* 1116 */     this.blockCollisionBox = new AxisAlignedBB(-x / 2.0D, -y / 2.0D, -z / 2.0D, x / 2.0D, y / 2.0D, z / 2.0D);
/* 1118 */     if (!this.field_70170_p.field_72995_K)
/* 1119 */       WyNetwork.sendToAllTrackingAndSelf(new SUpdateProjBlockCollisionBox(func_145782_y(), this.blockCollisionBox.func_216364_b(), this.blockCollisionBox.func_216360_c(), this.blockCollisionBox.func_216362_d()), (Entity)getThrower()); 
/*      */   }
/*      */   
/*      */   public int getLife() {
/* 1124 */     return (Integer)this.field_70180_af.func_187225_a(LIFE);
/*      */   }
/*      */   
/*      */   public int getMaxLife() {
/* 1128 */     return this.maxLife;
/*      */   }
/*      */   
/*      */   public void setMaxLife(int life) {
/* 1132 */     this.maxLife = life;
/* 1134 */     setLife(this.maxLife);
/*      */   }
/*      */   
/*      */   public void setLife(int life) {
/* 1138 */     this.field_70180_af.func_187227_b(LIFE, Integer.valueOf(life));
/*      */   }
/*      */   
/*      */   public void setPhysical() {
/* 1142 */     if (!this.sourceTypes.contains(SourceType.PHYSICAL)) {
/* 1143 */       this.sourceTypes.add(SourceType.PHYSICAL);
/* 1145 */       this.sourceTypes.removeIf(sourceType -> (sourceType == SourceType.UNKNOWN));
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setFist() {
/* 1150 */     if (!this.sourceTypes.contains(SourceType.FIST)) {
/* 1151 */       this.sourceTypes.add(SourceType.FIST);
/* 1153 */       this.sourceTypes.removeIf(sourceType -> (sourceType == SourceType.UNKNOWN));
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setProjectile() {
/* 1158 */     if (!this.sourceTypes.contains(SourceType.PROJECTILE)) {
/* 1159 */       this.sourceTypes.add(SourceType.PROJECTILE);
/* 1161 */       this.sourceTypes.removeIf(sourceType -> (sourceType == SourceType.UNKNOWN));
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setAffectedByImbuing() {
/* 1166 */     setPhysical();
/* 1167 */     this.sourceHakiNature = SourceHakiNature.IMBUING;
/* 1168 */     if (this.source instanceof ModDamageSource)
/* 1169 */       this.source = this.source.setHakiNature(this.sourceHakiNature); 
/*      */   }
/*      */   
/*      */   public void setAffectedByHardening() {
/* 1174 */     setPhysical();
/* 1175 */     this.sourceHakiNature = SourceHakiNature.HARDENING;
/* 1176 */     if (this.source instanceof ModDamageSource)
/* 1177 */       this.source = this.source.setHakiNature(this.sourceHakiNature); 
/*      */   }
/*      */   
/*      */   public void setHurtThrower() {
/* 1183 */     this.canHurtThrower = true;
/*      */   }
/*      */   
/*      */   public boolean isPhysical() {
/* 1187 */     if (this.source instanceof ModDamageSource)
/* 1188 */       return this.source.isPhysical(); 
/* 1191 */     return this.sourceTypes.contains(SourceType.PHYSICAL);
/*      */   }
/*      */   
/*      */   public boolean isAffectedByHaki() {
/* 1195 */     return (isAffectedByHardening() || isAffectedByImbuing() || getSourceHakiNature() == SourceHakiNature.SPECIAL);
/*      */   }
/*      */   
/*      */   public boolean isAffectedByHardening() {
/* 1199 */     return (this.sourceHakiNature == SourceHakiNature.HARDENING || this.sourceHakiNature == SourceHakiNature.SPECIAL);
/*      */   }
/*      */   
/*      */   public boolean isAffectedByImbuing() {
/* 1203 */     return (this.sourceHakiNature == SourceHakiNature.IMBUING || this.sourceHakiNature == SourceHakiNature.SPECIAL);
/*      */   }
/*      */   
/*      */   public void setPassThroughBlocks() {
/* 1208 */     this.canPassThroughBlocks = true;
/*      */   }
/*      */   
/*      */   public void setFake() {
/* 1213 */     this.isFake = true;
/*      */   }
/*      */   
/*      */   public void setNoVelocityRotation() {
/* 1217 */     this.hasVelocityRotation = false;
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public void setArmorPiercing() {
/* 1223 */     setArmorPiercing(1.0F);
/*      */   }
/*      */   
/*      */   public void setArmorPiercing(float piercing) {
/* 1232 */     this.armorPiercing = piercing;
/* 1234 */     if (this.source != null && this.source instanceof ModDamageSource)
/* 1235 */       this.source.setPiercing(piercing); 
/*      */   }
/*      */   
/*      */   public void setUnavoidable() {
/* 1240 */     this.unavoidable = true;
/* 1242 */     if (this.source != null && this.source instanceof ModDamageSource)
/* 1243 */       this.source.setUnavoidable(); 
/*      */   }
/*      */   
/*      */   public float getArmorPiercing() {
/* 1248 */     return this.armorPiercing;
/*      */   }
/*      */   
/*      */   public void setPassThroughEntities() {
/* 1253 */     this.canPassThroughEntities = true;
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public void setCanGetStuckInGround() {
/* 1259 */     this.canGetStuckInGround = true;
/*      */   }
/*      */   
/*      */   public void setDamage(float damage) {
/* 1264 */     this.damage = damage;
/*      */   }
/*      */   
/*      */   public float getDamage() {
/* 1269 */     return this.damage;
/*      */   }
/*      */   
/*      */   public void setGravity(float gravity) {
/* 1274 */     this.gravity = gravity;
/*      */   }
/*      */   
/*      */   public boolean isStuckInGround() {
/* 1279 */     return this.stuckInGround;
/*      */   }
/*      */   
/*      */   public void setHurtTime(int time) {
/* 1284 */     this.hurtTime = time;
/* 1285 */     this.changeHurtTime = true;
/*      */   }
/*      */   
/*      */   public void setTargetResetTime(int time) {
/* 1290 */     this.targetResetTime = time;
/*      */   }
/*      */   
/*      */   public int getTargetResetTime() {
/* 1295 */     return this.targetResetTime;
/*      */   }
/*      */   
/*      */   public void setSourceHakiNature(SourceHakiNature kind) {
/* 1300 */     this.sourceHakiNature = kind;
/*      */   }
/*      */   
/*      */   public SourceHakiNature getSourceHakiNature() {
/* 1305 */     return this.sourceHakiNature;
/*      */   }
/*      */   
/*      */   public void setCollideWithEntities(boolean canCollideWithEntities) {
/* 1309 */     this.canCollideWithEntities = canCollideWithEntities;
/*      */   }
/*      */   
/*      */   public void setCollideWithBlocks(boolean canCollideWithBlocks) {
/* 1313 */     this.canCollideWithBlocks = canCollideWithBlocks;
/*      */   }
/*      */   
/*      */   public void setBlocksAffectedLimit(int limit) {
/* 1317 */     this.blocksAffectedLimit = limit;
/*      */   }
/*      */   
/*      */   public int getBlocksAffectedLimit() {
/* 1321 */     return this.blocksAffectedLimit;
/*      */   }
/*      */   
/*      */   public void increaseBlocksAffected(int increaseAmount) {
/* 1325 */     this.blocksAffected = MathHelper.func_76125_a(this.blocksAffected + increaseAmount, 0, this.blocksAffectedLimit);
/*      */   }
/*      */   
/*      */   public int getBlocksAffected() {
/* 1329 */     return this.blocksAffected;
/*      */   }
/*      */   
/*      */   public void setRemoveOnBlockLimit(boolean removeOnBlockLimit) {
/* 1333 */     this.removeOnBlockLimit = removeOnBlockLimit;
/*      */   }
/*      */   
/*      */   public boolean getRemoveOnBlockLimit() {
/* 1337 */     return this.removeOnBlockLimit;
/*      */   }
/*      */   
/*      */   public void setHasBlockDestructionLimit(boolean hasBlockDestructionLimit) {
/* 1341 */     this.hasBlockDestructionLimit = hasBlockDestructionLimit;
/*      */   }
/*      */   
/*      */   public boolean getHasBlockDestructionLimit() {
/* 1345 */     return this.hasBlockDestructionLimit;
/*      */   }
/*      */   
/*      */   public ExplosionAbility createExplosion(Entity entity, World world, double posX, double posY, double posZ, float size) {
/* 1349 */     ExplosionAbility explosion = AbilityHelper.newExplosion(entity, world, posX, posY, posZ, size);
/* 1351 */     explosion.onBlockDestroyedEvent = (hitPos -> {
/* 1353 */         int destroySpeed = Math.max((int)this.field_70170_p.func_180495_p(hitPos).getExplosionResistance((IBlockReader)this.field_70170_p, hitPos, explosion), 1);
/* 1355 */         increaseBlocksAffected(destroySpeed);
/* 1357 */         explosion.setExplodedBlocksLimit(getBlocksAffectedLimit() - getBlocksAffected());
/*      */       });
/* 1360 */     return explosion;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public AbilityCore<? extends IAbility> getParent() {
/* 1365 */     return this.parent;
/*      */   }
/*      */   
/*      */   public static interface IWithEffects extends Serializable {
/*      */     EffectInstance[] getEffects();
/*      */   }
/*      */   
/*      */   public static interface IOnTick extends Serializable {
/*      */     void onTick();
/*      */   }
/*      */   
/*      */   public static interface IOnBlockImpact extends Serializable {
/*      */     void onImpact(BlockPos param1BlockPos);
/*      */   }
/*      */   
/*      */   public static interface IOnEntityImpact extends Serializable {
/*      */     void onImpact(LivingEntity param1LivingEntity);
/*      */   }
/*      */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */