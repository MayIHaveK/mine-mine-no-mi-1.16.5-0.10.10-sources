/*    */ package xyz.pixelatedw.mineminenomi.api.abilities;
/*    */ 
/*    */ import net.minecraftforge.common.IExtensibleEnum;
/*    */ 
/*    */ public enum AbilityUnlock implements IExtensibleEnum {
/*  7 */   NONE, PROGRESSION, COMMAND;
/*    */   
/*    */   public static AbilityUnlock create(String name) {
/* 14 */     throw new IllegalStateException("Enum not extended");
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */