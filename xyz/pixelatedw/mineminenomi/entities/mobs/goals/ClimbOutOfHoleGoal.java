/*     */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals;
/*     */ 
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MobEntity;
/*     */ import net.minecraft.util.math.AxisAlignedBB;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.GoalUtil;
/*     */ import xyz.pixelatedw.mineminenomi.api.entities.ai.TickedGoal;
/*     */ 
/*     */ public class ClimbOutOfHoleGoal extends TickedGoal<MobEntity> {
/*     */   private static final int COOLDOWN = 60;
/*     */   
/*     */   private LivingEntity target;
/*     */   
/*  15 */   private int blocksHeight = 0;
/*     */   
/*     */   private BlockPos targetPos;
/*     */   
/*     */   public ClimbOutOfHoleGoal(MobEntity entity) {
/*  19 */     super(entity);
/*     */   }
/*     */   
/*     */   public boolean func_75250_a() {
/*  24 */     if (!GoalUtil.hasAliveTarget(this.entity))
/*  25 */       return false; 
/*  28 */     if (!hasTimePassedSinceLastEnd(60.0F))
/*  29 */       return false; 
/*  32 */     this.target = this.entity.func_70638_az();
/*  34 */     if (this.target.func_226278_cu_() <= this.entity.func_226278_cu_())
/*  35 */       return false; 
/*  38 */     this.blocksHeight = GoalUtil.getFrontWallHeight((LivingEntity)this.entity);
/*  39 */     if (this.blocksHeight <= 0)
/*  40 */       return false; 
/*  43 */     BlockPos start = this.entity.func_233580_cy_();
/*  44 */     BlockPos check = start.func_177971_a(this.entity.func_174811_aO().func_176730_m());
/*  45 */     this.targetPos = check.func_177981_b(this.blocksHeight + 1);
/*  47 */     if (!canFit((LivingEntity)this.entity, this.targetPos))
/*  48 */       return false; 
/*  51 */     if (GoalUtil.hasSolidBlockAbove((LivingEntity)this.entity))
/*  52 */       return false; 
/*  55 */     if (!GoalUtil.hasBlockInFace((LivingEntity)this.entity))
/*  56 */       return false; 
/*  59 */     return true;
/*     */   }
/*     */   
/*     */   private boolean canFit(LivingEntity entity, BlockPos pos) {
/*  63 */     AxisAlignedBB entityAABB = entity.func_174813_aQ();
/*  64 */     AxisAlignedBB aabb = new AxisAlignedBB(
/*  65 */         (double)pos.func_177958_n() - entityAABB.func_216364_b(), 
/*  66 */         (double)(pos.func_177956_o() + 1) - entityAABB.func_216360_c(), 
/*  67 */         (double)pos.func_177952_p() - entityAABB.func_216362_d(), 
/*  68 */         (double)pos.func_177958_n() + entityAABB.func_216364_b(), 
/*  69 */         (double)pos.func_177956_o() + entityAABB.func_216360_c(), 
/*  70 */         (double)pos.func_177952_p() + entityAABB.func_216362_d());
/*  71 */     BlockPos.Mutable mutpos = new BlockPos.Mutable();
/*  72 */     for (int y = (int)aabb.field_72338_b + 1; (double)y < aabb.field_72337_e + 1.0D; y++) {
/*  73 */       for (int x = (int)aabb.field_72340_a - 1; (double)x < aabb.field_72336_d + 1.0D; x++) {
/*  74 */         for (int z = (int)aabb.field_72339_c - 1; (double)z < aabb.field_72334_f + 1.0D; z++) {
/*  75 */           mutpos.func_181079_c(x, y, z);
/*  77 */           if (!entity.field_70170_p.func_180495_p((BlockPos)mutpos).func_196958_f())
/*  78 */             return false; 
/*     */         } 
/*     */       } 
/*     */     } 
/*  84 */     return true;
/*     */   }
/*     */   
/*     */   public boolean func_75253_b() {
/*  89 */     return false;
/*     */   }
/*     */   
/*     */   public void func_75249_e() {
/*  94 */     super.func_75249_e();
/*  96 */     this.entity.func_174828_a(this.targetPos, this.entity.field_70177_z, this.entity.field_70125_A);
/*  97 */     this.entity.func_70661_as().func_75499_g();
/*     */   }
/*     */   
/*     */   public void func_75246_d() {
/* 102 */     super.func_75246_d();
/*     */   }
/*     */   
/*     */   public void func_75251_c() {
/* 107 */     super.func_75251_c();
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */