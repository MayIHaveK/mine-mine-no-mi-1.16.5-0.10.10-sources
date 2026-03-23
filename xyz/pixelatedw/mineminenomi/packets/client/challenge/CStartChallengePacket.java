/*    */ package xyz.pixelatedw.mineminenomi.packets.client.challenge;
/*    */ 
/*    */ import com.google.common.collect.UnmodifiableIterator;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import net.minecraft.world.server.ServerWorld;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.ModRegistries;
/*    */ import xyz.pixelatedw.mineminenomi.api.challenges.ChallengeCore;
/*    */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.ChallengesDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.IChallengesData;
/*    */ import xyz.pixelatedw.mineminenomi.data.world.ChallengesWorldData;
/*    */ 
/*    */ public class CStartChallengePacket {
/*    */   private ResourceLocation id;
/*    */   
/*    */   private boolean isFree;
/*    */   
/*    */   public CStartChallengePacket() {}
/*    */   
/*    */   public CStartChallengePacket(ResourceLocation resourceLocation, boolean isFree) {
/* 30 */     this.id = resourceLocation;
/* 31 */     this.isFree = isFree;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 35 */     buffer.func_192572_a(this.id);
/* 36 */     buffer.writeBoolean(this.isFree);
/*    */   }
/*    */   
/*    */   public static CStartChallengePacket decode(PacketBuffer buffer) {
/* 40 */     CStartChallengePacket msg = new CStartChallengePacket();
/* 41 */     msg.id = buffer.func_192575_l();
/* 42 */     msg.isFree = buffer.readBoolean();
/* 43 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CStartChallengePacket message, Supplier<NetworkEvent.Context> ctx) {
/* 47 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 48 */       ctx.get().enqueueWork(() -> {
/* 49 */             if (!CommonConfig.INSTANCE.isChallengesEnabled())
/*    */               return; 
/* 53 */             ServerPlayerEntity player = ctx.get().getSender();
/* 54 */             ServerWorld world = (ServerWorld)player.field_70170_p;
/* 55 */             IChallengesData props = ChallengesDataCapability.get((PlayerEntity)player);
/* 57 */             ChallengeCore<?> core = (ChallengeCore)ModRegistries.CHALLENGES.getValue(message.id);
/* 58 */             if (core == null)
/*    */               return; 
/* 62 */             List<LivingEntity> list = new ArrayList<>();
/* 63 */             for (UnmodifiableIterator<UUID> unmodifiableIterator = props.getGroupMembersIds().iterator(); unmodifiableIterator.hasNext(); ) {
/* 63 */               UUID id = unmodifiableIterator.next();
/* 64 */               PlayerEntity groupMember = world.func_217371_b(id);
/* 65 */               if (groupMember != null)
/* 66 */                 list.add(groupMember); 
/*    */             } 
/* 72 */             ChallengesWorldData.get().startChallenge(player, list, core, message.isFree);
/*    */           }); 
/* 75 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */