/*     */ package xyz.pixelatedw.mineminenomi.packets.client;
/*     */ 
/*     */ import java.util.Random;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.PacketBuffer;
/*     */ import net.minecraftforge.common.MinecraftForge;
/*     */ import net.minecraftforge.eventbus.api.Event;
/*     */ import net.minecraftforge.fml.network.NetworkDirection;
/*     */ import net.minecraftforge.fml.network.NetworkEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.charactercreator.CharacterCreatorEntry;
/*     */ import xyz.pixelatedw.mineminenomi.api.charactercreator.FactionId;
/*     */ import xyz.pixelatedw.mineminenomi.api.charactercreator.RaceId;
/*     */ import xyz.pixelatedw.mineminenomi.api.charactercreator.StyleId;
/*     */ import xyz.pixelatedw.mineminenomi.api.events.SetPlayerDetailsEvent;
/*     */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAdvancements;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModItems;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncAbilityDataPacket;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncEntityStatsPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class CFinishCCPacket {
/*     */   private int factionId;
/*     */   
/*     */   private int raceId;
/*     */   
/*     */   private int styleId;
/*     */   
/*     */   private int minkRaceId;
/*     */   
/*     */   public CFinishCCPacket() {}
/*     */   
/*     */   public CFinishCCPacket(int factionId, int raceId, int styleId, int minkRaceId) {
/*  38 */     this.factionId = factionId;
/*  39 */     this.raceId = raceId;
/*  40 */     this.styleId = styleId;
/*  41 */     this.minkRaceId = minkRaceId;
/*     */   }
/*     */   
/*     */   public void encode(PacketBuffer buffer) {
/*  45 */     buffer.writeInt(this.factionId);
/*  46 */     buffer.writeInt(this.raceId);
/*  47 */     buffer.writeInt(this.styleId);
/*  48 */     buffer.writeInt(this.minkRaceId);
/*     */   }
/*     */   
/*     */   public static CFinishCCPacket decode(PacketBuffer buffer) {
/*  52 */     CFinishCCPacket msg = new CFinishCCPacket();
/*  53 */     msg.factionId = buffer.readInt();
/*  54 */     msg.raceId = buffer.readInt();
/*  55 */     msg.styleId = buffer.readInt();
/*  56 */     msg.minkRaceId = buffer.readInt();
/*  57 */     return msg;
/*     */   }
/*     */   
/*     */   public static void handle(CFinishCCPacket message, Supplier<NetworkEvent.Context> ctx) {
/*  61 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/*  62 */       ctx.get().enqueueWork(() -> {
/*     */             FactionId faction;
/*     */             RaceId race;
/*     */             StyleId style;
/*  63 */             ServerPlayerEntity player = ctx.get().getSender();
/*  64 */             IEntityStats entityProps = EntityStatsCapability.get((LivingEntity)player);
/*  65 */             IAbilityData abilityProps = AbilityDataCapability.get((LivingEntity)player);
/*  66 */             Random rand = new Random();
/*  68 */             boolean hasCharBook = (!player.func_184614_ca().func_190926_b() && 
/*  69 */               player.func_184614_ca().func_77973_b().equals(ModItems.CHARACTER_CREATOR.get()));
/*  70 */             boolean hasEmptyStats = (!entityProps.hasFaction() || 
/*  71 */               !entityProps.hasFightingStyle() || 
/*  72 */               !entityProps.hasRace());
/*  74 */             if (!hasCharBook && !hasEmptyStats)
/*     */               return; 
/*  77 */             message.factionId %= CharacterCreatorEntry.FACTION.getSize() + 1;
/*  78 */             message.raceId %= CharacterCreatorEntry.RACE.getSize() + 1;
/*  79 */             message.styleId %= CharacterCreatorEntry.STYLE.getSize() + 1;
/*  82 */             if (message.factionId == -1) {
/*  83 */               faction = (FactionId)CharacterCreatorEntry.FACTION.getInfo(rand.nextInt(CharacterCreatorEntry.FACTION.getSize()));
/*     */             } else {
/*  86 */               faction = (FactionId)CharacterCreatorEntry.FACTION.getInfo(message.factionId);
/*     */             } 
/*  88 */             entityProps.setFaction(faction.getRegistryName());
/*  90 */             ModAdvancements.SELECT_FACTION.trigger(player, faction.getRegistryName());
/*  93 */             if (message.raceId == -1 || CommonConfig.INSTANCE.getRaceRandomizer()) {
/*  94 */               race = (RaceId)CharacterCreatorEntry.RACE.getInfo(rand.nextInt(CharacterCreatorEntry.RACE.getSize()));
/*     */             } else {
/*  97 */               race = (RaceId)CharacterCreatorEntry.RACE.getInfo(message.raceId);
/*     */             } 
/*  99 */             entityProps.setRace(race.getRegistryName());
/* 100 */             if (!race.getSubRaces().isEmpty()) {
/*     */               String subRace;
/* 101 */               message.minkRaceId %= race.getSubRaces().size();
/* 104 */               if (CommonConfig.INSTANCE.getAllowMinkRaceSelect()) {
/* 105 */                 subRace = race.getSubRaces().get(message.minkRaceId);
/*     */               } else {
/* 107 */                 subRace = race.getSubRaces().get(rand.nextInt(race.getSubRaces().size()));
/*     */               } 
/* 109 */               entityProps.setSubRace(subRace);
/*     */             } 
/* 112 */             ModAdvancements.SELECT_RACE.trigger(player, race.getRegistryName());
/* 115 */             if (message.styleId == -1) {
/* 116 */               style = (StyleId)CharacterCreatorEntry.STYLE.getInfo(rand.nextInt(CharacterCreatorEntry.STYLE.getSize()));
/*     */             } else {
/* 119 */               style = (StyleId)CharacterCreatorEntry.STYLE.getInfo(message.styleId);
/*     */             } 
/* 121 */             entityProps.setFightingStyle(style.getRegistryName());
/* 123 */             ModAdvancements.SELECT_STYLE.trigger(player, style.getRegistryName());
/* 125 */             if (entityProps.isCyborg())
/* 126 */               entityProps.setCola(entityProps.getMaxCola()); 
/* 129 */             for (ItemStack is : (Iterable<ItemStack>)player.field_71071_by.field_70462_a) {
/* 130 */               if (is != null && is.func_77973_b() instanceof xyz.pixelatedw.mineminenomi.items.CharacterCreatorItem)
/* 131 */                 player.field_71071_by.func_184437_d(is); 
/*     */             } 
/* 133 */             SetPlayerDetailsEvent event = new SetPlayerDetailsEvent((PlayerEntity)player);
/* 134 */             MinecraftForge.EVENT_BUS.post((Event)event);
/* 136 */             WyNetwork.sendToAllTrackingAndSelf(new SSyncEntityStatsPacket(player.func_145782_y(), entityProps), (Entity)player);
/* 137 */             WyNetwork.sendTo(new SSyncAbilityDataPacket(player.func_145782_y(), abilityProps), (PlayerEntity)player);
/*     */           }); 
/* 141 */     ctx.get().setPacketHandled(true);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */