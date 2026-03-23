/*    */ package xyz.pixelatedw.mineminenomi.particles.effects.toriphoenix;
/*    */ 
/*    */ import java.util.Random;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.particles.ParticleType;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.world.World;
/*    */ import xyz.pixelatedw.mineminenomi.init.ModParticleTypes;
/*    */ import xyz.pixelatedw.mineminenomi.particles.data.SimpleParticleData;
/*    */ import xyz.pixelatedw.mineminenomi.particles.effects.ParticleEffect;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*    */ 
/*    */ public class TenseiNoSoen2ParticleEffect extends ParticleEffect<ParticleEffect.NoDetails> {
/*    */   public void spawn(Entity entity, World world, double posX, double posY, double posZ, ParticleEffect.NoDetails details) {
/* 19 */     double t = 0.0D;
/* 21 */     Random rand = world.field_73012_v;
/* 23 */     while (t < 3.0D) {
/* 25 */       t += 0.3141592653589793D;
/* 27 */       for (double theta = 0.0D; theta <= 12.566370614359172D; theta += 0.19634954084936207D) {
/* 29 */         double x = t * Math.cos(theta);
/* 30 */         double y = (double)rand.nextInt(1);
/* 31 */         double z = t * Math.sin(theta);
/* 33 */         double motionX = x / 4.0D;
/* 34 */         double motionY = 0.05D + (double)MathHelper.func_76135_e((float)WyHelper.randomDouble() / 12.0F);
/* 35 */         double motionZ = z / 4.0D;
/* 37 */         SimpleParticleData data = new SimpleParticleData((ParticleType)ModParticleTypes.BLUE_FLAME.get());
/* 38 */         data.setLife(20);
/* 39 */         data.setSize(2.0F);
/* 40 */         data.setMotion(motionX, motionY, motionZ);
/* 41 */         world.func_195590_a(data, true, posX + x * 1.25D + WyHelper.randomDouble(), posY + 0.5D + y, posZ + z * 1.25D + WyHelper.randomDouble(), 0.0D, 0.0D, 0.0D);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */