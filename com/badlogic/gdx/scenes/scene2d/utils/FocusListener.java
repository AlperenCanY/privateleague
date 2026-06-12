/*    */ package com.badlogic.gdx.scenes.scene2d.utils;
/*    */ 
/*    */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*    */ import com.badlogic.gdx.scenes.scene2d.Event;
/*    */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*    */ import com.badlogic.gdx.utils.Null;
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
/*    */ public abstract class FocusListener
/*    */   implements EventListener
/*    */ {
/*    */   public boolean handle(Event event) {
/* 28 */     if (!(event instanceof FocusEvent)) return false; 
/* 29 */     FocusEvent focusEvent = (FocusEvent)event;
/* 30 */     switch (focusEvent.getType()) {
/*    */       case keyboard:
/* 32 */         keyboardFocusChanged(focusEvent, event.getTarget(), focusEvent.isFocused());
/*    */         break;
/*    */       case scroll:
/* 35 */         scrollFocusChanged(focusEvent, event.getTarget(), focusEvent.isFocused());
/*    */         break;
/*    */     } 
/* 38 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void keyboardFocusChanged(FocusEvent event, Actor actor, boolean focused) {}
/*    */ 
/*    */   
/*    */   public void scrollFocusChanged(FocusEvent event, Actor actor, boolean focused) {}
/*    */ 
/*    */   
/*    */   public static class FocusEvent
/*    */     extends Event
/*    */   {
/*    */     private boolean focused;
/*    */     
/*    */     private Type type;
/*    */     private Actor relatedActor;
/*    */     
/*    */     public void reset() {
/* 57 */       super.reset();
/* 58 */       this.relatedActor = null;
/*    */     }
/*    */     
/*    */     public boolean isFocused() {
/* 62 */       return this.focused;
/*    */     }
/*    */     
/*    */     public void setFocused(boolean focused) {
/* 66 */       this.focused = focused;
/*    */     }
/*    */     
/*    */     public Type getType() {
/* 70 */       return this.type;
/*    */     }
/*    */     
/*    */     public void setType(Type focusType) {
/* 74 */       this.type = focusType;
/*    */     }
/*    */ 
/*    */     
/*    */     @Null
/*    */     public Actor getRelatedActor() {
/* 80 */       return this.relatedActor;
/*    */     }
/*    */ 
/*    */     
/*    */     public void setRelatedActor(@Null Actor relatedActor) {
/* 85 */       this.relatedActor = relatedActor;
/*    */     }
/*    */     
/*    */     public enum Type
/*    */     {
/* 90 */       keyboard, scroll; } } public enum Type { keyboard, scroll; }
/*    */ 
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\scenes\scene2\\utils\FocusListener.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */