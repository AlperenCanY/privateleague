/*     */ package com.badlogic.gdx.scenes.scene2d;
/*     */ 
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InputListener
/*     */   implements EventListener
/*     */ {
/*  39 */   private static final Vector2 tmpCoords = new Vector2();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean handle(Event e) {
/*     */     boolean handled;
/*  48 */     if (!(e instanceof InputEvent)) return false; 
/*  49 */     InputEvent event = (InputEvent)e;
/*     */     
/*  51 */     switch (event.getType()) {
/*     */       case keyDown:
/*  53 */         return keyDown(event, event.getKeyCode());
/*     */       case keyUp:
/*  55 */         return keyUp(event, event.getKeyCode());
/*     */       case keyTyped:
/*  57 */         return keyTyped(event, event.getCharacter());
/*     */     } 
/*     */     
/*  60 */     event.toCoordinates(event.getListenerActor(), tmpCoords);
/*     */     
/*  62 */     switch (event.getType()) {
/*     */       case touchDown:
/*  64 */         handled = touchDown(event, tmpCoords.x, tmpCoords.y, event.getPointer(), event.getButton());
/*  65 */         if (handled && event.getTouchFocus()) {
/*  66 */           event.getStage().addTouchFocus(this, event.getListenerActor(), event.getTarget(), event.getPointer(), event
/*  67 */               .getButton());
/*     */         }
/*  69 */         return handled;
/*     */       case touchUp:
/*  71 */         touchUp(event, tmpCoords.x, tmpCoords.y, event.getPointer(), event.getButton());
/*  72 */         return true;
/*     */       case touchDragged:
/*  74 */         touchDragged(event, tmpCoords.x, tmpCoords.y, event.getPointer());
/*  75 */         return true;
/*     */       case mouseMoved:
/*  77 */         return mouseMoved(event, tmpCoords.x, tmpCoords.y);
/*     */       case scrolled:
/*  79 */         return scrolled(event, tmpCoords.x, tmpCoords.y, event.getScrollAmountX(), event.getScrollAmountY());
/*     */       case enter:
/*  81 */         enter(event, tmpCoords.x, tmpCoords.y, event.getPointer(), event.getRelatedActor());
/*  82 */         return false;
/*     */       case exit:
/*  84 */         exit(event, tmpCoords.x, tmpCoords.y, event.getPointer(), event.getRelatedActor());
/*  85 */         return false;
/*     */     } 
/*  87 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  96 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void touchUp(InputEvent event, float x, float y, int pointer, int button) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void touchDragged(InputEvent event, float x, float y, int pointer) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean mouseMoved(InputEvent event, float x, float y) {
/* 115 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enter(InputEvent event, float x, float y, int pointer, @Null Actor fromActor) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void exit(InputEvent event, float x, float y, int pointer, @Null Actor toActor) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean scrolled(InputEvent event, float x, float y, float amountX, float amountY) {
/* 134 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean keyDown(InputEvent event, int keycode) {
/* 139 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean keyUp(InputEvent event, int keycode) {
/* 144 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean keyTyped(InputEvent event, char character) {
/* 150 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\InputListener.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */