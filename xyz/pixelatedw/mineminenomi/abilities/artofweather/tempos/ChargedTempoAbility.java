/*    */ package xyz.pixelatedw.mineminenomi.abilities.artofweather.tempos;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.text.ITextComponent;
/*    */ import net.minecraft.util.text.TranslationTextComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityDescriptionLine;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.TempoAbility;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.WeatherBallKind;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*    */ 
/*    */ public abstract class ChargedTempoAbility extends TempoAbility {
/*    */   public static final AbilityDescriptionLine.IDescriptionLine CHARGED_TEMPO_DESCRIPTION;
/*    */   
/*    */   static {
/* 11 */     CHARGED_TEMPO_DESCRIPTION = ((entity, ability) -> {
/* 12 */         String ball1 = "";
/* 13 */         String ball2 = "";
/* 14 */         String ball3 = "";
/* 15 */         if (ability instanceof ChargedTempoAbility) {
/* 16 */           ChargedTempoAbility tempo = (ChargedTempoAbility)ability;
/* 17 */           ball1 = tempo.getTempoOrder()[0].toString();
/* 18 */           ball2 = tempo.getTempoOrder()[1].toString();
/* 19 */           ball3 = tempo.getTempoOrder()[2].toString();
/*    */         } 
/* 21 */         return new TranslationTextComponent(ModI18n.ABILITY_DESCRIPTION_CHARGED_TEMPO_COMBINATION, new Object[] { ball1, ball2, ball3 });
/*    */       });
/*    */   }
/*    */   
/*    */   public abstract WeatherBallKind[] getTempoOrder();
/*    */   
/*    */   public ChargedTempoAbility(AbilityCore core) {
/* 25 */     super(core);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */