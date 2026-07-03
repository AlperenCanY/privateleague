/*    */ package com.badlogic.gdx.scenes.scene2d.actions;
/*    */ 
/*    */ import com.badlogic.gdx.math.MathUtils;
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
/*    */ public class RotateToAction
/*    */   extends TemporalAction
/*    */ {
/*    */   private float start;
/*    */   private float end;
/*    */   private boolean useShortestDirection = false;
/*    */   
/*    */   public RotateToAction() {}
/*    */   
/*    */   public RotateToAction(boolean useShortestDirection) {
/* 42 */     this.useShortestDirection = useShortestDirection;
/*    */   }
/*    */   
/*    */   protected void begin() {
/* 46 */     this.start = this.target.getRotation();
/*    */   }
/*    */   
/*    */   protected void update(float percent) {
/*    */     float rotation;
/* 51 */     if (percent == 0.0F) {
/* 52 */       rotation = this.start;
/* 53 */     } else if (percent == 1.0F) {
/* 54 */       rotation = this.end;
/* 55 */     } else if (this.useShortestDirection) {
/* 56 */       rotation = MathUtils.lerpAngleDeg(this.start, this.end, percent);
/*    */     } else {
/* 58 */       rotation = this.start + (this.end - this.start) * percent;
/* 59 */     }  this.target.setRotation(rotation);
/*    */   }
/*    */   
/*    */   public float getRotation() {
/* 63 */     return this.end;
/*    */   }
/*    */   
/*    */   public void setRotation(float rotation) {
/* 67 */     this.end = rotation;
/*    */   }
/*    */   
/*    */   public boolean isUseShortestDirection() {
/* 71 */     return this.useShortestDirection;
/*    */   }
/*    */   
/*    */   public void setUseShortestDirection(boolean useShortestDirection) {
/* 75 */     this.useShortestDirection = useShortestDirection;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\scenes\scene2d\actions\RotateToAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */