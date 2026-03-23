/*    */ package xyz.pixelatedw.mineminenomi.packets.server.ui;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.screens.ArenaSetupScreen;
/*    */ 
/*    */ public class SOpenArenaSetupScreenPacket {
/*    */   private String arenaName;
/*    */   
/*    */   public SOpenArenaSetupScreenPacket() {}
/*    */   
/*    */   public SOpenArenaSetupScreenPacket(String arenaName) {
/* 20 */     this.arenaName = arenaName;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 25 */     buffer.writeInt(this.arenaName.length());
/* 26 */     buffer.func_211400_a(this.arenaName, this.arenaName.length());
/*    */   }
/*    */   
/*    */   public static SOpenArenaSetupScreenPacket decode(PacketBuffer buffer) {
/* 31 */     SOpenArenaSetupScreenPacket msg = new SOpenArenaSetupScreenPacket();
/* 32 */     int len = buffer.readInt();
/* 33 */     msg.arenaName = buffer.func_150789_c(len);
/* 34 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(SOpenArenaSetupScreenPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 39 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_CLIENT)
/* 40 */       ctx.get().enqueueWork(() -> ClientHandler.handle(message)); 
/* 41 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */   
/*    */   public static class ClientHandler {
/*    */     @OnlyIn(Dist.CLIENT)
/*    */     public static void handle(SOpenArenaSetupScreenPacket message) {
/* 49 */       ArenaSetupScreen.open(message.arenaName);
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */