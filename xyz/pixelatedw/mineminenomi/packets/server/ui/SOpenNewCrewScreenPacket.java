/*    */ package xyz.pixelatedw.mineminenomi.packets.server.ui;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.screens.NewCrewScreen;
/*    */ 
/*    */ public class SOpenNewCrewScreenPacket {
/*    */   public void encode(PacketBuffer buffer) {}
/*    */   
/*    */   public static SOpenNewCrewScreenPacket decode(PacketBuffer buffer) {
/* 25 */     SOpenNewCrewScreenPacket msg = new SOpenNewCrewScreenPacket();
/* 26 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(SOpenNewCrewScreenPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 31 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_CLIENT)
/* 32 */       ctx.get().enqueueWork(() -> ClientHandler.handle(message)); 
/* 34 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */   
/*    */   public static class ClientHandler {
/*    */     @OnlyIn(Dist.CLIENT)
/*    */     public static void handle(SOpenNewCrewScreenPacket message) {
/* 42 */       NewCrewScreen.open();
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */