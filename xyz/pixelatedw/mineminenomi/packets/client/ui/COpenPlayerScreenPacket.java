/*    */ package xyz.pixelatedw.mineminenomi.packets.client.ui;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.ChallengesDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.IChallengesData;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.quests.IQuestData;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.quests.QuestDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.world.ExtendedWorldData;
/*    */ import xyz.pixelatedw.mineminenomi.packets.server.ui.SOpenCharacterCreatorScreenPacket;
/*    */ import xyz.pixelatedw.mineminenomi.packets.server.ui.SOpenPlayerScreenPacket;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*    */ 
/*    */ public class COpenPlayerScreenPacket {
/*    */   public void encode(PacketBuffer buffer) {}
/*    */   
/*    */   public static COpenPlayerScreenPacket decode(PacketBuffer buffer) {
/* 33 */     COpenPlayerScreenPacket msg = new COpenPlayerScreenPacket();
/* 35 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(COpenPlayerScreenPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 40 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 42 */       ctx.get().enqueueWork(() -> {
/* 44 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 45 */             IEntityStats entityProps = EntityStatsCapability.get((LivingEntity)serverPlayerEntity);
/* 47 */             if (!entityProps.hasRace() || !entityProps.hasFaction() || !entityProps.hasFightingStyle()) {
/* 49 */               boolean hasRandomizedRace = CommonConfig.INSTANCE.getRaceRandomizer();
/* 50 */               boolean allowMinkRaceSelect = CommonConfig.INSTANCE.getAllowMinkRaceSelect();
/* 51 */               WyNetwork.sendTo(new SOpenCharacterCreatorScreenPacket(hasRandomizedRace, allowMinkRaceSelect), (PlayerEntity)serverPlayerEntity);
/*    */             } else {
/* 55 */               IAbilityData props = AbilityDataCapability.get((LivingEntity)serverPlayerEntity);
/* 56 */               IQuestData questProps = QuestDataCapability.get((PlayerEntity)serverPlayerEntity);
/* 57 */               IChallengesData challengeProps = ChallengesDataCapability.get((PlayerEntity)serverPlayerEntity);
/* 58 */               ExtendedWorldData worldData = ExtendedWorldData.get();
/* 67 */               double doriki = entityProps.getDoriki();
/* 68 */               boolean hasQuests = CommonConfig.INSTANCE.isQuestsEnabled();
/* 69 */               int questAmount = questProps.countInProgressQuests();
/* 70 */               boolean hasChallenges = CommonConfig.INSTANCE.isChallengesEnabled();
/* 71 */               int challengeAmount = challengeProps.countChallenges();
/* 72 */               boolean isInCombat = entityProps.isInCombatCache();
/* 73 */               boolean isInChallengeDimension = WyHelper.isInChallengeDimension(((PlayerEntity)serverPlayerEntity).field_70170_p);
/* 74 */               int invites = challengeProps.getInvitations().size();
/* 75 */               boolean hasCrew = (worldData.getCrewWithMember(serverPlayerEntity.func_110124_au()) != null);
/* 76 */               WyNetwork.sendTo(new SOpenPlayerScreenPacket(doriki, hasQuests, questAmount, hasChallenges, challengeAmount, isInCombat, isInChallengeDimension, invites, hasCrew), (PlayerEntity)serverPlayerEntity);
/*    */             } 
/*    */           }); 
/* 81 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */