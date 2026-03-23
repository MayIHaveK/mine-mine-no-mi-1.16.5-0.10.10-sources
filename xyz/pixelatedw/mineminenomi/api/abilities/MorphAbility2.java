/*    */ package xyz.pixelatedw.mineminenomi.api.abilities;
/*    */ 
/*    */ import com.google.common.base.Strings;
/*    */ import java.util.Set;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AbilityComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AbilityComponentKey;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ChangeStatsComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.MorphComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.morph.MorphInfo;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.devilfruit.DevilFruitCapability;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*    */ 
/*    */ public abstract class MorphAbility2 extends Ability {
/* 15 */   protected final ContinuousComponent continuousComponent = new ContinuousComponent(this, true).addStartEvent(110, this::startContinuityEvent).addTickEvent(110, this::tickContinuityEvent).addEndEvent(110, this::stopContinuityEvent);
/*    */   
/* 16 */   protected final ChangeStatsComponent statsComponent = new ChangeStatsComponent(this);
/*    */   
/* 17 */   protected final MorphComponent morphComponent = new MorphComponent(this);
/*    */   
/*    */   public MorphAbility2(AbilityCore core) {
/* 20 */     super(core);
/* 22 */     this.isNew = true;
/* 23 */     addComponents(this.continuousComponent, this.statsComponent, this.morphComponent);
/* 25 */     addUseEvent(this::onUseEvent);
/*    */   }
/*    */   
/*    */   private void onUseEvent(LivingEntity entity, IAbility ability) {
/* 29 */     String currentMorph = DevilFruitCapability.get(entity).getZoanPoint();
/* 34 */     if (!Strings.isNullOrEmpty(currentMorph) && !currentMorph.equals(getTransformation().getForm())) {
/* 35 */       Set<IAbility> abls = AbilityDataCapability.get(entity).getEquippedAbilitiesWith(new AbilityComponentKey[] { ModAbilityKeys.MORPH, ModAbilityKeys.CONTINUOUS });
/* 36 */       for (IAbility abl : abls) {
/* 37 */         if (abl == this)
/*    */           continue; 
/* 41 */         abl.<ContinuousComponent>getComponent(ModAbilityKeys.CONTINUOUS).get().stopContinuity(entity);
/*    */       } 
/*    */     } 
/* 45 */     this.continuousComponent.triggerContinuity(entity, getContinuityHoldTime());
/*    */   }
/*    */   
/*    */   private void startContinuityEvent(LivingEntity entity, IAbility ability) {
/* 49 */     float initialHealthPercentage = entity.func_110143_aJ() / entity.func_110138_aP();
/* 51 */     this.morphComponent.startMorph(entity, getTransformation());
/* 52 */     this.statsComponent.applyModifiers(entity);
/* 54 */     float newHealth = entity.func_110138_aP() * initialHealthPercentage;
/* 55 */     entity.func_70606_j(newHealth);
/*    */   }
/*    */   
/*    */   private void tickContinuityEvent(LivingEntity entity, IAbility ability) {
/* 59 */     if (!this.morphComponent.isMorphed())
/* 60 */       this.continuousComponent.stopContinuity(entity); 
/*    */   }
/*    */   
/*    */   private void stopContinuityEvent(LivingEntity entity, IAbility ability) {
/* 65 */     float initialHealthPercentage = entity.func_110143_aJ() / entity.func_110138_aP();
/* 67 */     this.morphComponent.stopMorph(entity);
/* 68 */     this.statsComponent.removeModifiers(entity);
/* 69 */     this.cooldownComponent.startCooldown(entity, getCooldownTicks());
/* 71 */     float newHealth = entity.func_110138_aP() * initialHealthPercentage;
/* 72 */     entity.func_70606_j(newHealth);
/*    */   }
/*    */   
/*    */   public abstract MorphInfo getTransformation();
/*    */   
/*    */   public float getContinuityHoldTime() {
/* 78 */     return -1.0F;
/*    */   }
/*    */   
/*    */   public float getCooldownTicks() {
/* 83 */     return 10.0F;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */