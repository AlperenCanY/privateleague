/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*     */ import com.badlogic.gdx.scenes.scene2d.Touchable;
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
/*     */ public class Tooltip<T extends Actor>
/*     */   extends InputListener
/*     */ {
/*  31 */   static Vector2 tmp = new Vector2();
/*     */   
/*     */   private final TooltipManager manager;
/*     */   final Container<T> container;
/*     */   boolean instant;
/*     */   boolean always;
/*     */   Actor targetActor;
/*     */   
/*     */   public Tooltip(@Null T contents) {
/*  40 */     this(contents, TooltipManager.getInstance());
/*     */   }
/*     */ 
/*     */   
/*     */   public Tooltip(@Null T contents, TooltipManager manager) {
/*  45 */     this.manager = manager;
/*     */     
/*  47 */     this.container = new Container<T>((Actor)contents) {
/*     */         public void act(float delta) {
/*  49 */           super.act(delta);
/*  50 */           if (Tooltip.this.targetActor != null && Tooltip.this.targetActor.getStage() == null) remove(); 
/*     */         }
/*     */       };
/*  53 */     this.container.setTouchable(Touchable.disabled);
/*     */   }
/*     */   
/*     */   public TooltipManager getManager() {
/*  57 */     return this.manager;
/*     */   }
/*     */   
/*     */   public Container<T> getContainer() {
/*  61 */     return this.container;
/*     */   }
/*     */   
/*     */   public void setActor(@Null T contents) {
/*  65 */     this.container.setActor(contents);
/*     */   }
/*     */   @Null
/*     */   public T getActor() {
/*  69 */     return this.container.getActor();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInstant(boolean instant) {
/*  74 */     this.instant = instant;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAlways(boolean always) {
/*  79 */     this.always = always;
/*     */   }
/*     */   
/*     */   public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  83 */     if (this.instant) {
/*  84 */       this.container.toFront();
/*  85 */       return false;
/*     */     } 
/*  87 */     this.manager.touchDown(this);
/*  88 */     return false;
/*     */   }
/*     */   
/*     */   public boolean mouseMoved(InputEvent event, float x, float y) {
/*  92 */     if (this.container.hasParent()) return false; 
/*  93 */     setContainerPosition(event.getListenerActor(), x, y);
/*  94 */     return true;
/*     */   }
/*     */   
/*     */   private void setContainerPosition(Actor actor, float x, float y) {
/*  98 */     this.targetActor = actor;
/*  99 */     Stage stage = actor.getStage();
/* 100 */     if (stage == null)
/*     */       return; 
/* 102 */     this.container.pack();
/* 103 */     float offsetX = this.manager.offsetX, offsetY = this.manager.offsetY, dist = this.manager.edgeDistance;
/* 104 */     Vector2 point = actor.localToStageCoordinates(tmp.set(x + offsetX, y - offsetY - this.container.getHeight()));
/* 105 */     if (point.y < dist) point = actor.localToStageCoordinates(tmp.set(x + offsetX, y + offsetY)); 
/* 106 */     if (point.x < dist) point.x = dist; 
/* 107 */     if (point.x + this.container.getWidth() > stage.getWidth() - dist) point.x = stage.getWidth() - dist - this.container.getWidth(); 
/* 108 */     if (point.y + this.container.getHeight() > stage.getHeight() - dist) point.y = stage.getHeight() - dist - this.container.getHeight(); 
/* 109 */     this.container.setPosition(point.x, point.y);
/*     */     
/* 111 */     point = actor.localToStageCoordinates(tmp.set(actor.getWidth() / 2.0F, actor.getHeight() / 2.0F));
/* 112 */     point.sub(this.container.getX(), this.container.getY());
/* 113 */     this.container.setOrigin(point.x, point.y);
/*     */   }
/*     */   
/*     */   public void enter(InputEvent event, float x, float y, int pointer, @Null Actor fromActor) {
/* 117 */     if (pointer != -1)
/* 118 */       return;  if (Gdx.input.isTouched())
/* 119 */       return;  Actor actor = event.getListenerActor();
/* 120 */     if (fromActor != null && fromActor.isDescendantOf(actor))
/* 121 */       return;  setContainerPosition(actor, x, y);
/* 122 */     this.manager.enter(this);
/*     */   }
/*     */   
/*     */   public void exit(InputEvent event, float x, float y, int pointer, @Null Actor toActor) {
/* 126 */     if (toActor != null && toActor.isDescendantOf(event.getListenerActor()))
/* 127 */       return;  hide();
/*     */   }
/*     */   
/*     */   public void hide() {
/* 131 */     this.manager.hide(this);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Tooltip.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */