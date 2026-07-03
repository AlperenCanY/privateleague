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
/*    */ public class RemoveAction
/*    */   extends Action
/*    */ {
/*    */   private Action action;
/*    */   
/*    */   public boolean act(float delta) {
/* 27 */     this.target.removeAction(this.action);
/* 28 */     return true;
/*    */   }
/*    */   
/*    */   public Action getAction() {
/* 32 */     return this.action;
/*    */   }
/*    */   
/*    */   public void setAction(Action action) {
/* 36 */     this.action = action;
/*    */   }
/*    */   
/*    */   public void reset() {
/* 40 */     super.reset();
/* 41 */     this.action = null;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\scenes\scene2d\actions\RemoveAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */