/*    */ package com.badlogic.gdx;
/*    */ 
/*    */ public abstract class AbstractGraphics
/*    */   implements Graphics
/*    */ {
/*    */   public float getRawDeltaTime() {
/*  7 */     return getDeltaTime();
/*    */   }
/*    */ 
/*    */   
/*    */   public float getDensity() {
/* 12 */     return getPpiX() / 160.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getBackBufferScale() {
/* 17 */     return getBackBufferWidth() / getWidth();
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\com\badlogic\gdx\AbstractGraphics.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */