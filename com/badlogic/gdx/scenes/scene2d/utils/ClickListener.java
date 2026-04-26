/*     */ package com.badlogic.gdx.scenes.scene2d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.TimeUtils;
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
/*     */ public class ClickListener
/*     */   extends InputListener
/*     */ {
/*  34 */   public static float visualPressedDuration = 0.1F;
/*     */   
/*  36 */   private float tapSquareSize = 14.0F; private float touchDownX = -1.0F; private float touchDownY = -1.0F;
/*  37 */   private int pressedPointer = -1;
/*  38 */   private int pressedButton = -1;
/*     */   
/*     */   private int button;
/*     */   private boolean pressed;
/*  42 */   private long tapCountInterval = 400000000L;
/*     */   
/*     */   private boolean over;
/*     */   private boolean cancelled;
/*     */   private long visualPressedTime;
/*     */   private int tapCount;
/*     */   private long lastTapTime;
/*     */   
/*     */   public ClickListener() {}
/*     */   
/*     */   public ClickListener(int button) {
/*  53 */     this.button = button;
/*     */   }
/*     */   
/*     */   public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  57 */     if (this.pressed) return false; 
/*  58 */     if (pointer == 0 && this.button != -1 && button != this.button) return false; 
/*  59 */     this.pressed = true;
/*  60 */     this.pressedPointer = pointer;
/*  61 */     this.pressedButton = button;
/*  62 */     this.touchDownX = x;
/*  63 */     this.touchDownY = y;
/*  64 */     setVisualPressed(true);
/*  65 */     return true;
/*     */   }
/*     */   
/*     */   public void touchDragged(InputEvent event, float x, float y, int pointer) {
/*  69 */     if (pointer != this.pressedPointer || this.cancelled)
/*  70 */       return;  this.pressed = isOver(event.getListenerActor(), x, y);
/*  71 */     if (!this.pressed)
/*     */     {
/*  73 */       invalidateTapSquare();
/*     */     }
/*     */   }
/*     */   
/*     */   public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
/*  78 */     if (pointer == this.pressedPointer) {
/*  79 */       if (!this.cancelled) {
/*  80 */         boolean touchUpOver = isOver(event.getListenerActor(), x, y);
/*     */         
/*  82 */         if (touchUpOver && pointer == 0 && this.button != -1 && button != this.button) touchUpOver = false; 
/*  83 */         if (touchUpOver) {
/*  84 */           long time = TimeUtils.nanoTime();
/*  85 */           if (time - this.lastTapTime > this.tapCountInterval) this.tapCount = 0; 
/*  86 */           this.tapCount++;
/*  87 */           this.lastTapTime = time;
/*  88 */           clicked(event, x, y);
/*     */         } 
/*     */       } 
/*  91 */       this.pressed = false;
/*  92 */       this.pressedPointer = -1;
/*  93 */       this.pressedButton = -1;
/*  94 */       this.cancelled = false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void enter(InputEvent event, float x, float y, int pointer, @Null Actor fromActor) {
/*  99 */     if (pointer == -1 && !this.cancelled) this.over = true; 
/*     */   }
/*     */   
/*     */   public void exit(InputEvent event, float x, float y, int pointer, @Null Actor toActor) {
/* 103 */     if (pointer == -1 && !this.cancelled) this.over = false;
/*     */   
/*     */   }
/*     */   
/*     */   public void cancel() {
/* 108 */     if (this.pressedPointer == -1)
/* 109 */       return;  this.cancelled = true;
/* 110 */     this.pressed = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clicked(InputEvent event, float x, float y) {}
/*     */ 
/*     */   
/*     */   public boolean isOver(Actor actor, float x, float y) {
/* 118 */     Actor hit = actor.hit(x, y, true);
/* 119 */     if (hit == null || !hit.isDescendantOf(actor)) return inTapSquare(x, y); 
/* 120 */     return true;
/*     */   }
/*     */   
/*     */   public boolean inTapSquare(float x, float y) {
/* 124 */     if (this.touchDownX == -1.0F && this.touchDownY == -1.0F) return false; 
/* 125 */     return (Math.abs(x - this.touchDownX) < this.tapSquareSize && Math.abs(y - this.touchDownY) < this.tapSquareSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean inTapSquare() {
/* 130 */     return (this.touchDownX != -1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void invalidateTapSquare() {
/* 135 */     this.touchDownX = -1.0F;
/* 136 */     this.touchDownY = -1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPressed() {
/* 141 */     return this.pressed;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isVisualPressed() {
/* 147 */     if (this.pressed) return true; 
/* 148 */     if (this.visualPressedTime <= 0L) return false; 
/* 149 */     if (this.visualPressedTime > TimeUtils.millis()) return true; 
/* 150 */     this.visualPressedTime = 0L;
/* 151 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisualPressed(boolean visualPressed) {
/* 156 */     if (visualPressed) {
/* 157 */       this.visualPressedTime = TimeUtils.millis() + (long)(visualPressedDuration * 1000.0F);
/*     */     } else {
/* 159 */       this.visualPressedTime = 0L;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isOver() {
/* 164 */     return (this.over || this.pressed);
/*     */   }
/*     */   
/*     */   public void setTapSquareSize(float halfTapSquareSize) {
/* 168 */     this.tapSquareSize = halfTapSquareSize;
/*     */   }
/*     */   
/*     */   public float getTapSquareSize() {
/* 172 */     return this.tapSquareSize;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTapCountInterval(float tapCountInterval) {
/* 178 */     this.tapCountInterval = (long)(tapCountInterval * 1.0E9F);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTapCount() {
/* 183 */     return this.tapCount;
/*     */   }
/*     */   
/*     */   public void setTapCount(int tapCount) {
/* 187 */     this.tapCount = tapCount;
/*     */   }
/*     */   
/*     */   public float getTouchDownX() {
/* 191 */     return this.touchDownX;
/*     */   }
/*     */   
/*     */   public float getTouchDownY() {
/* 195 */     return this.touchDownY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPressedButton() {
/* 200 */     return this.pressedButton;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPressedPointer() {
/* 205 */     return this.pressedPointer;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getButton() {
/* 210 */     return this.button;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setButton(int button) {
/* 215 */     this.button = button;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\ClickListener.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */