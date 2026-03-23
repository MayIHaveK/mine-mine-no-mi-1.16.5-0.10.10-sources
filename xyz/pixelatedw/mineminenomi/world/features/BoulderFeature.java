/*    */ package xyz.pixelatedw.mineminenomi.world.features;
/*    */ 
/*    */ import java.util.Random;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.ISeedReader;
/*    */ import net.minecraft.world.gen.ChunkGenerator;
/*    */ import net.minecraft.world.gen.feature.Feature;
/*    */ import net.minecraft.world.gen.feature.IFeatureConfig;
/*    */ import xyz.pixelatedw.mineminenomi.world.features.configs.SizedBlockStateFeatureConfig;
/*    */ 
/*    */ public class BoulderFeature extends Feature<SizedBlockStateFeatureConfig> {
/*    */   public BoulderFeature() {
/* 13 */     super(SizedBlockStateFeatureConfig.CODEC);
/*    */   }
/*    */   
/*    */   public boolean place(ISeedReader world, ChunkGenerator chunkGen, Random random, BlockPos pos, SizedBlockStateFeatureConfig config) /* Patched from JD-Core V0 */{
/*    */     for (;;)
/*    */     {
/* 22 */       if (pos.func_177956_o() > 3)
/*    */       {
/* 23 */         if (!world.func_175623_d(pos.func_177977_b()))
/*    */         {
/* 27 */           Block block = world.func_180495_p(pos.func_177977_b()).func_177230_c();
/* 28 */           if (!func_227250_b_(block) && !func_227249_a_(block)) {}
/*    */         }
/*    */       }
/*    */       else
/*    */       {
/* 33 */         if (pos.func_177956_o() <= 3) {
/* 34 */           return false;
/*    */         }
/* 37 */         for (int l = 0; l < 3; l++)
/*    */         {
/* 38 */           int i = random.nextInt(config.size);
/* 39 */           int j = random.nextInt(config.size);
/* 40 */           int k = random.nextInt(config.size);
/* 41 */           float f = (i + j + k) * 0.333F + 0.5F;
/* 43 */           for (BlockPos blockpos : BlockPos.func_218278_a(pos.func_177982_a(-i, -j, -k), pos.func_177982_a(i, j, k))) {
/* 44 */             if (blockpos.func_177951_i(pos) <= f * f) {
/* 45 */               world.func_180501_a(blockpos, config.state, 4);
/*    */             }
/*    */           }
/* 49 */           pos = pos.func_177982_a(-1 + random.nextInt(2), -random.nextInt(2), -1 + random.nextInt(2));
/*    */         }
/* 52 */         return true;
/*    */       }
/* 55 */       pos = pos.func_177977_b();
/*    */     }
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */