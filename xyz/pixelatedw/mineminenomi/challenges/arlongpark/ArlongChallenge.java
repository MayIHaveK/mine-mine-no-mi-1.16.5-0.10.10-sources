/*    */ package xyz.pixelatedw.mineminenomi.challenges.arlongpark;
/*    */ 
/*    */ import java.util.HashSet;
/*    */ import java.util.Set;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.ArenaStyle;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.Challenge;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.ChallengeArena;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.ChallengeCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.ChallengeDifficulty;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.InProgressChallenge;
/*    */ import xyz.pixelatedw.mineminenomi.challenges.arenas.ArlongParkSimpleArena;
/*    */ import xyz.pixelatedw.mineminenomi.entities.mobs.pirates.arlongpirates.ArlongEntity;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModChallenges;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModEntities;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModNPCGroups;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyRegistry;
/*    */ 
/*    */ public class ArlongChallenge extends Challenge {
/* 22 */   private static final String TITLE = WyRegistry.registerName("challenge.mineminenomi.arlong", "Arlong");
/*    */   
/* 23 */   public static final String OBJECTIVE = WyRegistry.registerName("challenge.mineminenomi.arlong.objective", "Defeat Arlong");
/*    */   
/* 24 */   public static final ResourceLocation REWARD = new ResourceLocation("mineminenomi", "rewards/arlong");
/*    */   
/* 26 */   public static final ChallengeCore<ArlongChallenge> INSTANCE = new ChallengeCore.Builder("arlong", TITLE, OBJECTIVE, ModNPCGroups.ARLONG_PIRATES.getName(), ArlongChallenge::new)
/* 27 */     .setDifficulty(ChallengeDifficulty.STANDARD)
/* 28 */     .setDifficultyStars(1)
/* 29 */     .setRewardsFactor(2.0F)
/* 30 */     .addArena(ArenaStyle.SIMPLE, ArlongParkSimpleArena.INSTANCE, ArlongParkSimpleArena::getChallengerSpawnPos, ArlongParkSimpleArena::getEnemySpawnPos)
/* 31 */     .setEnemySpawns(ArlongChallenge::setEnemeySpawns)
/* 32 */     .setTargetShowcase((Supplier)ModEntities.ARLONG)
/* 33 */     .setTimeLimit(10)
/* 34 */     .setOrder(ModChallenges.Order.ARLONG)
/* 35 */     .setRewards(REWARD)
/* 36 */     .build();
/*    */   
/*    */   public ArlongChallenge(ChallengeCore<ArlongChallenge> core) {
/* 39 */     super(core);
/*    */   }
/*    */   
/*    */   public static Set<ChallengeArena.EnemySpawn> setEnemeySpawns(InProgressChallenge challenge, ChallengeArena.SpawnPosition[] spawns) {
/* 43 */     Set<ChallengeArena.EnemySpawn> set = new HashSet<>();
/* 45 */     ArlongEntity boss = new ArlongEntity(challenge);
/* 46 */     set.add(new ChallengeArena.EnemySpawn((LivingEntity)boss, spawns[0]));
/* 48 */     return set;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */