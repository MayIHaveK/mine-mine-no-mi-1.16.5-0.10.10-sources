/*     */ package xyz.pixelatedw.mineminenomi.datagen.tags;
/*     */ 
/*     */ import net.minecraft.data.BlockTagsProvider;
/*     */ import net.minecraft.data.DataGenerator;
/*     */ import net.minecraft.data.ItemTagsProvider;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.tags.ITag;
/*     */ import net.minecraftforge.common.data.ExistingFileHelper;
/*     */ import xyz.pixelatedw.mineminenomi.api.enums.FruitType;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModItems;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModTags;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModValues;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModWeapons;
/*     */ import xyz.pixelatedw.mineminenomi.items.AkumaNoMiItem;
/*     */ 
/*     */ public class ModItemTagsDataGen extends ItemTagsProvider {
/*     */   public ModItemTagsDataGen(DataGenerator generator, BlockTagsProvider blockTagsProvider, ExistingFileHelper existingFileHelper) {
/*  18 */     super(generator, blockTagsProvider, "mineminenomi", existingFileHelper);
/*     */   }
/*     */   
/*     */   public void func_200432_c() {
/*  23 */     func_240522_a_((ITag.INamedTag)ModTags.Items.KAIROSEKI).func_240534_a_(new Item[] { (Item)ModItems.KAIROSEKI.get(), (Item)ModItems.KAIROSEKI_BULLET.get(), (Item)ModItems.KAIROSEKI_HANDCUFFS.get(), (Item)ModItems.KAIROSEKI_NET.get(), (Item)ModItems.DENSE_KAIROSEKI.get() });
/*  24 */     func_240521_a_((ITag.INamedTag)ModTags.Blocks.KAIROSEKI, (ITag.INamedTag)ModTags.Items.KAIROSEKI);
/*  26 */     func_240522_a_((ITag.INamedTag)ModTags.Items.MAGNETIC).func_240534_a_(new Item[] { 
/*  26 */           Items.field_151042_j, Items.field_221552_E, Items.field_221698_bk, Items.field_191525_da, Items.field_221790_de, Items.field_221805_eM, Items.field_221844_ef, Items.field_222013_iM, Items.field_222089_ms, Items.field_221862_eo, 
/*  26 */           Items.field_151143_au, Items.field_151108_aI, Items.field_151095_cc, Items.field_151109_aJ, Items.field_151140_bW, Items.field_151142_bV, Items.field_221742_cg, Items.field_151036_c, Items.field_151019_K, Items.field_151035_b, 
/*  26 */           Items.field_151037_a, Items.field_151040_l, Items.field_151133_ar, Items.field_151111_aL, Items.field_185159_cQ, Items.field_151033_d, Items.field_151028_Y, Items.field_151030_Z, Items.field_151165_aa, Items.field_151167_ab, 
/*  26 */           Items.field_151138_bX, Items.field_151097_aZ, Items.field_234729_dO_, (Item)
/*     */           
/*  60 */           ModItems.NORMAL_HANDCUFFS.get(), (Item)
/*  61 */           ModItems.EXPLOSIVE_HANDCUFFS.get(), (Item)
/*  62 */           ModItems.TIER_2_BOX.get(), (Item)
/*  63 */           ModItems.BULLET.get(), (Item)
/*  64 */           ModItems.CANNON_BALL.get(), (Item)
/*  65 */           ModWeapons.MARINE_SWORD.get(), (Item)
/*  66 */           ModWeapons.PIRATE_CUTLASS.get(), 
/*  66 */           (Item)
/*  67 */           ModWeapons.PIPE.get(), (Item)
/*  68 */           ModWeapons.SCISSORS.get(), (Item)
/*  69 */           ModWeapons.KIKOKU.get(), (Item)
/*  70 */           ModWeapons.KIRIBACHI.get(), (Item)
/*  71 */           ModWeapons.YORU.get(), (Item)
/*  72 */           ModWeapons.MURAKUMOGIRI.get(), (Item)
/*  73 */           ModWeapons.HOOK.get(), (Item)
/*  74 */           ModWeapons.TONFA.get(), (Item)
/*  75 */           ModWeapons.BANDIT_KNIFE.get(), (Item)
/*  76 */           ModWeapons.BANDIT_KNIFE.get(), 
/*  76 */           (Item)
/*  77 */           ModWeapons.MIHAWKS_KNIFE.get(), (Item)
/*  78 */           ModWeapons.SANDAI_KITETSU.get(), (Item)
/*  79 */           ModWeapons.WADO_ICHIMONJI.get(), (Item)
/*  80 */           ModWeapons.NIDAI_KITETSU.get(), (Item)
/*  81 */           ModWeapons.SHUSUI.get(), (Item)
/*  82 */           ModWeapons.ENMA.get(), (Item)
/*  83 */           ModWeapons.AME_NO_HABAKIRI.get(), (Item)
/*  84 */           ModWeapons.SOUL_SOLID.get(), (Item)
/*  85 */           ModWeapons.DURANDAL.get(), (Item)
/*  86 */           ModWeapons.MACE.get(), 
/*  86 */           (Item)
/*  87 */           ModWeapons.DAISENSO.get(), (Item)
/*  88 */           ModWeapons.ACE.get(), (Item)
/*  89 */           ModWeapons.MOGURA.get(), (Item)
/*  90 */           ModWeapons.DALTONS_SPADE.get(), (Item)
/*  91 */           ModWeapons.FLINTLOCK.get(), (Item)
/*  92 */           ModWeapons.SENRIKU.get(), (Item)
/*  93 */           ModWeapons.BAZOOKA.get(), (Item)
/*  94 */           ModWeapons.WALKER.get(), (Item)
/*  95 */           ModWeapons.KATANA.get(), (Item)
/*  96 */           ModWeapons.BROADSWORD.get(), 
/*  96 */           (Item)
/*  97 */           ModWeapons.SPEAR.get(), (Item)
/*  98 */           ModWeapons.CLEAVER.get(), (Item)
/*  99 */           ModWeapons.DAGGER.get(), (Item)
/* 100 */           ModWeapons.BISENTO.get(), (Item)
/* 101 */           ModWeapons.AXE.get(), (Item)
/* 102 */           ModWeapons.CUTLASS.get(), (Item)
/* 103 */           ModWeapons.SAMEKIRI_BOCHO.get(), (Item)
/* 104 */           ModWeapons.CAT_CLAWS.get(), (Item)
/* 105 */           ModWeapons.GRYPHON.get() });
/* 107 */     func_240522_a_((ITag.INamedTag)ModTags.Items.RUSTY).func_240531_a_((ITag.INamedTag)ModTags.Items.MAGNETIC);
/* 108 */     func_240521_a_((ITag.INamedTag)ModTags.Blocks.RUSTY, (ITag.INamedTag)ModTags.Items.RUSTY);
/* 110 */     ModValues.DEVIL_FRUITS.stream().filter(fruit -> (fruit.getType() == FruitType.PARAMECIA)).forEach(fruit -> func_240522_a_((ITag.INamedTag)ModTags.Items.PARAMECIA).func_240532_a_(fruit));
/* 111 */     ModValues.DEVIL_FRUITS.stream().filter(fruit -> (fruit.getType() == FruitType.LOGIA)).forEach(fruit -> func_240522_a_((ITag.INamedTag)ModTags.Items.LOGIA).func_240532_a_(fruit));
/* 112 */     ModValues.DEVIL_FRUITS.stream().filter(fruit -> (fruit.getType() == FruitType.ZOAN || fruit.getType() == FruitType.ANCIENT_ZOAN || fruit.getType() == FruitType.MYTHICAL_ZOAN)).forEach(fruit -> 
/* 113 */         func_240522_a_((ITag.INamedTag)ModTags.Items.ZOAN).func_240532_a_(fruit));
/* 114 */     func_240522_a_((ITag.INamedTag)ModTags.Items.DEVIL_FRUIT).func_240531_a_((ITag.INamedTag)ModTags.Items.PARAMECIA).func_240531_a_((ITag.INamedTag)ModTags.Items.LOGIA).func_240531_a_((ITag.INamedTag)ModTags.Items.ZOAN);
/* 116 */     func_240522_a_((ITag.INamedTag)ModTags.Items.SUPREME_GRADE).func_240534_a_(new Item[] { (Item)
/* 117 */           ModWeapons.YORU.get(), (Item)
/* 118 */           ModWeapons.MURAKUMOGIRI.get(), (Item)
/* 119 */           ModWeapons.ACE.get() });
/* 122 */     func_240522_a_((ITag.INamedTag)ModTags.Items.GREAT_GRADE).func_240534_a_(new Item[] { (Item)
/* 123 */           ModWeapons.NIDAI_KITETSU.get(), (Item)
/* 124 */           ModWeapons.WADO_ICHIMONJI.get(), (Item)
/* 125 */           ModWeapons.ENMA.get(), (Item)
/* 126 */           ModWeapons.SHUSUI.get(), (Item)
/* 127 */           ModWeapons.AME_NO_HABAKIRI.get() });
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */