/*    */ package xyz.pixelatedw.mineminenomi.items.armors;
/*    */ 
/*    */ import net.minecraft.inventory.EquipmentSlotType;
/*    */ import net.minecraft.item.IDyeableArmorItem;
/*    */ 
/*    */ public class ModDyeableArmorItem extends ModArmorItem implements IDyeableArmorItem {
/*    */   public ModDyeableArmorItem(String name, EquipmentSlotType type) {
/*  8 */     super(name, type, false);
/*    */   }
/*    */   
/*    */   public ModDyeableArmorItem(String name, EquipmentSlotType type, boolean hasOverlay) {
/* 12 */     super(name, type, hasOverlay);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */