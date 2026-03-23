/*    */ package xyz.pixelatedw.mineminenomi.effects;
/*    */ 
/*    */ import net.minecraft.potion.EffectType;
/*    */ import xyz.pixelatedw.mineminenomi.api.effects.ModEffect;
/*    */ 
/*    */ public class FragileEffect extends ModEffect {
/*    */   public FragileEffect() {
/*  8 */     super(EffectType.HARMFUL, 0);
/*    */   }
/*    */   
/*    */   public boolean isRemoveable() {
/* 13 */     return false;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */