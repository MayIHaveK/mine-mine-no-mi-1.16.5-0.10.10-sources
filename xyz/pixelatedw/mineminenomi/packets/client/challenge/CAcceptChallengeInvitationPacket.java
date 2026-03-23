/*     */ package xyz.pixelatedw.mineminenomi.packets.client.challenge;
/*     */ 
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.network.PacketBuffer;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.text.ITextComponent;
/*     */ import net.minecraft.util.text.TranslationTextComponent;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.server.ServerWorld;
/*     */ import net.minecraftforge.fml.network.NetworkDirection;
/*     */ import net.minecraftforge.fml.network.NetworkEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.challenges.ChallengeInvitation;
/*     */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.ChallengesDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.challenges.IChallengesData;
/*     */ import xyz.pixelatedw.mineminenomi.data.world.ChallengesWorldData;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.challenge.SUpdateChallengeGroupPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class CAcceptChallengeInvitationPacket {
/*     */   private UUID id;
/*     */   
/*     */   private int groupSlot;
/*     */   
/*     */   public CAcceptChallengeInvitationPacket() {}
/*     */   
/*     */   public CAcceptChallengeInvitationPacket(ChallengeInvitation invite) {
/*  32 */     this.id = invite.getSenderId();
/*  33 */     this.groupSlot = invite.getGroupSlot();
/*     */   }
/*     */   
/*     */   public void encode(PacketBuffer buffer) {
/*  37 */     buffer.func_179252_a(this.id);
/*  38 */     buffer.writeInt(this.groupSlot);
/*     */   }
/*     */   
/*     */   public static CAcceptChallengeInvitationPacket decode(PacketBuffer buffer) {
/*  42 */     CAcceptChallengeInvitationPacket msg = new CAcceptChallengeInvitationPacket();
/*  43 */     msg.id = buffer.func_179253_g();
/*  44 */     msg.groupSlot = buffer.readInt();
/*  45 */     return msg;
/*     */   }
/*     */   
/*     */   public static void handle(CAcceptChallengeInvitationPacket message, Supplier<NetworkEvent.Context> ctx) {
/*  49 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/*  50 */       ctx.get().enqueueWork(() -> {
/*  51 */             if (!CommonConfig.INSTANCE.isChallengesEnabled())
/*     */               return; 
/*  55 */             ServerPlayerEntity sender = ctx.get().getSender();
/*  56 */             ServerWorld world = (ServerWorld)sender.field_70170_p;
/*  57 */             IChallengesData props = ChallengesDataCapability.get((PlayerEntity)sender);
/*  59 */             if (props.isInGroup())
/*     */               return; 
/*  63 */             if (WyHelper.isInCombat((LivingEntity)sender))
/*     */               return; 
/*  67 */             Optional<ChallengeInvitation> inviteOptional = props.getInvitationFrom(message.id);
/*  69 */             if (!inviteOptional.isPresent())
/*     */               return; 
/*  73 */             ChallengeInvitation invite = inviteOptional.get();
/*  74 */             PlayerEntity invitationSender = world.func_217371_b(invite.getSenderId());
/*  77 */             if (invitationSender == null || !invitationSender.func_70089_S())
/*     */               return; 
/*  82 */             if (invite.isExpired((World)world))
/*     */               return; 
/*  86 */             ChallengesWorldData worldData = ChallengesWorldData.get();
/*  89 */             if (worldData.getInProgressChallengeFor((LivingEntity)sender) != null)
/*     */               return; 
/*  93 */             IChallengesData senderChallengeProps = ChallengesDataCapability.get(invitationSender);
/*  95 */             TranslationTextComponent joinMessage = new TranslationTextComponent(ModI18n.CHALLENGE_MESSAGE_GROUP_JOIN, new Object[] { sender.func_146103_bH().getName() });
/*  96 */             invitationSender.func_145747_a((ITextComponent)joinMessage, Util.field_240973_b_);
/*  97 */             for (UnmodifiableIterator<UUID> unmodifiableIterator = senderChallengeProps.getGroupMembersIds().iterator(); unmodifiableIterator.hasNext(); ) {
/*  97 */               UUID memberId = unmodifiableIterator.next();
/*  98 */               PlayerEntity member = world.func_217371_b(memberId);
/*  99 */               member.func_145747_a((ITextComponent)joinMessage, Util.field_240973_b_);
/*     */             } 
/* 102 */             senderChallengeProps.addGroupMember((PlayerEntity)sender);
/* 103 */             props.setInGroup(invitationSender.func_110124_au());
/* 107 */             props.removeInvitationFrom(invitationSender);
/* 108 */             WyNetwork.sendTo(new SUpdateChallengeGroupPacket(sender.func_110124_au(), message.groupSlot), invitationSender);
/*     */           }); 
/* 111 */     ctx.get().setPacketHandled(true);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */