/*    */ package xyz.pixelatedw.mineminenomi.entities.projectiles.artofweather;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.world.World;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.AbilityCore;
/*    */ import xyz.pixelatedw.mineminenomi.api.abilities.IAbility;
/*    */ 
/*    */ public class ThunderBallProjectile extends WeatherBallProjectile {
/*    */   public ThunderBallProjectile(EntityType<? extends Entity> type, World world) {
/* 12 */     super(type, world);
/*    */   }
/*    */   
/*    */   public ThunderBallProjectile(World world, LivingEntity player, AbilityCore<? extends IAbility> core) {
/* 16 */     super((EntityType<? extends Entity>)ArtOfWeatherProjectiles.THUNDER_BALL.get(), world, player, core);
/* 18 */     setDamage(2.0F);
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */