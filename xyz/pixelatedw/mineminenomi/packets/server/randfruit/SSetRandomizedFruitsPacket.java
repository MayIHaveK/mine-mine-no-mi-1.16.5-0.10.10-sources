/*    */ package xyz.pixelatedw.mineminenomi.packets.server.randfruit;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.events.devilfruits.RandomFruitEvents;
/*    */ 
/*    */ public class SSetRandomizedFruitsPacket {
/*    */   private boolean flag;
/*    */   
/*    */   public SSetRandomizedFruitsPacket() {}
/*    */   
/*    */   public SSetRandomizedFruitsPacket(boolean flag) {
/* 20 */     this.flag = flag;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 25 */     buffer.writeBoolean(this.flag);
/*    */   }
/*    */   
/*    */   public static SSetRandomizedFruitsPacket decode(PacketBuffer buffer) {
/* 30 */     SSetRandomizedFruitsPacket msg = new SSetRandomizedFruitsPacket();
/* 31 */     msg.flag = buffer.readBoolean();
/* 32 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(SSetRandomizedFruitsPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 37 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_CLIENT)
/* 39 */       ctx.get().enqueueWork(() -> 
/*    */           
/* 41 */           ClientHandler.handle(message)); 
/* 44 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */   
/*    */   public static class ClientHandler {
/*    */     @OnlyIn(Dist.CLIENT)
/*    */     public static void handle(SSetRandomizedFruitsPacket message) {
/* 52 */       RandomFruitEvents.Client.HAS_RANDOMIZED_FRUIT = message.flag;
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */