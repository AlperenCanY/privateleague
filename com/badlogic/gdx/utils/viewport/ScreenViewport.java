/*    */ package com.badlogic.gdx.utils.viewport;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Camera;
/*    */ import com.badlogic.gdx.graphics.OrthographicCamera;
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
/*    */ public class ScreenViewport
/*    */   extends Viewport
/*    */ {
/* 27 */   private float unitsPerPixel = 1.0F;
/*    */ 
/*    */   
/*    */   public ScreenViewport() {
/* 31 */     this((Camera)new OrthographicCamera());
/*    */   }
/*    */   
/*    */   public ScreenViewport(Camera camera) {
/* 35 */     setCamera(camera);
/*    */   }
/*    */   
/*    */   public void update(int screenWidth, int screenHeight, boolean centerCamera) {
/* 39 */     setScreenBounds(0, 0, screenWidth, screenHeight);
/* 40 */     setWorldSize(screenWidth * this.unitsPerPixel, screenHeight * this.unitsPerPixel);
/* 41 */     apply(centerCamera);
/*    */   }
/*    */   
/*    */   public float getUnitsPerPixel() {
/* 45 */     return this.unitsPerPixel;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setUnitsPerPixel(float unitsPerPixel) {
/* 51 */     this.unitsPerPixel = unitsPerPixel;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\viewport\ScreenViewport.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */