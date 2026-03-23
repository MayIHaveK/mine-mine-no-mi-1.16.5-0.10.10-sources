/*    */ package xyz.pixelatedw.mineminenomi.packets.server;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.client.Minecraft;
/*    */ import net.minecraft.client.entity.player.ClientPlayerEntity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*    */ 
/*    */ public class SRemoveScreenShaderPacket {
/*    */   private ResourceLocation shader;
/*    */   
/*    */   public SRemoveScreenShaderPacket() {}
/*    */   
/*    */   public SRemoveScreenShaderPacket(ResourceLocation shader) {
/* 22 */     this.shader = shader;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 26 */     buffer.func_192572_a(this.shader);
/*    */   }
/*    */   
/*    */   public static SRemoveScreenShaderPacket decode(PacketBuffer buffer) {
/* 30 */     SRemoveScreenShaderPacket msg = new SRemoveScreenShaderPacket();
/* 31 */     msg.shader = buffer.func_192575_l();
/* 32 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(SRemoveScreenShaderPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 36 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_CLIENT)
/* 37 */       ctx.get().enqueueWork(() -> ClientHandler.handle(message)); 
/* 39 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */   
/*    */   public static class ClientHandler {
/*    */     @OnlyIn(Dist.CLIENT)
/*    */     public static void handle(SRemoveScreenShaderPacket message) {
/* 45 */       Minecraft mc = Minecraft.func_71410_x();
/* 46 */       ClientPlayerEntity player = mc.field_71439_g;
/* 48 */       if (player == null)
/*    */         return; 
/* 52 */       IEntityStats props = EntityStatsCapability.get((LivingEntity)player);
/* 54 */       props.removeScreenShader(message.shader);
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */