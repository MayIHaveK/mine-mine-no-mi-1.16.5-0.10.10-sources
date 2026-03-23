/*    */ package xyz.pixelatedw.mineminenomi.api.events.stats;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraftforge.event.entity.player.PlayerEvent;
/*    */ import xyz.pixelatedw.mineminenomi.api.enums.StatChangeSource;
/*    */ 
/*    */ public abstract class StatEvent extends PlayerEvent {
/*    */   private StatChangeSource source;
/*    */   
/*    */   public StatEvent(PlayerEntity entity, StatChangeSource source) {
/* 13 */     super(entity);
/* 14 */     this.source = source;
/*    */   }
/*    */   
/*    */   public StatChangeSource getSource() {
/* 19 */     return this.source;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */