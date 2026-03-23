/*    */ package xyz.pixelatedw.mineminenomi.entities.mobs.goals;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.entity.CreatureEntity;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityPredicate;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.goal.HurtByTargetGoal;
/*    */ 
/*    */ public class FactionHurtByTargetGoal extends HurtByTargetGoal {
/*    */   @Nullable
/*    */   private Predicate<Entity> factionPredicate;
/*    */   
/*    */   public FactionHurtByTargetGoal(CreatureEntity entity, @Nullable Predicate<Entity> factionPredicate, Class<?>... exclude) {
/* 16 */     super(entity, exclude);
/* 17 */     this.factionPredicate = factionPredicate;
/*    */   }
/*    */   
/*    */   public boolean func_75253_b() {
/* 22 */     if (this.factionPredicate != null && !this.factionPredicate.test(this.field_188509_g))
/* 23 */       return false; 
/* 25 */     return super.func_75253_b();
/*    */   }
/*    */   
/*    */   protected boolean func_220777_a(@Nullable LivingEntity potentialTarget, EntityPredicate targetPredicate) {
/* 30 */     if (this.factionPredicate != null && this.factionPredicate.test(potentialTarget))
/* 31 */       return super.func_220777_a(potentialTarget, targetPredicate); 
/* 33 */     return false;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */