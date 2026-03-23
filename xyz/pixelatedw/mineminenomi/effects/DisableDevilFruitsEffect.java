/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCategory;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.DisableAbilitiesEffect;
/*    */ 
/*    */ public class DisableDevilFruitsEffect extends DisableAbilitiesEffect {
/* 10 */   private static final Predicate<IAbility> DEVIL_FRUIT_ABILITIES = abl -> (abl.getCore().getCategory() == AbilityCategory.DEVIL_FRUITS);
/*    */   
/*    */   public DisableDevilFruitsEffect() {
/* 13 */     super(DEVIL_FRUIT_ABILITIES);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */