/*    */ package com.badlogic.gdx.utils;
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
/*    */ 
/*    */ 
/*    */ public class PerformanceCounters
/*    */ {
/*    */   private static final float nano2seconds = 1.0E-9F;
/* 23 */   private long lastTick = 0L;
/* 24 */   public final Array<PerformanceCounter> counters = new Array<>();
/*    */   
/*    */   public PerformanceCounter add(String name, int windowSize) {
/* 27 */     PerformanceCounter result = new PerformanceCounter(name, windowSize);
/* 28 */     this.counters.add(result);
/* 29 */     return result;
/*    */   }
/*    */   
/*    */   public PerformanceCounter add(String name) {
/* 33 */     PerformanceCounter result = new PerformanceCounter(name);
/* 34 */     this.counters.add(result);
/* 35 */     return result;
/*    */   }
/*    */   
/*    */   public void tick() {
/* 39 */     long t = TimeUtils.nanoTime();
/* 40 */     if (this.lastTick > 0L) tick((float)(t - this.lastTick) * 1.0E-9F); 
/* 41 */     this.lastTick = t;
/*    */   }
/*    */   
/*    */   public void tick(float deltaTime) {
/* 45 */     for (int i = 0; i < this.counters.size; i++)
/* 46 */       ((PerformanceCounter)this.counters.get(i)).tick(deltaTime); 
/*    */   }
/*    */   
/*    */   public StringBuilder toString(StringBuilder sb) {
/* 50 */     sb.setLength(0);
/* 51 */     for (int i = 0; i < this.counters.size; i++) {
/* 52 */       if (i != 0) sb.append("; "); 
/* 53 */       ((PerformanceCounter)this.counters.get(i)).toString(sb);
/*    */     } 
/* 55 */     return sb;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\PerformanceCounters.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */