/*    */ package com.badlogic.gdx.scenes.scene2d.actions;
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
/*    */ public abstract class RelativeTemporalAction
/*    */   extends TemporalAction
/*    */ {
/*    */   private float lastPercent;
/*    */   
/*    */   protected void begin() {
/* 25 */     this.lastPercent = 0.0F;
/*    */   }
/*    */   
/*    */   protected void update(float percent) {
/* 29 */     updateRelative(percent - this.lastPercent);
/* 30 */     this.lastPercent = percent;
/*    */   }
/*    */   
/*    */   protected abstract void updateRelative(float paramFloat);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\RelativeTemporalAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */