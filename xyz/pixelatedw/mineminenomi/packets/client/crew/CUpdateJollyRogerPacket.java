/*    */ package xyz.pixelatedw.mineminenomi.packets.client.crew;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.common.MinecraftForge;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.crew.Crew;
/*    */ import xyz.pixelatedw.mineminenomi.api.crew.JollyRoger;
/*    */ import xyz.pixelatedw.mineminenomi.api.events.JollyRogerEvent;
/*    */ import xyz.pixelatedw.mineminenomi.data.world.ExtendedWorldData;
/*    */ 
/*    */ public class CUpdateJollyRogerPacket {
/* 18 */   private JollyRoger jollyRoger = new JollyRoger();
/*    */   
/*    */   public CUpdateJollyRogerPacket() {}
/*    */   
/*    */   public CUpdateJollyRogerPacket(JollyRoger jollyRoger) {
/* 26 */     this.jollyRoger = jollyRoger;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 31 */     buffer.func_150786_a(this.jollyRoger.write());
/*    */   }
/*    */   
/*    */   public static CUpdateJollyRogerPacket decode(PacketBuffer buffer) {
/* 36 */     CUpdateJollyRogerPacket msg = new CUpdateJollyRogerPacket();
/* 37 */     msg.jollyRoger.read(buffer.func_150793_b());
/* 38 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CUpdateJollyRogerPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 43 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 45 */       ctx.get().enqueueWork(() -> {
/* 47 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 48 */             UUID uuid = serverPlayerEntity.func_110124_au();
/* 49 */             ExtendedWorldData worldData = ExtendedWorldData.get();
/* 51 */             Crew crew = worldData.getCrewWithCaptain(uuid);
/* 53 */             JollyRogerEvent.Update event = new JollyRogerEvent.Update(message.jollyRoger, crew);
/* 54 */             MinecraftForge.EVENT_BUS.post(event);
/* 56 */             if (crew != null)
/* 57 */               worldData.updateCrewJollyRoger(crew, message.jollyRoger); 
/*    */           }); 
/* 61 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */