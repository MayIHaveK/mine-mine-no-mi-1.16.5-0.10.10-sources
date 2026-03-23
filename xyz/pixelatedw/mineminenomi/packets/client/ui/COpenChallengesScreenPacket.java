/*    */ package xyz.pixelatedw.mineminenomi.packets.client.ui;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.Challenge;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.ChallengeInvitation;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.ChallengesDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.IChallengesData;
/*    */ import xyz.pixelatedw.mineminenomi.packets.server.ui.SOpenChallengesScreenPacket;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*    */ 
/*    */ public class COpenChallengesScreenPacket {
/*    */   public void encode(PacketBuffer buffer) {}
/*    */   
/*    */   public static COpenChallengesScreenPacket decode(PacketBuffer buffer) {
/* 24 */     COpenChallengesScreenPacket msg = new COpenChallengesScreenPacket();
/* 25 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(COpenChallengesScreenPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 29 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 30 */       ctx.get().enqueueWork(() -> {
/* 31 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 33 */             IChallengesData props = ChallengesDataCapability.get((PlayerEntity)serverPlayerEntity);
/* 35 */             if (props.countChallenges() <= 0)
/*    */               return; 
/* 39 */             List<Challenge> challenges = props.getChallenges();
/* 40 */             ImmutableList<ChallengeInvitation> immutableList = props.getInvitations();
/* 42 */             WyNetwork.sendTo(new SOpenChallengesScreenPacket(challenges, (List)immutableList), (PlayerEntity)serverPlayerEntity);
/*    */           }); 
/* 46 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */