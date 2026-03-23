/*     */ package xyz.pixelatedw.mineminenomi.packets.client.quest;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.nbt.CompoundNBT;
/*     */ import net.minecraft.nbt.INBT;
/*     */ import net.minecraft.network.PacketBuffer;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import net.minecraft.world.IWorld;
/*     */ import net.minecraftforge.fml.common.registry.GameRegistry;
/*     */ import net.minecraftforge.fml.network.NetworkDirection;
/*     */ import net.minecraftforge.fml.network.NetworkEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ITrainer;
/*     */ import xyz.pixelatedw.mineminenomi.api.quests.Quest;
/*     */ import xyz.pixelatedw.mineminenomi.api.quests.QuestId;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.quests.IQuestData;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.quests.QuestDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncAbilityDataPacket;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncQuestDataPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class CUpdateQuestStatePacket {
/*     */   private INBT data;
/*     */   
/*     */   private ResourceLocation questId;
/*     */   
/*     */   public CUpdateQuestStatePacket() {}
/*     */   
/*     */   public CUpdateQuestStatePacket(QuestId quest) {
/*  36 */     this.questId = quest.getRegistryName();
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public CUpdateQuestStatePacket(IQuestData props) {
/*  42 */     this.data = new CompoundNBT();
/*  43 */     this.data = QuestDataCapability.INSTANCE.getStorage().writeNBT(QuestDataCapability.INSTANCE, props, null);
/*     */   }
/*     */   
/*     */   public void encode(PacketBuffer buffer) {
/*  48 */     buffer.func_192572_a(this.questId);
/*     */   }
/*     */   
/*     */   public static CUpdateQuestStatePacket decode(PacketBuffer buffer) {
/*  53 */     CUpdateQuestStatePacket msg = new CUpdateQuestStatePacket();
/*  54 */     msg.questId = buffer.func_192575_l();
/*  55 */     return msg;
/*     */   }
/*     */   
/*     */   public static void handle(CUpdateQuestStatePacket message, Supplier<NetworkEvent.Context> ctx) {
/*  60 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/*  62 */       ctx.get().enqueueWork(() -> {
/*  64 */             if (message.questId == null)
/*     */               return; 
/*  67 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/*  69 */             Optional<ITrainer> trainer = WyHelper.getNearbyLiving(serverPlayerEntity.func_213303_ch(), (IWorld)((PlayerEntity)serverPlayerEntity).field_70170_p, 10.0D, null).stream().filter(ITrainer.class::isInstance).map(ITrainer.class::cast).findFirst();
/*  70 */             if (!trainer.isPresent())
/*     */               return; 
/*  73 */             IQuestData props = QuestDataCapability.get((PlayerEntity)serverPlayerEntity);
/*  74 */             QuestId<T> questId = (QuestId)GameRegistry.findRegistry(QuestId.class).getValue(message.questId);
/*  76 */             if (questId == null || questId.isLocked(props))
/*     */               return; 
/*  80 */             if (!trainer.get().getAvailableQuests((PlayerEntity)serverPlayerEntity).stream().anyMatch(q -> q.equals(questId)))
/*     */               return; 
/*  83 */             boolean updateClient = false;
/*  86 */             if (props.hasInProgressQuest(questId) && props.<boolean>getInProgressQuest(questId).isComplete() && props.<boolean>getInProgressQuest(questId).triggerCompleteEvent((PlayerEntity)serverPlayerEntity)) {
/*  88 */               props.addFinishedQuest(questId);
/*  89 */               props.removeInProgressQuest(questId);
/*  90 */               updateClient = true;
/*  92 */             } else if (!props.hasInProgressQuest(questId)) {
/*  94 */               Quest quest = (Quest)questId.createQuest();
/*  95 */               if (quest.triggerStartEvent((PlayerEntity)serverPlayerEntity)) {
/*  97 */                 props.addInProgressQuest(quest);
/*  98 */                 updateClient = true;
/*     */               } 
/*     */             } 
/* 102 */             if (updateClient) {
/* 104 */               WyNetwork.sendTo(new SSyncQuestDataPacket(serverPlayerEntity.func_145782_y(), props), (PlayerEntity)serverPlayerEntity);
/* 105 */               WyNetwork.sendTo(new SSyncAbilityDataPacket(serverPlayerEntity.func_145782_y(), AbilityDataCapability.get((LivingEntity)serverPlayerEntity)), (PlayerEntity)serverPlayerEntity);
/*     */             } 
/*     */           }); 
/* 109 */     ctx.get().setPacketHandled(true);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */