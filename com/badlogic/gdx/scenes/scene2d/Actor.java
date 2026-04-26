/*     */ package com.badlogic.gdx.scenes.scene2d;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.DelayedRemovalArray;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.Pools;
/*     */ import com.badlogic.gdx.utils.SnapshotArray;
/*     */ import com.badlogic.gdx.utils.reflect.ClassReflection;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Actor
/*     */ {
/*     */   @Null
/*     */   private Stage stage;
/*     */   @Null
/*     */   Group parent;
/*  60 */   private final DelayedRemovalArray<EventListener> listeners = new DelayedRemovalArray(0);
/*  61 */   private final DelayedRemovalArray<EventListener> captureListeners = new DelayedRemovalArray(0);
/*  62 */   private final Array<Action> actions = new Array(0); @Null
/*     */   private String name; private boolean visible = true; private boolean debug; float x;
/*     */   float y;
/*  65 */   private Touchable touchable = Touchable.enabled;
/*     */   float width;
/*     */   float height;
/*     */   float originX;
/*     */   float originY;
/*  70 */   float scaleX = 1.0F; float scaleY = 1.0F;
/*     */   float rotation;
/*  72 */   final Color color = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   private Object userObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void act(float delta) {
/*  92 */     Array<Action> actions = this.actions;
/*  93 */     if (actions.size == 0)
/*  94 */       return;  if (this.stage != null && this.stage.getActionsRequestRendering()) Gdx.graphics.requestRendering(); 
/*     */     try {
/*  96 */       for (int i = 0; i < actions.size; i++) {
/*  97 */         Action action = (Action)actions.get(i);
/*  98 */         if (action.act(delta) && i < actions.size) {
/*  99 */           Action current = (Action)actions.get(i);
/* 100 */           int actionIndex = (current == action) ? i : actions.indexOf(action, true);
/* 101 */           if (actionIndex != -1) {
/* 102 */             actions.removeIndex(actionIndex);
/* 103 */             action.setActor(null);
/* 104 */             i--;
/*     */           } 
/*     */         } 
/*     */       } 
/* 108 */     } catch (RuntimeException ex) {
/* 109 */       String context = toString();
/* 110 */       throw new RuntimeException("Actor: " + context.substring(0, Math.min(context.length(), 128)), ex);
/*     */     } 
/*     */   }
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
/*     */   public boolean fire(Event event) {
/* 127 */     if (event.getStage() == null) event.setStage(getStage()); 
/* 128 */     event.setTarget(this);
/*     */ 
/*     */     
/* 131 */     Array<Group> ascendants = (Array<Group>)Pools.obtain(Array.class);
/* 132 */     Group parent = this.parent;
/* 133 */     while (parent != null) {
/* 134 */       ascendants.add(parent);
/* 135 */       parent = parent.parent;
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 140 */       Object[] ascendantsArray = ascendants.items; int i;
/* 141 */       for (i = ascendants.size - 1; i >= 0; i--) {
/* 142 */         Group currentTarget = (Group)ascendantsArray[i];
/* 143 */         currentTarget.notify(event, true);
/* 144 */         if (event.isStopped()) return event.isCancelled();
/*     */       
/*     */       } 
/*     */       
/* 148 */       notify(event, true);
/* 149 */       if (event.isStopped()) return event.isCancelled();
/*     */ 
/*     */       
/* 152 */       notify(event, false);
/* 153 */       if (!event.getBubbles()) return event.isCancelled(); 
/* 154 */       if (event.isStopped()) return event.isCancelled();
/*     */       
/*     */       int n;
/* 157 */       for (i = 0, n = ascendants.size; i < n; i++) {
/* 158 */         ((Group)ascendantsArray[i]).notify(event, false);
/* 159 */         if (event.isStopped()) return event.isCancelled();
/*     */       
/*     */       } 
/* 162 */       return event.isCancelled();
/*     */     } finally {
/* 164 */       ascendants.clear();
/* 165 */       Pools.free(ascendants);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean notify(Event event, boolean capture) {
/* 176 */     if (event.getTarget() == null) throw new IllegalArgumentException("The event target cannot be null.");
/*     */     
/* 178 */     DelayedRemovalArray<EventListener> listeners = capture ? this.captureListeners : this.listeners;
/* 179 */     if (listeners.size == 0) return event.isCancelled();
/*     */     
/* 181 */     event.setListenerActor(this);
/* 182 */     event.setCapture(capture);
/* 183 */     if (event.getStage() == null) event.setStage(this.stage);
/*     */     
/*     */     try {
/* 186 */       listeners.begin();
/* 187 */       for (int i = 0, n = listeners.size; i < n; i++) {
/* 188 */         if (((EventListener)listeners.get(i)).handle(event)) event.handle(); 
/* 189 */       }  listeners.end();
/* 190 */     } catch (RuntimeException ex) {
/* 191 */       String context = toString();
/* 192 */       throw new RuntimeException("Actor: " + context.substring(0, Math.min(context.length(), 128)), ex);
/*     */     } 
/*     */     
/* 195 */     return event.isCancelled();
/*     */   }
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
/*     */   @Null
/*     */   public Actor hit(float x, float y, boolean touchable) {
/* 209 */     if (touchable && this.touchable != Touchable.enabled) return null; 
/* 210 */     if (!isVisible()) return null; 
/* 211 */     return (x >= 0.0F && x < this.width && y >= 0.0F && y < this.height) ? this : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean remove() {
/* 217 */     if (this.parent != null) return this.parent.removeActor(this, true); 
/* 218 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addListener(EventListener listener) {
/* 225 */     if (listener == null) throw new IllegalArgumentException("listener cannot be null."); 
/* 226 */     if (!this.listeners.contains(listener, true)) {
/* 227 */       this.listeners.add(listener);
/* 228 */       return true;
/*     */     } 
/* 230 */     return false;
/*     */   }
/*     */   
/*     */   public boolean removeListener(EventListener listener) {
/* 234 */     if (listener == null) throw new IllegalArgumentException("listener cannot be null."); 
/* 235 */     return this.listeners.removeValue(listener, true);
/*     */   }
/*     */   
/*     */   public DelayedRemovalArray<EventListener> getListeners() {
/* 239 */     return this.listeners;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addCaptureListener(EventListener listener) {
/* 245 */     if (listener == null) throw new IllegalArgumentException("listener cannot be null."); 
/* 246 */     if (!this.captureListeners.contains(listener, true)) this.captureListeners.add(listener); 
/* 247 */     return true;
/*     */   }
/*     */   
/*     */   public boolean removeCaptureListener(EventListener listener) {
/* 251 */     if (listener == null) throw new IllegalArgumentException("listener cannot be null."); 
/* 252 */     return this.captureListeners.removeValue(listener, true);
/*     */   }
/*     */   
/*     */   public DelayedRemovalArray<EventListener> getCaptureListeners() {
/* 256 */     return this.captureListeners;
/*     */   }
/*     */   
/*     */   public void addAction(Action action) {
/* 260 */     action.setActor(this);
/* 261 */     this.actions.add(action);
/*     */     
/* 263 */     if (this.stage != null && this.stage.getActionsRequestRendering()) Gdx.graphics.requestRendering();
/*     */   
/*     */   }
/*     */   
/*     */   public void removeAction(@Null Action action) {
/* 268 */     if (action != null && this.actions.removeValue(action, true)) action.setActor(null); 
/*     */   }
/*     */   
/*     */   public Array<Action> getActions() {
/* 272 */     return this.actions;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasActions() {
/* 277 */     return (this.actions.size > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearActions() {
/* 282 */     for (int i = this.actions.size - 1; i >= 0; i--)
/* 283 */       ((Action)this.actions.get(i)).setActor(null); 
/* 284 */     this.actions.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearListeners() {
/* 289 */     this.listeners.clear();
/* 290 */     this.captureListeners.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 295 */     clearActions();
/* 296 */     clearListeners();
/*     */   }
/*     */   
/*     */   @Null
/*     */   public Stage getStage() {
/* 301 */     return this.stage;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setStage(Stage stage) {
/* 307 */     this.stage = stage;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDescendantOf(Actor actor) {
/* 312 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 313 */     Actor parent = this;
/*     */     while (true) {
/* 315 */       if (parent == actor) return true; 
/* 316 */       parent = parent.parent;
/* 317 */       if (parent == null)
/* 318 */         return false; 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isAscendantOf(Actor actor) {
/* 323 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/*     */     while (true) {
/* 325 */       if (actor == this) return true; 
/* 326 */       actor = actor.parent;
/* 327 */       if (actor == null)
/* 328 */         return false; 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Null
/*     */   public <T extends Actor> T firstAscendant(Class<T> type) {
/* 334 */     if (type == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 335 */     Actor actor = this;
/*     */     while (true) {
/* 337 */       if (ClassReflection.isInstance(type, actor)) return (T)actor; 
/* 338 */       actor = actor.parent;
/* 339 */       if (actor == null)
/* 340 */         return null; 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean hasParent() {
/* 345 */     return (this.parent != null);
/*     */   }
/*     */   
/*     */   @Null
/*     */   public Group getParent() {
/* 350 */     return this.parent;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setParent(@Null Group parent) {
/* 356 */     this.parent = parent;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTouchable() {
/* 361 */     return (this.touchable == Touchable.enabled);
/*     */   }
/*     */   
/*     */   public Touchable getTouchable() {
/* 365 */     return this.touchable;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTouchable(Touchable touchable) {
/* 370 */     this.touchable = touchable;
/*     */   }
/*     */   
/*     */   public boolean isVisible() {
/* 374 */     return this.visible;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 379 */     this.visible = visible;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean ascendantsVisible() {
/* 384 */     Actor actor = this;
/*     */     while (true) {
/* 386 */       if (!actor.isVisible()) return false; 
/* 387 */       actor = actor.parent;
/* 388 */       if (actor == null)
/* 389 */         return true; 
/*     */     } 
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public boolean ancestorsVisible() {
/* 395 */     return ascendantsVisible();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasKeyboardFocus() {
/* 400 */     Stage stage = getStage();
/* 401 */     return (stage != null && stage.getKeyboardFocus() == this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasScrollFocus() {
/* 406 */     Stage stage = getStage();
/* 407 */     return (stage != null && stage.getScrollFocus() == this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isTouchFocusTarget() {
/* 413 */     Stage stage = getStage();
/* 414 */     if (stage == null) return false; 
/* 415 */     for (int i = 0, n = stage.touchFocuses.size; i < n; i++) {
/* 416 */       if (((Stage.TouchFocus)stage.touchFocuses.get(i)).target == this) return true; 
/* 417 */     }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isTouchFocusListener() {
/* 423 */     Stage stage = getStage();
/* 424 */     if (stage == null) return false; 
/* 425 */     for (int i = 0, n = stage.touchFocuses.size; i < n; i++) {
/* 426 */       if (((Stage.TouchFocus)stage.touchFocuses.get(i)).listenerActor == this) return true; 
/* 427 */     }  return false;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public Object getUserObject() {
/* 432 */     return this.userObject;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUserObject(@Null Object userObject) {
/* 437 */     this.userObject = userObject;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX() {
/* 442 */     return this.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX(int alignment) {
/* 447 */     float x = this.x;
/* 448 */     if ((alignment & 0x10) != 0) {
/* 449 */       x += this.width;
/* 450 */     } else if ((alignment & 0x8) == 0) {
/* 451 */       x += this.width / 2.0F;
/* 452 */     }  return x;
/*     */   }
/*     */   
/*     */   public void setX(float x) {
/* 456 */     if (this.x != x) {
/* 457 */       this.x = x;
/* 458 */       positionChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setX(float x, int alignment) {
/* 466 */     if ((alignment & 0x10) != 0) {
/* 467 */       x -= this.width;
/* 468 */     } else if ((alignment & 0x8) == 0) {
/* 469 */       x -= this.width / 2.0F;
/*     */     } 
/* 471 */     if (this.x != x) {
/* 472 */       this.x = x;
/* 473 */       positionChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY() {
/* 479 */     return this.y;
/*     */   }
/*     */   
/*     */   public void setY(float y) {
/* 483 */     if (this.y != y) {
/* 484 */       this.y = y;
/* 485 */       positionChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setY(float y, int alignment) {
/* 493 */     if ((alignment & 0x2) != 0) {
/* 494 */       y -= this.height;
/* 495 */     } else if ((alignment & 0x4) == 0) {
/* 496 */       y -= this.height / 2.0F;
/*     */     } 
/* 498 */     if (this.y != y) {
/* 499 */       this.y = y;
/* 500 */       positionChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY(int alignment) {
/* 506 */     float y = this.y;
/* 507 */     if ((alignment & 0x2) != 0) {
/* 508 */       y += this.height;
/* 509 */     } else if ((alignment & 0x4) == 0) {
/* 510 */       y += this.height / 2.0F;
/* 511 */     }  return y;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(float x, float y) {
/* 516 */     if (this.x != x || this.y != y) {
/* 517 */       this.x = x;
/* 518 */       this.y = y;
/* 519 */       positionChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosition(float x, float y, int alignment) {
/* 526 */     if ((alignment & 0x10) != 0) {
/* 527 */       x -= this.width;
/* 528 */     } else if ((alignment & 0x8) == 0) {
/* 529 */       x -= this.width / 2.0F;
/*     */     } 
/* 531 */     if ((alignment & 0x2) != 0) {
/* 532 */       y -= this.height;
/* 533 */     } else if ((alignment & 0x4) == 0) {
/* 534 */       y -= this.height / 2.0F;
/*     */     } 
/* 536 */     if (this.x != x || this.y != y) {
/* 537 */       this.x = x;
/* 538 */       this.y = y;
/* 539 */       positionChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void moveBy(float x, float y) {
/* 545 */     if (x != 0.0F || y != 0.0F) {
/* 546 */       this.x += x;
/* 547 */       this.y += y;
/* 548 */       positionChanged();
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getWidth() {
/* 553 */     return this.width;
/*     */   }
/*     */   
/*     */   public void setWidth(float width) {
/* 557 */     if (this.width != width) {
/* 558 */       this.width = width;
/* 559 */       sizeChanged();
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getHeight() {
/* 564 */     return this.height;
/*     */   }
/*     */   
/*     */   public void setHeight(float height) {
/* 568 */     if (this.height != height) {
/* 569 */       this.height = height;
/* 570 */       sizeChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public float getTop() {
/* 576 */     return this.y + this.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRight() {
/* 581 */     return this.x + this.width;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void positionChanged() {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected void sizeChanged() {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scaleChanged() {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rotationChanged() {}
/*     */ 
/*     */   
/*     */   public void setSize(float width, float height) {
/* 602 */     if (this.width != width || this.height != height) {
/* 603 */       this.width = width;
/* 604 */       this.height = height;
/* 605 */       sizeChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void sizeBy(float size) {
/* 611 */     if (size != 0.0F) {
/* 612 */       this.width += size;
/* 613 */       this.height += size;
/* 614 */       sizeChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void sizeBy(float width, float height) {
/* 620 */     if (width != 0.0F || height != 0.0F) {
/* 621 */       this.width += width;
/* 622 */       this.height += height;
/* 623 */       sizeChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBounds(float x, float y, float width, float height) {
/* 629 */     if (this.x != x || this.y != y) {
/* 630 */       this.x = x;
/* 631 */       this.y = y;
/* 632 */       positionChanged();
/*     */     } 
/* 634 */     if (this.width != width || this.height != height) {
/* 635 */       this.width = width;
/* 636 */       this.height = height;
/* 637 */       sizeChanged();
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getOriginX() {
/* 642 */     return this.originX;
/*     */   }
/*     */   
/*     */   public void setOriginX(float originX) {
/* 646 */     this.originX = originX;
/*     */   }
/*     */   
/*     */   public float getOriginY() {
/* 650 */     return this.originY;
/*     */   }
/*     */   
/*     */   public void setOriginY(float originY) {
/* 654 */     this.originY = originY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOrigin(float originX, float originY) {
/* 659 */     this.originX = originX;
/* 660 */     this.originY = originY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOrigin(int alignment) {
/* 665 */     if ((alignment & 0x8) != 0) {
/* 666 */       this.originX = 0.0F;
/* 667 */     } else if ((alignment & 0x10) != 0) {
/* 668 */       this.originX = this.width;
/*     */     } else {
/* 670 */       this.originX = this.width / 2.0F;
/*     */     } 
/* 672 */     if ((alignment & 0x4) != 0) {
/* 673 */       this.originY = 0.0F;
/* 674 */     } else if ((alignment & 0x2) != 0) {
/* 675 */       this.originY = this.height;
/*     */     } else {
/* 677 */       this.originY = this.height / 2.0F;
/*     */     } 
/*     */   }
/*     */   public float getScaleX() {
/* 681 */     return this.scaleX;
/*     */   }
/*     */   
/*     */   public void setScaleX(float scaleX) {
/* 685 */     if (this.scaleX != scaleX) {
/* 686 */       this.scaleX = scaleX;
/* 687 */       scaleChanged();
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getScaleY() {
/* 692 */     return this.scaleY;
/*     */   }
/*     */   
/*     */   public void setScaleY(float scaleY) {
/* 696 */     if (this.scaleY != scaleY) {
/* 697 */       this.scaleY = scaleY;
/* 698 */       scaleChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setScale(float scaleXY) {
/* 704 */     if (this.scaleX != scaleXY || this.scaleY != scaleXY) {
/* 705 */       this.scaleX = scaleXY;
/* 706 */       this.scaleY = scaleXY;
/* 707 */       scaleChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setScale(float scaleX, float scaleY) {
/* 713 */     if (this.scaleX != scaleX || this.scaleY != scaleY) {
/* 714 */       this.scaleX = scaleX;
/* 715 */       this.scaleY = scaleY;
/* 716 */       scaleChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void scaleBy(float scale) {
/* 722 */     if (scale != 0.0F) {
/* 723 */       this.scaleX += scale;
/* 724 */       this.scaleY += scale;
/* 725 */       scaleChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void scaleBy(float scaleX, float scaleY) {
/* 731 */     if (scaleX != 0.0F || scaleY != 0.0F) {
/* 732 */       this.scaleX += scaleX;
/* 733 */       this.scaleY += scaleY;
/* 734 */       scaleChanged();
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getRotation() {
/* 739 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public void setRotation(float degrees) {
/* 743 */     if (this.rotation != degrees) {
/* 744 */       this.rotation = degrees;
/* 745 */       rotationChanged();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void rotateBy(float amountInDegrees) {
/* 751 */     if (amountInDegrees != 0.0F) {
/* 752 */       this.rotation = (this.rotation + amountInDegrees) % 360.0F;
/* 753 */       rotationChanged();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setColor(Color color) {
/* 758 */     this.color.set(color);
/*     */   }
/*     */   
/*     */   public void setColor(float r, float g, float b, float a) {
/* 762 */     this.color.set(r, g, b, a);
/*     */   }
/*     */ 
/*     */   
/*     */   public Color getColor() {
/* 767 */     return this.color;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public String getName() {
/* 773 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setName(@Null String name) {
/* 780 */     this.name = name;
/*     */   }
/*     */ 
/*     */   
/*     */   public void toFront() {
/* 785 */     setZIndex(2147483647);
/*     */   }
/*     */ 
/*     */   
/*     */   public void toBack() {
/* 790 */     setZIndex(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setZIndex(int index) {
/* 798 */     if (index < 0) throw new IllegalArgumentException("ZIndex cannot be < 0."); 
/* 799 */     Group parent = this.parent;
/* 800 */     if (parent == null) return false; 
/* 801 */     SnapshotArray<Actor> snapshotArray = parent.children;
/* 802 */     if (((Array)snapshotArray).size == 1) return false; 
/* 803 */     index = Math.min(index, ((Array)snapshotArray).size - 1);
/* 804 */     if (snapshotArray.get(index) == this) return false; 
/* 805 */     if (!snapshotArray.removeValue(this, true)) return false; 
/* 806 */     snapshotArray.insert(index, this);
/* 807 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getZIndex() {
/* 813 */     Group parent = this.parent;
/* 814 */     if (parent == null) return -1; 
/* 815 */     return parent.children.indexOf(this, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean clipBegin() {
/* 820 */     return clipBegin(this.x, this.y, this.width, this.height);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean clipBegin(float x, float y, float width, float height) {
/* 829 */     if (width <= 0.0F || height <= 0.0F) return false; 
/* 830 */     Stage stage = this.stage;
/* 831 */     if (stage == null) return false; 
/* 832 */     Rectangle tableBounds = Rectangle.tmp;
/* 833 */     tableBounds.x = x;
/* 834 */     tableBounds.y = y;
/* 835 */     tableBounds.width = width;
/* 836 */     tableBounds.height = height;
/* 837 */     Rectangle scissorBounds = (Rectangle)Pools.obtain(Rectangle.class);
/* 838 */     stage.calculateScissors(tableBounds, scissorBounds);
/* 839 */     if (ScissorStack.pushScissors(scissorBounds)) return true; 
/* 840 */     Pools.free(scissorBounds);
/* 841 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clipEnd() {
/* 846 */     Pools.free(ScissorStack.popScissors());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 screenToLocalCoordinates(Vector2 screenCoords) {
/* 852 */     Stage stage = this.stage;
/* 853 */     if (stage == null) return screenCoords; 
/* 854 */     return stageToLocalCoordinates(stage.screenToStageCoordinates(screenCoords));
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 stageToLocalCoordinates(Vector2 stageCoords) {
/* 859 */     if (this.parent != null) this.parent.stageToLocalCoordinates(stageCoords); 
/* 860 */     parentToLocalCoordinates(stageCoords);
/* 861 */     return stageCoords;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 parentToLocalCoordinates(Vector2 parentCoords) {
/* 866 */     float rotation = this.rotation;
/* 867 */     float scaleX = this.scaleX;
/* 868 */     float scaleY = this.scaleY;
/* 869 */     float childX = this.x;
/* 870 */     float childY = this.y;
/* 871 */     if (rotation == 0.0F) {
/* 872 */       if (scaleX == 1.0F && scaleY == 1.0F) {
/* 873 */         parentCoords.x -= childX;
/* 874 */         parentCoords.y -= childY;
/*     */       } else {
/* 876 */         float originX = this.originX;
/* 877 */         float originY = this.originY;
/* 878 */         parentCoords.x = (parentCoords.x - childX - originX) / scaleX + originX;
/* 879 */         parentCoords.y = (parentCoords.y - childY - originY) / scaleY + originY;
/*     */       } 
/*     */     } else {
/* 882 */       float cos = (float)Math.cos((rotation * 0.017453292F));
/* 883 */       float sin = (float)Math.sin((rotation * 0.017453292F));
/* 884 */       float originX = this.originX;
/* 885 */       float originY = this.originY;
/* 886 */       float tox = parentCoords.x - childX - originX;
/* 887 */       float toy = parentCoords.y - childY - originY;
/* 888 */       parentCoords.x = (tox * cos + toy * sin) / scaleX + originX;
/* 889 */       parentCoords.y = (tox * -sin + toy * cos) / scaleY + originY;
/*     */     } 
/* 891 */     return parentCoords;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 localToScreenCoordinates(Vector2 localCoords) {
/* 897 */     Stage stage = this.stage;
/* 898 */     if (stage == null) return localCoords; 
/* 899 */     return stage.stageToScreenCoordinates(localToAscendantCoordinates(null, localCoords));
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 localToStageCoordinates(Vector2 localCoords) {
/* 904 */     return localToAscendantCoordinates(null, localCoords);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 localToParentCoordinates(Vector2 localCoords) {
/* 909 */     float rotation = -this.rotation;
/* 910 */     float scaleX = this.scaleX;
/* 911 */     float scaleY = this.scaleY;
/* 912 */     float x = this.x;
/* 913 */     float y = this.y;
/* 914 */     if (rotation == 0.0F) {
/* 915 */       if (scaleX == 1.0F && scaleY == 1.0F) {
/* 916 */         localCoords.x += x;
/* 917 */         localCoords.y += y;
/*     */       } else {
/* 919 */         float originX = this.originX;
/* 920 */         float originY = this.originY;
/* 921 */         localCoords.x = (localCoords.x - originX) * scaleX + originX + x;
/* 922 */         localCoords.y = (localCoords.y - originY) * scaleY + originY + y;
/*     */       } 
/*     */     } else {
/* 925 */       float cos = (float)Math.cos((rotation * 0.017453292F));
/* 926 */       float sin = (float)Math.sin((rotation * 0.017453292F));
/* 927 */       float originX = this.originX;
/* 928 */       float originY = this.originY;
/* 929 */       float tox = (localCoords.x - originX) * scaleX;
/* 930 */       float toy = (localCoords.y - originY) * scaleY;
/* 931 */       localCoords.x = tox * cos + toy * sin + originX + x;
/* 932 */       localCoords.y = tox * -sin + toy * cos + originY + y;
/*     */     } 
/* 934 */     return localCoords;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 localToAscendantCoordinates(@Null Actor ascendant, Vector2 localCoords) {
/* 939 */     Actor actor = this;
/*     */     do {
/* 941 */       actor.localToParentCoordinates(localCoords);
/* 942 */       actor = actor.parent;
/* 943 */     } while (actor != ascendant && 
/* 944 */       actor != null);
/* 945 */     return localCoords;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 localToActorCoordinates(Actor actor, Vector2 localCoords) {
/* 950 */     localToStageCoordinates(localCoords);
/* 951 */     return actor.stageToLocalCoordinates(localCoords);
/*     */   }
/*     */ 
/*     */   
/*     */   public void drawDebug(ShapeRenderer shapes) {
/* 956 */     drawDebugBounds(shapes);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawDebugBounds(ShapeRenderer shapes) {
/* 961 */     if (!this.debug)
/* 962 */       return;  shapes.set(ShapeRenderer.ShapeType.Line);
/* 963 */     if (this.stage != null) shapes.setColor(this.stage.getDebugColor()); 
/* 964 */     shapes.rect(this.x, this.y, this.originX, this.originY, this.width, this.height, this.scaleX, this.scaleY, this.rotation);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDebug(boolean enabled) {
/* 969 */     this.debug = enabled;
/* 970 */     if (enabled) Stage.debug = true; 
/*     */   }
/*     */   
/*     */   public boolean getDebug() {
/* 974 */     return this.debug;
/*     */   }
/*     */ 
/*     */   
/*     */   public Actor debug() {
/* 979 */     setDebug(true);
/* 980 */     return this;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 984 */     String name = this.name;
/* 985 */     if (name == null) {
/* 986 */       name = getClass().getName();
/* 987 */       int dotIndex = name.lastIndexOf('.');
/* 988 */       if (dotIndex != -1) name = name.substring(dotIndex + 1); 
/*     */     } 
/* 990 */     return name;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\Actor.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */