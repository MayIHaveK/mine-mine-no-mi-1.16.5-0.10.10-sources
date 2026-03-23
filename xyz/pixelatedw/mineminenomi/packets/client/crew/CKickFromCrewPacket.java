/*    */ package xyz.pixelatedw.mineminenomi.packets.client.crew;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraft.util.text.TranslationTextComponent;
/*    */ import net.minecraft.world.IWorld;
/*    */ import net.minecraftforge.common.MinecraftForge;
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.crew.Crew;
/*    */ import xyz.pixelatedw.mineminenomi.api.events.CrewEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.FactionHelper;
/*    */ import xyz.pixelatedw.mineminenomi.data.world.ExtendedWorldData;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*    */ 
/*    */ public class CKickFromCrewPacket {
/*    */   private UUID uuid;
/*    */   
/*    */   public CKickFromCrewPacket() {}
/*    */   
/*    */   public CKickFromCrewPacket(UUID uuid) {
/* 25 */     this.uuid = uuid;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 30 */     buffer.func_179252_a(this.uuid);
/*    */   }
/*    */   
/*    */   public static CKickFromCrewPacket decode(PacketBuffer buffer) {
/* 35 */     CKickFromCrewPacket msg = new CKickFromCrewPacket();
/* 36 */     msg.uuid = buffer.func_179253_g();
/* 37 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CKickFromCrewPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 42 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 44 */       ctx.get().enqueueWork(() -> {
/* 46 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 47 */             UUID uuid = message.uuid;
/* 48 */             ExtendedWorldData worldData = ExtendedWorldData.get((IWorld)((PlayerEntity)serverPlayerEntity).field_70170_p);
/* 49 */             Crew crew = worldData.getCrewWithCaptain(serverPlayerEntity.func_110124_au());
/* 50 */             PlayerEntity memberPlayer = ((PlayerEntity)serverPlayerEntity).field_70170_p.func_217371_b(uuid);
/* 52 */             if (crew != null && crew.hasMember(uuid) && !crew.getCaptain().getUUID().equals(uuid)) {
/* 54 */               CrewEvent.Kick event = new CrewEvent.Kick(memberPlayer, crew);
/* 55 */               if (!MinecraftForge.EVENT_BUS.post((Event)event)) {
/* 57 */                 FactionHelper.sendMessageToCrew(((PlayerEntity)serverPlayerEntity).field_70170_p, crew, new TranslationTextComponent(ModI18n.CREW_MESSAGE_KICKED, new Object[] { crew.getMember(uuid).getUsername() }));
/* 58 */                 worldData.removeCrewMember(((PlayerEntity)serverPlayerEntity).field_70170_p, crew, uuid);
/*    */               } 
/*    */             } 
/*    */           }); 
/* 63 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */