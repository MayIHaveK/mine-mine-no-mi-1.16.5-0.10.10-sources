/*   */ package xyz.pixelatedw.mineminenomi.quests.objectives;
/*   */ 
/*   */ import xyz.pixelatedw.mineminenomi.api.quests.objectives.Objective;
/*   */ 
/*   */ public class TameEntityObjective extends Objective {
/*   */   public TameEntityObjective(String title, int count) {
/* 8 */     super(title);
/* 9 */     setMaxProgress((double)count);
/*   */   }
/*   */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */