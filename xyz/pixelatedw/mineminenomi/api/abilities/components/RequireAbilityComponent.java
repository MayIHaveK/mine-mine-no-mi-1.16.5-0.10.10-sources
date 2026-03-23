/*     */ package xyz.pixelatedw.mineminenomi.api.abilities.components;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.util.text.ITextComponent;
/*     */ import net.minecraft.util.text.TranslationTextComponent;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityUseResult;
/*     */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.util.Interval;
/*     */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*     */ 
/*     */ public class RequireAbilityComponent extends AbilityComponent<IAbility> {
/*     */   public static AbilityDescriptionLine.IDescriptionLine<IAbility> getTooltip() {
/*  19 */     return (entity, ability) -> {
/*  20 */         TranslationTextComponent tooltip = null;
/*  21 */         Optional<RequireAbilityComponent> comp = ability.getComponent(ModAbilityKeys.REQUIRE_ABILITY);
/*  22 */         if (comp.isPresent())
/*  23 */           if (((RequireAbilityComponent)comp.get()).checks.length == 1) {
/*  24 */             tooltip = new TranslationTextComponent(ModI18n.ABILITY_DEPENDENCY_SINGLE_ACTIVE, new Object[] { AbilityHelper.mentionAbility((((RequireAbilityComponent)comp.get()).checks[0]).ability).getString() });
/*  26 */           } else if (((RequireAbilityComponent)comp.get()).checks.length > 1) {
/*  27 */             tooltip = new TranslationTextComponent(ModI18n.ABILITY_DEPENDENCY_DOUBLE_ACTIVE, new Object[] { AbilityHelper.mentionAbility((((RequireAbilityComponent)comp.get()).checks[0]).ability).getString(), AbilityHelper.mentionAbility((((RequireAbilityComponent)comp.get()).checks[1]).ability).getString() });
/*     */           }  
/*  31 */         return tooltip;
/*     */       };
/*     */   }
/*     */   
/*     */   public static final IRequireAbilityCheck<?> IS_ACTIVE = (entity, core) -> {
/*  36 */       IAbility ability = AbilityDataCapability.get(entity).getEquippedAbility(core);
/*  38 */       if (ability != null)
/*  39 */         return ability.getComponent(ModAbilityKeys.CONTINUOUS).map(comp -> comp.isContinuous()).orElse(Boolean.valueOf(false)); 
/*  42 */       return false;
/*     */     };
/*     */   
/*     */   public static final IRequireAbilityCheck<?> START_IF_NOT_ACTIVE = (entity, core) -> {
/*  46 */       IAbility ability = AbilityDataCapability.get(entity).getEquippedAbility(core);
/*  48 */       if (ability != null) {
/*  49 */         if (!((Boolean)ability.getComponent(ModAbilityKeys.CONTINUOUS).map(comp -> comp.isContinuous()).orElse(Boolean.valueOf(false))))
/*  50 */           ability.use(entity); 
/*  53 */         return ability.getComponent(ModAbilityKeys.CONTINUOUS).map(comp -> comp.isContinuous()).orElse(Boolean.valueOf(false));
/*     */       } 
/*  56 */       return false;
/*     */     };
/*     */   
/*  59 */   private CheckData[] checks = new CheckData[0];
/*     */   
/*  60 */   private Interval checkInterval = new Interval(10);
/*     */   
/*     */   public RequireAbilityComponent(IAbility ability, CheckData mainCheck, CheckData... checks) {
/*  63 */     super(ModAbilityKeys.REQUIRE_ABILITY, ability);
/*  64 */     this.checks = new CheckData[checks.length + 1];
/*  65 */     this.checks[0] = mainCheck;
/*  66 */     int i = 1;
/*  67 */     for (CheckData check : checks) {
/*  68 */       this.checks[i] = check;
/*  69 */       i++;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void doTick(LivingEntity entity) {
/*  75 */     if (getAbility().hasComponent(ModAbilityKeys.CONTINUOUS)) {
/*  76 */       Optional<ContinuousComponent> comp = getAbility().getComponent(ModAbilityKeys.CONTINUOUS);
/*  77 */       if (comp.isPresent() && comp.get().isContinuous() && this.checkInterval.canTick() && !checkRequirements(entity))
/*  78 */         comp.get().stopContinuity(entity); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void postInit(IAbility iability) {
/*  85 */     if (iability instanceof Ability) {
/*  86 */       Ability abl = (Ability)iability;
/*  88 */       abl.addCanUseCheck((entity, ability) -> AbilityHelper.requireAbilityCheck(entity, abl, this.checks));
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean checkRequirements(LivingEntity entity) {
/*  93 */     boolean result = false;
/*  94 */     for (CheckData checkData : this.checks) {
/*  95 */       if (checkData.checkAbility(entity)) {
/*  96 */         result = true;
/*     */         break;
/*     */       } 
/*     */     } 
/* 100 */     return result;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface IRequireAbilityCheck<A extends IAbility> {
/*     */     boolean checkAbility(LivingEntity param1LivingEntity, AbilityCore<A> param1AbilityCore);
/*     */   }
/*     */   
/*     */   public static class CheckData<A extends IAbility> {
/*     */     private AbilityCore<A> ability;
/*     */     
/*     */     private RequireAbilityComponent.IRequireAbilityCheck<A> check;
/*     */     
/*     */     public CheckData(AbilityCore<A> ability, RequireAbilityComponent.IRequireAbilityCheck<A> check) {
/* 108 */       this.ability = ability;
/* 109 */       this.check = check;
/*     */     }
/*     */     
/*     */     public AbilityCore<A> getAbility() {
/* 113 */       return this.ability;
/*     */     }
/*     */     
/*     */     public RequireAbilityComponent.IRequireAbilityCheck<A> getCheck() {
/* 117 */       return this.check;
/*     */     }
/*     */     
/*     */     public boolean checkAbility(LivingEntity entity) {
/* 121 */       return this.check.checkAbility(entity, this.ability);
/*     */     }
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */