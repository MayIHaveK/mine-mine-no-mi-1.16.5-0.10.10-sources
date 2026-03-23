/*     */ package xyz.pixelatedw.mineminenomi.integrations.clothconfig;
/*     */ 
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import me.shedaniel.clothconfig2.forge.api.AbstractConfigListEntry;
/*     */ import me.shedaniel.clothconfig2.forge.api.ConfigBuilder;
/*     */ import me.shedaniel.clothconfig2.forge.api.ConfigCategory;
/*     */ import me.shedaniel.clothconfig2.forge.api.ConfigEntryBuilder;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.BooleanListEntry;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.ColorEntry;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.DoubleListEntry;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.DropdownBoxEntry;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.EnumListEntry;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.IntegerListEntry;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.IntegerListListEntry;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.IntegerSliderEntry;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.LongListEntry;
/*     */ import me.shedaniel.clothconfig2.forge.gui.entries.StringListListEntry;
/*     */ import me.shedaniel.clothconfig2.forge.impl.builders.DropdownMenuBuilder;
/*     */ import me.shedaniel.clothconfig2.forge.impl.builders.SubCategoryBuilder;
/*     */ import me.shedaniel.math.Color;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.gui.screen.Screen;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import net.minecraft.util.text.ITextComponent;
/*     */ import net.minecraft.util.text.StringTextComponent;
/*     */ import net.minecraft.util.text.TranslationTextComponent;
/*     */ import net.minecraftforge.registries.ForgeRegistries;
/*     */ import xyz.pixelatedw.mineminenomi.abilities.mera.HikenAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.ModRegistries;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*     */ import xyz.pixelatedw.mineminenomi.config.AbilitiesConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.ChallengesConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.FactionsConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.GeneralConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.IntegrationConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.SystemConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.UIConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.WorldEventsConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.WorldFeaturesConfig;
/*     */ import xyz.pixelatedw.mineminenomi.config.options.BooleanOption;
/*     */ import xyz.pixelatedw.mineminenomi.config.options.ColorOption;
/*     */ import xyz.pixelatedw.mineminenomi.config.options.DoubleOption;
/*     */ import xyz.pixelatedw.mineminenomi.config.options.EnumOption;
/*     */ import xyz.pixelatedw.mineminenomi.config.options.IntegerListOption;
/*     */ import xyz.pixelatedw.mineminenomi.config.options.IntegerOption;
/*     */ import xyz.pixelatedw.mineminenomi.config.options.LongOption;
/*     */ import xyz.pixelatedw.mineminenomi.config.options.StringListOption;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModI18nConfig;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ public class ClothConfigIntegration {
/*     */   public static final BiFunction<Minecraft, Screen, Screen> CONFIG_FACTORY;
/*     */   
/*     */   static {
/*  59 */     CONFIG_FACTORY = ((client, parent) -> {
/*  60 */         ConfigBuilder builder = ConfigBuilder.create();
/*  62 */         int i = 1 + new Random().nextInt(3);
/*  65 */         builder.setTitle(new TranslationTextComponent(ModI18nConfig.CONFIG_TITLE))
/*  66 */           .setDefaultBackgroundTexture(new ResourceLocation("mineminenomi:textures/blocks/poneglyph" + i + ".png"));
/*  68 */         ConfigEntryBuilder entryBuilder = builder.entryBuilder();
/*  69 */         ConfigCategory general = builder.getOrCreateCategory(new TranslationTextComponent(ModI18nConfig.GENERAL_CATEGORY));
/*  70 */         general.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.EXTRA_HEARTS));
/*  71 */         general.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, GeneralConfig.HEALTH_GAIN_FREQUENCY));
/*  72 */         general.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.RACE_RANDOMIZER));
/*  73 */         general.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.ALLOW_MINK_RACE_SELECT));
/*  74 */         general.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.PUBLIC_REMOVEDF));
/*  75 */         general.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.PUBLIC_CHECK_FRUITS));
/*  76 */         general.addEntry((AbstractConfigListEntry)addIntField(entryBuilder, GeneralConfig.DORIKI_LIMIT));
/*  77 */         general.addEntry((AbstractConfigListEntry)addIntField(entryBuilder, GeneralConfig.HAKI_EXP_LIMIT));
/*  78 */         general.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.DESTROY_SPAWNER));
/*  79 */         general.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.DESTROY_WATER));
/*  81 */         SubCategoryBuilder npcs = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.NPCS_CATEGORY)).setExpanded(false);
/*  82 */         npcs.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.MOB_REWARDS));
/*  83 */         npcs.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.MINIMUM_DORIKI_PER_KILL));
/*  84 */         npcs.add((AbstractConfigListEntry)addDoubleField(entryBuilder, GeneralConfig.DORIKI_REWARD_MULTIPLIER));
/*  85 */         npcs.add((AbstractConfigListEntry)addDoubleField(entryBuilder, GeneralConfig.BELLY_REWARD_MULTIPLIER));
/*  86 */         npcs.add((AbstractConfigListEntry)addDoubleField(entryBuilder, GeneralConfig.BOUNTY_REWARD_MULTIPLIER));
/*  87 */         npcs.add((AbstractConfigListEntry)addDoubleField(entryBuilder, GeneralConfig.HAKI_EXP_MULTIPLIER));
/*  88 */         npcs.add((AbstractConfigListEntry)addDoubleField(entryBuilder, GeneralConfig.LOYALTY_MULTIPLIER));
/*  89 */         npcs.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.DESPAWN_WITH_NAMETAG));
/*  90 */         npcs.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.NATIVE_HAKI));
/*  91 */         general.addEntry((AbstractConfigListEntry)npcs.build());
/*  93 */         SubCategoryBuilder keepStats = entryBuilder.startSubCategory(new StringTextComponent("Keep Stats"))
/*  94 */           .setTooltip(new ITextComponent[] { new TranslationTextComponent(ModI18nConfig.KEEP_STATS_SUB_CATEGORY_TOOLTIP) }).setExpanded(false);
/*  96 */         keepStats.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.RACE_KEEP));
/*  97 */         keepStats.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.FACTION_KEEP));
/*  98 */         keepStats.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.FIGHTING_STYLE_KEEP));
/*  99 */         keepStats.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.DEVIL_FRUIT_KEEP));
/* 100 */         keepStats.add((AbstractConfigListEntry)addIntSlider(entryBuilder, GeneralConfig.DORIKI_KEEP_PERCENTAGE));
/* 101 */         keepStats.add((AbstractConfigListEntry)addIntSlider(entryBuilder, GeneralConfig.BOUNTY_KEEP_PERCENTAGE));
/* 102 */         keepStats.add((AbstractConfigListEntry)addIntSlider(entryBuilder, GeneralConfig.BELLY_KEEP_PERCENTAGE));
/* 103 */         keepStats.add((AbstractConfigListEntry)addIntSlider(entryBuilder, GeneralConfig.HAKI_EXP_KEEP_PERCENTAGE));
/* 104 */         keepStats.add((AbstractConfigListEntry)addIntSlider(entryBuilder, GeneralConfig.LOYALTY_KEEP_PERCENTAGE));
/* 105 */         general.addEntry((AbstractConfigListEntry)keepStats.build());
/* 107 */         SubCategoryBuilder quests = entryBuilder.startSubCategory(new StringTextComponent("Quests & Trials")).setExpanded(false);
/* 108 */         quests.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.ENABLE_TRIALS));
/* 109 */         quests.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, GeneralConfig.ENABLE_STYLES_PROGRESSION));
/* 110 */         general.addEntry((AbstractConfigListEntry)quests.build());
/* 112 */         ConfigCategory abilities = builder.getOrCreateCategory(new TranslationTextComponent(ModI18nConfig.ABILITIES_CATEGORY));
/* 113 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.ABILITY_GRIEFING));
/* 114 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.ABILITY_FRAUD_CHECKS));
/* 115 */         abilities.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, AbilitiesConfig.ABILITY_BARS));
/* 116 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.YAMI_POWER));
/* 117 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.ENABLE_AWAKENINGS));
/* 118 */         abilities.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, AbilitiesConfig.OPEN_WORLD_FRUIT_USERS));
/* 119 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.WATER_CHECKS));
/* 120 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.SHARED_COOLDOWNS));
/* 121 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.REMOVE_Y_RESTRICTION));
/* 122 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.RANDOMIZED_FRUITS));
/* 123 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.COMBAT_STATE_UPDATE_CHAT_MESSAGGE));
/* 124 */         abilities.addEntry((AbstractConfigListEntry)addDoubleField(entryBuilder, AbilitiesConfig.DEVIL_FRUIT_DROP_FROM_LEAVES));
/* 125 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.LOGIA_INVULNERABILITY));
/* 126 */         abilities.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.LOGIA_RETURN_EFFECT));
/* 127 */         abilities.addEntry((AbstractConfigListEntry)addEnumSelector(entryBuilder, AbilitiesConfig.LOGIA_PROJECTILE_HIT_LOGIC));
/* 129 */         abilities.addEntry((AbstractConfigListEntry)addStringList(entryBuilder, AbilitiesConfig.BANNED_ABILITIES));
/* 131 */         SubCategoryBuilder haki = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.HAKI_CATEGORY)).setExpanded(true);
/* 132 */         haki.add((AbstractConfigListEntry)addEnumSelector(entryBuilder, AbilitiesConfig.HAOSHOKU_HAKI_UNLOCK_LOGIC));
/* 133 */         haki.add((AbstractConfigListEntry)addEnumSelector(entryBuilder, AbilitiesConfig.HAOSHOKU_HAKI_COLORING_LOGIC));
/* 134 */         haki.add((AbstractConfigListEntry)addColorField(entryBuilder, AbilitiesConfig.HAKI_COLOR));
/* 135 */         abilities.addEntry((AbstractConfigListEntry)haki.build());
/* 137 */         SubCategoryBuilder onefruit = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.ONE_FRUIT_CATEGORY)).setExpanded(false);
/* 138 */         onefruit.add((AbstractConfigListEntry)addEnumSelector(entryBuilder, AbilitiesConfig.ONE_FRUIT_PER_WORLD));
/* 139 */         onefruit.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, AbilitiesConfig.UNABLE_TO_PICKUP_DF));
/* 140 */         onefruit.add((AbstractConfigListEntry)addIntSlider(entryBuilder, AbilitiesConfig.FRUITS_LIMIT_INVENTORY));
/* 141 */         onefruit.add((AbstractConfigListEntry)addIntSlider(entryBuilder, AbilitiesConfig.DAYS_FOR_INACTIVITY));
/* 142 */         abilities.addEntry((AbstractConfigListEntry)onefruit.build());
/* 144 */         SubCategoryBuilder ablprot = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.ABL_PROTECTION_CATEGORY)).setExpanded(false);
/* 145 */         ablprot.add((AbstractConfigListEntry)addStringList(entryBuilder, AbilitiesConfig.GLOBAL_PROTECTION_WHITELIST));
/* 146 */         ablprot.add((AbstractConfigListEntry)addLongField(entryBuilder, AbilitiesConfig.GLOBAL_PROTECTION_RESTORATION_GRACE));
/* 147 */         abilities.addEntry((AbstractConfigListEntry)ablprot.build());
/* 149 */         SubCategoryBuilder dfrespawns = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.DF_RESPAWNS_CATEGORY)).setExpanded(false);
/* 150 */         dfrespawns.add((AbstractConfigListEntry)addIntSlider(entryBuilder, AbilitiesConfig.DROPPED_APPLES_RESPAWN_CHANCE));
/* 151 */         dfrespawns.add((AbstractConfigListEntry)addIntSlider(entryBuilder, AbilitiesConfig.ENTITY_INVENTORY_APPLES_RESPAWN_CHANCE));
/* 152 */         dfrespawns.add((AbstractConfigListEntry)addIntSlider(entryBuilder, AbilitiesConfig.CHESTS_APPLES_RESPAWN_CHANCE));
/* 153 */         abilities.addEntry((AbstractConfigListEntry)dfrespawns.build());
/* 155 */         ConfigCategory factions = builder.getOrCreateCategory(new TranslationTextComponent(ModI18nConfig.FACTION_CATEGORY));
/* 156 */         factions.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, FactionsConfig.DISABLE_FRIENDLY_FIRE));
/* 158 */         SubCategoryBuilder bounty = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.BOUNTY_SUB_CATEGORY)).setExpanded(false);
/* 159 */         bounty.add((AbstractConfigListEntry)addIntSlider(entryBuilder, FactionsConfig.TIME_BETWEEN_PACKAGE_DROPS));
/* 160 */         factions.addEntry((AbstractConfigListEntry)bounty.build());
/* 162 */         SubCategoryBuilder crew = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.CREW_SUB_CATEGORY)).setExpanded(false);
/* 163 */         crew.add((AbstractConfigListEntry)addIntField(entryBuilder, FactionsConfig.CREW_BOUNTY_REQUIREMENT));
/* 164 */         crew.add((AbstractConfigListEntry)addBooleanToggle(entryBuilder, FactionsConfig.WORLD_MESSAGE_ON_CREW_CREATE));
/* 165 */         factions.addEntry((AbstractConfigListEntry)crew.build());
/* 167 */         ConfigCategory challenges = builder.getOrCreateCategory(new TranslationTextComponent(ModI18nConfig.CHALLENGES_CATEGORY));
/* 168 */         challenges.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, ChallengesConfig.ENABLE_CHALLENGES));
/* 169 */         challenges.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, ChallengesConfig.CHALLENGE_CACHING));
/* 170 */         challenges.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, ChallengesConfig.RETURN_TO_SAFETY));
/* 171 */         challenges.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, ChallengesConfig.ARENA_CONSTRUCTION_SPEED));
/* 172 */         challenges.addEntry((AbstractConfigListEntry)addIntList(entryBuilder, ChallengesConfig.DORIKI_REWARD_POOL));
/* 173 */         challenges.addEntry((AbstractConfigListEntry)addIntList(entryBuilder, ChallengesConfig.BELLY_REWARD_POOL));
/* 174 */         challenges.addEntry((AbstractConfigListEntry)addIntList(entryBuilder, ChallengesConfig.HAKI_REWARD_POOL));
/* 176 */         ConfigCategory worldEvents = builder.getOrCreateCategory(new TranslationTextComponent(ModI18nConfig.WORLD_EVENTS_CATEGORY));
/* 177 */         worldEvents.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, WorldEventsConfig.SPAWN_WORLD_HUMANOIDS));
/* 178 */         worldEvents.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, WorldEventsConfig.SPAWN_WORLD_ANIMALS));
/* 179 */         worldEvents.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, WorldEventsConfig.SPAWN_NOTORIOUS_TARGETS));
/* 180 */         worldEvents.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, WorldEventsConfig.SPAWN_CARAVANS));
/* 181 */         worldEvents.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, WorldEventsConfig.SPAWN_CELESTIAL_VISITS));
/* 183 */         SubCategoryBuilder traders = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.TRADERS_SUB_CATEGORY)).setExpanded(false);
/* 184 */         traders.add((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldEventsConfig.TIME_BETWEEN_TRADER_SPAWNS));
/* 185 */         traders.add((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldEventsConfig.SPAWN_CHANCE_TRADER));
/* 186 */         worldEvents.addEntry((AbstractConfigListEntry)traders.build());
/* 188 */         SubCategoryBuilder trainers = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.TRAINERS_SUB_CATEGORY)).setExpanded(false);
/* 189 */         trainers.add((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldEventsConfig.TIME_BETWEEN_TRAINER_SPAWNS));
/* 190 */         trainers.add((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldEventsConfig.SPAWN_CHANCE_TRAINER));
/* 191 */         worldEvents.addEntry((AbstractConfigListEntry)trainers.build());
/* 193 */         SubCategoryBuilder ambushes = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.AMBUSHES_SUB_CATEGORY)).setExpanded(false);
/* 194 */         ambushes.add((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldEventsConfig.TIME_BETWEEN_AMBUSH_SPAWNS));
/* 195 */         ambushes.add((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldEventsConfig.SPAWN_CHANCE_AMBUSH));
/* 196 */         worldEvents.addEntry((AbstractConfigListEntry)ambushes.build());
/* 198 */         SubCategoryBuilder spawnChances = entryBuilder.startSubCategory(new TranslationTextComponent(ModI18nConfig.SPAWN_CHANCES_CATEGORY)).setExpanded(false);
/* 199 */         spawnChances.add((AbstractConfigListEntry)addDoubleField(entryBuilder, WorldEventsConfig.GRUNT_SPAWN_CHANCE));
/* 200 */         spawnChances.add((AbstractConfigListEntry)addDoubleField(entryBuilder, WorldEventsConfig.BRUTE_SPAWN_CHANCE));
/* 201 */         spawnChances.add((AbstractConfigListEntry)addDoubleField(entryBuilder, WorldEventsConfig.SNIPER_SPAWN_CHANCE));
/* 202 */         spawnChances.add((AbstractConfigListEntry)addDoubleField(entryBuilder, WorldEventsConfig.CAPTAIN_SPAWN_CHANCE));
/* 203 */         spawnChances.add((AbstractConfigListEntry)addDoubleField(entryBuilder, WorldEventsConfig.PACIFISTA_SPAWN_CHANCE));
/* 204 */         worldEvents.addEntry((AbstractConfigListEntry)spawnChances.build());
/* 206 */         ConfigCategory worldFeatures = builder.getOrCreateCategory(new TranslationTextComponent(ModI18nConfig.STRUCTURES_CATEGORY));
/* 207 */         worldFeatures.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, WorldFeaturesConfig.SPAWN_BIOMES));
/* 208 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_TRAINING_STRUCTURES));
/* 209 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_SKY_ISLANDS));
/* 210 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_GHOST_SHIPS));
/* 211 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_SMALL_SHIPS));
/* 212 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_MEDIUM_SHIPS));
/* 213 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_LARGE_SHIPS));
/* 214 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_CAMPS));
/* 215 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_SMALL_BASES));
/* 216 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_LARGE_BASES));
/* 217 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_WATCH_TOWERS));
/* 218 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.SPAWN_CHANCE_PONEGLYPHS));
/* 219 */         worldFeatures.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, WorldFeaturesConfig.KAIROSEKI_SPAWN_COUNT));
/* 221 */         ConfigCategory ui = builder.getOrCreateCategory(new TranslationTextComponent(ModI18nConfig.UI_CATEGORY));
/* 222 */         ui.addEntry((AbstractConfigListEntry)addIntSlider(entryBuilder, UIConfig.ABILITY_BARS_ON_SCREEN));
/* 223 */         ui.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, UIConfig.SHOW_KEYBIND));
/* 224 */         ui.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, UIConfig.MERGE_ABILITY_BONUSES));
/* 225 */         ui.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, UIConfig.HIDE_ABILITY_STATS));
/* 226 */         ui.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, UIConfig.SIMPLE_DISPLAYS));
/* 227 */         ui.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, UIConfig.USE_HEARTS_BAR));
/* 228 */         ui.addEntry((AbstractConfigListEntry)addEnumSelector(entryBuilder, UIConfig.SLOT_NUMBER_DISPLAY));
/* 229 */         ui.addEntry((AbstractConfigListEntry)addEnumSelector(entryBuilder, UIConfig.ABILITY_LIST_COMPACTNESS));
/* 230 */         ui.addEntry((AbstractConfigListEntry)addEnumSelector(entryBuilder, UIConfig.ABILITY_LIST_SELECTION));
/* 231 */         ui.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, UIConfig.ABILITY_LIST_SHOW_TOOLTIPS));
/* 232 */         ui.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, UIConfig.ABILITY_LIST_SHOW_HELP));
/* 234 */         ConfigCategory integrations = builder.getOrCreateCategory(new TranslationTextComponent(ModI18nConfig.INTEGRATIONS_CATEGORY));
/* 235 */         integrations.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, IntegrationConfig.VISUAL_ONLY_CURIO));
/* 237 */         ConfigCategory system = builder.getOrCreateCategory(new TranslationTextComponent(ModI18nConfig.SYSTEM_CATEGORY));
/* 238 */         system.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, SystemConfig.MASTER_COMMAND));
/* 239 */         system.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, SystemConfig.UPDATE_MESSAGE));
/* 240 */         system.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, SystemConfig.MOD_SPLASH_TEXT));
/* 241 */         system.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, SystemConfig.BLUE_GORO));
/* 242 */         system.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, SystemConfig.EXPERIMENTAL_SPHERES));
/* 243 */         system.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, SystemConfig.EXPERIMENTAL_TIMERS));
/* 244 */         system.addEntry((AbstractConfigListEntry)addBooleanToggle(entryBuilder, SystemConfig.VILLAGE_COMPAT));
/* 246 */         builder.setParentScreen(parent);
/* 247 */         return builder.build();
/*     */       });
/*     */   }
/*     */   
/*     */   private static ColorEntry addColorField(ConfigEntryBuilder entryBuilder, ColorOption option) {
/* 252 */     int color = WyHelper.hexToRGB((String)option.getValue().get()).getRGB();
/* 253 */     return entryBuilder.startColorField(option.getTitleComponent(), Color.ofOpaque(color))
/* 254 */       .setDefaultValue(16711680)
/* 255 */       .setTooltip(new ITextComponent[] { option.getDescriptionComponent() }).setSaveConsumer(o -> option.saveColor(Color.ofOpaque(o.intValue())))
/* 257 */       .build();
/*     */   }
/*     */   
/*     */   private static StringListListEntry addStringList(ConfigEntryBuilder entryBuilder, StringListOption option) {
/* 262 */     return entryBuilder.startStrList(option.getTitleComponent(), (List)option.getValue().get())
/* 263 */       .setDefaultValue(option.getDefault())
/* 264 */       .setTooltip(new ITextComponent[] { option.getDescriptionComponent() }).setSaveConsumer(o -> option.getValue().set(o))
/* 266 */       .build();
/*     */   }
/*     */   
/*     */   private static IntegerListListEntry addIntList(ConfigEntryBuilder entryBuilder, IntegerListOption option) {
/* 271 */     return entryBuilder.startIntList(option.getTitleComponent(), (List)option.getValue().get())
/* 272 */       .setDefaultValue(option.getDefault())
/* 273 */       .setTooltip(new ITextComponent[] { option.getDescriptionComponent() }).setSaveConsumer(o -> option.getValue().set(o))
/* 275 */       .build();
/*     */   }
/*     */   
/*     */   private static DropdownBoxEntry addItemDropdown(ConfigEntryBuilder entryBuilder) {
/* 281 */     DropdownBoxEntry.SelectionTopCellElement topCell = DropdownMenuBuilder.TopCellElementBuilder.ofItemObject(Items.field_151034_e);
/* 282 */     return entryBuilder.startDropdownMenu(new StringTextComponent("Title"), topCell, DropdownMenuBuilder.CellCreatorBuilder.ofItemObject())
/* 283 */       .setDefaultValue(null)
/* 284 */       .setSelections((Iterable)ForgeRegistries.ITEMS.getValues().stream()
/* 285 */         .sorted(Comparator.comparing(Item::toString))
/* 286 */         .collect(Collectors.toCollection(java.util.LinkedHashSet::new)))
/* 287 */       .setSaveConsumer(item -> System.out.println("save this " + item))
/* 288 */       .build();
/*     */   }
/*     */   
/*     */   private static DropdownBoxEntry addAbilityDropdown(ConfigEntryBuilder entryBuilder) {
/* 294 */     DropdownBoxEntry.SelectionTopCellElement<AbilityCore> topCell = AbilityDropdownEntry.ofAbilityObject(HikenAbility.INSTANCE);
/* 295 */     return entryBuilder.startDropdownMenu(new StringTextComponent("Title"), topCell, AbilityDropdownEntry.ofAbilityObject())
/* 296 */       .setDefaultValue(null)
/* 297 */       .setSelections((Iterable)ModRegistries.ABILITIES.getValues().stream()
/* 298 */         .sorted(Comparator.comparing(AbilityCore::toString))
/* 299 */         .collect(Collectors.toCollection(java.util.LinkedHashSet::new)))
/* 300 */       .setSaveConsumer(item -> System.out.println("save this " + item))
/* 301 */       .build();
/*     */   }
/*     */   
/*     */   private static <T extends Enum<T>> EnumListEntry<T> addEnumSelector(ConfigEntryBuilder entryBuilder, EnumOption<T> option) {
/* 306 */     return 
/* 307 */       entryBuilder.startEnumSelector(option.getTitleComponent(), option.getEnumClass(), (Enum)option.getValue().get())
/* 308 */       .setTooltip(new ITextComponent[] { option.getDescriptionComponent() }).setSaveConsumer(o -> option.getValue().set(o))
/* 310 */       .setDefaultValue((Enum)option.getDefault())
/* 311 */       .build();
/*     */   }
/*     */   
/*     */   private static BooleanListEntry addBooleanToggle(ConfigEntryBuilder entryBuilder, BooleanOption option) {
/* 316 */     return 
/* 317 */       entryBuilder.startBooleanToggle(option.getTitleComponent(), ((Boolean)option.getValue().get()).booleanValue())
/* 318 */       .setTooltip(new ITextComponent[] { option.getDescriptionComponent() }).setSaveConsumer(o -> option.getValue().set(o))
/* 320 */       .setDefaultValue(((Boolean)option.getDefault()).booleanValue())
/* 321 */       .build();
/*     */   }
/*     */   
/*     */   private static DoubleListEntry addDoubleField(ConfigEntryBuilder entryBuilder, DoubleOption option) {
/* 326 */     return 
/* 327 */       entryBuilder.startDoubleField(option.getTitleComponent(), ((Double)option.getValue().get()).doubleValue())
/* 328 */       .setTooltip(new ITextComponent[] { option.getDescriptionComponent() }).setSaveConsumer(o -> option.getValue().set(o))
/* 330 */       .setMin(option.getMin().doubleValue())
/* 331 */       .setMax(option.getMax().doubleValue())
/* 332 */       .setDefaultValue(option.getDefault().doubleValue())
/* 333 */       .build();
/*     */   }
/*     */   
/*     */   private static IntegerListEntry addIntField(ConfigEntryBuilder entryBuilder, IntegerOption option) {
/* 338 */     return 
/* 339 */       entryBuilder.startIntField(option.getTitleComponent(), ((Integer)option.getValue().get()).intValue())
/* 340 */       .setTooltip(new ITextComponent[] { option.getDescriptionComponent() }).setSaveConsumer(o -> option.getValue().set(o))
/* 342 */       .setMin(option.getMin().intValue())
/* 343 */       .setMax(option.getMax().intValue())
/* 344 */       .setDefaultValue(option.getDefault().intValue())
/* 345 */       .build();
/*     */   }
/*     */   
/*     */   private static IntegerSliderEntry addIntSlider(ConfigEntryBuilder entryBuilder, IntegerOption option) {
/* 350 */     return 
/* 351 */       entryBuilder.startIntSlider(option.getTitleComponent(), ((Integer)option.getValue().get()).intValue(), option.getMin().intValue(), option.getMax().intValue())
/* 352 */       .setTooltip(new ITextComponent[] { option.getDescriptionComponent() }).setSaveConsumer(o -> option.getValue().set(o))
/* 354 */       .setMin(option.getMin().intValue())
/* 355 */       .setMax(option.getMax().intValue())
/* 356 */       .setDefaultValue(option.getDefault().intValue())
/* 357 */       .build();
/*     */   }
/*     */   
/*     */   private static LongListEntry addLongField(ConfigEntryBuilder entryBuilder, LongOption option) {
/* 362 */     return 
/* 363 */       entryBuilder.startLongField(option.getTitleComponent(), ((Long)option.getValue().get()).longValue())
/* 364 */       .setTooltip(new ITextComponent[] { option.getDescriptionComponent() }).setSaveConsumer(o -> option.getValue().set(o))
/* 366 */       .setMin(option.getMin().longValue())
/* 367 */       .setMax(option.getMax().longValue())
/* 368 */       .setDefaultValue(option.getDefault().longValue())
/* 369 */       .build();
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */