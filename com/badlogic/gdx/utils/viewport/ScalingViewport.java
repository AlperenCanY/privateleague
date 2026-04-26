/*    */ package com.badlogic.gdx.utils.viewport;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Camera;
/*    */ import com.badlogic.gdx.graphics.OrthographicCamera;
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ import com.badlogic.gdx.utils.Scaling;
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
/*    */ public class ScalingViewport
/*    */   extends Viewport
/*    */ {
/*    */   private Scaling scaling;
/*    */   
/*    */   public ScalingViewport(Scaling scaling, float worldWidth, float worldHeight) {
/* 43 */     this(scaling, worldWidth, worldHeight, (Camera)new OrthographicCamera());
/*    */   }
/*    */   
/*    */   public ScalingViewport(Scaling scaling, float worldWidth, float worldHeight, Camera camera) {
/* 47 */     this.scaling = scaling;
/* 48 */     setWorldSize(worldWidth, worldHeight);
/* 49 */     setCamera(camera);
/*    */   }
/*    */   
/*    */   public void update(int screenWidth, int screenHeight, boolean centerCamera) {
/* 53 */     Vector2 scaled = this.scaling.apply(getWorldWidth(), getWorldHeight(), screenWidth, screenHeight);
/* 54 */     int viewportWidth = Math.round(scaled.x);
/* 55 */     int viewportHeight = Math.round(scaled.y);
/*    */ 
/*    */     
/* 58 */     setScreenBounds((screenWidth - viewportWidth) / 2, (screenHeight - viewportHeight) / 2, viewportWidth, viewportHeight);
/*    */     
/* 60 */     apply(centerCamera);
/*    */   }
/*    */   
/*    */   public Scaling getScaling() {
/* 64 */     return this.scaling;
/*    */   }
/*    */   
/*    */   public void setScaling(Scaling scaling) {
/* 68 */     this.scaling = scaling;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\viewport\ScalingViewport.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */