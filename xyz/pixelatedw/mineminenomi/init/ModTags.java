/*    */ package xyz.pixelatedw.mineminenomi.init;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.tags.BlockTags;
/*    */ import net.minecraft.tags.EntityTypeTags;
/*    */ import net.minecraft.tags.ItemTags;
/*    */ import net.minecraft.util.ResourceLocation;
/*    */ import net.minecraftforge.common.Tags;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import xyz.pixelatedw.mineminenomi.data.MappedTag;
/*    */ 
/*    */ public class ModTags {
/*    */   public static void init() {
/* 46 */     Blocks.init();
/*    */     Items.init();
/* 65 */     Entities.init();
/*    */   }
/*    */   
/*    */   public static class Items {
/*    */     private static void init() {}
/*    */     
/*    */     public static final MappedTag<Item> IRON = new MappedTag<>(new ResourceLocation("mineminenomi", "iron_values"), "mapped_tags/items", ForgeRegistries.ITEMS);
/*    */     
/*    */     public static final MappedTag<Item> CONDUCTIVE = new MappedTag<>(new ResourceLocation("mineminenomi", "conductive_values"), "mapped_tags/items", ForgeRegistries.ITEMS);
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> KAIROSEKI = tag("kairoseki");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> MAGNETIC = tag("magnetic");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> RUSTY = tag("rusty");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> PARAMECIA = tag("paramecia");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> LOGIA = tag("logia");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> ZOAN = tag("zoan");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> DEVIL_FRUIT = tag("devil_fruit");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> MANGROVE_LOGS = tag("mangrove_logs");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> SUPREME_GRADE = tag("supreme_grade");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> GREAT_GRADE = tag("great_grade");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> FRUIT_REINCARNATION = tag("fruit_reincarnation");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Item> BANNED_ITEMS_CHALLANGES = tag("banned_items_challenges");
/*    */     
/*    */     private static Tags.IOptionalNamedTag<Item> tag(String id) {
/*    */       return ItemTags.createOptional(new ResourceLocation("mineminenomi", id));
/*    */     }
/*    */   }
/*    */   
/*    */   public static class Blocks {
/*    */     private static void init() {}
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Block> KAIROSEKI = tag("kairoseki");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Block> NO_PHASE = tag("nophase");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Block> RUSTY = tag("rusty");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Block> MANGROVE_LOGS = tag("mangrove_logs");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Block> LOGIA_BLOCK_PASS_HIE = tag("logia_block_pass/hie");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Block> LOGIA_BLOCK_PASS_GORO = tag("logia_block_pass/goro");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Block> LOGIA_BLOCK_PASS_PIKA = tag("logia_block_pass/pika");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Block> LOGIA_BLOCK_PASS_SUNA = tag("logia_block_pass/suna");
/*    */     
/*    */     public static final Tags.IOptionalNamedTag<Block> LOGIA_BLOCK_PASS_YUKI = tag("logia_block_pass/yuki");
/*    */     
/*    */     private static Tags.IOptionalNamedTag<Block> tag(String id) {
/*    */       return BlockTags.createOptional(new ResourceLocation("mineminenomi", id));
/*    */     }
/*    */   }
/*    */   
/*    */   public static class Entities {
/*    */     private static void init() {}
/*    */     
/* 68 */     public static final MappedTag<EntityType<?>> CONDUCTIVE = new MappedTag<>(new ResourceLocation("mineminenomi", "conductive_values"), "mapped_tags/entity_types", ForgeRegistries.ENTITIES);
/*    */     
/* 70 */     public static final Tags.IOptionalNamedTag<EntityType<?>> MAGNETIC = tag("magnetic");
/*    */     
/* 71 */     public static final Tags.IOptionalNamedTag<EntityType<?>> KAIROSEKI = tag("kairoseki");
/*    */     
/*    */     private static Tags.IOptionalNamedTag<EntityType<?>> tag(String id) {
/* 74 */       return EntityTypeTags.createOptional(new ResourceLocation("mineminenomi", id));
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */