/*    */ package xyz.pixelatedw.mineminenomi.packets.client.ability.components;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.network.PacketBuffer;
/*    */ import net.minecraftforge.fml.network.NetworkDirection;
/*    */ import net.minecraftforge.fml.network.NetworkEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.SwingTriggerComponent;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*    */ 
/*    */ public class CSwingTriggerPacket {
/*    */   private int slot;
/*    */   
/*    */   public CSwingTriggerPacket() {}
/*    */   
/*    */   public CSwingTriggerPacket(LivingEntity entity, IAbility ability) {
/* 23 */     this.slot = AbilityDataCapability.get(entity).getEquippedAbilitySlot(ability);
/*    */   }
/*    */   
/*    */   public void encode(PacketBuffer buffer) {
/* 27 */     buffer.writeInt(this.slot);
/*    */   }
/*    */   
/*    */   public static CSwingTriggerPacket decode(PacketBuffer buffer) {
/* 31 */     CSwingTriggerPacket msg = new CSwingTriggerPacket();
/* 32 */     msg.slot = buffer.readInt();
/* 33 */     return msg;
/*    */   }
/*    */   
/*    */   public static void handle(CSwingTriggerPacket message, Supplier<NetworkEvent.Context> ctx) {
/* 37 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/* 38 */       ctx.get().enqueueWork(() -> {
/* 39 */             ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/* 40 */             IAbilityData abilityProps = AbilityDataCapability.get((LivingEntity)serverPlayerEntity);
/* 42 */             Ability abl = abilityProps.<Ability>getEquippedAbility(message.slot);
/* 43 */             if (abl == null || serverPlayerEntity.func_175149_v())
/*    */               return; 
/* 47 */             abl.<SwingTriggerComponent>getComponent(ModAbilityKeys.SWING_TRIGGER).ifPresent(component -> 
/* 48 */                 component.swing((LivingEntity)player));
/*    */           }); 
/* 53 */     ctx.get().setPacketHandled(true);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */