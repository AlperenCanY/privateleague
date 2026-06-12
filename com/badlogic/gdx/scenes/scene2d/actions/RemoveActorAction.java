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
/*    */ public class RemoveActorAction
/*    */   extends Action
/*    */ {
/*    */   private boolean removed;
/*    */   
/*    */   public boolean act(float delta) {
/* 27 */     if (!this.removed) {
/* 28 */       this.removed = true;
/* 29 */       this.target.remove();
/*    */     } 
/* 31 */     return true;
/*    */   }
/*    */   
/*    */   public void restart() {
/* 35 */     this.removed = false;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\scenes\scene2d\actions\RemoveActorAction.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */