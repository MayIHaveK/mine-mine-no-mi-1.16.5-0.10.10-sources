/*    */ package xyz.pixelatedw.mineminenomi.api.challenges;
/*    */ 
/*    */ public enum ChallengeDifficulty {
/*  4 */   STANDARD, HARD, ULTIMATE;
/*    */   
/*    */   public String capitalize() {
/* 10 */     ChallengeDifficulty diff = values()[ordinal()];
/* 11 */     return diff.name().substring(0, 1).toUpperCase() + diff.name().substring(1).toLowerCase();
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */