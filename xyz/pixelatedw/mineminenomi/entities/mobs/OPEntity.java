/*     */ package xyz.pixelatedw.mineminenomi.entities.mobs;
/*     */ 
/*     */ import com.google.common.base.Strings;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Random;
/*     */ import java.util.function.Supplier;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.entity.CreatureEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ILivingEntityData;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MobEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.attributes.AttributeModifierMap;
/*     */ import net.minecraft.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.nbt.CompoundNBT;
/*     */ import net.minecraft.network.IPacket;
/*     */ import net.minecraft.network.PacketBuffer;
/*     */ import net.minecraft.network.datasync.DataParameter;
/*     */ import net.minecraft.network.datasync.DataSerializers;
/*     */ import net.minecraft.network.datasync.EntityDataManager;
/*     */ import net.minecraft.util.DamageSource;
/*     */ import net.minecraft.util.IItemProvider;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.vector.Vector3d;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.DifficultyInstance;
/*     */ import net.minecraft.world.IBlockReader;
/*     */ import net.minecraft.world.IServerWorld;
/*     */ import net.minecraft.world.IWorld;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraftforge.common.IExtensibleEnum;
/*     */ import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
/*     */ import net.minecraftforge.fml.network.NetworkHooks;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.GoalMemories;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ICommandReceiver;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.IGoalMemoriesEntity;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.IWithHome;
/*     */ import xyz.pixelatedw.mineminenomi.api.enums.NPCCommand;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModResources;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModWeapons;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncEntityStatsPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public abstract class OPEntity extends CreatureEntity implements IRandomTexture, IEntityAdditionalSpawnData, IGoalMemoriesEntity, IWithHome {
/*     */   private static final float SPAWNER_DESPAWN_DISTANCE = 40000.0F;
/*     */   
/*  53 */   private static final DataParameter<Boolean> HAS_BUSOSHOKU_HAKI_ACTIVE = EntityDataManager.func_187226_a(OPEntity.class, DataSerializers.field_187198_h);
/*     */   
/*  54 */   private static final DataParameter<Boolean> HAS_FULLBODY_HAKI_ACTIVE = EntityDataManager.func_187226_a(OPEntity.class, DataSerializers.field_187198_h);
/*     */   
/*  55 */   private static final DataParameter<Integer> ANIMATION = EntityDataManager.func_187226_a(OPEntity.class, DataSerializers.field_187192_b);
/*     */   
/*  57 */   private final GoalMemories goalMemories = new GoalMemories();
/*     */   
/*  59 */   private ResourceLocation currentTexture = null;
/*     */   
/*     */   protected ResourceLocation[] textures;
/*     */   
/*     */   protected boolean needsEntityDataUpdate;
/*     */   
/*  62 */   private boolean isSpawnerChild = false;
/*     */   
/*  63 */   private Optional<Vector3d> homePosition = Optional.empty();
/*     */   
/*  64 */   private boolean hasFear = true;
/*     */   
/*     */   @Deprecated
/*  65 */   private String crew = "";
/*     */   
/*     */   public OPEntity(EntityType type, World world) {
/*  69 */     this(type, world, null);
/*     */   }
/*     */   
/*     */   public OPEntity(EntityType type, World world, ResourceLocation[] textures) {
/*  73 */     super(type, world);
/*  75 */     this.textures = textures;
/*  77 */     if (world != null && !world.field_72995_K) {
/*  78 */       chooseTexture();
/*  80 */       if (getCurrentTexture() == null)
/*  81 */         setTexture(getDefaultTexture()); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static AttributeModifierMap.MutableAttribute createAttributes() {
/*  87 */     return MobEntity.func_233666_p_()
/*  88 */       .func_233814_a_(Attributes.field_233823_f_)
/*  89 */       .func_233814_a_(Attributes.field_233825_h_);
/*     */   }
/*     */   
/*     */   public IEntityStats getEntityStats() {
/*  93 */     return EntityStatsCapability.get((LivingEntity)this);
/*     */   }
/*     */   
/*     */   protected void func_70088_a() {
/*  98 */     super.func_70088_a();
/*  99 */     func_184212_Q().func_187214_a(ANIMATION, Integer.valueOf(-1));
/* 100 */     func_184212_Q().func_187214_a(HAS_BUSOSHOKU_HAKI_ACTIVE, Boolean.valueOf(false));
/* 101 */     func_184212_Q().func_187214_a(HAS_FULLBODY_HAKI_ACTIVE, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   public void func_213281_b(CompoundNBT nbt) {
/* 106 */     super.func_213281_b(nbt);
/* 108 */     nbt.func_74778_a("texture", getCurrentTexture().toString());
/* 110 */     nbt.func_74757_a("hasBusoHaki", hasBusoHaki());
/* 111 */     nbt.func_74757_a("hasFullbodyHaki", hasFullbodyHaki());
/* 112 */     nbt.func_74757_a("hasFear", this.hasFear);
/* 113 */     nbt.func_74778_a("crew", getCrew());
/*     */   }
/*     */   
/*     */   public void func_70037_a(CompoundNBT nbt) {
/* 118 */     super.func_70037_a(nbt);
/* 120 */     setTexture(new ResourceLocation(nbt.func_74779_i("texture")));
/* 123 */     if (Strings.isNullOrEmpty(getCurrentTexture().func_110623_a())) {
/* 124 */       chooseTexture();
/* 126 */     } else if (!getCurrentTexture().func_110623_a().contains("/")) {
/* 127 */       chooseTexture();
/*     */     } 
/* 130 */     setBusoHaki(nbt.func_74767_n("hasBusoHaki"));
/* 131 */     setFullbodyHaki(nbt.func_74767_n("hasFullbodyHaki"));
/* 132 */     this.hasFear = nbt.func_74767_n("hasFear");
/* 133 */     setCrew(nbt.func_74779_i("crew"));
/*     */   }
/*     */   
/*     */   public ResourceLocation getDefaultTexture() {
/* 138 */     if (this.textures != null)
/* 139 */       return this.textures[0]; 
/* 141 */     return ModResources.NULL_ENTITY_TEXTURE;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ILivingEntityData func_213386_a(IServerWorld world, DifficultyInstance difficulty, SpawnReason reason, @Nullable ILivingEntityData spawnData, @Nullable CompoundNBT dataTag) {
/* 147 */     spawnData = super.func_213386_a(world, difficulty, reason, spawnData, dataTag);
/* 149 */     func_184641_n(false);
/* 151 */     if (dataTag != null && dataTag.func_74764_b("isSpawned"))
/* 152 */       this.isSpawnerChild = true; 
/* 154 */     this.homePosition = Optional.of(func_213303_ch());
/* 156 */     return spawnData;
/*     */   }
/*     */   
/*     */   public void func_70636_d() {
/* 161 */     func_82168_bl();
/* 162 */     super.func_70636_d();
/* 164 */     if (this instanceof ICommandReceiver) {
/* 165 */       ICommandReceiver receiver = (ICommandReceiver)this;
/* 166 */       if (!receiver.canMaintainCommand())
/* 167 */         receiver.setCurrentCommand(null, NPCCommand.IDLE); 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void func_213333_a(DamageSource source, int looting, boolean recentlyHitIn) {}
/*     */   
/*     */   public static boolean checkSpawnRules(EntityType<? extends OPEntity> type, IServerWorld world, SpawnReason reason, BlockPos pos, Random random) {
/* 190 */     if (reason == SpawnReason.SPAWNER)
/* 191 */       return true; 
/* 194 */     if (world.func_175659_aa() == Difficulty.PEACEFUL)
/* 195 */       return false; 
/* 199 */     if (world.func_242415_f(0.0F) > 0.25F && world.func_242415_f(0.0F) < 0.8F)
/* 200 */       return false; 
/* 203 */     if (!world.func_226660_f_(pos))
/* 204 */       return false; 
/* 207 */     if (pos.func_177956_o() > 150)
/* 208 */       return false; 
/* 211 */     boolean isValidSpawn = world.func_180495_p(pos.func_177977_b()).func_215688_a((IBlockReader)world, pos.func_177977_b(), type);
/* 212 */     if (!isValidSpawn)
/* 213 */       return false; 
/* 222 */     return true;
/*     */   }
/*     */   
/*     */   public boolean func_213380_a(IWorld world, SpawnReason reason) {
/* 227 */     return super.func_213380_a(world, reason);
/*     */   }
/*     */   
/*     */   public boolean func_213397_c(double distance) {
/* 232 */     if (isSpawnedViaSpawner() && distance > 40000.0D)
/* 233 */       return true; 
/* 236 */     return false;
/*     */   }
/*     */   
/*     */   public boolean func_70648_aU() {
/* 248 */     return EntityStatsCapability.get((LivingEntity)this).isFishman();
/*     */   }
/*     */   
/*     */   public boolean isSpawnedViaSpawner() {
/* 252 */     return this.isSpawnerChild;
/*     */   }
/*     */   
/*     */   public Optional<Vector3d> getHomePosition() {
/* 257 */     return this.homePosition;
/*     */   }
/*     */   
/*     */   public ResourceLocation getCurrentTexture() {
/* 262 */     return this.currentTexture;
/*     */   }
/*     */   
/*     */   protected void setTexture(ResourceLocation id) {
/* 266 */     this.currentTexture = id;
/*     */   }
/*     */   
/*     */   public void setTextures(ResourceLocation[] textures) {
/* 270 */     this.textures = textures;
/*     */   }
/*     */   
/*     */   public void chooseTexture() {
/* 274 */     chooseTexture(this.field_70146_Z);
/*     */   }
/*     */   
/*     */   public void chooseTexture(Random random) {
/* 278 */     if (this.textures != null && this.textures.length > 0) {
/* 279 */       int id = random.nextInt(this.textures.length);
/* 280 */       setTexture(this.textures[id]);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setFear(boolean flag) {
/* 285 */     this.hasFear = flag;
/*     */   }
/*     */   
/*     */   public boolean hasFear() {
/* 289 */     return this.hasFear;
/*     */   }
/*     */   
/*     */   public double getDoriki() {
/* 293 */     return getEntityStats().getDoriki();
/*     */   }
/*     */   
/*     */   public void setDoriki(double value) {
/* 297 */     getEntityStats().setDoriki((double)(int)Math.floor(value));
/* 299 */     this.field_70728_aV = (int)(getDoriki() / 100.0D);
/*     */   }
/*     */   
/*     */   public long getBelly() {
/* 303 */     return getEntityStats().getBelly();
/*     */   }
/*     */   
/*     */   public void setBelly(double value) {
/* 307 */     getEntityStats().setBelly((long)value);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public int getAnimation() {
/* 313 */     return (Integer)this.field_70180_af.func_187225_a(ANIMATION);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public void setAnimation(int value) {
/* 319 */     if (getAnimation() != value)
/* 320 */       this.field_70180_af.func_187227_b(ANIMATION, Integer.valueOf(value)); 
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public boolean hasBusoHaki() {
/* 327 */     return (Boolean)this.field_70180_af.func_187225_a(HAS_BUSOSHOKU_HAKI_ACTIVE);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public void setBusoHaki(boolean value) {
/* 333 */     this.field_70180_af.func_187227_b(HAS_BUSOSHOKU_HAKI_ACTIVE, Boolean.valueOf(value));
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public boolean hasFullbodyHaki() {
/* 339 */     return (Boolean)func_184212_Q().func_187225_a(HAS_FULLBODY_HAKI_ACTIVE);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public void setFullbodyHaki(boolean value) {
/* 345 */     func_184212_Q().func_187227_b(HAS_FULLBODY_HAKI_ACTIVE, Boolean.valueOf(value));
/*     */   }
/*     */   
/*     */   public void queueEntityDataUpdate() {
/* 350 */     this.needsEntityDataUpdate = true;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public String getCrew() {
/* 356 */     return this.crew;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public void setCrew(String crew) {
/* 362 */     this.crew = crew;
/*     */   }
/*     */   
/*     */   public ItemStack getRandomSword(List<Supplier<? extends Item>> list) {
/* 366 */     return getRandomSword(this.field_70146_Z, list);
/*     */   }
/*     */   
/*     */   public ItemStack getRandomSword(Random random, List<Supplier<? extends Item>> list) {
/* 370 */     return new ItemStack(((Supplier<IItemProvider>)list.get(random.nextInt(list.size()))).get());
/*     */   }
/*     */   
/*     */   public boolean isAboveNormalDifficulty() {
/* 374 */     return (this.field_70170_p.func_175659_aa().func_151525_a() > Difficulty.NORMAL.func_151525_a());
/*     */   }
/*     */   
/*     */   public void func_70071_h_() {
/* 379 */     super.func_70071_h_();
/* 381 */     if (this.field_70725_aQ > 0 && func_110143_aJ() > 0.0F)
/* 382 */       this.field_70725_aQ = 0; 
/* 390 */     if (!this.field_70170_p.field_72995_K) {
/* 391 */       if (func_184187_bx() instanceof net.minecraft.entity.item.BoatEntity && func_70638_az() != null)
/* 392 */         func_184210_p(); 
/* 395 */       LivingEntity target = func_70638_az();
/* 396 */       ItemStack heldItem = func_184614_ca();
/* 397 */       boolean shouldTarget = (target != null && target.func_70089_S());
/* 398 */       if (shouldTarget) {
/* 399 */         if (heldItem.func_77973_b() == ModWeapons.FLINTLOCK.get()) {
/* 400 */           setAnimation(Animation.FLINTLOCK_POINTING.ordinal());
/* 402 */         } else if (heldItem.func_77973_b() == ModWeapons.SENRIKU.get()) {
/* 403 */           setAnimation(Animation.SENRIKU_POINTING.ordinal());
/*     */         } 
/* 407 */       } else if (heldItem.func_77973_b() == ModWeapons.SENRIKU.get()) {
/* 408 */         setAnimation(Animation.SENRIKU_HOLDING.ordinal());
/* 410 */       } else if (heldItem.func_77973_b() == ModWeapons.BAZOOKA.get()) {
/* 411 */         setAnimation(Animation.BAZOOKA_HOLDING.ordinal());
/*     */       } else {
/* 414 */         setAnimation(Animation.NONE.ordinal());
/*     */       } 
/* 418 */       if (this.needsEntityDataUpdate) {
/* 419 */         WyNetwork.sendToAllTrackingAndSelf(new SSyncEntityStatsPacket(func_145782_y(), getEntityStats()), (Entity)this);
/* 420 */         this.needsEntityDataUpdate = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void func_70619_bc() {
/* 427 */     this.goalMemories.tick();
/*     */   }
/*     */   
/*     */   public double func_70033_W() {
/* 432 */     return -0.35D;
/*     */   }
/*     */   
/*     */   public IPacket<?> func_213297_N() {
/* 437 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */   
/*     */   public void writeSpawnData(PacketBuffer buffer) {
/* 442 */     int len = this.currentTexture.toString().length();
/* 443 */     buffer.writeInt(len);
/* 444 */     buffer.func_211400_a(this.currentTexture.toString(), len);
/*     */   }
/*     */   
/*     */   public void readSpawnData(PacketBuffer buffer) {
/* 449 */     int len = buffer.readInt();
/* 450 */     this.currentTexture = new ResourceLocation(buffer.func_150789_c(len));
/*     */   }
/*     */   
/*     */   public GoalMemories getGoalMemories() {
/* 455 */     return this.goalMemories;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public enum Animation implements IExtensibleEnum {
/* 461 */     NONE(0),
/* 461 */     FLINTLOCK_POINTING(1),
/* 461 */     CLEAVE_ATTACK(2),
/* 461 */     SHOCKWAVE(3),
/* 461 */     BLOCK(4),
/* 462 */     SENRIKU_HOLDING(100),
/* 462 */     SENRIKU_POINTING(101),
/* 462 */     BAZOOKA_HOLDING(102);
/*     */     
/*     */     private int id;
/*     */     
/*     */     Animation(int id) {
/* 468 */       this.id = id;
/*     */     }
/*     */     
/*     */     public int getId() {
/* 473 */       return this.id;
/*     */     }
/*     */     
/*     */     public static Animation create(String name, int id) {
/* 478 */       throw new IllegalStateException("Enum not extended");
/*     */     }
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */