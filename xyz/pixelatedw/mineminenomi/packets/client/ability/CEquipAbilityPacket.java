/*     */ package xyz.pixelatedw.mineminenomi.packets.client.ability;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.ServerPlayerEntity;
/*     */ import net.minecraft.network.PacketBuffer;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import net.minecraftforge.fml.network.NetworkDirection;
/*     */ import net.minecraftforge.fml.network.NetworkEvent;
/*     */ import xyz.pixelatedw.mineminenomi.api.ModRegistries;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ChargeComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.CooldownComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.DisableComponent;
/*     */ import xyz.pixelatedw.mineminenomi.config.CommonConfig;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.ability.SEquipAbilityPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ 
/*     */ public class CEquipAbilityPacket {
/*     */   private int slot;
/*     */   
/*     */   private ResourceLocation abilityId;
/*     */   
/*     */   public CEquipAbilityPacket() {}
/*     */   
/*     */   public CEquipAbilityPacket(int id, AbilityCore core) {
/*  29 */     this.slot = id;
/*  30 */     this.abilityId = core.getRegistryName();
/*     */   }
/*     */   
/*     */   public void encode(PacketBuffer buffer) {
/*  35 */     buffer.writeInt(this.slot);
/*  36 */     buffer.func_192572_a(this.abilityId);
/*     */   }
/*     */   
/*     */   public static CEquipAbilityPacket decode(PacketBuffer buffer) {
/*  41 */     CEquipAbilityPacket msg = new CEquipAbilityPacket();
/*  42 */     msg.slot = buffer.readInt();
/*  43 */     msg.abilityId = buffer.func_192575_l();
/*  44 */     return msg;
/*     */   }
/*     */   
/*     */   public static void handle(CEquipAbilityPacket message, Supplier<NetworkEvent.Context> ctx) {
/*  48 */     if (ctx.get().getDirection() == NetworkDirection.PLAY_TO_SERVER)
/*  49 */       ctx.get().enqueueWork(() -> {
/*     */             try {
/*  51 */               ServerPlayerEntity serverPlayerEntity = ctx.get().getSender();
/*  53 */               if (serverPlayerEntity == null)
/*     */                 return; 
/*  57 */               int maxBars = CommonConfig.INSTANCE.getAbilityBars() * 8;
/*  58 */               if (message.slot > maxBars)
/*     */                 return; 
/*  62 */               IAbilityData abilityDataProps = AbilityDataCapability.get((LivingEntity)serverPlayerEntity);
/*  64 */               Ability oldAbility = abilityDataProps.<Ability>getEquippedAbility(message.slot);
/*  66 */               if (oldAbility != null) {
/*  67 */                 if (oldAbility.hasComponent(ModAbilityKeys.COOLDOWN) && oldAbility.<CooldownComponent>getComponent(ModAbilityKeys.COOLDOWN).get().isOnCooldown())
/*     */                   return; 
/*  69 */                 if (oldAbility.hasComponent(ModAbilityKeys.DISABLE) && oldAbility.<DisableComponent>getComponent(ModAbilityKeys.DISABLE).get().isDisabled())
/*     */                   return; 
/*  71 */                 if (oldAbility.hasComponent(ModAbilityKeys.CONTINUOUS) && oldAbility.<ContinuousComponent>getComponent(ModAbilityKeys.CONTINUOUS).get().isContinuous())
/*     */                   return; 
/*  73 */                 if (oldAbility.hasComponent(ModAbilityKeys.CHARGE) && oldAbility.<ChargeComponent>getComponent(ModAbilityKeys.CHARGE).get().isCharging())
/*     */                   return; 
/*     */               } 
/*  78 */               AbilityCore<IAbility> core = (AbilityCore)ModRegistries.ABILITIES.getValue(message.abilityId);
/*  80 */               if (core == null)
/*     */                 return; 
/*  84 */               if (!abilityDataProps.hasUnlockedAbility(core))
/*     */                 return; 
/*  89 */               IAbility ability = core.createAbility();
/*  91 */               abilityDataProps.setEquippedAbility(message.slot, ability);
/*  93 */               WyNetwork.sendToAllTrackingAndSelf(new SEquipAbilityPacket(serverPlayerEntity.func_145782_y(), message.slot, core), (Entity)serverPlayerEntity);
/*  95 */             } catch (Exception e) {
/*  96 */               e.printStackTrace();
/*     */               return;
/*     */             } 
/*     */           }); 
/* 101 */     ctx.get().setPacketHandled(true);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */