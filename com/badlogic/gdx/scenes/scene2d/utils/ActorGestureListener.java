/*     */ package com.badlogic.gdx.scenes.scene2d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.input.GestureDetector;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.Event;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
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
/*     */ public class ActorGestureListener
/*     */   implements EventListener
/*     */ {
/*  33 */   static final Vector2 tmpCoords = new Vector2(); static final Vector2 tmpCoords2 = new Vector2();
/*     */   
/*     */   private final GestureDetector detector;
/*     */   InputEvent event;
/*     */   Actor actor;
/*     */   Actor touchDownTarget;
/*     */   
/*     */   public ActorGestureListener() {
/*  41 */     this(20.0F, 0.4F, 1.1F, 2.1474836E9F);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActorGestureListener(float halfTapSquareSize, float tapCountInterval, float longPressDuration, float maxFlingDelay) {
/*  46 */     this.detector = new GestureDetector(halfTapSquareSize, tapCountInterval, longPressDuration, maxFlingDelay, (GestureDetector.GestureListener)new GestureDetector.GestureAdapter() {
/*  47 */           private final Vector2 initialPointer1 = new Vector2(), initialPointer2 = new Vector2();
/*  48 */           private final Vector2 pointer1 = new Vector2(); private final Vector2 pointer2 = new Vector2();
/*     */           
/*     */           public boolean tap(float stageX, float stageY, int count, int button) {
/*  51 */             ActorGestureListener.this.actor.stageToLocalCoordinates(ActorGestureListener.tmpCoords.set(stageX, stageY));
/*  52 */             ActorGestureListener.this.tap(ActorGestureListener.this.event, ActorGestureListener.tmpCoords.x, ActorGestureListener.tmpCoords.y, count, button);
/*  53 */             return true;
/*     */           }
/*     */           
/*     */           public boolean longPress(float stageX, float stageY) {
/*  57 */             ActorGestureListener.this.actor.stageToLocalCoordinates(ActorGestureListener.tmpCoords.set(stageX, stageY));
/*  58 */             return ActorGestureListener.this.longPress(ActorGestureListener.this.actor, ActorGestureListener.tmpCoords.x, ActorGestureListener.tmpCoords.y);
/*     */           }
/*     */           
/*     */           public boolean fling(float velocityX, float velocityY, int button) {
/*  62 */             stageToLocalAmount(ActorGestureListener.tmpCoords.set(velocityX, velocityY));
/*  63 */             ActorGestureListener.this.fling(ActorGestureListener.this.event, ActorGestureListener.tmpCoords.x, ActorGestureListener.tmpCoords.y, button);
/*  64 */             return true;
/*     */           }
/*     */           
/*     */           public boolean pan(float stageX, float stageY, float deltaX, float deltaY) {
/*  68 */             stageToLocalAmount(ActorGestureListener.tmpCoords.set(deltaX, deltaY));
/*  69 */             deltaX = ActorGestureListener.tmpCoords.x;
/*  70 */             deltaY = ActorGestureListener.tmpCoords.y;
/*  71 */             ActorGestureListener.this.actor.stageToLocalCoordinates(ActorGestureListener.tmpCoords.set(stageX, stageY));
/*  72 */             ActorGestureListener.this.pan(ActorGestureListener.this.event, ActorGestureListener.tmpCoords.x, ActorGestureListener.tmpCoords.y, deltaX, deltaY);
/*  73 */             return true;
/*     */           }
/*     */           
/*     */           public boolean panStop(float stageX, float stageY, int pointer, int button) {
/*  77 */             ActorGestureListener.this.actor.stageToLocalCoordinates(ActorGestureListener.tmpCoords.set(stageX, stageY));
/*  78 */             ActorGestureListener.this.panStop(ActorGestureListener.this.event, ActorGestureListener.tmpCoords.x, ActorGestureListener.tmpCoords.y, pointer, button);
/*  79 */             return true;
/*     */           }
/*     */           
/*     */           public boolean zoom(float initialDistance, float distance) {
/*  83 */             ActorGestureListener.this.zoom(ActorGestureListener.this.event, initialDistance, distance);
/*  84 */             return true;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean pinch(Vector2 stageInitialPointer1, Vector2 stageInitialPointer2, Vector2 stagePointer1, Vector2 stagePointer2) {
/*  89 */             ActorGestureListener.this.actor.stageToLocalCoordinates(this.initialPointer1.set(stageInitialPointer1));
/*  90 */             ActorGestureListener.this.actor.stageToLocalCoordinates(this.initialPointer2.set(stageInitialPointer2));
/*  91 */             ActorGestureListener.this.actor.stageToLocalCoordinates(this.pointer1.set(stagePointer1));
/*  92 */             ActorGestureListener.this.actor.stageToLocalCoordinates(this.pointer2.set(stagePointer2));
/*  93 */             ActorGestureListener.this.pinch(ActorGestureListener.this.event, this.initialPointer1, this.initialPointer2, this.pointer1, this.pointer2);
/*  94 */             return true;
/*     */           }
/*     */           
/*     */           private void stageToLocalAmount(Vector2 amount) {
/*  98 */             ActorGestureListener.this.actor.stageToLocalCoordinates(amount);
/*  99 */             amount.sub(ActorGestureListener.this.actor.stageToLocalCoordinates(ActorGestureListener.tmpCoords2.set(0.0F, 0.0F)));
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public boolean handle(Event e) {
/* 105 */     if (!(e instanceof InputEvent)) return false; 
/* 106 */     InputEvent event = (InputEvent)e;
/*     */     
/* 108 */     switch (event.getType()) {
/*     */       case touchDown:
/* 110 */         this.actor = event.getListenerActor();
/* 111 */         this.touchDownTarget = event.getTarget();
/* 112 */         this.detector.touchDown(event.getStageX(), event.getStageY(), event.getPointer(), event.getButton());
/* 113 */         this.actor.stageToLocalCoordinates(tmpCoords.set(event.getStageX(), event.getStageY()));
/* 114 */         touchDown(event, tmpCoords.x, tmpCoords.y, event.getPointer(), event.getButton());
/* 115 */         if (event.getTouchFocus()) event.getStage().addTouchFocus(this, event.getListenerActor(), event.getTarget(), event
/* 116 */               .getPointer(), event.getButton()); 
/* 117 */         return true;
/*     */       case touchUp:
/* 119 */         if (event.isTouchFocusCancel()) {
/* 120 */           this.detector.reset();
/* 121 */           return false;
/*     */         } 
/* 123 */         this.event = event;
/* 124 */         this.actor = event.getListenerActor();
/* 125 */         this.detector.touchUp(event.getStageX(), event.getStageY(), event.getPointer(), event.getButton());
/* 126 */         this.actor.stageToLocalCoordinates(tmpCoords.set(event.getStageX(), event.getStageY()));
/* 127 */         touchUp(event, tmpCoords.x, tmpCoords.y, event.getPointer(), event.getButton());
/* 128 */         return true;
/*     */       case touchDragged:
/* 130 */         this.event = event;
/* 131 */         this.actor = event.getListenerActor();
/* 132 */         this.detector.touchDragged(event.getStageX(), event.getStageY(), event.getPointer());
/* 133 */         return true;
/*     */     } 
/* 135 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void touchDown(InputEvent event, float x, float y, int pointer, int button) {}
/*     */ 
/*     */   
/*     */   public void touchUp(InputEvent event, float x, float y, int pointer, int button) {}
/*     */ 
/*     */   
/*     */   public void tap(InputEvent event, float x, float y, int count, int button) {}
/*     */ 
/*     */   
/*     */   public boolean longPress(Actor actor, float x, float y) {
/* 150 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void fling(InputEvent event, float velocityX, float velocityY, int button) {}
/*     */ 
/*     */   
/*     */   public void pan(InputEvent event, float x, float y, float deltaX, float deltaY) {}
/*     */ 
/*     */   
/*     */   public void panStop(InputEvent event, float x, float y, int pointer, int button) {}
/*     */ 
/*     */   
/*     */   public void zoom(InputEvent event, float initialDistance, float distance) {}
/*     */ 
/*     */   
/*     */   public void pinch(InputEvent event, Vector2 initialPointer1, Vector2 initialPointer2, Vector2 pointer1, Vector2 pointer2) {}
/*     */ 
/*     */   
/*     */   public GestureDetector getGestureDetector() {
/* 170 */     return this.detector;
/*     */   }
/*     */   @Null
/*     */   public Actor getTouchDownTarget() {
/* 174 */     return this.touchDownTarget;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\ActorGestureListener.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */