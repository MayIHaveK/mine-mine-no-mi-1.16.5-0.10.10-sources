/*    */ package xyz.pixelatedw.mineminenomi.packets.client.ofpw;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.OneFruitEntry;
/*    */ import xyz.pixelatedw.mineminenomi.data.world.OFPWWorldData;
/*    */ 
/*    */ public class CRequestCreativeDeleteOFPWPacket {
/*    */   private ResourceLocation fruitId;
/*    */   
/*    */   public CRequestCreativeDeleteOFPWPacket() {}
/*    */   
/*    */   public CRequestCreativeDeleteOFPWPacket(ResourceLocation fruitId) {
/* 21 */     this.fruitId = fruitId;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 25 */     buffer.func_192572_a(this.fruitId);
/*    */   }
/*    */   
/*    */   public static CRequestCreativeDeleteOFPWPacket decode(PacketBuffer buffer) {
/* 29 */     CRequestCreativeDeleteOFPWPacket msg = new CRequestCreativeDeleteOFPWPacket();
/* 30 */     msg.fruitId = buffer.func_192575_l();
/* 31 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CRequestCreativeDeleteOFPWPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 35 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 36 */       ctx.get().enqueueWork(() -> {
/* 37 */             ServerPlayerEntity player = ctx.get().getSender();
/* 39 */             if (player == null)
/*    */               return; 
/* 43 */             OFPWWorldData worldProps = OFPWWorldData.get();
/* 52 */             if (!player.func_184812_l_() || !player.func_211513_k(2))
/*    */               return; 
/* 56 */             OneFruitEntry entry = worldProps.getOneFruitEntry(message.fruitId);
/* 57 */             if (entry != null) {
/* 58 */               boolean isSenderOwner = (entry.getOwner().isPresent() && entry.getOwner().get().equals(player.func_110124_au()));
/* 59 */               if (entry.getStatus() != OneFruitEntry.Status.INVENTORY || !isSenderOwner)
/*    */                 return; 
/*    */             } 
/* 63 */             worldProps.lostOneFruit(message.fruitId, (LivingEntity)player, "Deleted using creative inventory");
/*    */           }); 
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */