/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.ParticleEffect;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureAtlas;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ParticleEffectActor
/*     */   extends Actor
/*     */   implements Disposable
/*     */ {
/*     */   private final ParticleEffect particleEffect;
/*     */   protected float lastDelta;
/*     */   protected boolean isRunning;
/*     */   protected boolean ownsEffect;
/*     */   private boolean resetOnStart;
/*     */   private boolean autoRemove;
/*     */   
/*     */   public ParticleEffectActor(ParticleEffect particleEffect, boolean resetOnStart) {
/*  25 */     this.particleEffect = particleEffect;
/*  26 */     this.resetOnStart = resetOnStart;
/*     */   }
/*     */ 
/*     */   
/*     */   public ParticleEffectActor(FileHandle particleFile, TextureAtlas atlas) {
/*  31 */     this.particleEffect = new ParticleEffect();
/*  32 */     this.particleEffect.load(particleFile, atlas);
/*  33 */     this.ownsEffect = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public ParticleEffectActor(FileHandle particleFile, FileHandle imagesDir) {
/*  38 */     this.particleEffect = new ParticleEffect();
/*  39 */     this.particleEffect.load(particleFile, imagesDir);
/*  40 */     this.ownsEffect = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/*  45 */     this.particleEffect.setPosition(getX(), getY());
/*  46 */     if (this.lastDelta > 0.0F) {
/*  47 */       this.particleEffect.update(this.lastDelta);
/*  48 */       this.lastDelta = 0.0F;
/*     */     } 
/*  50 */     if (this.isRunning) {
/*  51 */       this.particleEffect.draw(batch);
/*  52 */       this.isRunning = !this.particleEffect.isComplete();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void act(float delta) {
/*  58 */     super.act(delta);
/*     */ 
/*     */     
/*  61 */     this.lastDelta += delta;
/*     */     
/*  63 */     if (this.autoRemove && this.particleEffect.isComplete()) {
/*  64 */       remove();
/*     */     }
/*     */   }
/*     */   
/*     */   public void start() {
/*  69 */     this.isRunning = true;
/*  70 */     if (this.resetOnStart) {
/*  71 */       this.particleEffect.reset(false);
/*     */     }
/*  73 */     this.particleEffect.start();
/*     */   }
/*     */   
/*     */   public boolean isResetOnStart() {
/*  77 */     return this.resetOnStart;
/*     */   }
/*     */   
/*     */   public ParticleEffectActor setResetOnStart(boolean resetOnStart) {
/*  81 */     this.resetOnStart = resetOnStart;
/*  82 */     return this;
/*     */   }
/*     */   
/*     */   public boolean isAutoRemove() {
/*  86 */     return this.autoRemove;
/*     */   }
/*     */   
/*     */   public ParticleEffectActor setAutoRemove(boolean autoRemove) {
/*  90 */     this.autoRemove = autoRemove;
/*  91 */     return this;
/*     */   }
/*     */   
/*     */   public boolean isRunning() {
/*  95 */     return this.isRunning;
/*     */   }
/*     */   
/*     */   public ParticleEffect getEffect() {
/*  99 */     return this.particleEffect;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scaleChanged() {
/* 104 */     super.scaleChanged();
/* 105 */     this.particleEffect.scaleEffect(getScaleX(), getScaleY(), getScaleY());
/*     */   }
/*     */   
/*     */   public void cancel() {
/* 109 */     this.isRunning = true;
/*     */   }
/*     */   
/*     */   public void allowCompletion() {
/* 113 */     this.particleEffect.allowCompletion();
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 118 */     if (this.ownsEffect)
/* 119 */       this.particleEffect.dispose(); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\ParticleEffectActor.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */