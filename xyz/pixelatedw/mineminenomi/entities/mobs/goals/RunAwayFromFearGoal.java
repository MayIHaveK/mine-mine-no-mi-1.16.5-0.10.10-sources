/*     */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.util.EntityPredicates;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.IWorld;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ai.TickedGoal;
/*     */ import xyz.pixelatedw.mineminenomi.api.helpers.MobsHelper;
/*     */ import xyz.pixelatedw.mineminenomi.entities.mobs.OPEntity;
/*     */ import xyz.pixelatedw.mineminenomi.init.ModEntityPredicates;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ 
/*     */ public class RunAwayFromFearGoal extends TickedGoal<OPEntity> {
/*     */   private static final int COOLDOWN = 100;
/*     */   
/*     */   private int targetPosX;
/*     */   
/*     */   private int targetPosY;
/*     */   
/*     */   private int targetPosZ;
/*     */   
/*     */   private double speed;
/*     */   
/*     */   private LivingEntity target;
/*     */   
/*     */   private final Predicate<Entity> filter;
/*     */   
/*     */   public RunAwayFromFearGoal(OPEntity entity, double speed, double threatMultiplier) {
/*  29 */     super(entity);
/*  30 */     this.speed = speed;
/*  31 */     func_220684_a(EnumSet.of(Goal.Flag.MOVE));
/*  33 */     this
/*     */       
/*  36 */       .filter = EntityPredicates.field_188444_d.and(EntityPredicates.field_233583_f_).and(ModEntityPredicates.getEnemyFactions((LivingEntity)this.entity)).and(target -> {
/*  37 */           if (!(target instanceof LivingEntity))
/*  38 */             return false; 
/*  41 */           if (MobsHelper.shouldTarget((LivingEntity)entity).test(target))
/*  42 */             return false; 
/*  45 */           double entityThreatLevel = (double)MobsHelper.getThreatLevel((LivingEntity)entity);
/*  46 */           double targetThreatLevel = (double)MobsHelper.getThreatLevel((LivingEntity)target);
/*  48 */           if (targetThreatLevel > entityThreatLevel * threatMultiplier)
/*  49 */             return true; 
/*  52 */           return false;
/*     */         });
/*     */   }
/*     */   
/*     */   public boolean func_75250_a() {
/*  58 */     if (!this.entity.hasFear())
/*  59 */       return false; 
/*  62 */     if (WyHelper.isInChallengeDimension(this.entity.field_70170_p))
/*  63 */       return false; 
/*  66 */     if (this.entity.getDoriki() >= 6000.0D)
/*  67 */       return false; 
/*  70 */     if (getLastEndTick() != 0L && 
/*  71 */       !hasTimePassedSinceLastEnd(100.0F))
/*  72 */       return false; 
/*  77 */     Optional<LivingEntity> target = WyHelper.getNearbyLiving(this.entity.func_213303_ch(), (IWorld)this.entity.field_70170_p, 20.0D, this.filter)
/*  78 */       .stream()
/*  79 */       .findAny();
/*  81 */     if (target.isPresent()) {
/*  82 */       this.target = target.get();
/*  83 */       return true;
/*     */     } 
/*  86 */     func_75251_c();
/*  87 */     return false;
/*     */   }
/*     */   
/*     */   public void func_75249_e() {}
/*     */   
/*     */   public void func_75246_d() {
/*  96 */     if (this.target != null && this.target.func_70089_S() && this.entity.func_70661_as().func_75500_f()) {
/*  97 */       BlockPos targetPos = this.target.func_233580_cy_();
/*  98 */       this.targetPosX = (int)(this.entity.func_226277_ct_() - ((double)targetPos.func_177958_n() - this.entity.func_226277_ct_()));
/*  99 */       this.targetPosY = (int)(this.entity.func_226278_cu_() - ((double)targetPos.func_177956_o() - this.entity.func_226278_cu_()));
/* 100 */       this.targetPosZ = (int)(this.entity.func_226281_cx_() - ((double)targetPos.func_177952_p() - this.entity.func_226281_cx_()));
/* 101 */       this.entity.func_70661_as().func_75492_a((double)this.targetPosX, (double)this.targetPosY, (double)this.targetPosZ, this.speed);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean func_75253_b() {
/* 107 */     return (this.target != null && this.target.func_70089_S() && this.entity.func_70032_d((Entity)this.target) < 40.0F);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */