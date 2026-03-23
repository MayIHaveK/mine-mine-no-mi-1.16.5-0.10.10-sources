/*    */ package xyz.pixelatedw.mineminenomi.api.events.ability;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraftforge.eventbus.api.Cancelable;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.Ability;
/*    */ 
/*    */ @Cancelable
/*    */ public class AbilityCanUseEvent extends AbilityEvent {
/*    */   public AbilityCanUseEvent(PlayerEntity player, Ability ability) {
/* 12 */     super((LivingEntity)player, ability);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */