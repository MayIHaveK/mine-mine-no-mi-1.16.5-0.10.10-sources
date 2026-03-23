/*    */ package xyz.pixelatedw.mineminenomi.packets.client.ui;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import java.util.LinkedHashSet;
/*    */ import java.util.function.Supplier;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.fml.RegistryObject;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.crew.Crew;
/*    */ import xyz.pixelatedw.mineminenomi.api.crew.JollyRogerElement;
/*    */ import xyz.pixelatedw.mineminenomi.data.world.ExtendedWorldData;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModJollyRogers;
/*    */ import xyz.pixelatedw.mineminenomi.packets.server.ui.SOpenJollyRogerCreatorScreenPacket;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*    */ 
/*    */ public class COpenJollyRogerCreatorScreenPacket {
/*    */   public void encode(PacketBuffer buffer) {}
/*    */   
/*    */   public static COpenJollyRogerCreatorScreenPacket decode(PacketBuffer buffer) {
/* 28 */     COpenJollyRogerCreatorScreenPacket msg = new COpenJollyRogerCreatorScreenPacket();
/* 30 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(COpenJollyRogerCreatorScreenPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 34 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 35 */       ctx.get().enqueueWork(() -> {
/* 36 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 37 */             ExtendedWorldData worldData = ExtendedWorldData.get();
/* 39 */             Crew crew = worldData.getCrewWithMember(serverPlayerEntity.func_110124_au());
/* 40 */             if (crew == null)
/*    */               return; 
/* 44 */             Collection<RegistryObject<JollyRogerElement>> allElements = ModJollyRogers.JOLLY_ROGER_ELEMENTS.getEntries();
/* 45 */             LinkedHashSet<JollyRogerElement> elements = (LinkedHashSet<JollyRogerElement>)allElements.stream().filter(reg -> (reg != null && reg.isPresent() && ((JollyRogerElement)reg.get()).canUse(player, crew))).map(reg -> reg.get()).collect(Collectors.toCollection(LinkedHashSet::new));
/* 47 */             WyNetwork.sendTo(new SOpenJollyRogerCreatorScreenPacket(false, crew, elements), (PlayerEntity)serverPlayerEntity);
/*    */           }); 
/* 51 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */