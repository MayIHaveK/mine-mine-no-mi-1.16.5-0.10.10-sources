/*    */ package xyz.pixelatedw.mineminenomi.api.events;
/*    */ 
/*    */ import java.awt.Color;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraftforge.event.entity.EntityEvent;
/*    */ 
/*    */ public class OutlineColorEvent extends EntityEvent {
/* 10 */   private Color color = Color.WHITE;
/*    */   
/*    */   public OutlineColorEvent(Entity entity) {
/* 14 */     super(entity);
/*    */   }
/*    */   
/*    */   public void setColor(Color color) {
/* 19 */     this.color = color;
/*    */   }
/*    */   
/*    */   public Color getColor() {
/* 24 */     return this.color;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */