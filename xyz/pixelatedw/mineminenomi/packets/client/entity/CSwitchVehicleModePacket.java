/*    */ package xyz.pixelatedw.mineminenomi.packets.client.entity;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.entities.IVehicleAltMode;
/*    */ 
/*    */ public class CSwitchVehicleModePacket {
/*    */   public void encode(PacketBuffer buffer) {}
/*    */   
/*    */   public static CSwitchVehicleModePacket decode(PacketBuffer buffer) {
/* 20 */     CSwitchVehicleModePacket msg = new CSwitchVehicleModePacket();
/* 21 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CSwitchVehicleModePacket message, Supplier<NetworkEvent.Context> ctx) {
/* 25 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 26 */       ctx.get().enqueueWork(() -> {
/* 27 */             ServerPlayerEntity player = ctx.get().getSender();
/* 29 */             if (player != null && player.func_70089_S() && player.func_184218_aH() && player.func_184187_bx().func_184179_bs().equals(player) && 
/* 30 */               player.func_184187_bx() instanceof IVehicleAltMode)
/* 31 */               ((IVehicleAltMode)player.func_184187_bx()).changeVehicleMode(); 
/*    */           }); 
/* 35 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */