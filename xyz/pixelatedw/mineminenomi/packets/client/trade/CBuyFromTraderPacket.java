/*     */ package xyz.pixelatedw.mineminenomi.packets.client.trade;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.PacketBuffer;
/*     */ import net.minecraft.util.IItemProvider;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraftforge.fml.network.NetworkDirection;
/*     */ import net.minecraftforge.fml.network.NetworkEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.TradeEntry;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.TraderEntity;
/*     */ import xyz.pixelatedw.mineminenomi.api.enums.Currency;
/*     */ import xyz.pixelatedw.mineminenomi.api.enums.StatChangeSource;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncEntityStatsPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class CBuyFromTraderPacket {
/*     */   private int traderId;
/*     */   
/*     */   private ItemStack stack;
/*     */   
/*     */   private int amount;
/*     */   
/*     */   public CBuyFromTraderPacket() {}
/*     */   
/*     */   public CBuyFromTraderPacket(int traderId, ItemStack stack, int amount) {
/*  31 */     this.traderId = traderId;
/*  32 */     this.stack = stack;
/*  33 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public void encode(PacketBuffer buffer) {
/*  38 */     buffer.writeInt(this.traderId);
/*  39 */     buffer.writeItemStack(this.stack, true);
/*  40 */     buffer.writeInt(this.amount);
/*     */   }
/*     */   
/*     */   public static CBuyFromTraderPacket decode(PacketBuffer buffer) {
/*  45 */     CBuyFromTraderPacket msg = new CBuyFromTraderPacket();
/*  46 */     msg.traderId = buffer.readInt();
/*  47 */     msg.stack = buffer.func_150791_c();
/*  48 */     msg.amount = buffer.readInt();
/*  49 */     return msg;
/*     */   }
/*     */   
/*     */   public static void handle(CBuyFromTraderPacket message, Supplier<NetworkEvent.Context> ctx) {
/*  54 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/*  56 */       ctx.get().enqueueWork(() -> {
/*  58 */             ServerPlayerEntity player = ctx.get().getSender();
/*  59 */             TraderEntity trader = (player.field_70170_p.func_73045_a(message.traderId) instanceof TraderEntity) ? (TraderEntity)player.field_70170_p.func_73045_a(message.traderId) : null;
/*  61 */             if (trader == null)
/*     */               return; 
/*  64 */             if (player.func_70068_e((Entity)trader) > 25.0D || message.amount <= 0)
/*     */               return; 
/*  67 */             ItemStack stack = message.stack;
/*  70 */             if (stack == null || stack.func_190926_b())
/*     */               return; 
/*  74 */             Optional<TradeEntry> optional = trader.getTradingItems().stream().filter(entry -> entry.getItemStack().func_77973_b().equals(stack.func_77973_b())).findFirst();
/*  75 */             if (!optional.isPresent())
/*     */               return; 
/*  78 */             TradeEntry tradeEntry = optional.get();
/*  81 */             long emptySlots = player.field_71071_by.field_70462_a.stream().filter(slot -> slot.func_190926_b()).count();
/*  82 */             if (emptySlots < (long)MathHelper.func_76123_f((float)(message.amount / 64)))
/*     */               return; 
/*  86 */             if (message.amount > tradeEntry.getCount() && !tradeEntry.hasInfiniteStock())
/*     */               return; 
/*  89 */             IEntityStats props = EntityStatsCapability.get((LivingEntity)player);
/*  91 */             int totalPrice = tradeEntry.getPrice() * message.amount;
/*  92 */             long currency = (trader.getCurrency() == Currency.BELLY) ? props.getBelly() : props.getExtol();
/*  95 */             if (currency < (long)totalPrice)
/*     */               return; 
/*  98 */             ItemStack boughtStack = new ItemStack((IItemProvider)tradeEntry.getItemStack().func_77973_b());
/*  99 */             boughtStack.func_190920_e(message.amount);
/* 100 */             if (tradeEntry.getItemStack().func_196082_o().func_74767_n("isClone"))
/* 101 */               boughtStack.func_196082_o().func_74757_a("isClone", true); 
/* 104 */             if (!tradeEntry.hasInfiniteStock()) {
/* 106 */               int count = tradeEntry.getCount() - message.amount;
/* 108 */               if (count <= 0) {
/* 109 */                 trader.getTradingItems().remove(tradeEntry);
/*     */               } else {
/* 111 */                 tradeEntry.setCount(count);
/*     */               } 
/*     */             } 
/* 115 */             player.field_71071_by.func_70441_a(boughtStack);
/* 116 */             if (trader.getCurrency() == Currency.BELLY) {
/* 117 */               props.alterBelly((long)-totalPrice, StatChangeSource.NATURAL);
/* 118 */             } else if (trader.getCurrency() == Currency.EXTOL) {
/* 119 */               props.alterExtol((long)-totalPrice, StatChangeSource.NATURAL);
/*     */             } 
/* 120 */             WyNetwork.sendTo(new SSyncEntityStatsPacket(player.func_145782_y(), props), (PlayerEntity)player);
/* 123 */             trader.setTradingItems(trader.getTradingItems());
/*     */           }); 
/* 126 */     ctx.get().setPacketHandled(true);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */