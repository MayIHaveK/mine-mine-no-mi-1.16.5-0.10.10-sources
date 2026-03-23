/*    */ package xyz.pixelatedw.mineminenomi.init;
/*    */ 
/*    */ import net.minecraft.advancements.CriteriaTriggers;
/*    */ import net.minecraft.advancements.ICriterionTrigger;
/*    */ import net.minecraftforge.eventbus.api.IEventBus;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.CompleteChallengeTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.CompleteQuestTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.ConsumeDevilFruitTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.DFEncyclopediaCompletionTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.FreedSlavesTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.JoinCrewTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.LeaveCrewTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.MooteorologistTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.ObtainBellyTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.ObtainBountyTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.ObtainDorikiTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.ObtainLoyaltyTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.SelectFactionTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.SelectRaceTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.SelectStyleTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.SetCrewCaptainTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.SubtleTweaksTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.UnlockAbilityTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.UnlockChallengeTrigger;
/*    */ import xyz.pixelatedw.mineminenomi.data.triggers.YomiReviveTrigger;
/*    */ 
/*    */ public class ModAdvancements {
/* 27 */   public static final ObtainBellyTrigger OBTAIN_BELLY = new ObtainBellyTrigger();
/*    */   
/* 28 */   public static final UnlockAbilityTrigger UNLOCK_ABILITY = new UnlockAbilityTrigger();
/*    */   
/* 29 */   public static final DFEncyclopediaCompletionTrigger ENCYCLOPEDIA_COMPLETION = new DFEncyclopediaCompletionTrigger();
/*    */   
/* 30 */   public static final ConsumeDevilFruitTrigger CONSUME_DEVIL_FRUIT = new ConsumeDevilFruitTrigger();
/*    */   
/* 31 */   public static final MooteorologistTrigger MOOTEOROLOGIST = new MooteorologistTrigger();
/*    */   
/* 32 */   public static final SubtleTweaksTrigger SUBTLE_TWEAKS = new SubtleTweaksTrigger();
/*    */   
/* 33 */   public static final YomiReviveTrigger YOMI_REVIVE = new YomiReviveTrigger();
/*    */   
/* 34 */   public static final CompleteChallengeTrigger COMPLETE_CHALLENGE = new CompleteChallengeTrigger();
/*    */   
/* 35 */   public static final UnlockChallengeTrigger UNLOCK_CHALLENGE = new UnlockChallengeTrigger();
/*    */   
/* 36 */   public static final ObtainDorikiTrigger OBTAIN_DORIKI = new ObtainDorikiTrigger();
/*    */   
/* 37 */   public static final ObtainBountyTrigger OBTAIN_BOUNTY = new ObtainBountyTrigger();
/*    */   
/* 38 */   public static final ObtainLoyaltyTrigger OBTAIN_LOYALTY = new ObtainLoyaltyTrigger();
/*    */   
/* 39 */   public static final SelectFactionTrigger SELECT_FACTION = new SelectFactionTrigger();
/*    */   
/* 40 */   public static final SelectStyleTrigger SELECT_STYLE = new SelectStyleTrigger();
/*    */   
/* 41 */   public static final SelectRaceTrigger SELECT_RACE = new SelectRaceTrigger();
/*    */   
/* 42 */   public static final SetCrewCaptainTrigger SET_CREW_CAPTAIN = new SetCrewCaptainTrigger();
/*    */   
/* 43 */   public static final LeaveCrewTrigger LEAVE_CREW = new LeaveCrewTrigger();
/*    */   
/* 44 */   public static final JoinCrewTrigger JOIN_CREW = new JoinCrewTrigger();
/*    */   
/* 45 */   public static final CompleteQuestTrigger COMPLETE_QUEST = new CompleteQuestTrigger();
/*    */   
/* 46 */   public static final FreedSlavesTrigger FREED_SLAVES = new FreedSlavesTrigger();
/*    */   
/*    */   public static void register(IEventBus eventBus) {
/* 49 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)OBTAIN_BELLY);
/* 50 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)UNLOCK_ABILITY);
/* 51 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)ENCYCLOPEDIA_COMPLETION);
/* 52 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)CONSUME_DEVIL_FRUIT);
/* 53 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)MOOTEOROLOGIST);
/* 54 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)SUBTLE_TWEAKS);
/* 55 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)YOMI_REVIVE);
/* 56 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)COMPLETE_CHALLENGE);
/* 57 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)UNLOCK_CHALLENGE);
/* 58 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)OBTAIN_DORIKI);
/* 59 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)OBTAIN_BOUNTY);
/* 60 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)OBTAIN_LOYALTY);
/* 61 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)SELECT_FACTION);
/* 62 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)SELECT_STYLE);
/* 63 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)SELECT_RACE);
/* 64 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)SET_CREW_CAPTAIN);
/* 65 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)LEAVE_CREW);
/* 66 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)JOIN_CREW);
/* 67 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)COMPLETE_QUEST);
/* 68 */     CriteriaTriggers.func_192118_a((ICriterionTrigger)FREED_SLAVES);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */