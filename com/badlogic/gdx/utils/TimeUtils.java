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
/*    */ public final class TimeUtils
/*    */ {
/*    */   private static final long nanosPerMilli = 1000000L;
/*    */   
/*    */   public static long nanoTime() {
/* 24 */     return System.nanoTime();
/*    */   }
/*    */ 
/*    */   
/*    */   public static long millis() {
/* 29 */     return System.currentTimeMillis();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long nanosToMillis(long nanos) {
/* 38 */     return nanos / 1000000L;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long millisToNanos(long millis) {
/* 45 */     return millis * 1000000L;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long timeSinceNanos(long prevTime) {
/* 52 */     return nanoTime() - prevTime;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static long timeSinceMillis(long prevTime) {
/* 59 */     return millis() - prevTime;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\TimeUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */