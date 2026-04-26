/*     */ package com.badlogic.gdx.graphics.g3d.particles;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g3d.Renderable;
/*     */ import com.badlogic.gdx.graphics.g3d.RenderableProvider;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Pool;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ParticleSystem
/*     */   implements RenderableProvider
/*     */ {
/*     */   private static ParticleSystem instance;
/*     */   private Array<ParticleBatch<?>> batches;
/*     */   private Array<ParticleEffect> effects;
/*     */   
/*     */   @Deprecated
/*     */   public static ParticleSystem get() {
/*  34 */     if (instance == null) instance = new ParticleSystem(); 
/*  35 */     return instance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ParticleSystem() {
/*  42 */     this.batches = new Array();
/*  43 */     this.effects = new Array();
/*     */   }
/*     */   
/*     */   public void add(ParticleBatch<?> batch) {
/*  47 */     this.batches.add(batch);
/*     */   }
/*     */   
/*     */   public void add(ParticleEffect effect) {
/*  51 */     this.effects.add(effect);
/*     */   }
/*     */   
/*     */   public void remove(ParticleEffect effect) {
/*  55 */     this.effects.removeValue(effect, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeAll() {
/*  60 */     this.effects.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/*  65 */     for (Array.ArrayIterator<ParticleEffect> arrayIterator = this.effects.iterator(); arrayIterator.hasNext(); ) { ParticleEffect effect = arrayIterator.next();
/*  66 */       effect.update(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void updateAndDraw() {
/*  71 */     for (Array.ArrayIterator<ParticleEffect> arrayIterator = this.effects.iterator(); arrayIterator.hasNext(); ) { ParticleEffect effect = arrayIterator.next();
/*  72 */       effect.update();
/*  73 */       effect.draw(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void update(float deltaTime) {
/*  78 */     for (Array.ArrayIterator<ParticleEffect> arrayIterator = this.effects.iterator(); arrayIterator.hasNext(); ) { ParticleEffect effect = arrayIterator.next();
/*  79 */       effect.update(deltaTime); }
/*     */   
/*     */   }
/*     */   public void updateAndDraw(float deltaTime) {
/*  83 */     for (Array.ArrayIterator<ParticleEffect> arrayIterator = this.effects.iterator(); arrayIterator.hasNext(); ) { ParticleEffect effect = arrayIterator.next();
/*  84 */       effect.update(deltaTime);
/*  85 */       effect.draw(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void begin() {
/*  91 */     for (Array.ArrayIterator<ParticleBatch> arrayIterator = this.batches.iterator(); arrayIterator.hasNext(); ) { ParticleBatch<?> batch = arrayIterator.next();
/*  92 */       batch.begin(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void draw() {
/*  97 */     for (Array.ArrayIterator<ParticleEffect> arrayIterator = this.effects.iterator(); arrayIterator.hasNext(); ) { ParticleEffect effect = arrayIterator.next();
/*  98 */       effect.draw(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void end() {
/* 104 */     for (Array.ArrayIterator<ParticleBatch> arrayIterator = this.batches.iterator(); arrayIterator.hasNext(); ) { ParticleBatch<?> batch = arrayIterator.next();
/* 105 */       batch.end(); }
/*     */   
/*     */   }
/*     */   
/*     */   public void getRenderables(Array<Renderable> renderables, Pool<Renderable> pool) {
/* 110 */     for (Array.ArrayIterator<ParticleBatch> arrayIterator = this.batches.iterator(); arrayIterator.hasNext(); ) { ParticleBatch<?> batch = arrayIterator.next();
/* 111 */       batch.getRenderables(renderables, pool); }
/*     */   
/*     */   }
/*     */   public Array<ParticleBatch<?>> getBatches() {
/* 115 */     return this.batches;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\ParticleSystem.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */