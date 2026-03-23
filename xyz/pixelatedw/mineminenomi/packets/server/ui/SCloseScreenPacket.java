/*    */ package xyz.pixelatedw.mineminenomi.packets.server.ui;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ 
/*    */ public class SCloseScreenPacket {
/*    */   public void encode(PacketBuffer buffer) {}
/*    */   
/*    */   public static SCloseScreenPacket decode(PacketBuffer buffer) {
/* 23 */     SCloseScreenPacket msg = new SCloseScreenPacket();
/* 24 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(SCloseScreenPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 29 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_CLIENT)
/* 30 */       ctx.get().enqueueWork(() -> ClientHandler.handle(message)); 
/* 31 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */   
/*    */   public static class ClientHandler {
/*    */     @OnlyIn(Dist.CLIENT)
/*    */     public static void handle(SCloseScreenPacket message) {
/* 39 */       Minecraft.func_71410_x().func_147108_a(null);
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */