/*    */ package com.badlogic.gdx.scenes.scene2d.actions;
/*    */ 
/*    */ import com.badlogic.gdx.scenes.scene2d.Action;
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
/*    */ public class VisibleAction
/*    */   extends Action
/*    */ {
/*    */   private boolean visible;
/*    */   
/*    */   public boolean act(float delta) {
/* 28 */     this.target.setVisible(this.visible);
/* 29 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isVisible() {
/* 33 */     return this.visible;
/*    */   }
/*    */   
/*    */   public void setVisible(boolean visible) {
/* 37 */     this.visible = visible;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\scenes\scene2d\actions\VisibleAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */