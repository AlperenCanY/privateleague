/*     */ package com.badlogic.gdx.scenes.scene2d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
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
/*     */ public class DragAndDrop
/*     */ {
/*  33 */   static final Vector2 tmpVector = new Vector2();
/*     */   
/*     */   Source dragSource;
/*     */   Payload payload;
/*     */   Actor dragActor;
/*     */   boolean removeDragActor;
/*     */   Target target;
/*     */   boolean isValidTarget;
/*  41 */   final Array<Target> targets = new Array();
/*  42 */   final ObjectMap<Source, DragListener> sourceListeners = new ObjectMap();
/*  43 */   private float tapSquareSize = 8.0F;
/*     */   private int button;
/*  45 */   float dragActorX = 0.0F; float dragActorY = 0.0F; float touchOffsetX;
/*     */   float touchOffsetY;
/*     */   long dragValidTime;
/*  48 */   int dragTime = 250;
/*  49 */   int activePointer = -1;
/*     */   boolean cancelTouchFocus = true;
/*     */   boolean keepWithinStage = true;
/*     */   
/*     */   public void addSource(final Source source) {
/*  54 */     DragListener listener = new DragListener() {
/*     */         public void dragStart(InputEvent event, float x, float y, int pointer) {
/*  56 */           if (DragAndDrop.this.activePointer != -1) {
/*  57 */             event.stop();
/*     */             
/*     */             return;
/*     */           } 
/*  61 */           DragAndDrop.this.activePointer = pointer;
/*     */           
/*  63 */           DragAndDrop.this.dragValidTime = System.currentTimeMillis() + DragAndDrop.this.dragTime;
/*  64 */           DragAndDrop.this.dragSource = source;
/*  65 */           DragAndDrop.this.payload = source.dragStart(event, getTouchDownX(), getTouchDownY(), pointer);
/*  66 */           event.stop();
/*     */           
/*  68 */           if (DragAndDrop.this.cancelTouchFocus && DragAndDrop.this.payload != null) {
/*  69 */             Stage stage = source.getActor().getStage();
/*  70 */             if (stage != null) stage.cancelTouchFocusExcept((EventListener)this, source.getActor()); 
/*     */           } 
/*     */         }
/*     */         
/*     */         public void drag(InputEvent event, float x, float y, int pointer) {
/*  75 */           if (DragAndDrop.this.payload == null)
/*  76 */             return;  if (pointer != DragAndDrop.this.activePointer)
/*     */             return; 
/*  78 */           source.drag(event, x, y, pointer);
/*     */           
/*  80 */           Stage stage = event.getStage();
/*     */ 
/*     */           
/*  83 */           Actor oldDragActor = DragAndDrop.this.dragActor;
/*  84 */           float oldDragActorX = 0.0F, oldDragActorY = 0.0F;
/*  85 */           if (oldDragActor != null) {
/*  86 */             oldDragActorX = oldDragActor.getX();
/*  87 */             oldDragActorY = oldDragActor.getY();
/*  88 */             oldDragActor.setPosition(2.1474836E9F, 2.1474836E9F);
/*     */           } 
/*     */           
/*  91 */           float stageX = event.getStageX() + DragAndDrop.this.touchOffsetX, stageY = event.getStageY() + DragAndDrop.this.touchOffsetY;
/*  92 */           Actor hit = event.getStage().hit(stageX, stageY, true);
/*  93 */           if (hit == null) hit = event.getStage().hit(stageX, stageY, false);
/*     */           
/*  95 */           if (oldDragActor != null) oldDragActor.setPosition(oldDragActorX, oldDragActorY);
/*     */ 
/*     */           
/*  98 */           DragAndDrop.Target newTarget = null;
/*  99 */           DragAndDrop.this.isValidTarget = false;
/* 100 */           if (hit != null) {
/* 101 */             for (int i = 0, n = DragAndDrop.this.targets.size; i < n; ) {
/* 102 */               DragAndDrop.Target target = (DragAndDrop.Target)DragAndDrop.this.targets.get(i);
/* 103 */               if (!target.actor.isAscendantOf(hit)) { i++; continue; }
/* 104 */                newTarget = target;
/* 105 */               target.actor.stageToLocalCoordinates(DragAndDrop.tmpVector.set(stageX, stageY));
/*     */             } 
/*     */           }
/*     */ 
/*     */ 
/*     */           
/* 111 */           if (newTarget != DragAndDrop.this.target) {
/* 112 */             if (DragAndDrop.this.target != null) DragAndDrop.this.target.reset(source, DragAndDrop.this.payload); 
/* 113 */             DragAndDrop.this.target = newTarget;
/*     */           } 
/*     */ 
/*     */           
/* 117 */           if (newTarget != null) DragAndDrop.this.isValidTarget = newTarget.drag(source, DragAndDrop.this.payload, DragAndDrop.tmpVector.x, DragAndDrop.tmpVector.y, pointer);
/*     */ 
/*     */           
/* 120 */           Actor actor = null;
/* 121 */           if (DragAndDrop.this.target != null) actor = DragAndDrop.this.isValidTarget ? DragAndDrop.this.payload.validDragActor : DragAndDrop.this.payload.invalidDragActor; 
/* 122 */           if (actor == null) actor = DragAndDrop.this.payload.dragActor; 
/* 123 */           if (actor != oldDragActor) {
/* 124 */             if (oldDragActor != null && DragAndDrop.this.removeDragActor) oldDragActor.remove(); 
/* 125 */             DragAndDrop.this.dragActor = actor;
/* 126 */             DragAndDrop.this.removeDragActor = (actor.getStage() == null);
/* 127 */             if (DragAndDrop.this.removeDragActor) stage.addActor(actor); 
/*     */           } 
/* 129 */           if (actor == null) {
/*     */             return;
/*     */           }
/* 132 */           float actorX = event.getStageX() - actor.getWidth() + DragAndDrop.this.dragActorX;
/* 133 */           float actorY = event.getStageY() + DragAndDrop.this.dragActorY;
/* 134 */           if (DragAndDrop.this.keepWithinStage) {
/* 135 */             if (actorX < 0.0F) actorX = 0.0F; 
/* 136 */             if (actorY < 0.0F) actorY = 0.0F; 
/* 137 */             if (actorX + actor.getWidth() > stage.getWidth()) actorX = stage.getWidth() - actor.getWidth(); 
/* 138 */             if (actorY + actor.getHeight() > stage.getHeight()) actorY = stage.getHeight() - actor.getHeight(); 
/*     */           } 
/* 140 */           actor.setPosition(actorX, actorY);
/*     */         }
/*     */         
/*     */         public void dragStop(InputEvent event, float x, float y, int pointer) {
/* 144 */           if (pointer != DragAndDrop.this.activePointer)
/* 145 */             return;  DragAndDrop.this.activePointer = -1;
/* 146 */           if (DragAndDrop.this.payload == null)
/*     */             return; 
/* 148 */           if (System.currentTimeMillis() < DragAndDrop.this.dragValidTime) DragAndDrop.this.isValidTarget = false; 
/* 149 */           if (DragAndDrop.this.dragActor != null && DragAndDrop.this.removeDragActor) DragAndDrop.this.dragActor.remove(); 
/* 150 */           if (DragAndDrop.this.isValidTarget) {
/* 151 */             float stageX = event.getStageX() + DragAndDrop.this.touchOffsetX, stageY = event.getStageY() + DragAndDrop.this.touchOffsetY;
/* 152 */             DragAndDrop.this.target.actor.stageToLocalCoordinates(DragAndDrop.tmpVector.set(stageX, stageY));
/* 153 */             DragAndDrop.this.target.drop(source, DragAndDrop.this.payload, DragAndDrop.tmpVector.x, DragAndDrop.tmpVector.y, pointer);
/*     */           } 
/* 155 */           source.dragStop(event, x, y, pointer, DragAndDrop.this.payload, DragAndDrop.this.isValidTarget ? DragAndDrop.this.target : null);
/* 156 */           if (DragAndDrop.this.target != null) DragAndDrop.this.target.reset(source, DragAndDrop.this.payload); 
/* 157 */           DragAndDrop.this.dragSource = null;
/* 158 */           DragAndDrop.this.payload = null;
/* 159 */           DragAndDrop.this.target = null;
/* 160 */           DragAndDrop.this.isValidTarget = false;
/* 161 */           DragAndDrop.this.dragActor = null;
/*     */         }
/*     */       };
/* 164 */     listener.setTapSquareSize(this.tapSquareSize);
/* 165 */     listener.setButton(this.button);
/* 166 */     source.actor.addCaptureListener((EventListener)listener);
/* 167 */     this.sourceListeners.put(source, listener);
/*     */   }
/*     */   
/*     */   public void removeSource(Source source) {
/* 171 */     DragListener dragListener = (DragListener)this.sourceListeners.remove(source);
/* 172 */     source.actor.removeCaptureListener((EventListener)dragListener);
/*     */   }
/*     */   
/*     */   public void addTarget(Target target) {
/* 176 */     this.targets.add(target);
/*     */   }
/*     */   
/*     */   public void removeTarget(Target target) {
/* 180 */     this.targets.removeValue(target, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 185 */     this.targets.clear();
/* 186 */     for (ObjectMap.Entries<ObjectMap.Entry<Source, DragListener>> entries = this.sourceListeners.entries().iterator(); entries.hasNext(); ) { ObjectMap.Entry<Source, DragListener> entry = entries.next();
/* 187 */       ((Source)entry.key).actor.removeCaptureListener((EventListener)entry.value); }
/* 188 */      this.sourceListeners.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void cancelTouchFocusExcept(Source except) {
/* 193 */     DragListener listener = (DragListener)this.sourceListeners.get(except);
/* 194 */     if (listener == null)
/* 195 */       return;  Stage stage = except.getActor().getStage();
/* 196 */     if (stage != null) stage.cancelTouchFocusExcept((EventListener)listener, except.getActor());
/*     */   
/*     */   }
/*     */   
/*     */   public void setTapSquareSize(float halfTapSquareSize) {
/* 201 */     this.tapSquareSize = halfTapSquareSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setButton(int button) {
/* 206 */     this.button = button;
/*     */   }
/*     */   
/*     */   public void setDragActorPosition(float dragActorX, float dragActorY) {
/* 210 */     this.dragActorX = dragActorX;
/* 211 */     this.dragActorY = dragActorY;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTouchOffset(float touchOffsetX, float touchOffsetY) {
/* 217 */     this.touchOffsetX = touchOffsetX;
/* 218 */     this.touchOffsetY = touchOffsetY;
/*     */   }
/*     */   
/*     */   public boolean isDragging() {
/* 222 */     return (this.payload != null);
/*     */   }
/*     */   
/*     */   @Null
/*     */   public Actor getDragActor() {
/* 227 */     return this.dragActor;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public Payload getDragPayload() {
/* 232 */     return this.payload;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public Source getDragSource() {
/* 237 */     return this.dragSource;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDragTime(int dragMillis) {
/* 243 */     this.dragTime = dragMillis;
/*     */   }
/*     */   
/*     */   public int getDragTime() {
/* 247 */     return this.dragTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDragValid() {
/* 252 */     return (this.payload != null && System.currentTimeMillis() >= this.dragValidTime);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCancelTouchFocus(boolean cancelTouchFocus) {
/* 259 */     this.cancelTouchFocus = cancelTouchFocus;
/*     */   }
/*     */   
/*     */   public void setKeepWithinStage(boolean keepWithinStage) {
/* 263 */     this.keepWithinStage = keepWithinStage;
/*     */   }
/*     */ 
/*     */   
/*     */   public static abstract class Source
/*     */   {
/*     */     final Actor actor;
/*     */     
/*     */     public Source(Actor actor) {
/* 272 */       if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 273 */       this.actor = actor;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     @Null
/*     */     public abstract DragAndDrop.Payload dragStart(InputEvent param1InputEvent, float param1Float1, float param1Float2, int param1Int);
/*     */ 
/*     */ 
/*     */     
/*     */     public void drag(InputEvent event, float x, float y, int pointer) {}
/*     */ 
/*     */ 
/*     */     
/*     */     public void dragStop(InputEvent event, float x, float y, int pointer, @Null DragAndDrop.Payload payload, @Null DragAndDrop.Target target) {}
/*     */ 
/*     */     
/*     */     public Actor getActor() {
/* 291 */       return this.actor;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static abstract class Target
/*     */   {
/*     */     final Actor actor;
/*     */     
/*     */     public Target(Actor actor) {
/* 301 */       if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 302 */       this.actor = actor;
/* 303 */       Stage stage = actor.getStage();
/* 304 */       if (stage != null && actor == stage.getRoot()) {
/* 305 */         throw new IllegalArgumentException("The stage root cannot be a drag and drop target.");
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public abstract boolean drag(DragAndDrop.Source param1Source, DragAndDrop.Payload param1Payload, float param1Float1, float param1Float2, int param1Int);
/*     */ 
/*     */ 
/*     */     
/*     */     public void reset(DragAndDrop.Source source, DragAndDrop.Payload payload) {}
/*     */ 
/*     */     
/*     */     public abstract void drop(DragAndDrop.Source param1Source, DragAndDrop.Payload param1Payload, float param1Float1, float param1Float2, int param1Int);
/*     */ 
/*     */     
/*     */     public Actor getActor() {
/* 322 */       return this.actor;
/*     */     } }
/*     */   public static class Payload { @Null
/*     */     Actor dragActor;
/*     */     @Null
/*     */     Actor validDragActor;
/*     */     @Null
/*     */     Actor invalidDragActor;
/*     */     @Null
/*     */     Object object;
/*     */     
/*     */     public void setDragActor(@Null Actor dragActor) {
/* 334 */       this.dragActor = dragActor;
/*     */     }
/*     */     @Null
/*     */     public Actor getDragActor() {
/* 338 */       return this.dragActor;
/*     */     }
/*     */     
/*     */     public void setValidDragActor(@Null Actor validDragActor) {
/* 342 */       this.validDragActor = validDragActor;
/*     */     }
/*     */     @Null
/*     */     public Actor getValidDragActor() {
/* 346 */       return this.validDragActor;
/*     */     }
/*     */     
/*     */     public void setInvalidDragActor(@Null Actor invalidDragActor) {
/* 350 */       this.invalidDragActor = invalidDragActor;
/*     */     }
/*     */     @Null
/*     */     public Actor getInvalidDragActor() {
/* 354 */       return this.invalidDragActor;
/*     */     }
/*     */     @Null
/*     */     public Object getObject() {
/* 358 */       return this.object;
/*     */     }
/*     */     
/*     */     public void setObject(@Null Object object) {
/* 362 */       this.object = object;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\DragAndDrop.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */