/*    */ package xyz.pixelatedw.mineminenomi.world.features.configs;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.world.gen.feature.IFeatureConfig;
/*    */ 
/*    */ public class SizedBlockStateFeatureConfig implements IFeatureConfig {
/*  9 */   public static final Codec<SizedBlockStateFeatureConfig> CODEC = RecordCodecBuilder.create(codec -> 
/* 10 */       codec.group((App)
/* 11 */         BlockState.field_235877_b_.fieldOf("state").forGetter(config -> config.state), 
/* 12 */         (App)Codec.intRange(0, 10).orElse(Integer.valueOf(2)).fieldOf("size").forGetter(config -> config.size))
/* 13 */       .apply((Applicative)codec, SizedBlockStateFeatureConfig::new));
/*    */   
/*    */   public final BlockState state;
/*    */   
/*    */   public final int size;
/*    */   
/*    */   public SizedBlockStateFeatureConfig(BlockState state, int size) {
/* 20 */     this.state = state;
/* 21 */     this.size = size;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */