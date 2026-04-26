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
/*     */ public class InputEvent
/*     */   extends Event
/*     */ {
/*     */   private Type type;
/*     */   private float stageX;
/*     */   private float stageY;
/*     */   private float scrollAmountX;
/*     */   private float scrollAmountY;
/*     */   private int pointer;
/*     */   private int button;
/*     */   private int keyCode;
/*     */   private char character;
/*     */   @Null
/*     */   private Actor relatedActor;
/*     */   private boolean touchFocus = true;
/*     */   
/*     */   public void reset() {
/*  34 */     super.reset();
/*  35 */     this.relatedActor = null;
/*  36 */     this.button = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getStageX() {
/*  42 */     return this.stageX;
/*     */   }
/*     */   
/*     */   public void setStageX(float stageX) {
/*  46 */     this.stageX = stageX;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getStageY() {
/*  52 */     return this.stageY;
/*     */   }
/*     */   
/*     */   public void setStageY(float stageY) {
/*  56 */     this.stageY = stageY;
/*     */   }
/*     */ 
/*     */   
/*     */   public Type getType() {
/*  61 */     return this.type;
/*     */   }
/*     */   
/*     */   public void setType(Type type) {
/*  65 */     this.type = type;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPointer() {
/*  71 */     return this.pointer;
/*     */   }
/*     */   
/*     */   public void setPointer(int pointer) {
/*  75 */     this.pointer = pointer;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getButton() {
/*  81 */     return this.button;
/*     */   }
/*     */   
/*     */   public void setButton(int button) {
/*  85 */     this.button = button;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getKeyCode() {
/*  90 */     return this.keyCode;
/*     */   }
/*     */   
/*     */   public void setKeyCode(int keyCode) {
/*  94 */     this.keyCode = keyCode;
/*     */   }
/*     */ 
/*     */   
/*     */   public char getCharacter() {
/*  99 */     return this.character;
/*     */   }
/*     */   
/*     */   public void setCharacter(char character) {
/* 103 */     this.character = character;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScrollAmountX() {
/* 108 */     return this.scrollAmountX;
/*     */   }
/*     */   
/*     */   public float getScrollAmountY() {
/* 112 */     return this.scrollAmountY;
/*     */   }
/*     */   
/*     */   public void setScrollAmountX(float scrollAmount) {
/* 116 */     this.scrollAmountX = scrollAmount;
/*     */   }
/*     */   
/*     */   public void setScrollAmountY(float scrollAmount) {
/* 120 */     this.scrollAmountY = scrollAmount;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public Actor getRelatedActor() {
/* 126 */     return this.relatedActor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRelatedActor(@Null Actor relatedActor) {
/* 131 */     this.relatedActor = relatedActor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 toCoordinates(Actor actor, Vector2 actorCoords) {
/* 137 */     actorCoords.set(this.stageX, this.stageY);
/* 138 */     actor.stageToLocalCoordinates(actorCoords);
/* 139 */     return actorCoords;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTouchFocusCancel() {
/* 144 */     return (this.stageX == -2.1474836E9F || this.stageY == -2.1474836E9F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getTouchFocus() {
/* 150 */     return this.touchFocus;
/*     */   }
/*     */   
/*     */   public void setTouchFocus(boolean touchFocus) {
/* 154 */     this.touchFocus = touchFocus;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 158 */     return this.type.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public enum Type
/*     */   {
/* 164 */     touchDown,
/*     */     
/* 166 */     touchUp,
/*     */     
/* 168 */     touchDragged,
/*     */     
/* 170 */     mouseMoved,
/*     */     
/* 172 */     enter,
/*     */     
/* 174 */     exit,
/*     */     
/* 176 */     scrolled,
/*     */     
/* 178 */     keyDown,
/*     */     
/* 180 */     keyUp,
/*     */     
/* 182 */     keyTyped;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\InputEvent.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */