/*     */ package xyz.pixelatedw.mineminenomi.api.abilities.components;
/*     */ 
/*     */ import com.mojang.blaze3d.matrix.MatrixStack;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import javax.annotation.Nullable;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.attributes.Attribute;
/*     */ import net.minecraft.entity.ai.attributes.ModifiableAttributeInstance;
/*     */ import net.minecraft.nbt.CompoundNBT;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.text.ITextComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityPool2;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityStat;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.RendererHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.math.EasingFunctionHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.util.PriorityEventPool;
/*     */ import xyz.pixelatedw.mineminenomi.commands.FGCommand;
/*     */ import xyz.pixelatedw.mineminenomi.config.ClientConfig;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAttributes;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModResources;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.ability.components.SStartCooldownPacket;
/*     */ import xyz.pixelatedw.mineminenomi.packets.server.ability.components.SStopCooldownPacket;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyPatreon;
/*     */ 
/*     */ public class CooldownComponent extends AbilityComponent<IAbility> {
/*  31 */   private static final UUID COOLDOWN_BONUS_MANAGER_UUID = UUID.fromString("99be6fa9-bcc6-4c9c-be00-ee024543015d");
/*     */   
/*     */   private boolean isOnCooldown;
/*     */   
/*     */   private float startCooldown;
/*     */   
/*     */   private float cooldown;
/*     */   
/*     */   public static AbilityDescriptionLine.IDescriptionLine getTooltip(float ticks) {
/*  34 */     return getTooltip(ticks, ticks);
/*     */   }
/*     */   
/*     */   public static AbilityDescriptionLine.IDescriptionLine getTooltip(float min, float max) {
/*  38 */     return (e, a) -> {
/*  39 */         float minSeconds = (float)Math.round(min / 20.0F);
/*  40 */         float maxSeconds = (float)Math.round(max / 20.0F);
/*  41 */         AbilityStat.Builder statBuilder = new AbilityStat.Builder((ITextComponent)ModI18n.ABILITY_DESCRIPTION_STAT_NAME_COOLDOWN, minSeconds, maxSeconds).withUnit((ITextComponent)ModI18n.ABILITY_DESCRIPTION_STAT_UNIT_SECONDS);
/*  42 */         a.getComponent(ModAbilityKeys.COOLDOWN).ifPresent(comp -> {
/*  43 */               float minBonus = (float)Math.round((comp.getBonusManager().applyBonus(minSeconds) - minSeconds) / 20.0F);
/*  44 */               float maxBonus = (float)Math.round((comp.getBonusManager().applyBonus(maxSeconds) - maxSeconds) / 20.0F);
/*  45 */               float diffBonus = minBonus + maxBonus;
/*  46 */               AbilityStat.AbilityStatType bonusType = (diffBonus < 0.0F) ? AbilityStat.AbilityStatType.BUFF : ((diffBonus > 0.0F) ? AbilityStat.AbilityStatType.DEBUFF : AbilityStat.AbilityStatType.NEUTRAL);
/*  47 */               statBuilder.withBonus(minBonus, maxBonus, bonusType);
/*     */             });
/*  49 */         return statBuilder.build().getStatDescription();
/*     */       };
/*     */   }
/*     */   
/*  57 */   private boolean playReadyAnim = false;
/*     */   
/*  58 */   private float cooldownReadyAnim = 10.0F;
/*     */   
/*  60 */   private final PriorityEventPool<IStartCooldownEvent> startCooldownEvents = new PriorityEventPool();
/*     */   
/*  61 */   private final PriorityEventPool<IDuringCooldownEvent> tickCooldownEvents = new PriorityEventPool();
/*     */   
/*  62 */   private final PriorityEventPool<IEndCooldownEvent> stopCooldownEvents = new PriorityEventPool();
/*     */   
/*  64 */   private final BonusManager bonusManager = new BonusManager(COOLDOWN_BONUS_MANAGER_UUID);
/*     */   
/*     */   public CooldownComponent(IAbility ability) {
/*  67 */     super(ModAbilityKeys.COOLDOWN, ability);
/*  68 */     addBonusManager(this.bonusManager);
/*     */   }
/*     */   
/*     */   public void postInit(IAbility ability) {
/*  73 */     ability.getComponent(ModAbilityKeys.SLOT_DECORATION).ifPresent(component -> {
/*  74 */           component.addPreRenderEvent(100, (entity, minecraft, matrix, x, y, partialTicks) -> {
/*  75 */                 if (isOnCooldown()) {
/*  76 */                   component.setIconColor(0.6F, 0.6F, 0.6F);
/*  77 */                   component.setMaxValue(this.startCooldown);
/*  78 */                   component.setCurrentValue(this.cooldown);
/*  79 */                   if (ClientConfig.INSTANCE.isDisplayInPercentage()) {
/*  80 */                     float percentage = this.cooldown / this.startCooldown * 100.0F;
/*  81 */                     percentage = MathHelper.func_76131_a(percentage, 0.0F, 100.0F);
/*  82 */                     String percentageText = String.format("%.0f", percentage) + "%";
/*  83 */                     component.setDisplayText(percentageText);
/*     */                   } 
/*  85 */                   component.setSlotColor(1.0F, 0.0F, 0.0F);
/*     */                 } 
/*     */               });
/*  88 */           component.addPostRenderEvent(100, (entity, minecraft, matrix, x, y, partialTicks) -> {
/*  89 */                 if (getCooldown() == 1.0F && !this.playReadyAnim) {
/*  90 */                   this.playReadyAnim = true;
/*  91 */                   this.cooldownReadyAnim = 30.0F;
/*  93 */                 } else if (this.playReadyAnim && this.cooldownReadyAnim > 0.0F) {
/*  94 */                   this.cooldownReadyAnim = (float)((double)this.cooldownReadyAnim - 1.75D * (double)minecraft.func_193989_ak());
/*  95 */                   if (this.cooldownReadyAnim <= 0.0F) {
/*  96 */                     this.playReadyAnim = false;
/*  98 */                   } else if (this.cooldownReadyAnim > 0.0F) {
/*  99 */                     float anim = this.cooldownReadyAnim * 0.03F;
/* 100 */                     anim = Math.max(0.0F, anim);
/* 101 */                     float scale = 1.8F * EasingFunctionHelper.easeOutSine(Float.valueOf(anim));
/* 102 */                     float alpha = 0.6F * EasingFunctionHelper.easeOutSine(Float.valueOf(anim));
/* 103 */                     scale = MathHelper.func_76131_a(scale, 1.0F, scale);
/* 104 */                     matrix.func_227860_a_();
/* 105 */                     matrix.func_227861_a_((double)x, (double)y, 1.0D);
/* 106 */                     matrix.func_227861_a_(12.0D, 12.0D, 0.0D);
/* 107 */                     matrix.func_227862_a_(scale, scale, 1.0F);
/* 108 */                     matrix.func_227861_a_(-12.0D, -12.0D, 0.0D);
/* 109 */                     minecraft.func_110434_K().func_110577_a(ModResources.WIDGETS);
/* 110 */                     RendererHelper.drawTexturedModalRect(matrix, 0.0F, 0.0F, 0.0F, 0.0F, 23.0F, 23.0F, -1.0F, 0.0F, 1.0F, 0.5F, alpha);
/* 111 */                     matrix.func_227865_b_();
/*     */                   } 
/*     */                 } 
/*     */               });
/*     */         });
/*     */   }
/*     */   
/*     */   protected void doTick(LivingEntity entity) {
/* 120 */     if (getAbility().hasComponent(ModAbilityKeys.DISABLE) && ((DisableComponent)getAbility().getComponent(ModAbilityKeys.DISABLE).get()).isDisabled())
/*     */       return; 
/* 124 */     if (entity instanceof net.minecraft.entity.player.PlayerEntity && !WyPatreon.isReleaseBuild() && FGCommand.NO_COOLDOWN) {
/* 125 */       stopCooldown(entity);
/*     */       return;
/*     */     } 
/* 130 */     getAbility().getComponent(ModAbilityKeys.ALT_MODE).ifPresent(component -> 
/* 131 */         component.setDisabled(isOnCooldown()));
/* 134 */     if (isOnCooldown())
/* 135 */       if (this.cooldown > 0.0F) {
/* 136 */         ModifiableAttributeInstance inst = entity.func_110148_a((Attribute)ModAttributes.TIME_PROGRESSION.get());
/* 138 */         double timeProgression = 1.0D;
/* 140 */         if (inst != null)
/* 141 */           timeProgression = inst.func_111126_e(); 
/* 144 */         this.cooldown = (float)((double)this.cooldown - (double)getTpsFactor() * timeProgression);
/* 146 */         int loops = Math.max(1, (int)getTpsFactor());
/* 147 */         for (int i = 0; i < loops; i++)
/* 148 */           this.tickCooldownEvents.dispatch(event -> event.duringCooldown(entity, getAbility())); 
/*     */       } else {
/* 151 */         stopCooldown(entity);
/*     */         return;
/*     */       }  
/*     */   }
/*     */   
/*     */   public CooldownComponent addStartEvent(IStartCooldownEvent event) {
/* 159 */     this.startCooldownEvents.addEvent(event);
/* 160 */     return this;
/*     */   }
/*     */   
/*     */   public CooldownComponent addStartEvent(int priority, IStartCooldownEvent event) {
/* 164 */     this.startCooldownEvents.addEvent(priority, event);
/* 165 */     return this;
/*     */   }
/*     */   
/*     */   public CooldownComponent addTickEvent(IDuringCooldownEvent event) {
/* 169 */     this.tickCooldownEvents.addEvent(event);
/* 170 */     return this;
/*     */   }
/*     */   
/*     */   public CooldownComponent addTickEvent(int priority, IDuringCooldownEvent event) {
/* 174 */     this.tickCooldownEvents.addEvent(priority, event);
/* 175 */     return this;
/*     */   }
/*     */   
/*     */   public CooldownComponent addEndEvent(IEndCooldownEvent event) {
/* 179 */     this.stopCooldownEvents.addEvent(event);
/* 180 */     return this;
/*     */   }
/*     */   
/*     */   public CooldownComponent addEndEvent(int priority, IEndCooldownEvent event) {
/* 184 */     this.stopCooldownEvents.addEvent(priority, event);
/* 185 */     return this;
/*     */   }
/*     */   
/*     */   public void startCooldown(LivingEntity entity, float cooldown) {
/* 189 */     ensureIsRegistered();
/* 190 */     if (isOnCooldown())
/*     */       return; 
/* 200 */     Optional<PoolComponent> poolComponent = getAbility().getComponent(ModAbilityKeys.POOL);
/* 206 */     float newCooldown = Math.max(0.0F, cooldown);
/* 207 */     newCooldown = this.bonusManager.applyBonus(newCooldown);
/* 208 */     this.startCooldown = newCooldown;
/* 209 */     this.cooldown = newCooldown;
/* 210 */     this.isOnCooldown = true;
/* 212 */     if (!entity.field_70170_p.field_72995_K)
/* 213 */       poolComponent.ifPresent(c -> {
/* 214 */             boolean ignoresCooldown = c.getPools().stream().anyMatch(pool -> pool.getFlagValue("ignoreCooldown", () -> false));
/* 215 */             if (!ignoresCooldown)
/* 216 */               c.startPoolInUse(entity); 
/*     */           }); 
/* 221 */     this.startCooldownEvents.dispatch(event -> event.startCooldown(entity, getAbility()));
/* 222 */     if (!entity.field_70170_p.field_72995_K)
/* 223 */       WyNetwork.sendToAllTrackingAndSelf(new SStartCooldownPacket(entity, getAbility(), cooldown), (Entity)entity); 
/*     */   }
/*     */   
/*     */   public void stopCooldown(LivingEntity entity) {
/* 228 */     if (!isOnCooldown())
/*     */       return; 
/* 232 */     this.stopCooldownEvents.dispatch(event -> event.endCooldown(entity, getAbility()));
/* 234 */     this.isOnCooldown = false;
/* 235 */     this.startCooldown = 0.0F;
/* 236 */     this.cooldown = 0.0F;
/* 238 */     getAbility().getComponent(ModAbilityKeys.SLOT_DECORATION).ifPresent(c -> c.resetDecoration());
/* 240 */     if (!entity.field_70170_p.field_72995_K)
/* 241 */       getAbility().getComponent(ModAbilityKeys.POOL).ifPresent(c -> c.stopPoolInUse(entity)); 
/* 244 */     if (!entity.field_70170_p.field_72995_K)
/* 245 */       WyNetwork.sendToAllTrackingAndSelf(new SStopCooldownPacket(entity, getAbility()), (Entity)entity); 
/*     */   }
/*     */   
/*     */   public boolean isOnCooldown() {
/* 250 */     return this.isOnCooldown;
/*     */   }
/*     */   
/*     */   public float getStartCooldown() {
/* 254 */     return this.startCooldown;
/*     */   }
/*     */   
/*     */   public float getCooldown() {
/* 258 */     return this.cooldown;
/*     */   }
/*     */   
/*     */   public BonusManager getBonusManager() {
/* 262 */     return this.bonusManager;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CompoundNBT save() {
/* 268 */     CompoundNBT nbt = super.save();
/* 269 */     nbt.func_74776_a("cooldown", this.cooldown);
/* 270 */     nbt.func_74776_a("startCooldown", this.startCooldown);
/* 271 */     return nbt;
/*     */   }
/*     */   
/*     */   public void load(CompoundNBT nbt) {
/* 276 */     super.load(nbt);
/* 277 */     this.cooldown = nbt.func_74760_g("cooldown");
/* 278 */     this.startCooldown = nbt.func_74760_g("cooldown");
/* 279 */     if (this.cooldown > 0.0F)
/* 280 */       this.isOnCooldown = true; 
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface IEndCooldownEvent {
/*     */     void endCooldown(LivingEntity param1LivingEntity, IAbility param1IAbility);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface IDuringCooldownEvent {
/*     */     void duringCooldown(LivingEntity param1LivingEntity, IAbility param1IAbility);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface IStartCooldownEvent {
/*     */     void startCooldown(LivingEntity param1LivingEntity, IAbility param1IAbility);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */