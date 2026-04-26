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
/*    */ public class FitViewport
/*    */   extends ScalingViewport
/*    */ {
/*    */   public FitViewport(float worldWidth, float worldHeight) {
/* 15 */     super(Scaling.fit, worldWidth, worldHeight);
/*    */   }
/*    */   
/*    */   public FitViewport(float worldWidth, float worldHeight, Camera camera) {
/* 19 */     super(Scaling.fit, worldWidth, worldHeight, camera);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\viewport\FitViewport.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */