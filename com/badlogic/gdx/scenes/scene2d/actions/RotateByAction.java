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
/*    */ public class RotateByAction
/*    */   extends RelativeTemporalAction
/*    */ {
/*    */   private float amount;
/*    */   
/*    */   protected void updateRelative(float percentDelta) {
/* 25 */     this.target.rotateBy(this.amount * percentDelta);
/*    */   }
/*    */   
/*    */   public float getAmount() {
/* 29 */     return this.amount;
/*    */   }
/*    */   
/*    */   public void setAmount(float rotationAmount) {
/* 33 */     this.amount = rotationAmount;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\RotateByAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */