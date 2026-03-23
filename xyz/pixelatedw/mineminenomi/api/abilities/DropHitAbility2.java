/*     */ package xyz.pixelatedw.mineminenomi.api.abilities;
/*     */ 
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.nbt.CompoundNBT;
/*     */ import net.minecraft.util.DamageSource;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.AbilityComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.DamageTakenComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.components.HitTrackerComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*     */ 
/*     */ public abstract class DropHitAbility2 extends Ability {
/*  14 */   protected final ContinuousComponent continuousComponent = new ContinuousComponent(this, true)
/*  15 */     .addStartEvent(90, this::startContinuityEvent)
/*  16 */     .addTickEvent(90, this::tickContinuityEvent)
/*  17 */     .addEndEvent(90, this::endContinuityEvent);
/*     */   
/*  18 */   protected final DamageTakenComponent damageTakenComponent = new DamageTakenComponent(this).addOnAttackEvent(this::onDamageTaken);
/*     */   
/*  19 */   protected final HitTrackerComponent hitTrackerComponent = new HitTrackerComponent(this);
/*     */   
/*  21 */   private boolean hasLanded = true;
/*     */   
/*  22 */   private boolean hasFallDamage = true;
/*     */   
/*  23 */   private boolean startsInLiquid = false;
/*     */   
/*     */   public DropHitAbility2(AbilityCore<? extends DropHitAbility2> core) {
/*  26 */     super((AbilityCore)core);
/*  28 */     this.isNew = true;
/*  29 */     addComponents(this.continuousComponent, this.damageTakenComponent, this.hitTrackerComponent);
/*  31 */     addCanUseCheck(AbilityHelper::canUseMomentumAbilities);
/*  32 */     addUseEvent(this::onUseEvent);
/*     */   }
/*     */   
/*     */   protected void onUseEvent(LivingEntity entity, IAbility ability) {
/*  36 */     this.continuousComponent.triggerContinuity(entity);
/*     */   }
/*     */   
/*     */   private void startContinuityEvent(LivingEntity entity, IAbility ability) {
/*  40 */     this.hasLanded = false;
/*  41 */     this.hasFallDamage = false;
/*  42 */     this.startsInLiquid = entity.func_70090_H();
/*     */   }
/*     */   
/*     */   private void tickContinuityEvent(LivingEntity entity, IAbility ability) {
/*  48 */     if (!entity.field_70170_p.field_72995_K && !this.hasFallDamage && entity.func_233570_aj_() && entity.field_70170_p.func_82737_E() > getLastUseGametime() + 10L)
/*  49 */       this.hasFallDamage = true; 
/*  52 */     if (!this.startsInLiquid && entity.func_70090_H() && !this.hasLanded)
/*  53 */       this.hasLanded = true; 
/*  56 */     if (this.startsInLiquid && entity.func_70090_H() && (entity.func_213322_ci()).field_72448_b <= 0.0D)
/*  57 */       this.hasLanded = true; 
/*  60 */     if (entity.func_233570_aj_() && this.continuousComponent.getContinueTime() > 10.0F && !this.hasLanded)
/*  61 */       this.hasLanded = true; 
/*  64 */     if (this.hasLanded) {
/*  65 */       onLanding(entity);
/*  66 */       this.continuousComponent.stopContinuity(entity);
/*     */       return;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void endContinuityEvent(LivingEntity entity, IAbility ability) {
/*  72 */     this.hitTrackerComponent.clearHits();
/*     */   }
/*     */   
/*     */   public abstract void onLanding(LivingEntity paramLivingEntity);
/*     */   
/*     */   private float onDamageTaken(LivingEntity entity, IAbility ability, DamageSource damageSource, float damage) {
/*  81 */     if (!this.hasFallDamage && damageSource == DamageSource.field_76379_h) {
/*  82 */       this.hasFallDamage = true;
/*  83 */       return 0.0F;
/*     */     } 
/*  86 */     return damage;
/*     */   }
/*     */   
/*     */   public CompoundNBT save(CompoundNBT nbt) {
/*  91 */     nbt = super.save(nbt);
/*  92 */     nbt.func_74757_a("hasFallDamage", this.hasFallDamage);
/*  93 */     return nbt;
/*     */   }
/*     */   
/*     */   public void load(CompoundNBT nbt) {
/*  98 */     super.load(nbt);
/*  99 */     this.hasFallDamage = nbt.func_74767_n("hasFallDamage");
/*     */   }
/*     */   
/*     */   public void setLanded() {
/* 103 */     this.hasLanded = true;
/*     */   }
/*     */   
/*     */   public boolean hasLanded() {
/* 107 */     return this.hasLanded;
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */