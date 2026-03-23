/*     */ package xyz.pixelatedw.mineminenomi.entities.mobs;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Random;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Supplier;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.entity.CreatureEntity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MobEntity;
/*     */ import net.minecraft.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.entity.ai.attributes.AttributeModifierMap;
/*     */ import net.minecraft.entity.ai.attributes.Attributes;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.inventory.EquipmentSlotType;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.util.IItemProvider;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import net.minecraft.util.text.StringTextComponent;
/*     */ import net.minecraft.world.World;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.blackleg.BlackLegPassiveBonusesAbility;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.brawler.BrawlerPassiveBonusesAbility;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.electro.MinkPassiveBonusesAbility;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.fishmankarate.FishmanPassiveBonusesAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.ServerOPBossInfo;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ai.AbilityWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ai.NPCPhaseManager;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.AttributeHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.MobsHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.poi.INotoriousTarget;
/*     */ import xyz.pixelatedw.mineminenomi.api.poi.TrackedNPC;
/*     */ import xyz.pixelatedw.mineminenomi.api.util.WeightedList;
/*     */ import xyz.pixelatedw.mineminenomi.config.AbilitiesConfig;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.DashDodgeProjectilesGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.DashDodgeTargetGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.ImprovedMeleeAttackGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.JumpOutOfHoleGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.PersonalSpaceTargetGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.SprintTowardsTargetGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.AlwaysActiveAbilityWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.GapCloserGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.KnifeThrowingGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.blackleg.AntiMannerKickCourseWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.blackleg.ConcasseWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.blackleg.ExtraHachisWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.blackleg.PartyTableKickCourseWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.brawler.ChargedPunchWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.electro.EleclawWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.electro.ElectricalLunaWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.electro.ElectricalMissileWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.electro.ElectricalTempestaWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.KachiageHaisokuWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.KarakusagawaraSeikenWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.MizuOsuWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.MizuShuryudanWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.MurasameWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.SamehadaShoteiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.fishman.UchimizuWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.haki.BusoshokuHakiFullbodyHardeningWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.haki.BusoshokuHakiInternalDestructionWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.haki.HaoshokuHakiInfusionWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.haki.KenbunshokuHakiFutureSightWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.rokushiki.GeppoWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.rokushiki.KamieWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.rokushiki.RankyakuWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.rokushiki.ShiganWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.rokushiki.SoruWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.rokushiki.TekkaiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.sniper.KaenBoshiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.sniper.KemuriBoshiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.sniper.NemuriBoshiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.sniper.RenpatsuNamariBoshiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.sniper.SakuretsuSabotenBoshiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.sniper.TetsuBoshiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.goals.abilities.sniper.TokuyoAburaBoshiWrapperGoal;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModArmors;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAttributes;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModItems;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModValues;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModWeapons;
/*     */ import xyz.pixelatedw.mineminenomi.items.weapons.ModGunItem;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ public class NotoriousEntity extends OPEntity implements INotoriousTarget {
/*  85 */   private static final ResourceLocation[] STYLES = new ResourceLocation[] { ModValues.SWORDSMAN, ModValues.BRAWLER, ModValues.BLACK_LEG, ModValues.SNIPER };
/*     */   
/*  86 */   private static final ResourceLocation[] RACES = new ResourceLocation[] { ModValues.HUMAN, ModValues.FISHMAN };
/*     */   
/*  87 */   private static final Map<ResourceLocation, ArrayList<Supplier<? extends Item>>> MELEE_FACTION_WEAPONS = createFactionWeaponsMap();
/*     */   
/*  89 */   private static final String[] PIRATE_NAMES = new String[] { 
/*  89 */       "Allison", "Bellamy", "Benito", "Barrow", "Caesar", "Bonnet", "Burke", "Chivers", "Coward", "Derdrake", 
/*  89 */       "Frowd", "Hands", "Julian", "Low", "Lyne", "Pargo", "Roberts", "Almeida", "Shih", "Abbas", 
/*  89 */       "Willems", "Veale", "Lewis", "Hamlin", "Andreson", "Wittebol", "Worst" };
/*     */   
/*  91 */   private static final String[] PIRATE_PRE_TITLES = new String[] { 
/*  91 */       "Tyrant", "Sir", "Don", "Iron Hand", "Boss", "Commander", "Black Arm", "Mountain", "Red-Eye", "Dead-Eye", 
/*  91 */       "Savage", "Captain", "Silver Blade", "Black Beard", "Mountain Slasher", "General", "Commodore", "Sharp Fang", "Dreadful" };
/*     */   
/*  93 */   private static final String[] PIRATE_POST_TITLES = new String[] { 
/*  93 */       "the Hyena", "the Beheader", "the Cannibal", "the Mad", "the Mighty", "the Superior", "the Lonely", "the Sea Weasel", "the Commander", "the Merciless", 
/*  93 */       "the Wicked", "the Usurper", "the Mercenary", "the Great", "the Undying", "of the North Blue", "of the South Blue", "of the East Blue", "of the West Blue", "the Sea King", 
/*  93 */       "the Burglar", "the Devil", "the Devil Child", "the Gentleman Pirate", "the Surgeon of Death", "the Massacre Soldier" };
/*     */   
/*  97 */   private static final String[] MARINE_NAMES = new String[] { 
/*  97 */       "Golden", "Goffe", "Griffin", "Hoar", "John", "Liddell", "Penniston", "Aregnaudeau", "Jennings", "Enriquez", 
/*  97 */       "Day", "Crapo", "Burches", "Barnet", "Ashworth", "Wright", "Woolerly", "Ras", "Pardal", "Paine", 
/*  97 */       "Morgan", "Mansfield", "Henley", "Essex", "Browne", "Bequel" };
/*     */   
/*     */   private static Map<ResourceLocation, ArrayList<Supplier<? extends Item>>> createFactionWeaponsMap() {
/* 101 */     Map<ResourceLocation, ArrayList<Supplier<? extends Item>>> map = new HashMap<>();
/* 102 */     map.put(ModValues.PIRATE, MobsHelper.PIRATE_SWORDS);
/* 103 */     map.put(ModValues.MARINE, MobsHelper.MARINE_CAPTAIN_SWORDS);
/* 104 */     map.put(ModValues.BANDIT, MobsHelper.BANDIT_SWORDS);
/* 105 */     return map;
/*     */   }
/*     */   
/* 108 */   private final ServerOPBossInfo bossInfo = new ServerOPBossInfo(func_200201_e());
/*     */   
/* 109 */   private final NPCPhaseManager phaseManager = new NPCPhaseManager((MobEntity)this);
/*     */   
/*     */   private float difficulty;
/*     */   
/*     */   private boolean isTriggered;
/*     */   
/*     */   private TrackedNPC trackedData;
/*     */   
/*     */   private Random trackedRandom;
/*     */   
/*     */   public NotoriousEntity(EntityType<?> type, World world, ResourceLocation faction) {
/* 116 */     this(type, world, faction, null);
/*     */   }
/*     */   
/*     */   public NotoriousEntity(EntityType<?> type, World world, ResourceLocation faction, @Nullable TrackedNPC trackedData) {
/* 120 */     super(type, world);
/* 121 */     if (world != null && !world.field_72995_K) {
/* 122 */       if (trackedData != null) {
/* 123 */         this.trackedData = trackedData;
/* 124 */         this.trackedRandom = new Random(this.trackedData.getSeed());
/* 125 */         func_184221_a(trackedData.getUUID());
/*     */       } else {
/* 127 */         this.trackedRandom = this.field_70146_Z;
/* 128 */         func_184221_a(new UUID(this.trackedRandom.nextLong(), this.trackedRandom.nextLong()));
/*     */       } 
/* 131 */       getEntityStats().setFaction(faction);
/* 132 */       if (trackedData != null) {
/* 133 */         getEntityStats().setFightingStyle(trackedData.getStyle());
/* 134 */         getEntityStats().setRace(trackedData.getRace());
/*     */       } 
/* 137 */       setDetails();
/* 139 */       if (this.trackedRandom.nextFloat() < 0.5F)
/* 140 */         if (this.trackedRandom.nextFloat() < 0.3F) {
/* 141 */           func_184201_a(EquipmentSlotType.HEAD, new ItemStack((IItemProvider)ModItems.THREE_CIGARS.get()));
/*     */         } else {
/* 144 */           func_184201_a(EquipmentSlotType.HEAD, new ItemStack((IItemProvider)ModItems.CIGAR.get()));
/*     */         }  
/* 148 */       boolean isHardDifficulty = isAboveNormalDifficulty();
/* 149 */       setDoriki(6000.0D + WyHelper.randomWithRange(0, 2000) + (isHardDifficulty ? WyHelper.randomWithRange(0, 1000) : 0.0D));
/* 150 */       setBelly(500.0D + WyHelper.randomWithRange(0, 100));
/* 151 */       if (faction.equals(ModValues.PIRATE) || faction.equals(ModValues.BANDIT)) {
/* 152 */         long bounty = (long)(100000000 + this.field_70146_Z.nextInt(400000000));
/* 153 */         getEntityStats().setBounty(bounty);
/*     */       } 
/* 156 */       AttributeHelper.updateToughnessAttribute((LivingEntity)this);
/* 157 */       func_110148_a((Attribute)ModAttributes.GCD.get()).func_111128_a(isHardDifficulty ? 20.0D : 40.0D);
/* 158 */       func_110148_a((Attribute)ModAttributes.FAUX_PROTECTION.get()).func_111128_a(20.0D);
/* 159 */       func_110148_a((Attribute)ModAttributes.TOUGHNESS.get()).func_111128_a(8.0D);
/* 161 */       MobsHelper.addBasicNPCGoals((CreatureEntity)this);
/* 163 */       this.field_70714_bg.func_75776_a(0, new JumpOutOfHoleGoal((MobEntity)this));
/* 164 */       this.field_70714_bg.func_75776_a(0, new GapCloserGoal((MobEntity)this));
/* 165 */       this.field_70714_bg.func_75776_a(0, new DashDodgeProjectilesGoal((MobEntity)this, 200.0F, 2.5F));
/* 166 */       this.field_70714_bg.func_75776_a(0, new DashDodgeTargetGoal((MobEntity)this, 250.0F, 2.5F));
/* 167 */       this.field_70714_bg.func_75776_a(0, new SprintTowardsTargetGoal((MobEntity)this));
/* 169 */       this.field_70714_bg.func_75776_a(1, new ImprovedMeleeAttackGoal((CreatureEntity)this, 1.0D, true));
/* 170 */       if (getEntityStats().isBandit())
/* 171 */         this.field_70714_bg.func_75776_a(2, new KnifeThrowingGoal(this).setAmount(3)); 
/* 174 */       this.field_70715_bh.func_75776_a(1, new PersonalSpaceTargetGoal((MobEntity)this));
/* 176 */       IEntityStats props = EntityStatsCapability.get((LivingEntity)this);
/* 178 */       WeightedList<Supplier<Goal>> goals = new WeightedList<>(new Object[0]);
/* 179 */       if (props.isHuman()) {
/* 180 */         goals.addEntry(() -> new SoruWrapperGoal((MobEntity)this), 10.0F);
/* 181 */         goals.addEntry(() -> new ShiganWrapperGoal((MobEntity)this), 10.0F);
/* 182 */         goals.addEntry(() -> new TekkaiWrapperGoal((MobEntity)this), 10.0F);
/* 183 */         goals.addEntry(() -> new RankyakuWrapperGoal((MobEntity)this), 10.0F);
/* 184 */         goals.addEntry(() -> new GeppoWrapperGoal((MobEntity)this), 10.0F);
/* 185 */         goals.addEntry(() -> new KamieWrapperGoal((MobEntity)this), 10.0F);
/* 187 */       } else if (props.isFishman()) {
/* 188 */         this.field_70714_bg.func_75776_a(0, new AlwaysActiveAbilityWrapperGoal<>((MobEntity)this, FishmanPassiveBonusesAbility.INSTANCE));
/* 189 */         goals.addEntry(() -> new KarakusagawaraSeikenWrapperGoal((MobEntity)this), 10.0F);
/* 190 */         goals.addEntry(() -> new KachiageHaisokuWrapperGoal((MobEntity)this), 10.0F);
/* 191 */         goals.addEntry(() -> new MurasameWrapperGoal((MobEntity)this), 10.0F);
/* 192 */         goals.addEntry(() -> new SamehadaShoteiWrapperGoal((MobEntity)this), 10.0F);
/* 193 */         goals.addEntry(() -> new MizuOsuWrapperGoal((MobEntity)this), 10.0F);
/* 194 */         if (isHardDifficulty || this.trackedRandom.nextInt(3) == 0) {
/* 195 */           goals.addEntry(() -> new MizuShuryudanWrapperGoal((MobEntity)this), 10.0F);
/*     */         } else {
/* 198 */           goals.addEntry(() -> new UchimizuWrapperGoal((MobEntity)this), 10.0F);
/*     */         } 
/* 201 */       } else if (props.isMink()) {
/* 202 */         this.field_70714_bg.func_75776_a(0, new AlwaysActiveAbilityWrapperGoal<>((MobEntity)this, MinkPassiveBonusesAbility.INSTANCE));
/* 203 */         goals.addEntry(() -> new EleclawWrapperGoal((MobEntity)this), 3.0F);
/* 204 */         goals.addEntry(() -> new ElectricalLunaWrapperGoal((MobEntity)this), 3.0F);
/* 205 */         goals.addEntry(() -> new ElectricalMissileWrapperGoal((MobEntity)this), 3.0F);
/* 206 */         goals.addEntry(() -> new ElectricalTempestaWrapperGoal((MobEntity)this), 3.0F);
/*     */       } 
/* 208 */       int racialAbilities = 3 + this.trackedRandom.nextInt(3 + (isHardDifficulty ? 2 : 0));
/* 209 */       MobsHelper.getRandomizedGoals((MobEntity)this, racialAbilities, goals).forEach(goal -> this.field_70714_bg.func_75776_a(2, goal));
/* 211 */       MobsHelper.addBusoshokuHaki((MobEntity)this, 100);
/* 212 */       boolean hasAdvancedHaki = (isHardDifficulty || this.trackedRandom.nextInt(3) == 0 || getDoriki() >= 8000.0D);
/* 213 */       if (hasAdvancedHaki) {
/* 214 */         this.field_70714_bg.func_75776_a(1, new BusoshokuHakiInternalDestructionWrapperGoal((MobEntity)this));
/* 215 */         this.field_70714_bg.func_75776_a(1, new HaoshokuHakiInfusionWrapperGoal((MobEntity)this));
/* 216 */         this.field_70714_bg.func_75776_a(1, new BusoshokuHakiFullbodyHardeningWrapperGoal((MobEntity)this));
/* 217 */         if (getDoriki() >= 7000.0D || this.trackedRandom.nextInt(3) == 0)
/* 218 */           this.field_70714_bg.func_75776_a(1, new KenbunshokuHakiFutureSightWrapperGoal((MobEntity)this)); 
/*     */       } 
/* 222 */       int fruitChance = AbilitiesConfig.OPEN_WORLD_FRUIT_USERS.get();
/* 223 */       if (fruitChance > 0 && this.trackedRandom.nextInt(100) <= fruitChance)
/* 224 */         MobsHelper.getRandomDevilFruitAbilities((MobEntity)this).ifPresent(list -> list.forEach(goal -> this.field_70714_bg.func_75776_a(2, goal))); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static NotoriousEntity createMarine(EntityType<?> type, World world) {
/* 230 */     return new NotoriousEntity(type, world, ModValues.MARINE);
/*     */   }
/*     */   
/*     */   public static NotoriousEntity createPirate(EntityType<?> type, World world) {
/* 234 */     return new NotoriousEntity(type, world, ModValues.PIRATE);
/*     */   }
/*     */   
/*     */   public static NotoriousEntity createBandit(EntityType<?> type, World world) {
/* 238 */     return new NotoriousEntity(type, world, ModValues.BANDIT);
/*     */   }
/*     */   
/*     */   public static AttributeModifierMap.MutableAttribute createAttributes() {
/* 242 */     return OPEntity.createAttributes()
/* 243 */       .func_233815_a_(Attributes.field_233819_b_, 60.0D)
/* 244 */       .func_233815_a_(Attributes.field_233821_d_, 0.30000001192092896D)
/* 245 */       .func_233815_a_(Attributes.field_233823_f_, 6.0D)
/* 246 */       .func_233815_a_(Attributes.field_233818_a_, WyHelper.randomWithRange(200, 250))
/* 247 */       .func_233815_a_(Attributes.field_233826_i_, 20.0D)
/* 248 */       .func_233815_a_(Attributes.field_233827_j_, 10.0D);
/*     */   }
/*     */   
/*     */   private void setCustomName(Random random) {
/* 252 */     IEntityStats props = EntityStatsCapability.get((LivingEntity)this);
/* 253 */     if (props == null)
/*     */       return; 
/* 257 */     if (props.isMarine()) {
/* 258 */       String name = MARINE_NAMES[random.nextInt(MARINE_NAMES.length)];
/* 259 */       func_200203_b(new StringTextComponent("Vice Admiral " + name));
/* 262 */     } else if (random.nextInt(64) == 0) {
/* 263 */       if (random.nextBoolean()) {
/* 264 */         func_200203_b(new StringTextComponent("Jack the Sparrow"));
/*     */       } else {
/* 267 */         func_200203_b(new StringTextComponent("Captain Jack Sparrow"));
/*     */       } 
/*     */     } else {
/* 271 */       String name = PIRATE_NAMES[random.nextInt(PIRATE_NAMES.length)];
/* 272 */       String prefix = "";
/* 273 */       String suffix = "";
/* 274 */       if (random.nextInt(3) == 0) {
/* 276 */         if (random.nextBoolean()) {
/* 277 */           prefix = PIRATE_PRE_TITLES[random.nextInt(PIRATE_PRE_TITLES.length)] + " ";
/* 279 */           if (random.nextInt(4) == 0)
/* 280 */             suffix = PIRATE_POST_TITLES[random.nextInt(PIRATE_POST_TITLES.length)]; 
/*     */         } else {
/* 284 */           suffix = PIRATE_POST_TITLES[random.nextInt(PIRATE_POST_TITLES.length)];
/*     */         } 
/*     */       } else {
/* 288 */         prefix = "Captain ";
/*     */       } 
/* 290 */       func_200203_b(new StringTextComponent(prefix + name + (suffix.isEmpty() ? "" : (" " + suffix))));
/*     */     } 
/* 293 */     this.bossInfo.func_186739_a(func_200201_e());
/*     */   }
/*     */   
/*     */   public void func_70071_h_() {
/* 298 */     this.bossInfo.tick((LivingEntity)this);
/* 299 */     super.func_70071_h_();
/*     */   }
/*     */   
/*     */   public void func_184178_b(ServerPlayerEntity player) {
/* 304 */     super.func_184178_b(player);
/* 306 */     if (this.bossInfo != null)
/* 307 */       this.bossInfo.func_186760_a(player); 
/* 310 */     if (!this.isTriggered)
/* 311 */       this.isTriggered = true; 
/* 314 */     this.bossInfo.func_186739_a(func_200201_e());
/*     */   }
/*     */   
/*     */   public void func_184203_c(ServerPlayerEntity player) {
/* 319 */     super.func_184203_c(player);
/* 321 */     if (this.bossInfo != null)
/* 322 */       this.bossInfo.func_186761_b(player); 
/* 325 */     if (this.isTriggered)
/* 326 */       this.isTriggered = false; 
/*     */   }
/*     */   
/*     */   private void setDetails() {
/* 331 */     IEntityStats props = getEntityStats();
/* 333 */     setCustomName(this.trackedRandom);
/* 336 */     if (props.isPirate()) {
/* 337 */       setPirateDetails();
/* 339 */     } else if (props.isMarine()) {
/* 340 */       setMarineDetails();
/* 342 */     } else if (props.isBandit()) {
/* 343 */       setBanditDetails();
/*     */     } 
/* 345 */     chooseTexture(this.trackedRandom);
/* 348 */     if (props.isSwordsman()) {
/* 349 */       setSwordsmanDetails();
/* 351 */     } else if (props.isBrawler()) {
/* 352 */       setBrawlerDetails();
/* 354 */     } else if (props.isBlackLeg()) {
/* 355 */       setBlackLegDetails();
/* 357 */     } else if (props.isSniper()) {
/* 358 */       setSniperDetails();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void setSwordsmanDetails() {
/* 363 */     ItemStack randomSword = getRandomSword(this.trackedRandom, MELEE_FACTION_WEAPONS.get(getEntityStats().getFaction()));
/* 364 */     func_184201_a(EquipmentSlotType.MAINHAND, randomSword);
/* 366 */     float dualWeildChance = getEntityStats().isPirate() ? 0.4F : 0.2F;
/* 367 */     if (this.trackedRandom.nextFloat() < dualWeildChance)
/* 368 */       func_184201_a(EquipmentSlotType.OFFHAND, randomSword.func_77946_l()); 
/* 371 */     MobsHelper.addSwordsmanAbilities((MobEntity)this, 3 + this.trackedRandom.nextInt(3));
/*     */   }
/*     */   
/*     */   private void setBrawlerDetails() {
/* 375 */     this.field_70714_bg.func_75776_a(0, new AlwaysActiveAbilityWrapperGoal<>((MobEntity)this, BrawlerPassiveBonusesAbility.INSTANCE));
/* 377 */     MobsHelper.addBrawlerAbilities((MobEntity)this, 3 + this.trackedRandom.nextInt(3));
/* 378 */     this.field_70714_bg.func_75776_a(3, new ChargedPunchWrapperGoal((MobEntity)this));
/*     */   }
/*     */   
/*     */   private void setBlackLegDetails() {
/* 382 */     this.field_70714_bg.func_75776_a(0, new AlwaysActiveAbilityWrapperGoal<>((MobEntity)this, BlackLegPassiveBonusesAbility.INSTANCE));
/* 384 */     WeightedList<Supplier<Goal>> goals = new WeightedList<>(new Object[0]);
/* 385 */     goals.addEntry(() -> new PartyTableKickCourseWrapperGoal((MobEntity)this), 3.0F);
/* 386 */     goals.addEntry(() -> new AntiMannerKickCourseWrapperGoal((MobEntity)this), 3.0F);
/* 387 */     goals.addEntry(() -> new ConcasseWrapperGoal((MobEntity)this), 3.0F);
/* 388 */     goals.addEntry(() -> new ExtraHachisWrapperGoal((MobEntity)this), 3.0F);
/* 390 */     MobsHelper.getRandomizedGoals((MobEntity)this, 3 + this.trackedRandom.nextInt(3), goals).forEach(goal -> this.field_70714_bg.func_75776_a(3, goal));
/*     */   }
/*     */   
/*     */   private void setSniperDetails() {
/* 394 */     ItemStack randomWeapon = this.trackedRandom.nextBoolean() ? ((ModGunItem)ModWeapons.WALKER.get()).func_190903_i() : ((ModGunItem)ModWeapons.FLINTLOCK.get()).func_190903_i();
/* 395 */     func_184201_a(EquipmentSlotType.MAINHAND, randomWeapon);
/* 397 */     WeightedList<Supplier<Goal>> goals = new WeightedList<>(new Object[0]);
/* 398 */     goals.addEntry(() -> new KaenBoshiWrapperGoal((MobEntity)this, 20), 3.0F);
/* 399 */     goals.addEntry(() -> new SakuretsuSabotenBoshiWrapperGoal((MobEntity)this), 3.0F);
/* 400 */     goals.addEntry(() -> new TokuyoAburaBoshiWrapperGoal((MobEntity)this, 20), 3.0F);
/* 401 */     goals.addEntry(() -> new TetsuBoshiWrapperGoal((MobEntity)this), 2.0F);
/* 402 */     goals.addEntry(() -> new RenpatsuNamariBoshiWrapperGoal((MobEntity)this, 60), 2.0F);
/* 403 */     goals.addEntry(() -> new KemuriBoshiWrapperGoal((MobEntity)this), 1.0F);
/* 404 */     goals.addEntry(() -> new NemuriBoshiWrapperGoal((MobEntity)this, 60), 1.0F);
/* 406 */     MobsHelper.getRandomizedGoals((MobEntity)this, 3 + this.trackedRandom.nextInt(3), goals).forEach(goal -> this.field_70714_bg.func_75776_a(3, goal));
/*     */   }
/*     */   
/*     */   private void setMarineDetails() {
/* 410 */     setTextures(MobsHelper.MARINE_VICE_ADMIRAL_TEXTURES);
/* 411 */     ItemStack marineCapeStack = new ItemStack((IItemProvider)ModArmors.MARINE_CAPTAIN_CAPE.get());
/* 412 */     marineCapeStack.func_190925_c("display").func_74768_a("color", MobsHelper.MARINE_BLUE_COLOR.getRGB());
/* 413 */     func_184201_a(EquipmentSlotType.CHEST, marineCapeStack);
/*     */   }
/*     */   
/*     */   private void setPirateDetails() {
/* 417 */     setTextures(MobsHelper.PIRATE_CAPTAINS_TEXTURES);
/* 418 */     if (this.trackedRandom.nextFloat() < 0.4F) {
/* 419 */       ItemStack pirateCapeStack = new ItemStack((IItemProvider)ModArmors.PIRATE_CAPTAIN_CAPE.get());
/* 420 */       func_184201_a(EquipmentSlotType.CHEST, pirateCapeStack);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void setBanditDetails() {
/* 425 */     setTextures(MobsHelper.BANDIT_TEXTURES);
/*     */   }
/*     */   
/*     */   public Random getTrackedRandom() {
/* 430 */     return this.trackedRandom;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public TrackedNPC getTrackedData() {
/* 436 */     return this.trackedData;
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */