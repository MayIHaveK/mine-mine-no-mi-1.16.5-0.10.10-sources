/*     */ package xyz.pixelatedw.mineminenomi.packets.client.trade;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.PacketBuffer;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraftforge.fml.network.NetworkDirection;
/*     */ import net.minecraftforge.fml.network.NetworkEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.enums.StatChangeSource;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.CurrencyHelper;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.SkypieanTraderEntity;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncEntityStatsPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class CSellToTraderPacket {
/*     */   private int traderId;
/*     */   
/*     */   private int amount;
/*     */   
/*     */   public CSellToTraderPacket() {}
/*     */   
/*     */   public CSellToTraderPacket(int traderId, int amount) {
/*  32 */     this.traderId = traderId;
/*  33 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public void encode(PacketBuffer buffer) {
/*  38 */     buffer.writeInt(this.traderId);
/*  39 */     buffer.writeInt(this.amount);
/*     */   }
/*     */   
/*     */   public static CSellToTraderPacket decode(PacketBuffer buffer) {
/*  44 */     CSellToTraderPacket msg = new CSellToTraderPacket();
/*  45 */     msg.traderId = buffer.readInt();
/*  46 */     msg.amount = buffer.readInt();
/*  47 */     return msg;
/*     */   }
/*     */   
/*     */   public static void handle(CSellToTraderPacket message, Supplier<NetworkEvent.Context> ctx) {
/*  52 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/*  54 */       ctx.get().enqueueWork(() -> {
/*  56 */             ServerPlayerEntity player = ctx.get().getSender();
/*  57 */             Entity target = player.field_70170_p.func_73045_a(message.traderId);
/*  59 */             if (player.func_70068_e(target) > 25.0D)
/*     */               return; 
/*  62 */             if (target != null && target instanceof SkypieanTraderEntity) {
/*  64 */               SkypieanTraderEntity trader = (SkypieanTraderEntity)target;
/*  65 */               IEntityStats entityData = EntityStatsCapability.get((LivingEntity)player);
/*  67 */               int dirtBlocksAvailable = 0;
/*  68 */               List<ItemStack> markedStacks = new ArrayList<>();
/*  69 */               for (int i = 0; i < player.field_71071_by.func_70302_i_(); i++) {
/*  71 */                 ItemStack stack = player.field_71071_by.func_70301_a(i);
/*  72 */                 if (stack != null && !stack.func_190926_b() && stack.func_77973_b() == Blocks.field_150346_d.func_199767_j()) {
/*  74 */                   dirtBlocksAvailable += stack.func_190916_E();
/*  75 */                   if (!markedStacks.contains(stack))
/*  76 */                     markedStacks.add(stack); 
/*     */                 } 
/*     */               } 
/*  79 */               dirtBlocksAvailable = MathHelper.func_76125_a(dirtBlocksAvailable, 0, message.amount);
/*  81 */               if (dirtBlocksAvailable >= message.amount) {
/*  83 */                 int markedBlocks = dirtBlocksAvailable;
/*  84 */                 for (ItemStack stack : markedStacks) {
/*  86 */                   if (markedBlocks <= 0)
/*     */                     break; 
/*  89 */                   int stackSize = stack.func_190916_E();
/*  90 */                   if (markedBlocks - stackSize >= 0) {
/*  92 */                     markedBlocks -= stackSize;
/*  93 */                     stack.func_190918_g(stackSize);
/*     */                     continue;
/*     */                   } 
/*  97 */                   int blocksNeeded = markedBlocks;
/*  98 */                   markedBlocks -= blocksNeeded;
/*  99 */                   stack.func_190918_g(blocksNeeded);
/*     */                 } 
/* 103 */                 trader.removeTradesLeft(message.amount);
/* 104 */                 long value = CurrencyHelper.getExtolFromBelly((long)dirtBlocksAvailable);
/* 105 */                 entityData.alterExtol(value, StatChangeSource.NATURAL);
/* 106 */                 WyNetwork.sendTo(new SSyncEntityStatsPacket(player.func_145782_y(), entityData), (PlayerEntity)player);
/*     */               } 
/*     */             } 
/*     */           }); 
/* 111 */     ctx.get().setPacketHandled(true);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */