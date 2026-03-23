/*    */ package xyz.pixelatedw.mineminenomi.packets.server.ui;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.entity.player.ClientPlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.screens.QuestsTrackerScreen;
/*    */ 
/*    */ public class SOpenQuestTrackerScreenPacket {
/*    */   public void encode(PacketBuffer buffer) {}
/*    */   
/*    */   public static SOpenQuestTrackerScreenPacket decode(PacketBuffer buffer) {
/* 26 */     SOpenQuestTrackerScreenPacket msg = new SOpenQuestTrackerScreenPacket();
/* 27 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(SOpenQuestTrackerScreenPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 32 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_CLIENT)
/* 33 */       ctx.get().enqueueWork(() -> ClientHandler.handle(message)); 
/* 34 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */   
/*    */   public static class ClientHandler {
/*    */     @OnlyIn(Dist.CLIENT)
/*    */     public static void handle(SOpenQuestTrackerScreenPacket message) {
/* 42 */       ClientPlayerEntity clientPlayerEntity = (Minecraft.func_71410_x()).field_71439_g;
/* 44 */       Minecraft.func_71410_x().func_147108_a(new QuestsTrackerScreen((PlayerEntity)clientPlayerEntity));
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */