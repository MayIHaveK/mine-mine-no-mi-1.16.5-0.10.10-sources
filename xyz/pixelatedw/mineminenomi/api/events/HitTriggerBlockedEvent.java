/*    */ package xyz.pixelatedw.mineminenomi.api.events;
/*    */ 
/*    */ import net.minecraftforge.eventbus.api.Event;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ 
/*    */ public class HitTriggerBlockedEvent extends Event {
/*    */   private IAbility ability;
/*    */   
/*    */   public HitTriggerBlockedEvent(IAbility ability) {
/* 10 */     this.ability = ability;
/*    */   }
/*    */   
/*    */   public IAbility getAbility() {
/* 14 */     return this.ability;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */