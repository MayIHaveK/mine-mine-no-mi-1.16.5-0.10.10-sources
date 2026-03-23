/*    */ package xyz.pixelatedw.mineminenomi.items;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.item.BlockNamedItem;
/*    */ import net.minecraft.item.Item;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModBlocks;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModCreativeTabs;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModFoods;
/*    */ 
/*    */ public class TangerineItem extends BlockNamedItem {
/*    */   public TangerineItem() {
/* 11 */     super((Block)ModBlocks.TANGERINE_CROP.get(), new Item.Properties().func_200916_a(ModCreativeTabs.MISC).func_221540_a(ModFoods.TANGERINE));
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */