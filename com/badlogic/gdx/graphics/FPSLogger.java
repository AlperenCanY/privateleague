/*    */ package com.badlogic.gdx.graphics;
/*    */ 
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.utils.TimeUtils;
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
/*    */ 
/*    */ 
/*    */ public class FPSLogger
/*    */ {
/*    */   long startTime;
/*    */   int bound;
/*    */   
/*    */   public FPSLogger() {
/* 31 */     this(2147483647);
/*    */   }
/*    */ 
/*    */   
/*    */   public FPSLogger(int bound) {
/* 36 */     this.bound = bound;
/* 37 */     this.startTime = TimeUtils.nanoTime();
/*    */   }
/*    */ 
/*    */   
/*    */   public void log() {
/* 42 */     long nanoTime = TimeUtils.nanoTime();
/* 43 */     if (nanoTime - this.startTime > 1000000000L) {
/* 44 */       int fps = Gdx.graphics.getFramesPerSecond();
/* 45 */       if (fps < this.bound) {
/* 46 */         Gdx.app.log("FPSLogger", "fps: " + fps);
/* 47 */         this.startTime = nanoTime;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\graphics\FPSLogger.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */