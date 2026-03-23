/*    */ package xyz.pixelatedw.mineminenomi.abilities.hie;
/*    */ 
/*    */ import java.util.function.Supplier;
/*    */ import xyz.pixelatedw.mineminenomi.abilities.EffectImmunityAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityType;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModEffects;
/*    */ 
/*    */ public class HieImmunityAbility extends EffectImmunityAbility {
/* 11 */   public static final AbilityCore<HieImmunityAbility> INSTANCE = new AbilityCore.Builder<HieImmunityAbility>("Hie Immunities", AbilityCategory.DEVIL_FRUITS, AbilityType.PASSIVE, HieImmunityAbility::new).setHidden().build();
/*    */   
/* 13 */   private static final EffectImmunityAbility.ImmunityInfo IMMUNITY_INFO = new EffectImmunityAbility.ImmunityInfo().addImmunityEffects(new Supplier[] { (Supplier)ModEffects.FROZEN, (Supplier)ModEffects.FROSTBITE }).addLogiaImmunities();
/*    */   
/*    */   public HieImmunityAbility(AbilityCore core) {
/* 16 */     super(core, IMMUNITY_INFO);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */