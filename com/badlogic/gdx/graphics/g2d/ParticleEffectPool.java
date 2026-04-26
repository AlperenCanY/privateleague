/*    */ package com.badlogic.gdx.graphics.g2d;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Array;
/*    */ import com.badlogic.gdx.utils.Pool;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ParticleEffectPool
/*    */   extends Pool<ParticleEffectPool.PooledEffect>
/*    */ {
/*    */   private final ParticleEffect effect;
/*    */   
/*    */   public ParticleEffectPool(ParticleEffect effect, int initialCapacity, int max) {
/* 27 */     super(initialCapacity, max);
/* 28 */     this.effect = effect;
/*    */   }
/*    */   
/*    */   protected PooledEffect newObject() {
/* 32 */     PooledEffect pooledEffect = new PooledEffect(this.effect);
/* 33 */     pooledEffect.start();
/* 34 */     return pooledEffect;
/*    */   }
/*    */   
/*    */   public void free(PooledEffect effect) {
/* 38 */     super.free(effect);
/*    */     
/* 40 */     effect.reset(false);
/* 41 */     if (effect.xSizeScale != this.effect.xSizeScale || effect.ySizeScale != this.effect.ySizeScale || effect.motionScale != this.effect.motionScale) {
/* 42 */       Array<ParticleEmitter> emitters = effect.getEmitters();
/* 43 */       Array<ParticleEmitter> templateEmitters = this.effect.getEmitters();
/* 44 */       for (int i = 0; i < emitters.size; i++) {
/* 45 */         ParticleEmitter emitter = (ParticleEmitter)emitters.get(i);
/* 46 */         ParticleEmitter templateEmitter = (ParticleEmitter)templateEmitters.get(i);
/* 47 */         emitter.matchSize(templateEmitter);
/* 48 */         emitter.matchMotion(templateEmitter);
/*    */       } 
/* 50 */       effect.xSizeScale = this.effect.xSizeScale;
/* 51 */       effect.ySizeScale = this.effect.ySizeScale;
/* 52 */       effect.motionScale = this.effect.motionScale;
/*    */     } 
/*    */   }
/*    */   
/*    */   public class PooledEffect extends ParticleEffect {
/*    */     PooledEffect(ParticleEffect effect) {
/* 58 */       super(effect);
/*    */     }
/*    */     
/*    */     public void free() {
/* 62 */       ParticleEffectPool.this.free(this);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\ParticleEffectPool.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */