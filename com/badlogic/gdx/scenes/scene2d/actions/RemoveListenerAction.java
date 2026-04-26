/*    */ package com.badlogic.gdx.scenes.scene2d.actions;
/*    */ 
/*    */ import com.badlogic.gdx.scenes.scene2d.Action;
/*    */ import com.badlogic.gdx.scenes.scene2d.EventListener;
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
/*    */ public class RemoveListenerAction
/*    */   extends Action
/*    */ {
/*    */   private EventListener listener;
/*    */   private boolean capture;
/*    */   
/*    */   public boolean act(float delta) {
/* 29 */     if (this.capture) {
/* 30 */       this.target.removeCaptureListener(this.listener);
/*    */     } else {
/* 32 */       this.target.removeListener(this.listener);
/* 33 */     }  return true;
/*    */   }
/*    */   
/*    */   public EventListener getListener() {
/* 37 */     return this.listener;
/*    */   }
/*    */   
/*    */   public void setListener(EventListener listener) {
/* 41 */     this.listener = listener;
/*    */   }
/*    */   
/*    */   public boolean getCapture() {
/* 45 */     return this.capture;
/*    */   }
/*    */   
/*    */   public void setCapture(boolean capture) {
/* 49 */     this.capture = capture;
/*    */   }
/*    */   
/*    */   public void reset() {
/* 53 */     super.reset();
/* 54 */     this.listener = null;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\RemoveListenerAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */