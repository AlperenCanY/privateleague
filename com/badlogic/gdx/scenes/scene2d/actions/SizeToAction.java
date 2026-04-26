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
/*    */ public class SizeToAction
/*    */   extends TemporalAction
/*    */ {
/*    */   private float startWidth;
/*    */   private float startHeight;
/*    */   private float endWidth;
/*    */   private float endHeight;
/*    */   
/*    */   protected void begin() {
/* 26 */     this.startWidth = this.target.getWidth();
/* 27 */     this.startHeight = this.target.getHeight();
/*    */   }
/*    */   
/*    */   protected void update(float percent) {
/*    */     float width, height;
/* 32 */     if (percent == 0.0F) {
/* 33 */       width = this.startWidth;
/* 34 */       height = this.startHeight;
/* 35 */     } else if (percent == 1.0F) {
/* 36 */       width = this.endWidth;
/* 37 */       height = this.endHeight;
/*    */     } else {
/* 39 */       width = this.startWidth + (this.endWidth - this.startWidth) * percent;
/* 40 */       height = this.startHeight + (this.endHeight - this.startHeight) * percent;
/*    */     } 
/* 42 */     this.target.setSize(width, height);
/*    */   }
/*    */   
/*    */   public void setSize(float width, float height) {
/* 46 */     this.endWidth = width;
/* 47 */     this.endHeight = height;
/*    */   }
/*    */   
/*    */   public float getWidth() {
/* 51 */     return this.endWidth;
/*    */   }
/*    */   
/*    */   public void setWidth(float width) {
/* 55 */     this.endWidth = width;
/*    */   }
/*    */   
/*    */   public float getHeight() {
/* 59 */     return this.endHeight;
/*    */   }
/*    */   
/*    */   public void setHeight(float height) {
/* 63 */     this.endHeight = height;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\SizeToAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */