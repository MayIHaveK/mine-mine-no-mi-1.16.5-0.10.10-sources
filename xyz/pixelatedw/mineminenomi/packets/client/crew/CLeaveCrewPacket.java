/*    */ package xyz.pixelatedw.mineminenomi.packets.client.crew;
/*    */ 
/*    */ import java.util.UUID;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraft.util.text.TranslationTextComponent;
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
/*    */ public class CLeaveCrewPacket {
/*    */   public void encode(PacketBuffer buffer) {}
/*    */   
/*    */   public static CLeaveCrewPacket decode(PacketBuffer buffer) {
/* 27 */     CLeaveCrewPacket msg = new CLeaveCrewPacket();
/* 28 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CLeaveCrewPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 33 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 35 */       ctx.get().enqueueWork(() -> {
/* 37 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 38 */             UUID uuid = serverPlayerEntity.func_110124_au();
/* 39 */             ExtendedWorldData worldData = ExtendedWorldData.get();
/* 41 */             Crew crew = worldData.getCrewWithMember(uuid);
/* 43 */             if (crew != null) {
/* 45 */               CrewEvent.Leave event = new CrewEvent.Leave((PlayerEntity)serverPlayerEntity, crew);
/* 46 */               if (!MinecraftForge.EVENT_BUS.post((Event)event)) {
/* 48 */                 boolean captainChange = false;
/* 49 */                 FactionHelper.sendMessageToCrew(((PlayerEntity)serverPlayerEntity).field_70170_p, crew, new TranslationTextComponent(ModI18n.CREW_MESSAGE_LEFT, new Object[] { serverPlayerEntity.func_200200_C_().getString() }));
/* 50 */                 if (crew.getCaptain().getUUID().equals(uuid))
/* 51 */                   captainChange = true; 
/* 54 */                 worldData.removeCrewMember(((PlayerEntity)serverPlayerEntity).field_70170_p, crew, uuid);
/* 55 */                 if (captainChange && crew.getCaptain() != null)
/* 56 */                   FactionHelper.sendMessageToCrew(((PlayerEntity)serverPlayerEntity).field_70170_p, crew, new TranslationTextComponent(ModI18n.CREW_MESSAGE_NEW_CAPTAIN, new Object[] { crew.getCaptain().getUsername() })); 
/* 59 */                 if (crew.getMembers().size() <= 0)
/* 60 */                   worldData.removeCrew(crew); 
/*    */               } 
/*    */             } 
/*    */           }); 
/* 66 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */