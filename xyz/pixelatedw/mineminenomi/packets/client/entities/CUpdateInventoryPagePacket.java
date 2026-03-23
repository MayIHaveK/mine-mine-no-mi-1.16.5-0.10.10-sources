/*    */ package xyz.pixelatedw.mineminenomi.packets.client.entities;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.entities.mobs.animals.WhiteWalkieEntity;
/*    */ 
/*    */ public class CUpdateInventoryPagePacket {
/*    */   private int entityId;
/*    */   
/*    */   private int pageId;
/*    */   
/*    */   public CUpdateInventoryPagePacket() {}
/*    */   
/*    */   public CUpdateInventoryPagePacket(int entityId, int pageId) {
/* 23 */     this.entityId = entityId;
/* 24 */     this.pageId = pageId;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 28 */     buffer.writeInt(this.entityId);
/* 29 */     buffer.writeInt(this.pageId);
/*    */   }
/*    */   
/*    */   public static CUpdateInventoryPagePacket decode(PacketBuffer buffer) {
/* 33 */     CUpdateInventoryPagePacket msg = new CUpdateInventoryPagePacket();
/* 34 */     msg.entityId = buffer.readInt();
/* 35 */     msg.pageId = buffer.readInt();
/* 36 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CUpdateInventoryPagePacket message, Supplier<NetworkEvent.Context> ctx) {
/* 40 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 41 */       ctx.get().enqueueWork(() -> {
/* 42 */             ServerPlayerEntity player = ctx.get().getSender();
/* 43 */             World world = player.field_70170_p;
/* 44 */             Entity entity = world.func_73045_a(message.entityId);
/* 45 */             if (entity == null)
/*    */               return; 
/* 50 */             if (entity instanceof WhiteWalkieEntity) {
/* 51 */               WhiteWalkieEntity walkie = (WhiteWalkieEntity)entity;
/* 52 */               walkie.setInventoryPage(message.pageId);
/* 53 */               if (walkie.func_70902_q() != null && walkie.func_70902_q() instanceof PlayerEntity) {
/* 54 */                 walkie.openInventory((PlayerEntity)walkie.func_70902_q());
/*    */               } else {
/* 57 */                 walkie.openInventory((PlayerEntity)player);
/*    */               } 
/*    */             } 
/*    */           }); 
/* 62 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */