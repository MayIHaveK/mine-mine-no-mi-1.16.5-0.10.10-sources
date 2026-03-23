/*    */ package xyz.pixelatedw.mineminenomi.api.protection.block;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.material.Material;
/*    */ import xyz.pixelatedw.mineminenomi.api.protection.BlockProtectionRule;
/*    */ 
/*    */ public class LiquidBlockProtectionRule extends BlockProtectionRule {
/*  9 */   public static final BlockProtectionRule INSTANCE = new BlockProtectionRule.Builder(new BlockProtectionRule[0])
/* 10 */     .addApprovedBlocks(new Block[] { Blocks.field_203198_aQ }).addApprovedMaterials(new Material[] { Material.field_151586_h, Material.field_151587_i }).build();
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */