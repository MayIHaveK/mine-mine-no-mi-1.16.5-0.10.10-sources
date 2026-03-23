/*    */ package xyz.pixelatedw.mineminenomi.packets.client.ui;
/*    */ 
/*    */ import com.google.common.collect.UnmodifiableIterator;
/*    */ import java.util.List;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Supplier;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.TargetHelper;
/*    */ import xyz.pixelatedw.mineminenomi.api.util.TargetsPredicate;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.ChallengesDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.IChallengesData;
/*    */ import xyz.pixelatedw.mineminenomi.packets.server.ui.SOpenChallengeGroupSelectorPacket;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*    */ 
/*    */ public class CScreenEventPacket {
/* 21 */   private static final TargetsPredicate TARGET_PICKER = new TargetsPredicate().testFriendlyFaction();
/*    */   
/*    */   private int eventId;
/*    */   
/*    */   public CScreenEventPacket(int eventId) {
/* 26 */     this.eventId = eventId;
/*    */   }
/*    */   
/*    */   public CScreenEventPacket() {}
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 33 */     buffer.writeInt(this.eventId);
/*    */   }
/*    */   
/*    */   public static CScreenEventPacket decode(PacketBuffer buffer) {
/* 37 */     CScreenEventPacket msg = new CScreenEventPacket();
/* 38 */     msg.eventId = buffer.readInt();
/* 39 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CScreenEventPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 43 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 44 */       ctx.get().enqueueWork(() -> {
/*    */             IChallengesData props;
/*    */             List<LivingEntity> nearbyGroupMembers;
/*    */             List<Integer> ids;
/* 45 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 47 */             switch (message.eventId) {
/*    */               case 100:
/*    */               case 101:
/*    */               case 102:
/* 51 */                 props = ChallengesDataCapability.get((PlayerEntity)serverPlayerEntity);
/* 52 */                 nearbyGroupMembers = TargetHelper.getEntitiesInArea((LivingEntity)serverPlayerEntity, 20.0D, 20.0D, 20.0D, TARGET_PICKER, new Class<?>[] { LivingEntity.class });
/* 54 */                 nearbyGroupMembers.removeIf(entity -> !(entity instanceof PlayerEntity));
/* 55 */                 nearbyGroupMembers.removeIf(entity -> {
/* 56 */                       for (UnmodifiableIterator<UUID> unmodifiableIterator = props.getGroupMembersIds().iterator(); unmodifiableIterator.hasNext(); ) {
/* 56 */                         UUID targetId = unmodifiableIterator.next();
/* 57 */                         if (targetId != null && targetId.equals(entity.func_110124_au()))
/* 58 */                           return true; 
/*    */                       } 
/* 61 */                       return false;
/*    */                     });
/* 63 */                 ids = (List<Integer>)nearbyGroupMembers.stream().map(e -> e.func_145782_y()).collect(Collectors.toList());
/* 65 */                 WyNetwork.sendTo(new SOpenChallengeGroupSelectorPacket(message.eventId, ids), (PlayerEntity)serverPlayerEntity);
/*    */                 break;
/*    */             } 
/*    */           }); 
/* 73 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */