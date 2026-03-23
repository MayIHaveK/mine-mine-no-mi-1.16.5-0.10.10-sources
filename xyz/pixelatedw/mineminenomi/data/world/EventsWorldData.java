/*     */ package xyz.pixelatedw.mineminenomi.data.world;
/*     */ 
/*     */ import com.google.common.collect.Iterators;
/*     */ import java.util.Collections;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Random;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Supplier;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.nbt.CompoundNBT;
/*     */ import net.minecraft.nbt.INBT;
/*     */ import net.minecraft.nbt.ListNBT;
/*     */ import net.minecraft.state.properties.StructureMode;
/*     */ import net.minecraft.util.Mirror;
/*     */ import net.minecraft.util.Rotation;
/*     */ import net.minecraft.util.SoundCategory;
/*     */ import net.minecraft.util.SoundEvent;
/*     */ import net.minecraft.util.SoundEvents;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.vector.Vector3d;
/*     */ import net.minecraft.world.IServerWorld;
/*     */ import net.minecraft.world.IWorld;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.gen.Heightmap;
/*     */ import net.minecraft.world.gen.feature.template.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.world.gen.feature.template.PlacementSettings;
/*     */ import net.minecraft.world.gen.feature.template.StructureProcessor;
/*     */ import net.minecraft.world.gen.feature.template.Template;
/*     */ import net.minecraft.world.server.ServerWorld;
/*     */ import net.minecraft.world.storage.WorldSavedData;
/*     */ import net.minecraftforge.fml.server.ServerLifecycleHooks;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.StructuresHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.poi.CountdownEventTarget;
/*     */ import xyz.pixelatedw.mineminenomi.api.poi.NTEventTarget;
/*     */ import xyz.pixelatedw.mineminenomi.api.poi.POIEventTarget;
/*     */ import xyz.pixelatedw.mineminenomi.api.poi.TrackedNPC;
/*     */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.CaptainEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.GruntEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.NotoriousEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.marines.PacifistaEntity;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.worldgov.CelestialDragonEntity;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEntities;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModLootTables;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModSounds;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModValues;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ public class EventsWorldData extends WorldSavedData {
/*     */   private static final String IDENTIFIER = "mineminenomi-events";
/*     */   
/*     */   private static final int MAX_NOTORIOUS_TARGETS = 5;
/*     */   
/*     */   private static final int MAX_CARAVANS = 25;
/*     */   
/*     */   private static final int MAX_CELESTIAL_VISITS = 10;
/*     */   
/*  68 */   private Set<NTEventTarget> notoriousTarget = new HashSet<>();
/*     */   
/*  69 */   private Set<POIEventTarget> caravans = new HashSet<>();
/*     */   
/*  70 */   private Set<CountdownEventTarget> busterCalls = new HashSet<>();
/*     */   
/*  71 */   private Set<POIEventTarget> celestialVisits = new HashSet<>();
/*     */   
/*  73 */   private int tick = 0;
/*     */   
/*     */   public EventsWorldData() {
/*  76 */     super("mineminenomi-events");
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static EventsWorldData get() {
/*  85 */     if (ServerLifecycleHooks.getCurrentServer() != null)
/*  86 */       return (EventsWorldData)ServerLifecycleHooks.getCurrentServer().func_241755_D_().func_217481_x().func_215752_a(EventsWorldData::new, "mineminenomi-events"); 
/*  88 */     return null;
/*     */   }
/*     */   
/*     */   public CompoundNBT func_189551_b(CompoundNBT nbt) {
/*  93 */     ListNBT notoriousTargets = new ListNBT();
/*  94 */     for (POIEventTarget poi : this.notoriousTarget)
/*  95 */       notoriousTargets.add(poi.save()); 
/*  97 */     nbt.func_218657_a("notoriousTargets", (INBT)notoriousTargets);
/*  99 */     ListNBT caravans = new ListNBT();
/* 100 */     for (POIEventTarget poi : this.caravans)
/* 101 */       caravans.add(poi.save()); 
/* 103 */     nbt.func_218657_a("caravans", (INBT)caravans);
/* 105 */     ListNBT busterCalls = new ListNBT();
/* 106 */     for (CountdownEventTarget poi : this.busterCalls)
/* 107 */       busterCalls.add(poi.save()); 
/* 109 */     nbt.func_218657_a("busterCalls", (INBT)busterCalls);
/* 111 */     ListNBT visits = new ListNBT();
/* 112 */     for (POIEventTarget poi : this.celestialVisits)
/* 113 */       visits.add(poi.save()); 
/* 115 */     nbt.func_218657_a("celestialVisits", (INBT)visits);
/* 117 */     return nbt;
/*     */   }
/*     */   
/*     */   public void func_76184_a(CompoundNBT nbt) {
/* 122 */     ListNBT notoriousTargets = nbt.func_150295_c("notoriousTargets", 10);
/* 123 */     for (int i = 0; i < notoriousTargets.size(); i++) {
/* 124 */       CompoundNBT entryNBT = notoriousTargets.func_150305_b(i);
/* 125 */       if (!entryNBT.isEmpty()) {
/* 126 */         NTEventTarget poi = new NTEventTarget();
/* 127 */         poi.load(entryNBT);
/* 128 */         this.notoriousTarget.add(poi);
/*     */       } 
/*     */     } 
/* 132 */     ListNBT caravans = nbt.func_150295_c("caravans", 10);
/* 133 */     for (int j = 0; j < caravans.size(); j++) {
/* 134 */       CompoundNBT entryNBT = caravans.func_150305_b(j);
/* 135 */       if (!entryNBT.isEmpty()) {
/* 136 */         POIEventTarget poi = new POIEventTarget();
/* 137 */         setupCaravan(poi);
/* 138 */         poi.load(entryNBT);
/* 139 */         this.caravans.add(poi);
/*     */       } 
/*     */     } 
/* 143 */     ListNBT busterCalls = nbt.func_150295_c("busterCalls", 10);
/* 144 */     for (int k = 0; k < busterCalls.size(); k++) {
/* 145 */       CompoundNBT entryNBT = busterCalls.func_150305_b(k);
/* 146 */       if (!entryNBT.isEmpty()) {
/* 147 */         CountdownEventTarget poi = new CountdownEventTarget();
/* 148 */         setupSpecialBusterCall(poi, poi.getTargetId());
/* 149 */         poi.load(entryNBT);
/* 150 */         this.busterCalls.add(poi);
/*     */       } 
/*     */     } 
/* 154 */     ListNBT visits = nbt.func_150295_c("celestialVisits", 10);
/* 155 */     for (int m = 0; m < visits.size(); m++) {
/* 156 */       CompoundNBT entryNBT = visits.func_150305_b(m);
/* 157 */       if (!entryNBT.isEmpty()) {
/* 158 */         POIEventTarget poi = new POIEventTarget();
/* 159 */         setupCelestialVisit(poi);
/* 160 */         poi.load(entryNBT);
/* 161 */         this.celestialVisits.add(poi);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void tick(ServerWorld world) {
/* 170 */     this.tick++;
/* 171 */     tickEvents(world);
/* 172 */     startNewEvents(world);
/*     */   }
/*     */   
/*     */   public void startNewEvents(ServerWorld world) {
/* 176 */     if (this.tick % 300 == 0) {
/* 178 */       List<ServerPlayerEntity> players = world.func_217369_A();
/* 179 */       Collections.shuffle(players);
/* 181 */       if (CommonConfig.INSTANCE.canSpawnCelestialVisits()) {
/* 182 */         int newVisits = 0;
/* 183 */         boolean canSpawnCelestialVisit = (world.field_73012_v.nextInt(3) == 0);
/* 184 */         if (canSpawnCelestialVisit && this.celestialVisits.size() < 10)
/* 185 */           for (ServerPlayerEntity player : players) {
/* 186 */             if (newVisits > 1)
/*     */               break; 
/* 190 */             Optional<Vector3d> opt = findEventPositionAround(world, player.func_213303_ch(), 100, 1000, false);
/* 191 */             if (opt.isPresent() && canSpawnCVPoint(opt.get()) && 
/* 192 */               addCelestialVisit(world, opt.get()))
/* 193 */               newVisits++; 
/*     */           }  
/*     */       } 
/* 200 */       if (CommonConfig.INSTANCE.canSpawnCaravans()) {
/* 201 */         int newCaravans = 0;
/* 202 */         if (this.caravans.size() < 25)
/* 203 */           for (ServerPlayerEntity player : players) {
/* 204 */             if (newCaravans > 3)
/*     */               break; 
/* 208 */             IEntityStats props = EntityStatsCapability.get((LivingEntity)player);
/* 210 */             if (!props.isMarine() && !props.isBountyHunter()) {
/* 211 */               Optional<Vector3d> opt = findEventPositionAround(world, player.func_213303_ch(), 500, 2500, false);
/* 212 */               if (opt.isPresent() && 
/* 213 */                 addCaravan(world, opt.get(), 72000L))
/* 214 */                 newCaravans++; 
/*     */             } 
/*     */           }  
/*     */       } 
/* 222 */       if (CommonConfig.INSTANCE.canSpawnNotoriousTargets()) {
/* 223 */         NPCWorldData npcWorldData = NPCWorldData.get();
/* 224 */         int newTargets = 0;
/* 225 */         if (this.notoriousTarget.size() < 5)
/* 226 */           for (ServerPlayerEntity player : players) {
/* 227 */             if (newTargets > 2)
/*     */               break; 
/* 231 */             Optional<Vector3d> opt = findEventPositionAround(world, player.func_213303_ch(), 500, 2500, false);
/* 232 */             if (opt.isPresent()) {
/* 233 */               boolean isMarine = world.func_201674_k().nextBoolean();
/* 234 */               Optional<TrackedNPC> npc = npcWorldData.getRandomTrackedMob(isMarine ? ModValues.MARINE : ModValues.PIRATE);
/* 235 */               if (npc.isPresent() && !hasNTEventFor(npc.get())) {
/* 236 */                 addNotoriousTarget(world, opt.get(), 72000L, npc.get());
/* 237 */                 newTargets++;
/*     */               } 
/*     */             } 
/*     */           }  
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void tickEvents(ServerWorld world) {
/* 247 */     boolean hasUpdates = false;
/* 249 */     Iterator<NTEventTarget> ntIter = this.notoriousTarget.iterator();
/* 250 */     while (ntIter.hasNext()) {
/* 251 */       NTEventTarget poi = ntIter.next();
/* 253 */       if (poi.getTrackedNPC() == null) {
/* 254 */         ntIter.remove();
/* 255 */         hasUpdates = true;
/*     */       } 
/*     */     } 
/* 264 */     Iterator<POIEventTarget> eventsIter = Iterators.concat(new Iterator[] { this.busterCalls.iterator() });
/* 265 */     if (CommonConfig.INSTANCE.canSpawnNotoriousTargets())
/* 266 */       eventsIter = Iterators.concat(eventsIter, this.notoriousTarget.iterator()); 
/* 269 */     if (CommonConfig.INSTANCE.canSpawnCelestialVisits())
/* 270 */       eventsIter = Iterators.concat(eventsIter, this.celestialVisits.iterator()); 
/* 273 */     if (CommonConfig.INSTANCE.canSpawnCaravans())
/* 274 */       eventsIter = Iterators.concat(eventsIter, this.caravans.iterator()); 
/* 277 */     while (eventsIter.hasNext()) {
/* 278 */       POIEventTarget poi = eventsIter.next();
/* 280 */       if (poi.hasExpired(world)) {
/* 281 */         eventsIter.remove();
/* 282 */         hasUpdates = true;
/*     */         continue;
/*     */       } 
/* 286 */       for (ServerPlayerEntity player : (Iterable<ServerPlayerEntity>)world.func_217369_A()) {
/* 287 */         if (poi.shouldTrigger(player)) {
/* 288 */           poi.getTriggerAction().trigger(world, poi);
/* 289 */           eventsIter.remove();
/* 290 */           hasUpdates = true;
/*     */           return;
/*     */         } 
/*     */       } 
/* 295 */       poi.tick();
/*     */     } 
/* 298 */     if (hasUpdates)
/* 299 */       func_76185_a(); 
/*     */   }
/*     */   
/*     */   public Optional<Vector3d> findEventPositionAround(ServerWorld world, Vector3d pos, int offsetXZ, int bonusOffsetXZ, boolean allowOceans) {
/* 304 */     Optional<Vector3d> pos2 = Optional.empty();
/* 305 */     for (int j = 0; j < 5; ) {
/* 306 */       int extraX = offsetXZ + world.func_201674_k().nextInt(bonusOffsetXZ);
/* 307 */       if (world.func_201674_k().nextBoolean())
/* 308 */         extraX *= -1; 
/* 310 */       int extraZ = offsetXZ + world.func_201674_k().nextInt(bonusOffsetXZ);
/* 311 */       if (world.func_201674_k().nextBoolean())
/* 312 */         extraZ *= -1; 
/* 315 */       Vector3d vecPos = pos.func_72441_c((double)extraX, 1.0D, (double)extraZ);
/* 316 */       BlockPos check = new BlockPos(vecPos.field_72450_a, vecPos.field_72448_b, vecPos.field_72449_c);
/* 318 */       if (!allowOceans) {
/* 319 */         Biome.Category category = world.func_226691_t_(check).func_201856_r();
/* 320 */         if (category == Biome.Category.OCEAN) {
/*     */           j++;
/*     */           continue;
/*     */         } 
/*     */       } 
/* 325 */       pos2 = Optional.of(vecPos);
/*     */       break;
/*     */     } 
/* 329 */     return pos2;
/*     */   }
/*     */   
/*     */   public boolean addCelestialVisit(ServerWorld world, Vector3d pos) {
/* 337 */     POIEventTarget poi = new POIEventTarget(world, pos, 72000L);
/* 338 */     setupCelestialVisit(poi);
/* 339 */     this.celestialVisits.add(poi);
/* 340 */     func_76185_a();
/* 341 */     return true;
/*     */   }
/*     */   
/*     */   private void setupCelestialVisit(POIEventTarget poi) {
/* 345 */     poi.setTriggerAction((world, event) -> {
/* 346 */           int y = world.func_201676_a(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (int)event.getPosition().func_82615_a(), (int)event.getPosition().func_82616_c());
/* 347 */           BlockPos blockPos = new BlockPos(event.getPosition().func_82615_a(), (double)y, event.getPosition().func_82616_c());
/* 349 */           EntityType<CelestialDragonEntity> dragonEntity = (EntityType<CelestialDragonEntity>)ModEntities.CELESTIAL_DRAGON.get();
/* 350 */           EntityType<GruntEntity> gruntEntity = (EntityType<GruntEntity>)ModEntities.MARINE_GRUNT.get();
/* 352 */           dragonEntity.func_220342_a(world, null, null, null, blockPos, SpawnReason.EVENT, false, false);
/* 354 */           for (int i = 0; i < 6; i++)
/* 355 */             gruntEntity.func_220342_a(world, null, null, null, blockPos, SpawnReason.EVENT, false, false); 
/*     */         });
/*     */   }
/*     */   
/*     */   private boolean canSpawnCVPoint(Vector3d pos) {
/* 361 */     for (POIEventTarget poi : this.celestialVisits) {
/* 362 */       if (Math.abs(poi.getPosition().func_72436_e(pos)) < 22500.0D)
/* 363 */         return false; 
/*     */     } 
/* 366 */     return true;
/*     */   }
/*     */   
/*     */   public Set<POIEventTarget> getCelestialVisitsPOIs() {
/* 370 */     return new LinkedHashSet<>(this.celestialVisits);
/*     */   }
/*     */   
/*     */   public void addSpecialBusterCall(ServerWorld world, LivingEntity target) {
/* 378 */     CountdownEventTarget poi = new CountdownEventTarget(world, target, 72000L, 10);
/* 379 */     setupSpecialBusterCall(poi, target.func_110124_au());
/* 380 */     this.busterCalls.add(poi);
/* 381 */     func_76185_a();
/*     */   }
/*     */   
/*     */   private void setupSpecialBusterCall(CountdownEventTarget poi, UUID targetId) {
/* 385 */     poi.setTriggerAction((world, event) -> {
/* 386 */           Vector3d targetVec = event.getPosition();
/* 387 */           BlockPos targetPos = new BlockPos(targetVec);
/* 388 */           boolean canSpawnInBiome = (world.func_226691_t_(targetPos).func_201856_r() != Biome.Category.OCEAN);
/* 390 */           if (!canSpawnInBiome)
/*     */             return; 
/* 394 */           Optional<TrackedNPC> viceAdmiralEntity = NPCWorldData.get().getRandomTrackedMob(ModValues.MARINE);
/* 395 */           EntityType<CaptainEntity> captainEntity = (EntityType<CaptainEntity>)ModEntities.MARINE_CAPTAIN.get();
/* 396 */           EntityType<PacifistaEntity> pacifistaEntity = (EntityType<PacifistaEntity>)ModEntities.PACIFISTA.get();
/* 397 */           EntityType<GruntEntity> gruntEntity = (EntityType<GruntEntity>)ModEntities.MARINE_GRUNT.get();
/* 399 */           boolean hasPacifistas = (world.field_73012_v.nextInt(3) == 0);
/* 400 */           LivingEntity target = poi.getTarget(world).orElse(null);
/* 402 */           BlockPos spawnPos = WyHelper.findOnGroundSpawnLocation((World)world, captainEntity, targetPos, 10);
/* 403 */           if (spawnPos == null) {
/* 404 */             int y = world.func_201676_a(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (int)event.getPosition().func_82615_a(), (int)event.getPosition().func_82616_c());
/* 405 */             spawnPos = new BlockPos(event.getPosition().func_82615_a(), (double)y, event.getPosition().func_82616_c());
/*     */           } 
/* 408 */           if (viceAdmiralEntity.isPresent()) {
/* 409 */             Vector3d spawnVec = new Vector3d((double)spawnPos.func_177958_n(), (double)spawnPos.func_177956_o(), (double)spawnPos.func_177952_p());
/* 410 */             NotoriousEntity viceAdmiral = viceAdmiralEntity.get().spawnTrackedMob(world, spawnVec);
/* 411 */             if (viceAdmiral != null)
/* 412 */               viceAdmiral.func_70624_b(target); 
/*     */           } 
/* 416 */           for (int j = 0; j < 4; j++) {
/* 417 */             spawnPos = WyHelper.findOnGroundSpawnLocation((World)world, gruntEntity, targetPos, 20);
/* 418 */             if (spawnPos != null)
/* 419 */               if (hasPacifistas) {
/* 420 */                 PacifistaEntity pacifista = (PacifistaEntity)pacifistaEntity.func_220342_a(world, null, null, null, spawnPos, SpawnReason.EVENT, false, false);
/* 421 */                 if (pacifista != null)
/* 422 */                   pacifista.func_70624_b(target); 
/*     */               } else {
/* 426 */                 CaptainEntity captain = (CaptainEntity)captainEntity.func_220342_a(world, null, null, null, spawnPos, SpawnReason.EVENT, false, false);
/* 427 */                 if (captain != null)
/* 428 */                   captain.func_70624_b(target); 
/*     */               }  
/*     */           } 
/* 434 */           for (int i = 0; i < 20; i++) {
/* 435 */             spawnPos = WyHelper.findOnGroundSpawnLocation((World)world, gruntEntity, targetPos, 20);
/* 436 */             if (spawnPos != null) {
/* 437 */               GruntEntity grunt = (GruntEntity)gruntEntity.func_220342_a(world, null, null, null, spawnPos, SpawnReason.EVENT, false, false);
/* 438 */               if (grunt != null) {
/* 439 */                 grunt.setFear(false);
/* 440 */                 grunt.func_70624_b(target);
/*     */               } 
/*     */             } 
/*     */           } 
/* 445 */           world.func_184133_a(null, targetPos, SoundEvents.field_219603_Y, SoundCategory.HOSTILE, 1.0F, 1.0F);
/* 446 */           world.func_184133_a(null, targetPos, (SoundEvent)ModSounds.GENERIC_EXPLOSION.get(), SoundCategory.HOSTILE, 1.0F, 1.0F);
/*     */         });
/*     */   }
/*     */   
/*     */   public boolean addCaravan(ServerWorld world, Vector3d pos, long openTime) {
/* 456 */     BlockPos blockPos = new BlockPos(pos);
/* 457 */     Biome.Category category = world.func_226691_t_(blockPos).func_201856_r();
/* 458 */     if (category != Biome.Category.PLAINS && category != Biome.Category.FOREST)
/* 459 */       return false; 
/* 462 */     if (!WyHelper.isSurfaceFlat((IWorld)world, blockPos.func_177958_n(), blockPos.func_177952_p(), 1))
/* 463 */       return false; 
/* 466 */     for (POIEventTarget pOIEventTarget : this.caravans) {
/* 467 */       if (pOIEventTarget.getPosition().func_72436_e(pos) < 2500.0D)
/* 468 */         return false; 
/*     */     } 
/* 472 */     POIEventTarget poi = new POIEventTarget(world, pos, openTime);
/* 473 */     setupCaravan(poi);
/* 474 */     this.caravans.add(poi);
/* 475 */     func_76185_a();
/* 476 */     return true;
/*     */   }
/*     */   
/*     */   private void setupCaravan(POIEventTarget poi) {
/* 480 */     poi.setTriggerAction((world, event) -> {
/* 481 */           int y = world.func_201676_a(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (int)event.getPosition().func_82615_a(), (int)event.getPosition().func_82616_c());
/* 482 */           BlockPos blockPos = new BlockPos(event.getPosition().func_82615_a(), (double)y, event.getPosition().func_82616_c());
/* 484 */           BlockPos enemiesSpawn = blockPos;
/* 486 */           int grunts = 2 + world.func_201674_k().nextInt(5);
/* 487 */           boolean hasViceAdmiral = (world.func_201674_k().nextInt(3) == 0);
/* 488 */           boolean hasPacifista = false;
/* 489 */           if (hasViceAdmiral) {
/* 490 */             grunts += 5;
/* 491 */             if (world.func_201674_k().nextInt(3) == 0)
/* 492 */               hasPacifista = true; 
/*     */           } 
/* 497 */           Optional<TrackedNPC> trackedNpc = NPCWorldData.get().getRandomTrackedMob(ModValues.MARINE);
/* 498 */           if (!trackedNpc.isPresent())
/* 499 */             hasViceAdmiral = false; 
/* 502 */           PlacementSettings placement = new PlacementSettings()
/* 503 */             .func_186214_a(Mirror.NONE)
/* 504 */             .func_186220_a(Rotation.NONE)
/* 505 */             .func_186222_a(false)
/* 506 */             .func_186218_a(null);
/* 508 */           placement.func_215219_b()
/* 509 */             .func_215222_a((StructureProcessor)BlockIgnoreStructureProcessor.field_215206_c)
/* 510 */             .func_189950_a(new Random(Util.func_211177_b()));
/* 512 */           Optional<Template> template = WyHelper.getNBTStructure(world, "unaligned/caravan", placement);
/* 514 */           if (template.isPresent()) {
/* 515 */             BlockPos templatePos = blockPos.func_177977_b();
/* 516 */             template.get().func_237144_a_((IServerWorld)world, templatePos, placement, new Random(Util.func_211177_b()));
/* 518 */             for (Template.BlockInfo blockInfo : (Iterable<Template.BlockInfo>)template.get().func_215381_a(templatePos, placement, Blocks.field_185779_df)) {
/* 519 */               if (blockInfo.field_186244_c != null) {
/* 520 */                 StructureMode structuremode = StructureMode.valueOf(blockInfo.field_186244_c.func_74779_i("mode"));
/* 521 */                 if (structuremode == StructureMode.DATA) {
/* 522 */                   String function = blockInfo.field_186244_c.func_74779_i("metadata");
/* 523 */                   BlockPos functionPos = blockInfo.field_186242_a;
/* 525 */                   if (function.equals("caravan_loot")) {
/* 526 */                     StructuresHelper.spawnLoot((IWorld)world, functionPos, hasViceAdmiral ? ModLootTables.HARD_CARAVAN_CHEST : ModLootTables.EASY_CARAVAN_CHEST);
/*     */                     continue;
/*     */                   } 
/* 527 */                   if (function.equals("caravan_spawn"))
/* 528 */                     enemiesSpawn = functionPos; 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/* 535 */           for (int j = 0; j < grunts; j++) {
/* 536 */             GruntEntity entity = (GruntEntity)((EntityType)ModEntities.MARINE_GRUNT.get()).func_220342_a(world, null, null, null, enemiesSpawn, SpawnReason.EVENT, false, false);
/* 537 */             if (entity != null)
/* 538 */               entity.setFear(false); 
/*     */           } 
/* 542 */           if (hasViceAdmiral) {
/* 543 */             NotoriousEntity entity = trackedNpc.get().createTrackedMob((World)world);
/* 544 */             entity.func_70107_b((double)enemiesSpawn.func_177958_n(), (double)enemiesSpawn.func_177956_o(), (double)enemiesSpawn.func_177952_p());
/* 545 */             world.func_217376_c((Entity)entity);
/*     */           } else {
/* 548 */             CaptainEntity entity = (CaptainEntity)((EntityType)ModEntities.MARINE_CAPTAIN.get()).func_220342_a(world, null, null, null, enemiesSpawn, SpawnReason.EVENT, false, false);
/* 549 */             if (entity != null)
/* 550 */               entity.setFear(false); 
/*     */           } 
/* 554 */           if (hasPacifista) {
/* 555 */             PacifistaEntity entity = (PacifistaEntity)((EntityType)ModEntities.PACIFISTA.get()).func_220342_a(world, null, null, null, enemiesSpawn, SpawnReason.EVENT, false, false);
/* 556 */             if (entity != null)
/* 557 */               entity.setFear(false); 
/*     */           } 
/* 561 */           for (int i = 0; i < 3; i++)
/* 562 */             EntityType.field_200756_av.func_220342_a(world, null, null, null, enemiesSpawn, SpawnReason.EVENT, false, false); 
/*     */         });
/*     */   }
/*     */   
/*     */   public Set<POIEventTarget> getCaravanPOIs() {
/* 568 */     return new LinkedHashSet<>(this.caravans);
/*     */   }
/*     */   
/*     */   public void addNotoriousTarget(ServerWorld world, Vector3d pos, long openTime, TrackedNPC tracked) {
/* 576 */     NPCWorldData.get().updateTrackedMob(world, tracked);
/* 578 */     NTEventTarget poi = new NTEventTarget(world, pos, openTime, tracked);
/* 579 */     this.notoriousTarget.add(poi);
/* 580 */     func_76185_a();
/*     */   }
/*     */   
/*     */   public Set<NTEventTarget> getNotoriousTargets() {
/* 584 */     return new LinkedHashSet<>(this.notoriousTarget);
/*     */   }
/*     */   
/*     */   public boolean hasNTEventAt(Vector3d pos) {
/* 592 */     return this.notoriousTarget.stream().anyMatch(event -> event.getPosition().equals(pos));
/*     */   }
/*     */   
/*     */   public boolean hasNTEventFor(TrackedNPC npc) {
/* 596 */     return this.notoriousTarget.stream().anyMatch(event -> event.getTrackedNPC().equals(npc));
/*     */   }
/*     */   
/*     */   public boolean hasNTEventFor(UUID id) {
/* 600 */     return this.notoriousTarget.stream().filter(event -> (event.getTrackedNPC() != null)).anyMatch(event -> event.getTrackedNPC().getUUID().equals(id));
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */