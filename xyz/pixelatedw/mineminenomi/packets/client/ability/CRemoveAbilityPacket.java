/*    */ package xyz.pixelatedw.mineminenomi.packets.client.ability;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ChargeComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.DisableComponent;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*    */ import xyz.pixelatedw.mineminenomi.packets.server.ability.SUpdateEquippedAbilityPacket;
/*    */ import xyz.pixelatedw.mineminenomi.packets.server.ability.SUpdateEquippedAbilityPacket2;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*    */ 
/*    */ public class CRemoveAbilityPacket {
/*    */   private int slot;
/*    */   
/*    */   public CRemoveAbilityPacket() {}
/*    */   
/*    */   public CRemoveAbilityPacket(int id) {
/* 25 */     this.slot = id;
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 30 */     buffer.writeInt(this.slot);
/*    */   }
/*    */   
/*    */   public static CRemoveAbilityPacket decode(PacketBuffer buffer) {
/* 35 */     CRemoveAbilityPacket msg = new CRemoveAbilityPacket();
/* 36 */     msg.slot = buffer.readInt();
/* 37 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CRemoveAbilityPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 41 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 42 */       ctx.get().enqueueWork(() -> {
/* 43 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 45 */             IAbilityData abilityDataProps = AbilityDataCapability.get((LivingEntity)serverPlayerEntity);
/* 47 */             Ability ability = abilityDataProps.<Ability>getEquippedAbility(message.slot);
/* 49 */             if (ability == null)
/*    */               return; 
/* 53 */             if (ability.hasComponent(ModAbilityKeys.COOLDOWN) && ability.<CooldownComponent>getComponent(ModAbilityKeys.COOLDOWN).get().isOnCooldown())
/*    */               return; 
/* 55 */             if (ability.hasComponent(ModAbilityKeys.DISABLE) && ability.<DisableComponent>getComponent(ModAbilityKeys.DISABLE).get().isDisabled())
/*    */               return; 
/* 57 */             if (ability.hasComponent(ModAbilityKeys.CONTINUOUS) && ability.<ContinuousComponent>getComponent(ModAbilityKeys.CONTINUOUS).get().isContinuous())
/*    */               return; 
/* 59 */             if (ability.hasComponent(ModAbilityKeys.CHARGE) && ability.<ChargeComponent>getComponent(ModAbilityKeys.CHARGE).get().isCharging())
/*    */               return; 
/* 63 */             abilityDataProps.setEquippedAbility(message.slot, null);
/* 65 */             if (abilityDataProps.getEquippedAbilitySlot(ability) >= 0)
/* 66 */               if (ability.isNew) {
/* 67 */                 WyNetwork.sendToAllTrackingAndSelf(new SUpdateEquippedAbilityPacket2((LivingEntity)serverPlayerEntity, ability), (Entity)serverPlayerEntity);
/*    */               } else {
/* 69 */                 WyNetwork.sendToAllTrackingAndSelf(new SUpdateEquippedAbilityPacket((LivingEntity)serverPlayerEntity, ability), (Entity)serverPlayerEntity);
/*    */               }  
/*    */           }); 
/* 74 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */