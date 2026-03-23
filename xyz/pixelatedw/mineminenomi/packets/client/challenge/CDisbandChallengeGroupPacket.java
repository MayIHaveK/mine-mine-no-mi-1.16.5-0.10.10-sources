/*    */ package xyz.pixelatedw.mineminenomi.packets.client.challenge;
/*    */ 
/*    */ import com.google.common.collect.UnmodifiableIterator;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.text.ITextComponent;
/*    */ import net.minecraft.util.text.TranslationTextComponent;
/*    */ import net.minecraft.world.server.ServerWorld;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.ChallengesDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.IChallengesData;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*    */ 
/*    */ public class CDisbandChallengeGroupPacket {
/*    */   public void encode(PacketBuffer buffer) {}
/*    */   
/*    */   public static CDisbandChallengeGroupPacket decode(PacketBuffer buffer) {
/* 26 */     CDisbandChallengeGroupPacket msg = new CDisbandChallengeGroupPacket();
/* 27 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CDisbandChallengeGroupPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 31 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 32 */       ctx.get().enqueueWork(() -> {
/* 33 */             if (!CommonConfig.INSTANCE.isChallengesEnabled())
/*    */               return; 
/* 37 */             ServerPlayerEntity sender = ctx.get().getSender();
/* 38 */             ServerWorld world = (ServerWorld)sender.field_70170_p;
/* 39 */             IChallengesData props = ChallengesDataCapability.get((PlayerEntity)sender);
/* 41 */             if (props.getGroupMembersIds().isEmpty())
/*    */               return; 
/* 45 */             if (props.isInGroup())
/*    */               return; 
/* 49 */             TranslationTextComponent disbandMessage = new TranslationTextComponent(ModI18n.CHALLENGE_MESSAGE_GROUP_DISBAND, new Object[] { sender.func_146103_bH().getName() });
/* 50 */             sender.func_145747_a((ITextComponent)disbandMessage, Util.field_240973_b_);
/* 52 */             props.setInGroup(null);
/* 53 */             for (UnmodifiableIterator<UUID> unmodifiableIterator = props.getGroupMembersIds().iterator(); unmodifiableIterator.hasNext(); ) {
/* 53 */               UUID id = unmodifiableIterator.next();
/* 54 */               PlayerEntity member = world.func_217371_b(id);
/* 55 */               if (member == null)
/*    */                 continue; 
/* 58 */               member.func_145747_a((ITextComponent)disbandMessage, Util.field_240973_b_);
/* 59 */               ChallengesDataCapability.get(member).setInGroup(null);
/* 60 */               props.removeGroupMember(id);
/*    */             } 
/*    */           }); 
/* 64 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */