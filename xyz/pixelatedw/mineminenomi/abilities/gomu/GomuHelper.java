/*    */ package xyz.pixelatedw.mineminenomi.abilities.gomu;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.text.ITextComponent;
/*    */ import net.minecraft.util.text.StringTextComponent;
/*    */ import net.minecraft.util.text.TranslationTextComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityUseResult;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.components.ContinuousComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.helpers.AbilityHelper;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.AbilityDataCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.ability.IAbilityData;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModAbilityKeys;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*    */ 
/*    */ public class GomuHelper {
/* 19 */   private static final AbilityCore<?>[] GEARS = new AbilityCore[] { GearSecondAbility.INSTANCE, GearThirdAbility.INSTANCE, GearFourthAbility.INSTANCE };
/*    */   
/* 21 */   public static final AbilityDescriptionLine.IDescriptionLine SECOND_GEAR_REQ = AbilityDescriptionLine.IDescriptionLine.of(new TranslationTextComponent(ModI18n.ABILITY_MESSAGE_MISSING_DEPENDENCY_SINGLE, new Object[] { StringTextComponent.field_240750_d_, AbilityHelper.mentionAbility(GearSecondAbility.INSTANCE) }));
/*    */   
/* 22 */   public static final AbilityDescriptionLine.IDescriptionLine THIRD_GEAR_REQ = AbilityDescriptionLine.IDescriptionLine.of(new TranslationTextComponent(ModI18n.ABILITY_MESSAGE_MISSING_DEPENDENCY_SINGLE, new Object[] { StringTextComponent.field_240750_d_, AbilityHelper.mentionAbility(GearThirdAbility.INSTANCE) }));
/*    */   
/* 23 */   public static final AbilityDescriptionLine.IDescriptionLine FOURTH_GEAR_REQ = AbilityDescriptionLine.IDescriptionLine.of(new TranslationTextComponent(ModI18n.ABILITY_MESSAGE_MISSING_DEPENDENCY_SINGLE, new Object[] { StringTextComponent.field_240750_d_, AbilityHelper.mentionAbility(GearFourthAbility.INSTANCE) }));
/*    */   
/* 24 */   public static final AbilityDescriptionLine.IDescriptionLine FIFTH_GEAR_REQ = AbilityDescriptionLine.IDescriptionLine.of(new TranslationTextComponent(ModI18n.ABILITY_MESSAGE_MISSING_DEPENDENCY_SINGLE, new Object[] { StringTextComponent.field_240750_d_, AbilityHelper.mentionAbility(GearFifthAbility.INSTANCE) }));
/*    */   
/*    */   public static Ability.ICanUseEvent<LivingEntity, IAbility> canUseGearCheck(AbilityCore<?> gear) {
/* 27 */     return (entity, ability) -> {
/* 28 */         IAbilityData props = AbilityDataCapability.get(entity);
/* 30 */         boolean hasOtherGearActive = false;
/* 31 */         for (AbilityCore<?> otherGear : GEARS) {
/* 32 */           if (!gear.equals(otherGear)) {
/* 36 */             IAbility gearAbility = props.getEquippedAbility(otherGear);
/* 37 */             if (gearAbility != null) {
/* 41 */               boolean isActive = gearAbility.getComponent(ModAbilityKeys.CONTINUOUS).map(comp -> comp.isContinuous()).orElse(Boolean.valueOf(false));
/* 42 */               if (isActive) {
/* 43 */                 hasOtherGearActive = true;
/*    */                 break;
/*    */               } 
/*    */             } 
/*    */           } 
/*    */         } 
/* 48 */         if (hasOtherGearActive)
/* 49 */           return AbilityUseResult.fail((ITextComponent)ModI18n.ABILITY_MESSAGE_GEAR_ACTIVE); 
/* 52 */         return AbilityUseResult.success();
/*    */       };
/*    */   }
/*    */   
/*    */   public static boolean hasGearSecondActive(IAbilityData props) {
/* 57 */     Ability ability = (Ability)props.getEquippedAbility(GearSecondAbility.INSTANCE);
/* 58 */     boolean isActive = (ability != null && ability.isContinuous());
/* 59 */     return isActive;
/*    */   }
/*    */   
/*    */   public static boolean hasGearThirdActive(IAbilityData props) {
/* 63 */     Ability ability = (Ability)props.getEquippedAbility(GearThirdAbility.INSTANCE);
/* 64 */     boolean isActive = (ability != null && ability.isContinuous());
/* 65 */     return isActive;
/*    */   }
/*    */   
/*    */   public static boolean hasGearFourthActive(IAbilityData props) {
/* 69 */     Ability ability = (Ability)props.getEquippedAbility(GearFourthAbility.INSTANCE);
/* 70 */     boolean isActive = (ability != null && ability.isContinuous());
/* 71 */     return isActive;
/*    */   }
/*    */   
/*    */   public static boolean hasGearFifthActive(IAbilityData props) {
/* 75 */     Ability ability = (Ability)props.getEquippedAbility(GearFifthAbility.INSTANCE);
/* 76 */     boolean isActive = (ability != null && ability.isContinuous());
/* 77 */     return isActive;
/*    */   }
/*    */   
/*    */   public enum Gears {
/* 81 */     NO_GEAR, GEAR_2, GEAR_3, GEAR_4, GEAR_5;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */