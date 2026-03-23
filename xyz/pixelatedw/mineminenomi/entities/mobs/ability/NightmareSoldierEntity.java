/*     */ package xyz.pixelatedw.mineminenomi.entities.mobs.ability;
/*     */ 
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.entity.CreatureEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MobEntity;
/*     */ import net.minecraft.entity.ai.attributes.AttributeModifierMap;
/*     */ import net.minecraft.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.entity.ai.goal.LookAtGoal;
/*     */ import net.minecraft.entity.ai.goal.LookRandomlyGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.NearestAttackableTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WaterAvoidingRandomWalkingGoal;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.nbt.CompoundNBT;
/*     */ import net.minecraft.network.IPacket;
/*     */ import net.minecraft.network.PacketBuffer;
/*     */ import net.minecraft.potion.Effect;
/*     */ import net.minecraft.potion.EffectInstance;
/*     */ import net.minecraft.tags.FluidTags;
/*     */ import net.minecraft.tags.ITag;
/*     */ import net.minecraft.util.DamageSource;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
/*     */ import net.minecraftforge.fml.network.NetworkHooks;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.CommandAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.damagesource.AbilityDamageSource;
/*     */ import xyz.pixelatedw.mineminenomi.api.damagesource.SourceElement;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ICommandReceiver;
/*     */ import xyz.pixelatedw.mineminenomi.api.enums.NPCCommand;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.MobsHelper;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.IRandomTexture;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.bandits.AbstractBanditEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.FactionHurtByTargetGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.marines.AbstractMarineEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.pirates.AbstractPirateEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.projectiles.kage.KageProjectiles;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModDamageSource;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEntityPredicates;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModTags;
/*     */ 
/*     */ public class NightmareSoldierEntity extends CreatureEntity implements IRandomTexture, ICommandReceiver, IEntityAdditionalSpawnData, ITamableEntity {
/*     */   private static final int RESPAWN_TIMER = 600;
/*     */   
/*     */   @Nullable
/*     */   private UUID ownerId;
/*     */   
/*     */   @Nullable
/*     */   private LivingEntity owner;
/*     */   
/*     */   private ResourceLocation currentTexture;
/*     */   
/*     */   private long lastCommandTime;
/*     */   
/*     */   private LivingEntity lastCommandSender;
/*     */   
/*  62 */   private NPCCommand currentCommand = NPCCommand.IDLE;
/*     */   
/*     */   private boolean respawning;
/*     */   
/*     */   private int respawnTimer;
/*     */   
/*     */   private boolean canDieTick;
/*     */   
/*     */   public NightmareSoldierEntity(EntityType type, World world) {
/*  69 */     this(world);
/*     */   }
/*     */   
/*     */   public NightmareSoldierEntity(World world) {
/*  73 */     super((EntityType)KageProjectiles.NIGHTMARE_SOLDIER.get(), world);
/*  75 */     if (world != null && !world.field_72995_K) {
/*  76 */       IEntityStats props = EntityStatsCapability.get((LivingEntity)this);
/*  78 */       props.setHeart(false);
/*  79 */       props.setShadow(true);
/*  81 */       int id = this.field_70146_Z.nextInt(MobsHelper.NIGHTMARE_SOLDIER_TEXTURES.length);
/*  82 */       this.currentTexture = MobsHelper.NIGHTMARE_SOLDIER_TEXTURES[id];
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void func_184651_r() {
/*  88 */     CommandAbility.addCommandGoals((MobEntity)this);
/*  90 */     this.field_70714_bg.func_75776_a(0, new SwimGoal((MobEntity)this));
/*  92 */     this.field_70714_bg.func_75776_a(1, new MeleeAttackGoal(this, 1.0D, true));
/*  93 */     this.field_70714_bg.func_75776_a(3, new WaterAvoidingRandomWalkingGoal(this, 0.8D));
/*  94 */     this.field_70714_bg.func_75776_a(5, new LookAtGoal((MobEntity)this, PlayerEntity.class, 8.0F));
/*  95 */     this.field_70714_bg.func_75776_a(5, new LookAtGoal((MobEntity)this, AbstractMarineEntity.class, 8.0F));
/*  96 */     this.field_70714_bg.func_75776_a(5, new LookAtGoal((MobEntity)this, AbstractPirateEntity.class, 8.0F));
/*  97 */     this.field_70714_bg.func_75776_a(5, new LookAtGoal((MobEntity)this, AbstractBanditEntity.class, 8.0F));
/*  98 */     this.field_70714_bg.func_75776_a(5, new LookRandomlyGoal((MobEntity)this));
/*     */   }
/*     */   
/*     */   public static AttributeModifierMap.MutableAttribute createAttributes() {
/* 102 */     return OPEntity.createAttributes()
/* 103 */       .func_233815_a_(Attributes.field_233823_f_, 6.0D)
/* 104 */       .func_233815_a_(Attributes.field_233819_b_, 60.0D)
/* 105 */       .func_233815_a_(Attributes.field_233821_d_, 0.30000001192092896D)
/* 106 */       .func_233815_a_(Attributes.field_233818_a_, 100.0D)
/* 107 */       .func_233815_a_(Attributes.field_233820_c_, 0.5D)
/* 108 */       .func_233815_a_(Attributes.field_233826_i_, 0.0D);
/*     */   }
/*     */   
/*     */   protected void func_70088_a() {
/* 113 */     super.func_70088_a();
/*     */   }
/*     */   
/*     */   public boolean func_70097_a(DamageSource damageSource, float damageValue) {
/* 118 */     if (damageSource.func_76357_e()) {
/* 119 */       this.canDieTick = true;
/* 120 */       return super.func_70097_a(damageSource, damageValue);
/*     */     } 
/* 123 */     if (damageSource.func_76364_f() != null) {
/* 124 */       if (ModTags.Entities.KAIROSEKI.func_230235_a_(damageSource.func_76364_f().func_200600_R())) {
/* 125 */         this.canDieTick = true;
/* 126 */         func_70097_a((DamageSource)ModDamageSource.DEVILS_CURSE, func_110138_aP());
/* 127 */         return false;
/*     */       } 
/* 130 */       if (this.respawning && damageSource.func_76364_f() instanceof PlayerEntity)
/* 131 */         return false; 
/*     */     } 
/* 135 */     if (damageSource.func_76346_g() != null) {
/* 136 */       if (damageSource instanceof AbilityDamageSource && ((AbilityDamageSource)damageSource).getElement() == SourceElement.WATER) {
/* 137 */         this.canDieTick = true;
/* 138 */         func_70097_a((DamageSource)ModDamageSource.DEVILS_CURSE, func_110138_aP());
/* 139 */         return false;
/*     */       } 
/* 142 */       if (damageSource.func_76346_g() instanceof PlayerEntity && damageSource.func_76346_g() == getOwner())
/* 143 */         return false; 
/*     */     } 
/* 147 */     return super.func_70097_a(damageSource, damageValue);
/*     */   }
/*     */   
/*     */   public void func_70071_h_() {
/* 152 */     if (!this.field_70170_p.field_72995_K) {
/* 153 */       if (getOwner() == null || !getOwner().func_70089_S()) {
/* 154 */         func_70106_y();
/*     */         return;
/*     */       } 
/* 158 */       if (this.canDieTick) {
/* 159 */         func_70097_a((DamageSource)ModDamageSource.DEVILS_CURSE, func_110138_aP());
/* 161 */       } else if (!this.canDieTick && func_110143_aJ() <= 0.0F) {
/* 162 */         func_70606_j(1.0F);
/* 163 */         func_195064_c(new EffectInstance((Effect)ModEffects.UNCONSCIOUS.get(), 600, 0));
/* 164 */         this.respawning = true;
/* 165 */         this.respawnTimer = 600;
/*     */       } 
/* 168 */       if (this.respawning)
/* 169 */         if (this.respawnTimer > 0) {
/* 170 */           this.respawnTimer--;
/*     */         } else {
/* 173 */           func_195063_d((Effect)ModEffects.UNCONSCIOUS.get());
/* 174 */           func_70606_j(func_110138_aP());
/* 175 */           this.respawning = false;
/*     */         }  
/* 179 */       if (func_70089_S() && (
/* 180 */         func_233571_b_((ITag)FluidTags.field_206959_a) > 0.9D || func_70644_a((Effect)ModEffects.WET.get())))
/* 181 */         func_70097_a((DamageSource)ModDamageSource.DEVILS_CURSE, func_110138_aP()); 
/*     */     } 
/* 185 */     super.func_70071_h_();
/*     */   }
/*     */   
/*     */   public void func_213281_b(CompoundNBT nbt) {
/* 190 */     super.func_213281_b(nbt);
/* 191 */     if (this.ownerId != null)
/* 192 */       nbt.func_186854_a("ownerId", this.ownerId); 
/* 194 */     if (this.currentTexture != null)
/* 195 */       nbt.func_74778_a("texture", this.currentTexture.toString()); 
/*     */   }
/*     */   
/*     */   public void func_70037_a(CompoundNBT nbt) {
/* 201 */     super.func_70037_a(nbt);
/* 202 */     if (nbt.func_74764_b("ownerId"))
/* 203 */       this.ownerId = nbt.func_186857_a("ownerId"); 
/* 205 */     if (nbt.func_74764_b("texture"))
/* 206 */       this.currentTexture = new ResourceLocation(nbt.func_74779_i("texture")); 
/*     */   }
/*     */   
/*     */   public void writeSpawnData(PacketBuffer buffer) {
/* 212 */     buffer.func_179252_a(this.ownerId);
/* 213 */     int len = this.currentTexture.toString().length();
/* 214 */     buffer.writeInt(len);
/* 215 */     buffer.func_211400_a(this.currentTexture.toString(), len);
/*     */   }
/*     */   
/*     */   public void readSpawnData(PacketBuffer data) {
/* 220 */     this.ownerId = data.func_179253_g();
/* 221 */     int len = data.readInt();
/* 222 */     this.currentTexture = new ResourceLocation(data.func_150789_c(len));
/*     */   }
/*     */   
/*     */   public IPacket<?> func_213297_N() {
/* 227 */     return NetworkHooks.getEntitySpawningPacket((Entity)this);
/*     */   }
/*     */   
/*     */   public void setOwner(LivingEntity owner) {
/* 231 */     this.owner = owner;
/* 232 */     this.ownerId = owner.func_110124_au();
/* 233 */     IEntityStats stats = EntityStatsCapability.get((LivingEntity)this);
/* 234 */     stats.setFaction(EntityStatsCapability.get(owner).getFaction());
/* 236 */     Predicate<Entity> factionScope = ModEntityPredicates.getEnemyFactions((LivingEntity)this);
/* 237 */     Predicate<Entity> notSame = entity -> !(entity instanceof NightmareSoldierEntity);
/* 239 */     if (factionScope != null) {
/* 240 */       this.field_70715_bh.func_75776_a(1, new FactionHurtByTargetGoal(this, factionScope, new Class<?>[0]));
/* 241 */       this.field_70715_bh.func_75776_a(2, new NearestAttackableTargetGoal((MobEntity)this, MobEntity.class, 10, true, true, factionScope.and(notSame)));
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getOwner() {
/* 248 */     if (this.owner == null && this.ownerId != null)
/* 249 */       this.owner = (LivingEntity)this.field_70170_p.func_217371_b(this.ownerId); 
/* 251 */     return this.owner;
/*     */   }
/*     */   
/*     */   public ResourceLocation getCurrentTexture() {
/* 256 */     return this.currentTexture;
/*     */   }
/*     */   
/*     */   public ResourceLocation getDefaultTexture() {
/* 261 */     return MobsHelper.NIGHTMARE_SOLDIER_TEXTURES[0];
/*     */   }
/*     */   
/*     */   public boolean canReceiveCommandFrom(LivingEntity commandSender) {
/* 266 */     if (getOwner() == null || commandSender == null)
/* 267 */       return false; 
/* 270 */     return getOwner().equals(commandSender);
/*     */   }
/*     */   
/*     */   public void setCurrentCommand(@Nullable LivingEntity commandSender, NPCCommand command) {
/* 275 */     this.lastCommandTime = this.field_70170_p.func_82737_E();
/* 276 */     this.lastCommandSender = commandSender;
/* 277 */     this.currentCommand = command;
/*     */   }
/*     */   
/*     */   public NPCCommand getCurrentCommand() {
/* 282 */     return this.currentCommand;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getLastCommandSender() {
/* 288 */     return this.lastCommandSender;
/*     */   }
/*     */   
/*     */   public long getLastCommandTime() {
/* 293 */     return this.lastCommandTime;
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */