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
/*    */ public class ScaleToAction
/*    */   extends TemporalAction
/*    */ {
/*    */   private float startX;
/*    */   private float startY;
/*    */   private float endX;
/*    */   private float endY;
/*    */   
/*    */   protected void begin() {
/* 26 */     this.startX = this.target.getScaleX();
/* 27 */     this.startY = this.target.getScaleY();
/*    */   }
/*    */   
/*    */   protected void update(float percent) {
/*    */     float x, y;
/* 32 */     if (percent == 0.0F) {
/* 33 */       x = this.startX;
/* 34 */       y = this.startY;
/* 35 */     } else if (percent == 1.0F) {
/* 36 */       x = this.endX;
/* 37 */       y = this.endY;
/*    */     } else {
/* 39 */       x = this.startX + (this.endX - this.startX) * percent;
/* 40 */       y = this.startY + (this.endY - this.startY) * percent;
/*    */     } 
/* 42 */     this.target.setScale(x, y);
/*    */   }
/*    */   
/*    */   public void setScale(float x, float y) {
/* 46 */     this.endX = x;
/* 47 */     this.endY = y;
/*    */   }
/*    */   
/*    */   public void setScale(float scale) {
/* 51 */     this.endX = scale;
/* 52 */     this.endY = scale;
/*    */   }
/*    */   
/*    */   public float getX() {
/* 56 */     return this.endX;
/*    */   }
/*    */   
/*    */   public void setX(float x) {
/* 60 */     this.endX = x;
/*    */   }
/*    */   
/*    */   public float getY() {
/* 64 */     return this.endY;
/*    */   }
/*    */   
/*    */   public void setY(float y) {
/* 68 */     this.endY = y;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\ScaleToAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */