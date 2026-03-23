/*      */ package xyz.pixelatedw.mineminenomi.data.entity.entitystats;
/*      */ 
/*      */ import java.util.ArrayDeque;
/*      */ import java.util.Deque;
/*      */ import java.util.HashMap;
/*      */ import java.util.Map;
/*      */ import java.util.UUID;
/*      */ import javax.annotation.Nullable;
/*      */ import net.minecraft.client.Minecraft;
/*      */ import net.minecraft.client.renderer.GameRenderer;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.MobEntity;
/*      */ import net.minecraft.entity.item.ItemEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.entity.player.ServerPlayerEntity;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.potion.Effect;
/*      */ import net.minecraft.util.ResourceLocation;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.vector.Vector3d;
/*      */ import net.minecraft.util.text.ITextComponent;
/*      */ import net.minecraft.util.text.TranslationTextComponent;
/*      */ import net.minecraftforge.api.distmarker.Dist;
/*      */ import net.minecraftforge.api.distmarker.OnlyIn;
/*      */ import net.minecraftforge.common.MinecraftForge;
/*      */ import net.minecraftforge.eventbus.api.Event;
/*      */ import xyz.pixelatedw.mineminenomi.abilities.cyborg.ColaBackpackBonusAbility;
/*      */ import xyz.pixelatedw.mineminenomi.api.ClientBossExtraInfo;
/*      */ import xyz.pixelatedw.mineminenomi.api.enums.Currency;
/*      */ import xyz.pixelatedw.mineminenomi.api.enums.StatChangeSource;
/*      */ import xyz.pixelatedw.mineminenomi.api.events.EntityCarryEvent;
/*      */ import xyz.pixelatedw.mineminenomi.api.events.UpdateCombatStateEvent;
/*      */ import xyz.pixelatedw.mineminenomi.api.events.stats.BountyEvent;
/*      */ import xyz.pixelatedw.mineminenomi.api.events.stats.CurrencyEvent;
/*      */ import xyz.pixelatedw.mineminenomi.api.events.stats.DorikiEvent;
/*      */ import xyz.pixelatedw.mineminenomi.api.events.stats.LoyaltyEvent;
/*      */ import xyz.pixelatedw.mineminenomi.api.helpers.FactionHelper;
/*      */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*      */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*      */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*      */ import xyz.pixelatedw.mineminenomi.init.ModAdvancements;
/*      */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*      */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*      */ import xyz.pixelatedw.mineminenomi.init.ModValues;
/*      */ import xyz.pixelatedw.mineminenomi.packets.server.SCarryEntityPacket;
/*      */ import xyz.pixelatedw.mineminenomi.packets.server.SLeashPlayerPacket;
/*      */ import xyz.pixelatedw.mineminenomi.packets.server.SSetRogueModePacket;
/*      */ import xyz.pixelatedw.mineminenomi.packets.server.SUpdateCombatStatePacket;
/*      */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*      */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*      */ 
/*      */ public class EntityStatsBase implements IEntityStats {
/*      */   private LivingEntity owner;
/*      */   
/*      */   private double doriki;
/*      */   
/*   54 */   private double loyalty = 0.0D;
/*      */   
/*   55 */   private int cola = 100;
/*      */   
/*   55 */   private int ultraCola = 0;
/*      */   
/*   55 */   private int invulnerableTime = 0;
/*      */   
/*      */   private long bounty;
/*      */   
/*      */   private long belly;
/*      */   
/*      */   private long extol;
/*      */   
/*   57 */   private ResourceLocation faction = ModValues.EMPTY;
/*      */   
/*   58 */   private ResourceLocation race = ModValues.EMPTY;
/*      */   
/*   59 */   private String subRace = "";
/*      */   
/*   60 */   private ResourceLocation fightingStyle = ModValues.EMPTY;
/*      */   
/*   61 */   private boolean hasShadow = true;
/*      */   
/*   61 */   private boolean hadChiyuEffect = false;
/*      */   
/*   61 */   private boolean hasHeart = true;
/*      */   
/*   61 */   private boolean inCombatMode = false;
/*      */   
/*   61 */   private boolean hasStrawDoll = true;
/*      */   
/*   61 */   private boolean isRogue = false;
/*      */   
/*   62 */   private double damageMultiplier = 1.0D;
/*      */   
/*      */   private int freedSlaves;
/*      */   
/*   65 */   private int jumpTicks = 0;
/*      */   
/*   67 */   private float leftImpulse = 0.0F;
/*      */   
/*   68 */   private float forwardImpulse = 0.0F;
/*      */   
/*   70 */   private float cameraYaw = 0.0F;
/*      */   
/*   71 */   private float cameraPitch = 0.0F;
/*      */   
/*      */   private float[] cameraRotations;
/*      */   
/*   73 */   private boolean hasCameraPinned = false;
/*      */   
/*      */   private float initialYaw;
/*      */   
/*      */   private float maxYaw;
/*      */   
/*   76 */   private boolean clampCameraYaw = false;
/*      */   
/*      */   private float initialPitch;
/*      */   
/*      */   private float maxPitch;
/*      */   
/*   79 */   private boolean clampCameraPitch = false;
/*      */   
/*   80 */   private int cameraPinTicks = 0;
/*      */   
/*   82 */   private boolean isJumping = false;
/*      */   
/*   84 */   private float originalChiyupopoHealth = 0.0F;
/*      */   
/*   86 */   private Map<UUID, ClientBossExtraInfo> extraInfos = new HashMap<>();
/*      */   
/*   88 */   private Deque<ResourceLocation> screenShaders = new ArrayDeque<>();
/*      */   
/*      */   @Nullable
/*      */   private LivingEntity lastAttacker;
/*      */   
/*      */   private long lastAttackTime;
/*      */   
/*      */   private long lastAttackTimestamp;
/*      */   
/*      */   @Nullable
/*      */   private LivingEntity carryTarget;
/*      */   
/*      */   @Nullable
/*      */   private LivingEntity carrier;
/*      */   
/*      */   private float storedDamage;
/*      */   
/*      */   @Nullable
/*      */   private LivingEntity leashHolder;
/*      */   
/*      */   public IEntityStats setOwner(LivingEntity entity) {
/*  107 */     this.owner = entity;
/*  108 */     return this;
/*      */   }
/*      */   
/*      */   public int getFreedSlaves() {
/*  113 */     return this.freedSlaves;
/*      */   }
/*      */   
/*      */   public void addFreedSlaves(int count) {
/*  118 */     this.freedSlaves += count;
/*  120 */     if (this.owner instanceof ServerPlayerEntity)
/*  121 */       ModAdvancements.FREED_SLAVES.trigger((ServerPlayerEntity)this.owner, this.freedSlaves); 
/*      */   }
/*      */   
/*      */   public void setFreedSlaves(int count) {
/*  127 */     this.freedSlaves = count;
/*  129 */     if (this.owner instanceof ServerPlayerEntity)
/*  130 */       ModAdvancements.FREED_SLAVES.trigger((ServerPlayerEntity)this.owner, this.freedSlaves); 
/*      */   }
/*      */   
/*      */   public void addScreenShader(ResourceLocation shader) {
/*  136 */     if (this.screenShaders.contains(shader))
/*      */       return; 
/*  140 */     this.screenShaders.addLast(shader);
/*  141 */     updateScreenShader();
/*      */   }
/*      */   
/*      */   public boolean hasScreenShaderActive(ResourceLocation shader) {
/*  146 */     return this.screenShaders.contains(shader);
/*      */   }
/*      */   
/*      */   public void removeScreenShader(ResourceLocation shader) {
/*  151 */     if (!this.screenShaders.contains(shader))
/*      */       return; 
/*  155 */     this.screenShaders.removeLastOccurrence(shader);
/*  156 */     updateScreenShader();
/*      */   }
/*      */   
/*      */   public void updateScreenShader() {
/*  161 */     GameRenderer gameRenderer = (Minecraft.func_71410_x()).field_71460_t;
/*  162 */     ResourceLocation shader = this.screenShaders.peekFirst();
/*  163 */     if (shader != null) {
/*  164 */       gameRenderer.func_175069_a(shader);
/*      */     } else {
/*  166 */       gameRenderer.func_147706_e().close();
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setLeashedTo(LivingEntity entity) {
/*  172 */     this.leashHolder = entity;
/*  174 */     if (this.owner.func_184218_aH())
/*  175 */       this.owner.func_184210_p(); 
/*  178 */     if (!this.owner.field_70170_p.field_72995_K && entity instanceof PlayerEntity && this.owner instanceof PlayerEntity)
/*  179 */       WyNetwork.sendToAllTrackingAndSelf(new SLeashPlayerPacket((PlayerEntity)this.owner, (PlayerEntity)entity), (Entity)entity); 
/*      */   }
/*      */   
/*      */   public void dropLeash() {
/*  185 */     Vector3d leashHolderPos = this.leashHolder.func_213303_ch().func_72441_c(0.0D, (double)this.leashHolder.func_70047_e(), 0.0D);
/*  186 */     this.leashHolder = null;
/*  188 */     ItemEntity entity = new ItemEntity(this.owner.field_70170_p, leashHolderPos.field_72450_a, leashHolderPos.field_72448_b, leashHolderPos.field_72449_c, Items.field_151058_ca.func_190903_i());
/*  189 */     entity.func_174869_p();
/*  190 */     this.owner.field_70170_p.func_217376_c((Entity)entity);
/*  192 */     if (!this.owner.field_70170_p.field_72995_K && this.owner instanceof PlayerEntity)
/*  193 */       WyNetwork.sendToAllTrackingAndSelf(new SLeashPlayerPacket((PlayerEntity)this.owner, null), (Entity)this.owner); 
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getLeashHolder() {
/*  200 */     return this.leashHolder;
/*      */   }
/*      */   
/*      */   public boolean isLeashed() {
/*  205 */     return (this.leashHolder != null);
/*      */   }
/*      */   
/*      */   public boolean canBeLeashed(LivingEntity entity) {
/*  210 */     return (this.leashHolder == null);
/*      */   }
/*      */   
/*      */   public void setStoredDamage(float damage) {
/*  215 */     this.storedDamage = damage;
/*      */   }
/*      */   
/*      */   public float getStoredDamage() {
/*  220 */     return this.storedDamage;
/*      */   }
/*      */   
/*      */   public void startCarrying(@Nullable LivingEntity target) {
/*  225 */     if (target == null) {
/*  226 */       stopCarrying();
/*      */       return;
/*      */     } 
/*  230 */     if (target.func_184218_aH())
/*  231 */       target.func_184210_p(); 
/*  234 */     this.carryTarget = target;
/*  236 */     IEntityStats props = EntityStatsCapability.get(target);
/*  237 */     props.setCarrier(this.owner);
/*  239 */     EntityCarryEvent event = new EntityCarryEvent(this.owner, target, true);
/*  240 */     MinecraftForge.EVENT_BUS.post((Event)event);
/*  242 */     if (!this.owner.field_70170_p.field_72995_K && this.owner instanceof PlayerEntity)
/*  243 */       WyNetwork.sendTo(new SCarryEntityPacket(target), (PlayerEntity)this.owner); 
/*      */   }
/*      */   
/*      */   public void stopCarrying() {
/*  249 */     EntityCarryEvent event = new EntityCarryEvent(this.owner, this.carryTarget, false);
/*  250 */     boolean isCancelled = MinecraftForge.EVENT_BUS.post((Event)event);
/*  251 */     if (isCancelled)
/*      */       return; 
/*  255 */     if (this.carryTarget != null) {
/*  256 */       IEntityStats props = EntityStatsCapability.get(this.carryTarget);
/*  257 */       props.setCarrier(null);
/*      */     } 
/*  260 */     this.carryTarget = null;
/*  262 */     this.owner.func_195063_d((Effect)ModEffects.CARRYING.get());
/*  264 */     if (!this.owner.field_70170_p.field_72995_K && this.owner instanceof PlayerEntity)
/*  265 */       WyNetwork.sendTo(new SCarryEntityPacket(null), (PlayerEntity)this.owner); 
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getCarry() {
/*  272 */     return this.carryTarget;
/*      */   }
/*      */   
/*      */   public boolean isCarrying() {
/*  277 */     return (this.carryTarget != null && this.carryTarget.func_70089_S());
/*      */   }
/*      */   
/*      */   public void setCarrier(LivingEntity entity) {
/*  282 */     this.carrier = entity;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getCarrier() {
/*  288 */     return this.carrier;
/*      */   }
/*      */   
/*      */   public boolean isCarried() {
/*  293 */     return (this.carrier != null && this.carrier.func_70089_S());
/*      */   }
/*      */   
/*      */   public void setInCombatCache(@Nullable LivingEntity attacker) {
/*  298 */     if (attacker != null) {
/*  299 */       this.lastAttackTime = 300L;
/*  300 */       this.lastAttackTimestamp = attacker.field_70170_p.func_82737_E();
/*      */     } else {
/*  303 */       this.lastAttackTime = 0L;
/*      */     } 
/*  306 */     if (this.lastAttacker != attacker) {
/*  307 */       this.lastAttacker = attacker;
/*  308 */       boolean hasAttacker = (this.lastAttacker != null);
/*  309 */       UpdateCombatStateEvent event = new UpdateCombatStateEvent(this.owner, this.lastAttacker, hasAttacker);
/*  310 */       MinecraftForge.EVENT_BUS.post((Event)event);
/*  311 */       if (this.owner instanceof ServerPlayerEntity)
/*  312 */         WyNetwork.sendTo(new SUpdateCombatStatePacket(this.lastAttacker), (PlayerEntity)this.owner); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean isInCombatCache() {
/*  319 */     return (this.lastAttackTime > 0L);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getLastAttacker() {
/*  325 */     return this.lastAttacker;
/*      */   }
/*      */   
/*      */   public long getLastAttackTime() {
/*  330 */     return this.lastAttackTime;
/*      */   }
/*      */   
/*      */   public long getLastAttackTimestamp() {
/*  335 */     return this.lastAttackTimestamp;
/*      */   }
/*      */   
/*      */   public void tickLastAttack() {
/*  340 */     if (this.owner == null)
/*      */       return; 
/*  344 */     boolean isAttackerAlive = (this.lastAttacker != null && this.lastAttacker.func_70089_S());
/*  345 */     boolean isAttackerInDistance = (isAttackerAlive && Math.abs(this.lastAttacker.func_70068_e((Entity)this.owner)) <= 10000.0D);
/*  346 */     boolean isTheTarget = (isAttackerAlive && this.lastAttacker instanceof MobEntity && ((MobEntity)this.lastAttacker).func_70638_az() == this.owner);
/*  348 */     boolean canTickDown = (!isAttackerAlive || !isAttackerInDistance || !isTheTarget);
/*  350 */     if (canTickDown && this.lastAttackTime > 0L) {
/*  351 */       this.lastAttackTime--;
/*  353 */     } else if (this.lastAttackTime <= 0L && this.lastAttacker != null) {
/*  354 */       setInCombatCache(null);
/*      */     } 
/*      */   }
/*      */   
/*      */   public Map<UUID, ClientBossExtraInfo> getExtraBossInfo() {
/*  360 */     return this.extraInfos;
/*      */   }
/*      */   
/*      */   public void addExtraBossInfo(UUID id, ClientBossExtraInfo info) {
/*  365 */     this.extraInfos.put(id, info);
/*      */   }
/*      */   
/*      */   public double getDoriki() {
/*  372 */     return this.doriki;
/*      */   }
/*      */   
/*      */   public boolean alterDoriki(double value, StatChangeSource source) {
/*  377 */     if (this.owner instanceof PlayerEntity) {
/*  378 */       DorikiEvent.Pre pre = new DorikiEvent.Pre((PlayerEntity)this.owner, value, source);
/*  379 */       if (MinecraftForge.EVENT_BUS.post((Event)pre))
/*  380 */         return false; 
/*  382 */       value = pre.getDoriki();
/*      */     } 
/*  384 */     this.doriki = MathHelper.func_151237_a(this.doriki + value, 0.0D, (double)CommonConfig.INSTANCE.getDorikiLimit());
/*  385 */     if (this.owner instanceof PlayerEntity) {
/*  386 */       DorikiEvent.Post post = new DorikiEvent.Post((PlayerEntity)this.owner, value, source);
/*  387 */       MinecraftForge.EVENT_BUS.post((Event)post);
/*  388 */       if (this.owner instanceof ServerPlayerEntity)
/*  389 */         ModAdvancements.OBTAIN_DORIKI.trigger((ServerPlayerEntity)this.owner, (int)this.doriki); 
/*      */     } 
/*  392 */     return true;
/*      */   }
/*      */   
/*      */   public void setDoriki(double value) {
/*  397 */     this.doriki = MathHelper.func_151237_a(value, 0.0D, (double)CommonConfig.INSTANCE.getDorikiLimit());
/*      */   }
/*      */   
/*      */   public long getBelly() {
/*  403 */     return this.belly;
/*      */   }
/*      */   
/*      */   public boolean alterBelly(long value, StatChangeSource source) {
/*  408 */     if (this.owner instanceof PlayerEntity) {
/*  409 */       CurrencyEvent.Pre pre = new CurrencyEvent.Pre((PlayerEntity)this.owner, value, Currency.BELLY, source);
/*  410 */       if (MinecraftForge.EVENT_BUS.post((Event)pre))
/*  411 */         return false; 
/*  413 */       value = pre.getAmount();
/*      */     } 
/*  415 */     this.belly = WyHelper.clamp(this.belly + value, 0L, 999999999L);
/*  416 */     if (this.owner instanceof PlayerEntity) {
/*  417 */       CurrencyEvent.Post post = new CurrencyEvent.Post((PlayerEntity)this.owner, value, Currency.BELLY, source);
/*  418 */       MinecraftForge.EVENT_BUS.post((Event)post);
/*  419 */       if (this.owner instanceof ServerPlayerEntity)
/*  420 */         ModAdvancements.OBTAIN_BELLY.trigger((ServerPlayerEntity)this.owner, (int)this.belly, false); 
/*      */     } 
/*  423 */     return true;
/*      */   }
/*      */   
/*      */   public void setBelly(long value) {
/*  429 */     this.belly = value;
/*      */   }
/*      */   
/*      */   public long getExtol() {
/*  435 */     return this.extol;
/*      */   }
/*      */   
/*      */   public boolean alterExtol(long value, StatChangeSource source) {
/*  440 */     if (this.owner instanceof PlayerEntity) {
/*  441 */       CurrencyEvent extolEvent = new CurrencyEvent((PlayerEntity)this.owner, value, Currency.EXTOL, source);
/*  442 */       if (MinecraftForge.EVENT_BUS.post((Event)extolEvent))
/*  443 */         return false; 
/*  445 */       value = extolEvent.getAmount();
/*      */     } 
/*  447 */     this.extol = WyHelper.clamp(this.extol + value, 0L, 999999999L);
/*  448 */     if (this.owner instanceof PlayerEntity) {
/*  449 */       CurrencyEvent.Post post = new CurrencyEvent.Post((PlayerEntity)this.owner, value, Currency.EXTOL, source);
/*  450 */       MinecraftForge.EVENT_BUS.post((Event)post);
/*      */     } 
/*  452 */     return true;
/*      */   }
/*      */   
/*      */   public void setExtol(long value) {
/*  458 */     this.extol = value;
/*      */   }
/*      */   
/*      */   public long getBounty() {
/*  464 */     return this.bounty;
/*      */   }
/*      */   
/*      */   public boolean alterBounty(long value, StatChangeSource source) {
/*  469 */     if (this.owner instanceof PlayerEntity) {
/*  470 */       BountyEvent.Pre pre = new BountyEvent.Pre((PlayerEntity)this.owner, value, source);
/*  471 */       if (MinecraftForge.EVENT_BUS.post((Event)pre))
/*  472 */         return false; 
/*  474 */       value = pre.getBounty();
/*      */     } 
/*  476 */     this.bounty = WyHelper.clamp(this.bounty + value, 0L, 100000000000L);
/*  477 */     if (this.owner instanceof PlayerEntity) {
/*  478 */       BountyEvent.Post post = new BountyEvent.Post((PlayerEntity)this.owner, value, source);
/*  479 */       MinecraftForge.EVENT_BUS.post((Event)post);
/*  480 */       if (this.owner instanceof ServerPlayerEntity)
/*  481 */         ModAdvancements.OBTAIN_BOUNTY.trigger((ServerPlayerEntity)this.owner, (int)this.bounty); 
/*      */     } 
/*  484 */     return true;
/*      */   }
/*      */   
/*      */   public void setBounty(long value) {
/*  490 */     this.bounty = value;
/*      */   }
/*      */   
/*      */   public int getCola() {
/*  495 */     return this.cola;
/*      */   }
/*      */   
/*      */   public void alterCola(int value) {
/*  500 */     this.cola = MathHelper.func_76125_a(this.cola + value, 0, getMaxCola());
/*      */   }
/*      */   
/*      */   public void setCola(int value) {
/*  505 */     this.cola = MathHelper.func_76125_a(value, 0, getMaxCola());
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public void setForcedCola(int value) {
/*  516 */     this.cola = value;
/*      */   }
/*      */   
/*      */   public void updateCola() {
/*  521 */     this.cola = MathHelper.func_76125_a(this.cola, 0, getMaxCola());
/*      */   }
/*      */   
/*      */   public int getMaxCola() {
/*  528 */     int maxCola = 100;
/*  531 */     maxCola += this.ultraCola * 20;
/*  534 */     if (this.owner != null) {
/*  535 */       IAbilityData props = AbilityDataCapability.get(this.owner);
/*  536 */       ColaBackpackBonusAbility backpackBonus = props.<ColaBackpackBonusAbility>getPassiveAbility(ColaBackpackBonusAbility.INSTANCE);
/*  537 */       if (backpackBonus != null)
/*  538 */         maxCola += 500; 
/*      */     } 
/*  542 */     maxCola = MathHelper.func_76125_a(maxCola, 0, 1000);
/*  544 */     return maxCola;
/*      */   }
/*      */   
/*      */   public int getUltraCola() {
/*  550 */     return this.ultraCola;
/*      */   }
/*      */   
/*      */   public void setUltraCola(int value) {
/*  556 */     this.ultraCola = MathHelper.func_76125_a(value, 0, 20);
/*      */   }
/*      */   
/*      */   public void addUltraCola(int value) {
/*  562 */     this.ultraCola = MathHelper.func_76125_a(this.ultraCola + value, 0, 20);
/*      */   }
/*      */   
/*      */   public double getLoyalty() {
/*  568 */     return this.loyalty;
/*      */   }
/*      */   
/*      */   public boolean alterLoyalty(double value, StatChangeSource source) {
/*  573 */     if (this.owner instanceof PlayerEntity) {
/*  574 */       LoyaltyEvent.Pre pre = new LoyaltyEvent.Pre((PlayerEntity)this.owner, value, source);
/*  575 */       if (MinecraftForge.EVENT_BUS.post((Event)pre))
/*  576 */         return false; 
/*  578 */       value = pre.getLoyalty();
/*      */     } 
/*  580 */     this.loyalty = MathHelper.func_151237_a(this.loyalty + value, -5.0D, 100.0D);
/*  581 */     if (this.owner instanceof PlayerEntity) {
/*  582 */       LoyaltyEvent.Post post = new LoyaltyEvent.Post((PlayerEntity)this.owner, value, source);
/*  583 */       MinecraftForge.EVENT_BUS.post((Event)post);
/*  584 */       if (this.owner instanceof ServerPlayerEntity)
/*  585 */         ModAdvancements.OBTAIN_LOYALTY.trigger((ServerPlayerEntity)this.owner, (int)this.loyalty); 
/*  588 */       if (this.loyalty <= -5.0D) {
/*  589 */         setFaction(ModValues.PIRATE);
/*  590 */         TranslationTextComponent translationTextComponent = new TranslationTextComponent(ModI18n.INFO_FACTION_CHANGE, new Object[] { ModI18n.FACTION_PIRATE.getString() });
/*  591 */         ((PlayerEntity)this.owner).func_146105_b((ITextComponent)translationTextComponent, true);
/*      */       } 
/*      */     } 
/*  594 */     return true;
/*      */   }
/*      */   
/*      */   public void setLoyalty(double value) {
/*  600 */     this.loyalty = value;
/*      */   }
/*      */   
/*      */   public int getInvulnerableTime() {
/*  605 */     return this.invulnerableTime;
/*      */   }
/*      */   
/*      */   public void alterInvulnerableTime(int value) {
/*  610 */     this.invulnerableTime = Math.max(0, this.invulnerableTime + value);
/*      */   }
/*      */   
/*      */   public void setInvulnerableTime(int value) {
/*  615 */     this.invulnerableTime = Math.max(value, 0);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public FactionHelper.MarineRank getMarineRank() {
/*  625 */     if (!isMarine())
/*  626 */       return null; 
/*  629 */     for (int i = 0; i < (FactionHelper.MarineRank.values()).length; i++) {
/*  631 */       FactionHelper.MarineRank rank = FactionHelper.MarineRank.values()[i];
/*  632 */       FactionHelper.MarineRank next = (i + 1 < (FactionHelper.MarineRank.values()).length) ? FactionHelper.MarineRank.values()[i + 1] : null;
/*  634 */       if (getLoyalty() >= (double)rank.getRequiredLoyalty() && (next == null || getLoyalty() < (double)next.getRequiredLoyalty()))
/*  636 */         return rank; 
/*      */     } 
/*  640 */     return FactionHelper.MarineRank.CHORE_BOY;
/*      */   }
/*      */   
/*      */   public boolean hasMarineRank(FactionHelper.MarineRank rank) {
/*  646 */     if (!isMarine())
/*  647 */       return false; 
/*  650 */     if (getMarineRank().ordinal() >= rank.ordinal())
/*  651 */       return true; 
/*  654 */     return false;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public FactionHelper.RevolutionaryRank getRevolutionaryRank() {
/*  662 */     if (!isRevolutionary())
/*  663 */       return null; 
/*  666 */     for (int i = 0; i < (FactionHelper.RevolutionaryRank.values()).length; i++) {
/*  668 */       FactionHelper.RevolutionaryRank rank = FactionHelper.RevolutionaryRank.values()[i];
/*  669 */       FactionHelper.RevolutionaryRank next = (i + 1 < (FactionHelper.RevolutionaryRank.values()).length) ? FactionHelper.RevolutionaryRank.values()[i + 1] : null;
/*  671 */       if (getLoyalty() >= (double)rank.getRequiredLoyalty() && (next == null || getLoyalty() < (double)next.getRequiredLoyalty()))
/*  673 */         return rank; 
/*      */     } 
/*  677 */     return FactionHelper.RevolutionaryRank.MEMBER;
/*      */   }
/*      */   
/*      */   public boolean hasRevolutionaryRank(FactionHelper.RevolutionaryRank rank) {
/*  683 */     if (!isRevolutionary())
/*  684 */       return false; 
/*  687 */     if (getRevolutionaryRank().ordinal() >= rank.ordinal())
/*  688 */       return true; 
/*  691 */     return false;
/*      */   }
/*      */   
/*      */   public boolean isPirate() {
/*  698 */     if (this.faction == null)
/*  699 */       return false; 
/*  702 */     return this.faction.equals(ModValues.PIRATE);
/*      */   }
/*      */   
/*      */   public boolean isMarine() {
/*  708 */     if (this.faction == null)
/*  709 */       return false; 
/*  712 */     return this.faction.equals(ModValues.MARINE);
/*      */   }
/*      */   
/*      */   public boolean isBountyHunter() {
/*  718 */     if (this.faction == null)
/*  719 */       return false; 
/*  722 */     return this.faction.equals(ModValues.BOUNTY_HUNTER);
/*      */   }
/*      */   
/*      */   public boolean isRevolutionary() {
/*  728 */     if (this.faction == null)
/*  729 */       return false; 
/*  732 */     return this.faction.equals(ModValues.REVOLUTIONARY);
/*      */   }
/*      */   
/*      */   public boolean isBandit() {
/*  738 */     if (this.faction == null)
/*  739 */       return false; 
/*  742 */     return this.faction.equals(ModValues.BANDIT);
/*      */   }
/*      */   
/*      */   public boolean isWorldGovernment() {
/*  747 */     if (this.faction == null)
/*  748 */       return false; 
/*  751 */     return this.faction.equals(ModValues.WORLD_GOVT);
/*      */   }
/*      */   
/*      */   public boolean isCivilian() {
/*  757 */     if (this.faction == null)
/*  758 */       return false; 
/*  761 */     return this.faction.equals(ModValues.CIVILIAN);
/*      */   }
/*      */   
/*      */   public boolean hasFaction() {
/*  767 */     return !this.faction.equals(ModValues.EMPTY);
/*      */   }
/*      */   
/*      */   public void setFaction(String value) {
/*  773 */     setFaction(new ResourceLocation(value));
/*      */   }
/*      */   
/*      */   public void setFaction(ResourceLocation value) {
/*  779 */     this.faction = value;
/*      */   }
/*      */   
/*      */   public ResourceLocation getFaction() {
/*  785 */     return this.faction;
/*      */   }
/*      */   
/*      */   public boolean isHuman() {
/*  791 */     if (this.race == null)
/*  792 */       return false; 
/*  795 */     return this.race.equals(ModValues.HUMAN);
/*      */   }
/*      */   
/*      */   public boolean isFishman() {
/*  801 */     if (this.race == null)
/*  802 */       return false; 
/*  805 */     return this.race.equals(ModValues.FISHMAN);
/*      */   }
/*      */   
/*      */   public boolean isCyborg() {
/*  811 */     if (this.race == null)
/*  812 */       return false; 
/*  815 */     return this.race.equals(ModValues.CYBORG);
/*      */   }
/*      */   
/*      */   public boolean isMink() {
/*  821 */     if (this.race == null)
/*  822 */       return false; 
/*  825 */     return this.race.equals(ModValues.MINK);
/*      */   }
/*      */   
/*      */   public boolean hasRace() {
/*  831 */     return !this.race.equals(ModValues.EMPTY);
/*      */   }
/*      */   
/*      */   public void setRace(String value) {
/*  837 */     setRace(new ResourceLocation(value));
/*      */   }
/*      */   
/*      */   public void setRace(ResourceLocation value) {
/*  843 */     this.race = value;
/*      */   }
/*      */   
/*      */   public ResourceLocation getRace() {
/*  849 */     return this.race;
/*      */   }
/*      */   
/*      */   public boolean isSwordsman() {
/*  855 */     if (this.fightingStyle == null)
/*  856 */       return false; 
/*  859 */     return this.fightingStyle.equals(ModValues.SWORDSMAN);
/*      */   }
/*      */   
/*      */   public boolean isSniper() {
/*  865 */     if (this.fightingStyle == null)
/*  866 */       return false; 
/*  869 */     return this.fightingStyle.equals(ModValues.SNIPER);
/*      */   }
/*      */   
/*      */   public boolean isDoctor() {
/*  875 */     if (this.fightingStyle == null)
/*  876 */       return false; 
/*  879 */     return this.fightingStyle.equals(ModValues.DOCTOR);
/*      */   }
/*      */   
/*      */   public boolean isWeatherWizard() {
/*  885 */     if (this.fightingStyle == null)
/*  886 */       return false; 
/*  889 */     return this.fightingStyle.equals(ModValues.ART_OF_WEATHER);
/*      */   }
/*      */   
/*      */   public boolean isBlackLeg() {
/*  895 */     if (this.fightingStyle == null)
/*  896 */       return false; 
/*  899 */     return this.fightingStyle.equals(ModValues.BLACK_LEG);
/*      */   }
/*      */   
/*      */   public boolean isBrawler() {
/*  905 */     if (this.fightingStyle == null)
/*  906 */       return false; 
/*  909 */     return this.fightingStyle.equals(ModValues.BRAWLER);
/*      */   }
/*      */   
/*      */   public boolean hasFightingStyle() {
/*  915 */     return !this.fightingStyle.equals(ModValues.EMPTY);
/*      */   }
/*      */   
/*      */   public void setFightingStyle(String value) {
/*  921 */     setFightingStyle(new ResourceLocation(value));
/*      */   }
/*      */   
/*      */   public void setFightingStyle(ResourceLocation value) {
/*  927 */     this.fightingStyle = value;
/*      */   }
/*      */   
/*      */   public ResourceLocation getFightingStyle() {
/*  933 */     return this.fightingStyle;
/*      */   }
/*      */   
/*      */   public boolean hasShadow() {
/*  939 */     return this.hasShadow;
/*      */   }
/*      */   
/*      */   public void setShadow(boolean value) {
/*  945 */     this.hasShadow = value;
/*      */   }
/*      */   
/*      */   public boolean hadChiyuEffect() {
/*  950 */     return this.hadChiyuEffect;
/*      */   }
/*      */   
/*      */   public void setChiyuEffect(boolean value) {
/*  955 */     this.hadChiyuEffect = value;
/*      */   }
/*      */   
/*      */   public boolean hasHeart() {
/*  961 */     return this.hasHeart;
/*      */   }
/*      */   
/*      */   public void setHeart(boolean value) {
/*  967 */     this.hasHeart = value;
/*      */   }
/*      */   
/*      */   public boolean isInCombatMode() {
/*  973 */     return this.inCombatMode;
/*      */   }
/*      */   
/*      */   public void setCombatMode(boolean value) {
/*  979 */     this.inCombatMode = value;
/*      */   }
/*      */   
/*      */   public boolean hasStrawDoll() {
/*  985 */     return this.hasStrawDoll;
/*      */   }
/*      */   
/*      */   public void setStrawDoll(boolean value) {
/*  991 */     this.hasStrawDoll = value;
/*      */   }
/*      */   
/*      */   public double getDamageMultiplier() {
/*  997 */     return this.damageMultiplier;
/*      */   }
/*      */   
/*      */   public void setDamageMultiplier(double multiplier) {
/* 1003 */     this.damageMultiplier = multiplier;
/*      */   }
/*      */   
/*      */   public boolean isBunnyMink() {
/* 1009 */     return this.subRace.equalsIgnoreCase("mink_bunny");
/*      */   }
/*      */   
/*      */   public boolean isDogMink() {
/* 1015 */     return this.subRace.equalsIgnoreCase("mink_dog");
/*      */   }
/*      */   
/*      */   public boolean isLionMink() {
/* 1021 */     return this.subRace.equalsIgnoreCase("mink_lion");
/*      */   }
/*      */   
/*      */   public void setSubRace(String value) {
/* 1027 */     this.subRace = value;
/*      */   }
/*      */   
/*      */   public String getSubRace() {
/* 1033 */     return this.subRace;
/*      */   }
/*      */   
/*      */   public boolean isRogue() {
/* 1039 */     return this.isRogue;
/*      */   }
/*      */   
/*      */   public void setRogue(boolean value) {
/* 1045 */     this.isRogue = value;
/* 1046 */     if (this.owner instanceof ServerPlayerEntity)
/* 1047 */       WyNetwork.sendTo(new SSetRogueModePacket(this.isRogue), (PlayerEntity)this.owner); 
/*      */   }
/*      */   
/*      */   public float getLeftImpulse() {
/* 1053 */     return this.leftImpulse;
/*      */   }
/*      */   
/*      */   public void setLeftImpulse(float value) {
/* 1058 */     this.leftImpulse = MathHelper.func_76131_a(value, -1.0F, 1.0F);
/*      */   }
/*      */   
/*      */   public float getForwardImpulse() {
/* 1063 */     return this.forwardImpulse;
/*      */   }
/*      */   
/*      */   public void setForwardImpulse(float value) {
/* 1068 */     this.forwardImpulse = MathHelper.func_76131_a(value, -1.0F, 1.0F);
/*      */   }
/*      */   
/*      */   public boolean isJumping() {
/* 1073 */     return this.isJumping;
/*      */   }
/*      */   
/*      */   public void setJumping(boolean value) {
/* 1078 */     this.isJumping = value;
/*      */   }
/*      */   
/*      */   public int getJumpTicks() {
/* 1083 */     return this.jumpTicks;
/*      */   }
/*      */   
/*      */   public void setJumpTicks(int value) {
/* 1088 */     this.jumpTicks = value;
/*      */   }
/*      */   
/*      */   public void alterJumpTicks(int value) {
/* 1093 */     this.jumpTicks += value;
/*      */   }
/*      */   
/*      */   public float getOriginalChiyupopoHealth() {
/* 1098 */     return this.originalChiyupopoHealth;
/*      */   }
/*      */   
/*      */   public void setOriginalChiyupopoHealth(float health) {
/* 1103 */     this.originalChiyupopoHealth = health;
/*      */   }
/*      */   
/*      */   @OnlyIn(Dist.CLIENT)
/*      */   public void pinCamera(PlayerEntity player) {
/* 1109 */     this.cameraYaw = player.field_70177_z;
/* 1110 */     this.cameraPitch = player.field_70125_A;
/* 1111 */     this.cameraRotations = new float[] { this.cameraPitch, this.cameraYaw };
/* 1112 */     this.hasCameraPinned = true;
/* 1113 */     this.initialYaw = 0.0F;
/* 1114 */     this.maxYaw = 0.0F;
/* 1115 */     this.initialPitch = 0.0F;
/* 1116 */     this.maxPitch = 0.0F;
/* 1117 */     this.clampCameraYaw = false;
/* 1118 */     this.clampCameraPitch = false;
/* 1119 */     this.cameraPinTicks = 0;
/*      */   }
/*      */   
/*      */   @OnlyIn(Dist.CLIENT)
/*      */   public void clampCameraYaw(PlayerEntity player, float initialYaw, float maxYaw) {
/* 1125 */     this.initialYaw = initialYaw;
/* 1126 */     this.maxYaw = maxYaw;
/* 1127 */     this.clampCameraYaw = true;
/*      */   }
/*      */   
/*      */   @OnlyIn(Dist.CLIENT)
/*      */   public void clampCameraPitch(PlayerEntity player, float initialPitch, float maxPitch) {
/* 1133 */     this.initialPitch = initialPitch;
/* 1134 */     this.maxPitch = maxPitch;
/* 1135 */     this.clampCameraPitch = true;
/*      */   }
/*      */   
/*      */   public void unpinCamera() {
/* 1140 */     this.hasCameraPinned = false;
/*      */   }
/*      */   
/*      */   public boolean hasCameraPinned() {
/* 1145 */     return this.hasCameraPinned;
/*      */   }
/*      */   
/*      */   public float[] getCameraRotations() {
/* 1150 */     return this.cameraRotations;
/*      */   }
/*      */   
/*      */   public float getCameraInitialYaw() {
/* 1155 */     return this.initialYaw;
/*      */   }
/*      */   
/*      */   public float getCameraMaxYaw() {
/* 1160 */     return this.maxYaw;
/*      */   }
/*      */   
/*      */   public boolean hasCameraYawClamped() {
/* 1165 */     return this.clampCameraYaw;
/*      */   }
/*      */   
/*      */   public float getCameraInitialPitch() {
/* 1170 */     return this.initialPitch;
/*      */   }
/*      */   
/*      */   public float getCameraMaxPitch() {
/* 1175 */     return this.maxPitch;
/*      */   }
/*      */   
/*      */   public boolean hasCameraPitchClamped() {
/* 1180 */     return this.clampCameraPitch;
/*      */   }
/*      */   
/*      */   public void setCameraPinTimer(int ticks) {
/* 1185 */     this.cameraPinTicks = ticks;
/*      */   }
/*      */   
/*      */   public void tickCameraPin() {
/* 1190 */     if (this.cameraPinTicks > 0 && 
/* 1191 */       this.cameraPinTicks-- <= 0)
/* 1192 */       unpinCamera(); 
/*      */   }
/*      */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */