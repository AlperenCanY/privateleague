/*    */ package com.badlogic.gdx.utils.viewport;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Camera;
/*    */ import com.badlogic.gdx.utils.Scaling;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StretchViewport
/*    */   extends ScalingViewport
/*    */ {
/*    */   public StretchViewport(float worldWidth, float worldHeight) {
/* 15 */     super(Scaling.stretch, worldWidth, worldHeight);
/*    */   }
/*    */   
/*    */   public StretchViewport(float worldWidth, float worldHeight, Camera camera) {
/* 19 */     super(Scaling.stretch, worldWidth, worldHeight, camera);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\viewport\StretchViewport.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */