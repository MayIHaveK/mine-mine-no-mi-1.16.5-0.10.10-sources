/*    */ package xyz.pixelatedw.mineminenomi.particles.effects.gasu;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.particles.ParticleType;
/*    */ import net.minecraft.world.World;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModParticleTypes;
/*    */ import xyz.pixelatedw.mineminenomi.particles.data.SimpleParticleData;
/*    */ import xyz.pixelatedw.mineminenomi.particles.effects.ParticleEffect;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class GasRobeParticleEffect extends ParticleEffect<ParticleEffect.NoDetails> {
/*    */   public void spawn(Entity entity, World world, double posX, double posY, double posZ, ParticleEffect.NoDetails details) {
/* 14 */     for (int i = 0; i < 5; i++) {
/* 15 */       double offsetX = WyHelper.randomDouble() / 3.0D;
/* 16 */       double offsetY = WyHelper.randomDouble() / 3.0D;
/* 17 */       double offsetZ = WyHelper.randomDouble() / 3.0D;
/* 19 */       SimpleParticleData data = new SimpleParticleData((ParticleType)ModParticleTypes.GASU.get());
/* 20 */       data.setLife(5);
/* 21 */       data.setSize(2.0F);
/* 22 */       world.func_195590_a(data, true, posX + offsetX, posY + offsetY, posZ + offsetZ, 0.0D, 0.0D, 0.0D);
/*    */     } 
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */