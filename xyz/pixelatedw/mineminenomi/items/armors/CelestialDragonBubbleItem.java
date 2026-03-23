/*    */ package xyz.pixelatedw.mineminenomi.items.armors;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.inventory.EquipmentSlotType;
/*    */ import net.minecraft.item.DyeableArmorItem;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraftforge.api.distmarker.Dist;
/*    */ import net.minecraftforge.api.distmarker.OnlyIn;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModArmors;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModCreativeTabs;
/*    */ import xyz.pixelatedw.mineminenomi.models.armors.CelestialDragonBubbleModel;
/*    */ 
/*    */ public class CelestialDragonBubbleItem extends DyeableArmorItem {
/*    */   public CelestialDragonBubbleItem() {
/* 20 */     super(ModArmors.CELESTIAL_DRAGON_BUBBLE_MATERIAL, EquipmentSlotType.HEAD, new Item.Properties().func_200916_a(ModCreativeTabs.EQUIPMENT));
/*    */   }
/*    */   
/*    */   @OnlyIn(Dist.CLIENT)
/*    */   @Nullable
/*    */   public <A extends net.minecraft.client.renderer.entity.model.BipedModel<?>> A getArmorModel(LivingEntity entityLiving, ItemStack itemStack, EquipmentSlotType armorSlot, A _default) {
/* 27 */     return (A)new CelestialDragonBubbleModel();
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String getArmorTexture(ItemStack itemStack, Entity entity, EquipmentSlotType slot, String type) {
/* 35 */     return String.format("%s:textures/models/armor/celestial_dragon_bubble%s.png", "mineminenomi", (type == null) ? "" : String.format("_%s", type));
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */