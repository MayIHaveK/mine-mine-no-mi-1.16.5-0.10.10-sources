/*    */ package xyz.pixelatedw.mineminenomi.api.events.ability;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraftforge.event.entity.player.PlayerEvent;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.devilfruit.IDevilFruit;
/*    */ 
/*    */ public class YomiTriggerEvent extends PlayerEvent {
/*    */   public IDevilFruit oldPlayerData;
/*    */   
/*    */   public IDevilFruit newPlayerData;
/*    */   
/*    */   public YomiTriggerEvent(PlayerEntity player, IDevilFruit oldPlayerData, IDevilFruit newPlayerData) {
/* 13 */     super(player);
/* 14 */     this.oldPlayerData = oldPlayerData;
/* 15 */     this.newPlayerData = newPlayerData;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */