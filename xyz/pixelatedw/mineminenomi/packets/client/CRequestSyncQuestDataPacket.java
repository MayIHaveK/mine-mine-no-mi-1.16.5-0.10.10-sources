/*     */ package xyz.pixelatedw.mineminenomi.packets.client;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.inventory.EquipmentSlotType;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.PacketBuffer;
/*     */ import net.minecraftforge.fml.network.NetworkDirection;
/*     */ import net.minecraftforge.fml.network.NetworkEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.quests.Quest;
/*     */ import xyz.pixelatedw.mineminenomi.api.quests.objectives.IEquipItemObjective;
/*     */ import xyz.pixelatedw.mineminenomi.api.quests.objectives.IObtainItemObjective;
/*     */ import xyz.pixelatedw.mineminenomi.api.quests.objectives.Objective;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.quests.IQuestData;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.quests.QuestDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncQuestDataPacket;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.ui.SOpenQuestTrackerScreenPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class CRequestSyncQuestDataPacket {
/*     */   private boolean openScreen;
/*     */   
/*     */   public CRequestSyncQuestDataPacket() {}
/*     */   
/*     */   public CRequestSyncQuestDataPacket(boolean openScreen) {
/*  31 */     this.openScreen = openScreen;
/*     */   }
/*     */   
/*     */   public void encode(PacketBuffer buffer) {
/*  36 */     buffer.writeBoolean(this.openScreen);
/*     */   }
/*     */   
/*     */   public static CRequestSyncQuestDataPacket decode(PacketBuffer buffer) {
/*  41 */     CRequestSyncQuestDataPacket msg = new CRequestSyncQuestDataPacket();
/*  42 */     msg.openScreen = buffer.readBoolean();
/*  43 */     return msg;
/*     */   }
/*     */   
/*     */   public static void handle(CRequestSyncQuestDataPacket message, Supplier<NetworkEvent.Context> ctx) {
/*  48 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/*  50 */       ctx.get().enqueueWork(() -> {
/*  52 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/*  53 */             IQuestData props = QuestDataCapability.get((PlayerEntity)serverPlayerEntity);
/*  55 */             for (Quest qst : props.getInProgressQuests()) {
/*  57 */               if (qst != null)
/*  59 */                 for (Objective obj : qst.getObjectives()) {
/*  61 */                   if (obj instanceof xyz.pixelatedw.mineminenomi.api.quests.objectives.IReachDorikiObjective)
/*  63 */                     obj.setProgress((PlayerEntity)serverPlayerEntity, EntityStatsCapability.get((LivingEntity)serverPlayerEntity).getDoriki(), false); 
/*  66 */                   if (obj instanceof IEquipItemObjective)
/*  68 */                     for (EquipmentSlotType slot : EquipmentSlotType.values()) {
/*  70 */                       boolean slotCheck = ((IEquipItemObjective)obj).checkSlot(slot);
/*  71 */                       if (slotCheck) {
/*  73 */                         boolean itemCheck = ((IEquipItemObjective)obj).checkEquippedItem((PlayerEntity)serverPlayerEntity, serverPlayerEntity.func_184582_a(slot));
/*  74 */                         if (itemCheck) {
/*  76 */                           obj.alterProgress((PlayerEntity)serverPlayerEntity, 1.0D);
/*     */                         } else {
/*  80 */                           obj.alterProgress((PlayerEntity)serverPlayerEntity, -1.0D);
/*     */                         } 
/*     */                       } 
/*     */                     }  
/*  85 */                   if (obj instanceof IObtainItemObjective) {
/*  87 */                     ArrayList<ItemStack> slots = new ArrayList<>();
/*  88 */                     slots.addAll((Collection<? extends ItemStack>)((PlayerEntity)serverPlayerEntity).field_71071_by.field_70462_a);
/*  89 */                     slots.addAll((Collection<? extends ItemStack>)((PlayerEntity)serverPlayerEntity).field_71071_by.field_184439_c);
/*  90 */                     int items = ((IObtainItemObjective)obj).checkItems(slots);
/*  91 */                     if (items > 0)
/*  93 */                       obj.setProgress((PlayerEntity)serverPlayerEntity, (double)items, false); 
/*     */                   } 
/*     */                 }  
/*     */             } 
/*  99 */             WyNetwork.sendTo(new SSyncQuestDataPacket(serverPlayerEntity.func_145782_y(), props), (PlayerEntity)serverPlayerEntity);
/* 101 */             if (message.openScreen) {
/* 102 */               if (props.countInProgressQuests() <= 0)
/*     */                 return; 
/* 106 */               WyNetwork.sendTo(new SOpenQuestTrackerScreenPacket(), (PlayerEntity)serverPlayerEntity);
/*     */             } 
/*     */           }); 
/* 110 */     ctx.get().setPacketHandled(true);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */