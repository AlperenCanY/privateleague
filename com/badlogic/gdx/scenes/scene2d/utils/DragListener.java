/*     */ package com.badlogic.gdx.scenes.scene2d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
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
/*     */ public class DragListener
/*     */   extends InputListener
/*     */ {
/*  29 */   private float tapSquareSize = 14.0F; private float touchDownX = -1.0F; private float touchDownY = -1.0F; private float stageTouchDownX = -1.0F; private float stageTouchDownY = -1.0F; private float dragStartX; private float dragStartY;
/*     */   private float dragLastX;
/*  31 */   private int pressedPointer = -1; private float dragLastY; private float dragX; private float dragY;
/*     */   private int button;
/*     */   private boolean dragging;
/*     */   
/*     */   public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  36 */     if (this.pressedPointer != -1) return false; 
/*  37 */     if (pointer == 0 && this.button != -1 && button != this.button) return false; 
/*  38 */     this.pressedPointer = pointer;
/*  39 */     this.touchDownX = x;
/*  40 */     this.touchDownY = y;
/*  41 */     this.stageTouchDownX = event.getStageX();
/*  42 */     this.stageTouchDownY = event.getStageY();
/*  43 */     return true;
/*     */   }
/*     */   
/*     */   public void touchDragged(InputEvent event, float x, float y, int pointer) {
/*  47 */     if (pointer != this.pressedPointer)
/*  48 */       return;  if (!this.dragging && (Math.abs(this.touchDownX - x) > this.tapSquareSize || Math.abs(this.touchDownY - y) > this.tapSquareSize)) {
/*  49 */       this.dragging = true;
/*  50 */       this.dragStartX = x;
/*  51 */       this.dragStartY = y;
/*  52 */       dragStart(event, x, y, pointer);
/*  53 */       this.dragX = x;
/*  54 */       this.dragY = y;
/*     */     } 
/*  56 */     if (this.dragging) {
/*  57 */       this.dragLastX = this.dragX;
/*  58 */       this.dragLastY = this.dragY;
/*  59 */       this.dragX = x;
/*  60 */       this.dragY = y;
/*  61 */       drag(event, x, y, pointer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
/*  66 */     if (pointer == this.pressedPointer) {
/*  67 */       if (this.dragging) dragStop(event, x, y, pointer); 
/*  68 */       cancel();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void dragStart(InputEvent event, float x, float y, int pointer) {}
/*     */ 
/*     */   
/*     */   public void drag(InputEvent event, float x, float y, int pointer) {}
/*     */ 
/*     */   
/*     */   public void dragStop(InputEvent event, float x, float y, int pointer) {}
/*     */ 
/*     */   
/*     */   public void cancel() {
/*  83 */     this.dragging = false;
/*  84 */     this.pressedPointer = -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDragging() {
/*  89 */     return this.dragging;
/*     */   }
/*     */   
/*     */   public void setTapSquareSize(float halfTapSquareSize) {
/*  93 */     this.tapSquareSize = halfTapSquareSize;
/*     */   }
/*     */   
/*     */   public float getTapSquareSize() {
/*  97 */     return this.tapSquareSize;
/*     */   }
/*     */   
/*     */   public float getTouchDownX() {
/* 101 */     return this.touchDownX;
/*     */   }
/*     */   
/*     */   public float getTouchDownY() {
/* 105 */     return this.touchDownY;
/*     */   }
/*     */   
/*     */   public float getStageTouchDownX() {
/* 109 */     return this.stageTouchDownX;
/*     */   }
/*     */   
/*     */   public float getStageTouchDownY() {
/* 113 */     return this.stageTouchDownY;
/*     */   }
/*     */   
/*     */   public float getDragStartX() {
/* 117 */     return this.dragStartX;
/*     */   }
/*     */   
/*     */   public void setDragStartX(float dragStartX) {
/* 121 */     this.dragStartX = dragStartX;
/*     */   }
/*     */   
/*     */   public float getDragStartY() {
/* 125 */     return this.dragStartY;
/*     */   }
/*     */   
/*     */   public void setDragStartY(float dragStartY) {
/* 129 */     this.dragStartY = dragStartY;
/*     */   }
/*     */   
/*     */   public float getDragX() {
/* 133 */     return this.dragX;
/*     */   }
/*     */   
/*     */   public float getDragY() {
/* 137 */     return this.dragY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getDragDistance() {
/* 142 */     return Vector2.len(this.dragX - this.dragStartX, this.dragY - this.dragStartY);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getDeltaX() {
/* 147 */     return this.dragX - this.dragLastX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getDeltaY() {
/* 152 */     return this.dragY - this.dragLastY;
/*     */   }
/*     */   
/*     */   public int getButton() {
/* 156 */     return this.button;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setButton(int button) {
/* 161 */     this.button = button;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\DragListener.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */