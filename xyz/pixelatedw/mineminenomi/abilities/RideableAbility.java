/*    */ package xyz.pixelatedw.mineminenomi.abilities;
/*    */ 
/*    */ import net.minecraft.util.text.ITextComponent;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.PassiveAbility2;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModI18n;
/*    */ 
/*    */ public abstract class RideableAbility extends PassiveAbility2 {
/*    */   public RideableAbility(AbilityCore core) {
/* 12 */     super(core);
/* 14 */     setDisplayName((ITextComponent)ModI18n.ABILITY_NAME_RIDEABLE);
/*    */   }
/*    */   
/*    */   protected void setCustomIcon(String str) {}
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */