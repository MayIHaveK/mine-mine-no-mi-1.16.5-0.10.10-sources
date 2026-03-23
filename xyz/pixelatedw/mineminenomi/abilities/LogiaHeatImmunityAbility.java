/*    */ package xyz.pixelatedw.mineminenomi.abilities;
/*    */ 
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityType;
/*    */ 
/*    */ public class LogiaHeatImmunityAbility extends EffectImmunityAbility {
/*  9 */   private static final EffectImmunityAbility.ImmunityInfo IMMUNITY_INFO = HEAT_RESISTANCES.clone().addLogiaImmunities();
/*    */   
/* 10 */   public static final AbilityCore<LogiaHeatImmunityAbility> INSTANCE = new AbilityCore.Builder<LogiaHeatImmunityAbility>("Heat Logia Immunities", AbilityCategory.DEVIL_FRUITS, AbilityType.PASSIVE, LogiaHeatImmunityAbility::new)
/* 11 */     .setHidden()
/* 12 */     .build();
/*    */   
/*    */   public LogiaHeatImmunityAbility(AbilityCore core) {
/* 15 */     super(core, IMMUNITY_INFO);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */