/*     */ package xyz.pixelatedw.mineminenomi.events;
/*     */ 
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MobEntity;
/*     */ import net.minecraft.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.entity.ai.attributes.ModifiableAttributeInstance;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.util.DamageSource;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import xyz.pixelatedw.mineminenomi.api.enums.StatChangeSource;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.BountyHelper;
/*     */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.haki.HakiDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.haki.IHakiData;
/*     */ import xyz.pixelatedw.mineminenomi.data.world.ExtendedWorldData;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncEntityStatsPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyDebug;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class StatsGainEvents {
/*     */   private static final double HEALTH_STAT_MAX = 750.0D;
/*     */   
/*     */   private static final double ATTACK_STAT_MAX = 40.0D;
/*     */   
/*     */   public static void setSpawnStats(MobEntity entity) {
/*  41 */     ModifiableAttributeInstance attrAtk = entity.func_233645_dx_().func_233779_a_(Attributes.field_233823_f_);
/*  42 */     ModifiableAttributeInstance attrHP = entity.func_233645_dx_().func_233779_a_(Attributes.field_233818_a_);
/*  44 */     if (attrAtk == null || attrHP == null)
/*     */       return; 
/*  48 */     boolean isHardDifficulty = (entity.field_70170_p.func_175659_aa().func_151525_a() > Difficulty.NORMAL.func_151525_a());
/*  50 */     double attackValue = attrAtk.func_111126_e();
/*  51 */     double healthValue = attrHP.func_111126_e();
/*  53 */     IEntityStats statProps = EntityStatsCapability.get((LivingEntity)entity);
/*  54 */     IHakiData hakiProps = HakiDataCapability.get((LivingEntity)entity);
/*  57 */     if (statProps != null && statProps.getDoriki() <= 0.0D) {
/*  58 */       double dorikiLimit = 10000.0D;
/*  59 */       double dummyDoriki = healthValue / 750.0D * 0.3D + attackValue / 40.0D * 0.7D * dorikiLimit * 0.8D;
/*  60 */       int randomExtraDoriki = (int)Math.round(dummyDoriki / 10.0D);
/*  61 */       if (randomExtraDoriki > 0)
/*  62 */         dummyDoriki += (double)entity.func_70681_au().nextInt(randomExtraDoriki); 
/*  64 */       if (isHardDifficulty)
/*  65 */         dummyDoriki += WyHelper.randomWithRange(250, 750); 
/*  67 */       dummyDoriki = MathHelper.func_151237_a(dummyDoriki, 50.0D, dorikiLimit);
/*  69 */       long dummyBelly = (long)(dummyDoriki / 100.0D);
/*  70 */       int randomExtraBelly = Math.round((float)dummyBelly / 2.0F);
/*  71 */       if (randomExtraBelly > 0)
/*  72 */         dummyBelly += (long)entity.func_70681_au().nextInt(randomExtraBelly); 
/*  74 */       dummyBelly = WyHelper.clamp(dummyBelly, 1L, 999999999L);
/*  76 */       statProps.setDoriki(dummyDoriki);
/*  77 */       statProps.setBelly(dummyBelly);
/*     */     } 
/*  82 */     if (hakiProps != null) {
/*  83 */       double hakiLimit = 100.0D;
/*  85 */       if (hakiProps.getKenbunshokuHakiExp() <= 0.0F) {
/*  86 */         double dummyObs = healthValue / 750.0D * 0.6D + attackValue / 40.0D * 0.4D * hakiLimit * 0.8D;
/*  87 */         int randomExtraObs = (int)Math.round(dummyObs / 10.0D);
/*  88 */         if (randomExtraObs > 0)
/*  89 */           dummyObs += (double)entity.func_70681_au().nextInt(randomExtraObs); 
/*  91 */         if (isHardDifficulty)
/*  92 */           dummyObs += WyHelper.randomWithRange(5, 10); 
/*  94 */         dummyObs = MathHelper.func_151237_a(dummyObs, 2.5D, hakiLimit);
/*  96 */         hakiProps.setKenbunshokuHakiExp((float)dummyObs);
/*     */       } 
/* 101 */       if (hakiProps.getBusoshokuHakiExp() <= 0.0F) {
/* 102 */         double dummyBuso = healthValue / 750.0D * 0.4D + attackValue / 40.0D * 0.6D * hakiLimit * 0.8D;
/* 103 */         int randomExtraBuso = (int)Math.round(dummyBuso / 10.0D);
/* 104 */         if (randomExtraBuso > 0)
/* 105 */           dummyBuso += (double)entity.func_70681_au().nextInt(randomExtraBuso); 
/* 107 */         if (isHardDifficulty)
/* 108 */           dummyBuso += WyHelper.randomWithRange(5, 10); 
/* 110 */         dummyBuso = MathHelper.func_151237_a(dummyBuso, 2.5D, hakiLimit);
/* 112 */         hakiProps.setBusoshokuHakiExp((float)dummyBuso);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void removeIssuedBounty(LivingEntity target) {
/* 120 */     if (target.field_70170_p.field_72995_K)
/*     */       return; 
/* 124 */     ExtendedWorldData worldData = ExtendedWorldData.get();
/* 125 */     if (worldData.hasIssuedBounty(target))
/* 126 */       worldData.removeBounty(target.func_110124_au()); 
/*     */   }
/*     */   
/*     */   public static void giveStats(LivingEntity target, DamageSource source) {
/* 131 */     if (target.field_70170_p.field_72995_K)
/*     */       return; 
/* 135 */     if (!CommonConfig.INSTANCE.isMobRewardsEnabled())
/*     */       return; 
/* 139 */     if (WyHelper.isInChallengeDimension(target.field_70170_p))
/*     */       return; 
/* 144 */     PlayerEntity player = null;
/* 145 */     if (source.func_76346_g() instanceof PlayerEntity) {
/* 146 */       player = (PlayerEntity)source.func_76346_g();
/* 148 */     } else if (source instanceof xyz.pixelatedw.mineminenomi.api.damagesource.AbilityDamageSource && source.func_76364_f() instanceof PlayerEntity) {
/* 149 */       player = (PlayerEntity)source.func_76364_f();
/*     */     } 
/* 152 */     if (player == null)
/*     */       return; 
/* 157 */     IEntityStats props = EntityStatsCapability.get((LivingEntity)player);
/* 159 */     long plusBelly = 0L;
/* 160 */     long plusBounty = 0L;
/* 161 */     double plusDoriki = 0.0D;
/* 162 */     StatChangeSource statSource = StatChangeSource.KILL_NPC;
/* 164 */     IEntityStats targetprops = EntityStatsCapability.get(target);
/* 165 */     if ((props.isMarine() || targetprops.isBountyHunter()) && (targetprops.isMarine() || targetprops.isBountyHunter())) {
/* 166 */       player.func_146105_b(ModI18n.INFO_LOYALTY_DROPPED, true);
/* 167 */       StatChangeSource loyaltySource = (target instanceof PlayerEntity) ? StatChangeSource.KILL_PLAYER : StatChangeSource.KILL_NPC;
/* 168 */       props.alterLoyalty(-0.5D, loyaltySource);
/*     */     } 
/* 171 */     if (target instanceof PlayerEntity) {
/* 172 */       double dorikiLost = targetprops.getDoriki() - WyHelper.percentage((double)CommonConfig.INSTANCE.getDorikiKeepPercentage(), targetprops.getDoriki());
/* 173 */       plusDoriki = dorikiLost / 4.0D;
/* 175 */       double bountyLost = (double)targetprops.getBounty() - WyHelper.percentage((double)CommonConfig.INSTANCE.getBountyKeepPercentage(), (double)targetprops.getBounty());
/* 176 */       plusBounty = (long)(bountyLost / 2.0D);
/* 178 */       double bellyLost = (double)targetprops.getBelly() - WyHelper.percentage((double)CommonConfig.INSTANCE.getBellyKeepPercentage(), (double)targetprops.getBelly());
/* 179 */       plusBelly = (long)bellyLost;
/* 181 */       statSource = StatChangeSource.KILL_PLAYER;
/*     */     } else {
/* 184 */       if (target instanceof xyz.pixelatedw.mineminenomi.entities.mobs.ability.DoppelmanEntity || target instanceof xyz.pixelatedw.mineminenomi.entities.mobs.ability.NightmareSoldierEntity || target instanceof xyz.pixelatedw.mineminenomi.entities.mobs.ability.MirageCloneEntity || target instanceof xyz.pixelatedw.mineminenomi.entities.mobs.ability.BlackKnightEntity || target instanceof xyz.pixelatedw.mineminenomi.entities.mobs.ability.WaxCloneEntity)
/*     */         return; 
/* 189 */       if (props.isMarine() && targetprops.isMarine())
/*     */         return; 
/* 193 */       if (props.isRevolutionary() && targetprops.isRevolutionary())
/*     */         return; 
/* 197 */       LootTable loottable = target.field_70170_p.func_73046_m().func_200249_aQ().func_186521_a(target.func_213346_cF());
/* 198 */       if (loottable.getPool("mineminenomi:stats") != null)
/*     */         return; 
/* 202 */       double targetDoriki = targetprops.getDoriki();
/* 204 */       if (targetDoriki > 0.0D) {
/* 205 */         plusDoriki = targetDoriki / 100.0D;
/* 207 */         if (props.getDoriki() > targetDoriki)
/* 208 */           plusDoriki = targetDoriki / 10000.0D; 
/* 211 */         if (plusDoriki < 1.0D && CommonConfig.INSTANCE.isMinimumDorikiPerKillEnabled())
/* 212 */           plusDoriki = 1.0D; 
/* 215 */         plusBounty = (long)targetDoriki / 20L;
/* 216 */         plusBelly = targetprops.getBelly();
/*     */       } 
/* 219 */       if (target instanceof net.minecraft.entity.merchant.villager.VillagerEntity) {
/* 220 */         plusBounty = 250L;
/* 222 */       } else if (target instanceof xyz.pixelatedw.mineminenomi.entities.mobs.NotoriousEntity && 
/* 223 */         plusDoriki < 100.0D) {
/* 224 */         plusDoriki = 100.0D;
/*     */       } 
/* 228 */       plusDoriki *= CommonConfig.INSTANCE.getDorikiRewardMultiplier();
/* 229 */       plusBounty = (long)((double)plusBounty * CommonConfig.INSTANCE.getBountyRewardMultiplier());
/* 230 */       plusBelly = (long)((double)plusBelly * CommonConfig.INSTANCE.getBellyRewardMultiplier());
/* 231 */       statSource = StatChangeSource.KILL_NPC;
/*     */     } 
/* 234 */     WyDebug.debug("\nDoriki: " + plusDoriki + "\nBelly: " + plusBelly + "\nBounty: " + plusBounty);
/* 237 */     if (plusDoriki > 0.0D)
/* 238 */       props.alterDoriki(plusDoriki, statSource); 
/* 242 */     if (BountyHelper.canGainBounty((LivingEntity)player) && plusBounty > 0L)
/* 243 */       props.alterBounty(plusBounty, statSource); 
/* 247 */     if (plusBelly > 0L)
/* 248 */       props.alterBelly(plusBelly, statSource); 
/* 251 */     WyNetwork.sendTo(new SSyncEntityStatsPacket(player.func_145782_y(), props), player);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */