/*    */ package xyz.pixelatedw.mineminenomi.packets.client.ability.components;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityUseResult;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AltModeComponent;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*    */ 
/*    */ public class CChangeAbilityAltModePacket {
/*    */   private int slot;
/*    */   
/*    */   public CChangeAbilityAltModePacket() {}
/*    */   
/*    */   public CChangeAbilityAltModePacket(int slot) {
/* 22 */     this.slot = slot;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 26 */     buffer.writeInt(this.slot);
/*    */   }
/*    */   
/*    */   public static CChangeAbilityAltModePacket decode(PacketBuffer buffer) {
/* 30 */     CChangeAbilityAltModePacket msg = new CChangeAbilityAltModePacket();
/* 32 */     msg.slot = buffer.readInt();
/* 34 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CChangeAbilityAltModePacket message, Supplier<NetworkEvent.Context> ctx) {
/* 38 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 39 */       ctx.get().enqueueWork(() -> {
/* 40 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 42 */             IAbilityData abilityProps = AbilityDataCapability.get((LivingEntity)serverPlayerEntity);
/* 44 */             Ability abl = abilityProps.<Ability>getEquippedAbility(message.slot);
/* 46 */             if (abl == null || serverPlayerEntity.func_175149_v())
/*    */               return; 
/* 50 */             AbilityUseResult result = abl.canUse((PlayerEntity)serverPlayerEntity);
/* 52 */             if (result.isFail()) {
/* 53 */               if (result.getMessage() != null)
/* 54 */                 serverPlayerEntity.func_145747_a(result.getMessage(), Util.field_240973_b_); 
/*    */               return;
/*    */             } 
/* 60 */             abl.<AltModeComponent<?>>getComponent(ModAbilityKeys.ALT_MODE).ifPresent(component -> {
/* 61 */                   if (component.isDisabled() || component.isAutomatic())
/*    */                     return; 
/* 65 */                   component.setNextInCycle((LivingEntity)player);
/*    */                 });
/*    */           }); 
/* 70 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */