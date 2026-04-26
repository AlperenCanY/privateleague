/*     */ package com.badlogic.gdx.graphics.g3d.particles;
/*     */ 
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Quaternion;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.math.collision.BoundingBox;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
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
/*     */ 
/*     */ public class ParticleEffect
/*     */   implements Disposable, ResourceData.Configurable
/*     */ {
/*     */   private Array<ParticleController> controllers;
/*     */   private BoundingBox bounds;
/*     */   
/*     */   public ParticleEffect() {
/*  36 */     this.controllers = new Array(true, 3, ParticleController.class);
/*     */   }
/*     */   
/*     */   public ParticleEffect(ParticleEffect effect) {
/*  40 */     this.controllers = new Array(true, effect.controllers.size);
/*  41 */     for (int i = 0, n = effect.controllers.size; i < n; i++)
/*  42 */       this.controllers.add(((ParticleController)effect.controllers.get(i)).copy()); 
/*     */   }
/*     */   
/*     */   public ParticleEffect(ParticleController... emitters) {
/*  46 */     this.controllers = new Array((Object[])emitters);
/*     */   }
/*     */   
/*     */   public void init() {
/*  50 */     for (int i = 0, n = this.controllers.size; i < n; i++)
/*  51 */       ((ParticleController)this.controllers.get(i)).init(); 
/*     */   }
/*     */   
/*     */   public void start() {
/*  55 */     for (int i = 0, n = this.controllers.size; i < n; i++)
/*  56 */       ((ParticleController)this.controllers.get(i)).start(); 
/*     */   }
/*     */   
/*     */   public void end() {
/*  60 */     for (int i = 0, n = this.controllers.size; i < n; i++)
/*  61 */       ((ParticleController)this.controllers.get(i)).end(); 
/*     */   }
/*     */   
/*     */   public void reset() {
/*  65 */     for (int i = 0, n = this.controllers.size; i < n; i++)
/*  66 */       ((ParticleController)this.controllers.get(i)).reset(); 
/*     */   }
/*     */   
/*     */   public void update() {
/*  70 */     for (int i = 0, n = this.controllers.size; i < n; i++)
/*  71 */       ((ParticleController)this.controllers.get(i)).update(); 
/*     */   }
/*     */   
/*     */   public void update(float deltaTime) {
/*  75 */     for (int i = 0, n = this.controllers.size; i < n; i++)
/*  76 */       ((ParticleController)this.controllers.get(i)).update(deltaTime); 
/*     */   }
/*     */   
/*     */   public void draw() {
/*  80 */     for (int i = 0, n = this.controllers.size; i < n; i++)
/*  81 */       ((ParticleController)this.controllers.get(i)).draw(); 
/*     */   }
/*     */   
/*     */   public boolean isComplete() {
/*  85 */     for (int i = 0, n = this.controllers.size; i < n; i++) {
/*  86 */       if (!((ParticleController)this.controllers.get(i)).isComplete()) {
/*  87 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  91 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTransform(Matrix4 transform) {
/*  96 */     for (int i = 0, n = this.controllers.size; i < n; i++) {
/*  97 */       ((ParticleController)this.controllers.get(i)).setTransform(transform);
/*     */     }
/*     */   }
/*     */   
/*     */   public void rotate(Quaternion rotation) {
/* 102 */     for (int i = 0, n = this.controllers.size; i < n; i++) {
/* 103 */       ((ParticleController)this.controllers.get(i)).rotate(rotation);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotate(Vector3 axis, float angle) {
/* 110 */     for (int i = 0, n = this.controllers.size; i < n; i++) {
/* 111 */       ((ParticleController)this.controllers.get(i)).rotate(axis, angle);
/*     */     }
/*     */   }
/*     */   
/*     */   public void translate(Vector3 translation) {
/* 116 */     for (int i = 0, n = this.controllers.size; i < n; i++) {
/* 117 */       ((ParticleController)this.controllers.get(i)).translate(translation);
/*     */     }
/*     */   }
/*     */   
/*     */   public void scale(float scaleX, float scaleY, float scaleZ) {
/* 122 */     for (int i = 0, n = this.controllers.size; i < n; i++) {
/* 123 */       ((ParticleController)this.controllers.get(i)).scale(scaleX, scaleY, scaleZ);
/*     */     }
/*     */   }
/*     */   
/*     */   public void scale(Vector3 scale) {
/* 128 */     for (int i = 0, n = this.controllers.size; i < n; i++) {
/* 129 */       ((ParticleController)this.controllers.get(i)).scale(scale.x, scale.y, scale.z);
/*     */     }
/*     */   }
/*     */   
/*     */   public Array<ParticleController> getControllers() {
/* 134 */     return this.controllers;
/*     */   }
/*     */ 
/*     */   
/*     */   public ParticleController findController(String name) {
/* 139 */     for (int i = 0, n = this.controllers.size; i < n; i++) {
/* 140 */       ParticleController emitter = (ParticleController)this.controllers.get(i);
/* 141 */       if (emitter.name.equals(name)) return emitter; 
/*     */     } 
/* 143 */     return null;
/*     */   }
/*     */   
/*     */   public void dispose() {
/* 147 */     for (int i = 0, n = this.controllers.size; i < n; i++) {
/* 148 */       ((ParticleController)this.controllers.get(i)).dispose();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public BoundingBox getBoundingBox() {
/* 154 */     if (this.bounds == null) this.bounds = new BoundingBox();
/*     */     
/* 156 */     BoundingBox bounds = this.bounds;
/* 157 */     bounds.inf();
/* 158 */     for (Array.ArrayIterator<ParticleController> arrayIterator = this.controllers.iterator(); arrayIterator.hasNext(); ) { ParticleController emitter = arrayIterator.next();
/* 159 */       bounds.ext(emitter.getBoundingBox()); }
/* 160 */      return bounds;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBatch(Array<ParticleBatch<?>> batches) {
/* 166 */     for (Array.ArrayIterator<ParticleController> arrayIterator = this.controllers.iterator(); arrayIterator.hasNext(); ) { ParticleController controller = arrayIterator.next();
/* 167 */       for (Array.ArrayIterator<ParticleBatch> arrayIterator1 = batches.iterator(); arrayIterator1.hasNext(); ) { ParticleBatch<?> batch = arrayIterator1.next();
/* 168 */         if (controller.renderer.setBatch(batch))
/*     */           break;  }
/*     */        }
/*     */   
/*     */   }
/*     */   public ParticleEffect copy() {
/* 174 */     return new ParticleEffect(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(AssetManager assetManager, ResourceData data) {
/* 179 */     for (Array.ArrayIterator<ParticleController> arrayIterator = this.controllers.iterator(); arrayIterator.hasNext(); ) { ParticleController controller = arrayIterator.next();
/* 180 */       controller.save(assetManager, data); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(AssetManager assetManager, ResourceData data) {
/* 186 */     int i = 0;
/* 187 */     for (Array.ArrayIterator<ParticleController> arrayIterator = this.controllers.iterator(); arrayIterator.hasNext(); ) { ParticleController controller = arrayIterator.next();
/* 188 */       controller.load(assetManager, data); }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\ParticleEffect.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */