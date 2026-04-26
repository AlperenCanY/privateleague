/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.math.FloatCounter;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PerformanceCounter
/*     */ {
/*     */   private static final float nano2seconds = 1.0E-9F;
/*  29 */   private long startTime = 0L;
/*  30 */   private long lastTick = 0L;
/*     */ 
/*     */   
/*     */   public final FloatCounter time;
/*     */ 
/*     */   
/*     */   public final FloatCounter load;
/*     */   
/*     */   public final String name;
/*     */   
/*  40 */   public float current = 0.0F;
/*     */   
/*     */   public boolean valid = false;
/*     */   
/*     */   public PerformanceCounter(String name) {
/*  45 */     this(name, 5);
/*     */   }
/*     */   
/*     */   public PerformanceCounter(String name, int windowSize) {
/*  49 */     this.name = name;
/*  50 */     this.time = new FloatCounter(windowSize);
/*  51 */     this.load = new FloatCounter(1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/*  57 */     long t = TimeUtils.nanoTime();
/*  58 */     if (this.lastTick > 0L) tick((float)(t - this.lastTick) * 1.0E-9F); 
/*  59 */     this.lastTick = t;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick(float delta) {
/*  65 */     if (!this.valid) {
/*  66 */       Gdx.app.error("PerformanceCounter", "Invalid data, check if you called PerformanceCounter#stop()");
/*     */       
/*     */       return;
/*     */     } 
/*  70 */     this.time.put(this.current);
/*     */     
/*  72 */     float currentLoad = (delta == 0.0F) ? 0.0F : (this.current / delta);
/*  73 */     this.load.put((delta > 1.0F) ? currentLoad : (delta * currentLoad + (1.0F - delta) * this.load.latest));
/*     */     
/*  75 */     this.current = 0.0F;
/*  76 */     this.valid = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/*  81 */     this.startTime = TimeUtils.nanoTime();
/*  82 */     this.valid = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop() {
/*  88 */     if (this.startTime > 0L) {
/*  89 */       this.current += (float)(TimeUtils.nanoTime() - this.startTime) * 1.0E-9F;
/*  90 */       this.startTime = 0L;
/*  91 */       this.valid = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/*  97 */     this.time.reset();
/*  98 */     this.load.reset();
/*  99 */     this.startTime = 0L;
/* 100 */     this.lastTick = 0L;
/* 101 */     this.current = 0.0F;
/* 102 */     this.valid = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 108 */     StringBuilder sb = new StringBuilder();
/* 109 */     return toString(sb).toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public StringBuilder toString(StringBuilder sb) {
/* 114 */     sb.append(this.name).append(": [time: ").append(this.time.value).append(", load: ").append(this.load.value).append("]");
/* 115 */     return sb;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\PerformanceCounter.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */