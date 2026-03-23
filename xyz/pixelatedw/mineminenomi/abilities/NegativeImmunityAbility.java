/*    */ package xyz.pixelatedw.mineminenomi.abilities;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityType;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*    */ 
/*    */ public class NegativeImmunityAbility extends EffectImmunityAbility {
/*  9 */   public static final AbilityCore<NegativeImmunityAbility> INSTANCE = new AbilityCore.Builder<NegativeImmunityAbility>("Negative Immunities", AbilityCategory.DEVIL_FRUITS, AbilityType.PASSIVE, NegativeImmunityAbility::new).setHidden().build();
/*    */   
/* 11 */   private static final EffectImmunityAbility.ImmunityInfo IMMUNITY_INFO = new EffectImmunityAbility.ImmunityInfo().addImmunityEffects(new Supplier[] { (Supplier)ModEffects.NEGATIVE });
/*    */   
/*    */   public NegativeImmunityAbility(AbilityCore core) {
/* 14 */     super(core, IMMUNITY_INFO);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */