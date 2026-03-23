/*    */ package xyz.pixelatedw.mineminenomi.packets.client.quest;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.quests.Quest;
/*    */ import xyz.pixelatedw.mineminenomi.api.quests.objectives.Objective;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.quests.IQuestData;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.quests.QuestDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncQuestDataPacket;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*    */ 
/*    */ public class CStartObjectiveEventPacket {
/*    */   private int questId;
/*    */   
/*    */   private int objId;
/*    */   
/*    */   public CStartObjectiveEventPacket() {}
/*    */   
/*    */   public CStartObjectiveEventPacket(int questId, int objId) {
/* 25 */     this.questId = questId;
/* 26 */     this.objId = objId;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 31 */     buffer.writeInt(this.questId);
/* 32 */     buffer.writeInt(this.objId);
/*    */   }
/*    */   
/*    */   public static CStartObjectiveEventPacket decode(PacketBuffer buffer) {
/* 37 */     CStartObjectiveEventPacket msg = new CStartObjectiveEventPacket();
/* 38 */     msg.questId = buffer.readInt();
/* 39 */     msg.objId = buffer.readInt();
/* 40 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CStartObjectiveEventPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 45 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 47 */       ctx.get().enqueueWork(() -> {
/* 49 */             ServerPlayerEntity player = ctx.get().getSender();
/* 50 */             IQuestData props = QuestDataCapability.get((PlayerEntity)player);
/* 52 */             Quest current = props.getInProgressQuest(message.questId);
/* 53 */             if (current != null) {
/* 55 */               Objective obj = current.getObjectives().get(message.objId);
/* 56 */               if (obj != null) {
/* 58 */                 if (obj.hasStartedEvent()) {
/* 59 */                   obj.triggerRestartEvent((PlayerEntity)player);
/*    */                 } else {
/* 61 */                   obj.triggerStartEvent((PlayerEntity)player);
/*    */                 } 
/* 62 */                 WyNetwork.sendTo(new SSyncQuestDataPacket(player.func_145782_y(), props), (PlayerEntity)player);
/*    */               } 
/*    */             } 
/*    */           }); 
/* 67 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */