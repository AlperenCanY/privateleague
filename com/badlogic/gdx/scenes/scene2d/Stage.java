/*     */ package com.badlogic.gdx.scenes.scene2d;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.InputAdapter;
/*     */ import com.badlogic.gdx.graphics.Camera;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.OrthographicCamera;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.ui.Table;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.FocusListener;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.Pool;
/*     */ import com.badlogic.gdx.utils.Pools;
/*     */ import com.badlogic.gdx.utils.Scaling;
/*     */ import com.badlogic.gdx.utils.SnapshotArray;
/*     */ import com.badlogic.gdx.utils.viewport.ScalingViewport;
/*     */ import com.badlogic.gdx.utils.viewport.Viewport;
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
/*     */ 
/*     */ public class Stage
/*     */   extends InputAdapter
/*     */   implements Disposable
/*     */ {
/*     */   static boolean debug;
/*     */   private Viewport viewport;
/*     */   private final Batch batch;
/*     */   private boolean ownsBatch;
/*     */   private Group root;
/*  74 */   private final Vector2 tempCoords = new Vector2();
/*  75 */   private final Actor[] pointerOverActors = new Actor[20];
/*  76 */   private final boolean[] pointerTouched = new boolean[20];
/*  77 */   private final int[] pointerScreenX = new int[20]; private int mouseScreenX; private int mouseScreenY; @Null
/*  78 */   private Actor mouseOverActor; private final int[] pointerScreenY = new int[20]; @Null
/*     */   private Actor keyboardFocus;
/*     */   @Null
/*     */   private Actor scrollFocus;
/*  82 */   final SnapshotArray<TouchFocus> touchFocuses = new SnapshotArray(true, 4, TouchFocus.class); private boolean actionsRequestRendering = true; private ShapeRenderer debugShapes;
/*     */   private boolean debugInvisible;
/*     */   private boolean debugAll;
/*     */   private boolean debugUnderMouse;
/*     */   private boolean debugParentUnderMouse;
/*  87 */   private Table.Debug debugTableUnderMouse = Table.Debug.none;
/*  88 */   private final Color debugColor = new Color(0.0F, 1.0F, 0.0F, 0.85F);
/*     */ 
/*     */ 
/*     */   
/*     */   public Stage() {
/*  93 */     this((Viewport)new ScalingViewport(Scaling.stretch, Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), (Camera)new OrthographicCamera()), (Batch)new SpriteBatch());
/*     */     
/*  95 */     this.ownsBatch = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Stage(Viewport viewport) {
/* 101 */     this(viewport, (Batch)new SpriteBatch());
/* 102 */     this.ownsBatch = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Stage(Viewport viewport, Batch batch) {
/* 109 */     if (viewport == null) throw new IllegalArgumentException("viewport cannot be null."); 
/* 110 */     if (batch == null) throw new IllegalArgumentException("batch cannot be null."); 
/* 111 */     this.viewport = viewport;
/* 112 */     this.batch = batch;
/*     */     
/* 114 */     this.root = new Group();
/* 115 */     this.root.setStage(this);
/*     */     
/* 117 */     viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
/*     */   }
/*     */   
/*     */   public void draw() {
/* 121 */     Camera camera = this.viewport.getCamera();
/* 122 */     camera.update();
/*     */     
/* 124 */     if (!this.root.isVisible())
/*     */       return; 
/* 126 */     Batch batch = this.batch;
/* 127 */     batch.setProjectionMatrix(camera.combined);
/* 128 */     batch.begin();
/* 129 */     this.root.draw(batch, 1.0F);
/* 130 */     batch.end();
/*     */     
/* 132 */     if (debug) drawDebug(); 
/*     */   }
/*     */   
/*     */   private void drawDebug() {
/* 136 */     if (this.debugShapes == null) {
/* 137 */       this.debugShapes = new ShapeRenderer();
/* 138 */       this.debugShapes.setAutoShapeType(true);
/*     */     } 
/*     */     
/* 141 */     if (this.debugUnderMouse || this.debugParentUnderMouse || this.debugTableUnderMouse != Table.Debug.none)
/* 142 */     { screenToStageCoordinates(this.tempCoords.set(Gdx.input.getX(), Gdx.input.getY()));
/* 143 */       Actor actor = hit(this.tempCoords.x, this.tempCoords.y, true);
/* 144 */       if (actor == null)
/*     */         return; 
/* 146 */       if (this.debugParentUnderMouse && actor.parent != null) actor = actor.parent;
/*     */       
/* 148 */       if (this.debugTableUnderMouse == Table.Debug.none) {
/* 149 */         actor.setDebug(true);
/*     */       } else {
/* 151 */         while (actor != null && 
/* 152 */           !(actor instanceof Table)) {
/* 153 */           actor = actor.parent;
/*     */         }
/* 155 */         if (actor == null)
/* 156 */           return;  ((Table)actor).debug(this.debugTableUnderMouse);
/*     */       } 
/*     */       
/* 159 */       if (this.debugAll && actor instanceof Group) ((Group)actor).debugAll();
/*     */       
/* 161 */       disableDebug(this.root, actor); }
/*     */     
/* 163 */     else if (this.debugAll) { this.root.debugAll(); }
/*     */ 
/*     */     
/* 166 */     Gdx.gl.glEnable(3042);
/* 167 */     this.debugShapes.setProjectionMatrix((this.viewport.getCamera()).combined);
/* 168 */     this.debugShapes.begin();
/* 169 */     this.root.drawDebug(this.debugShapes);
/* 170 */     this.debugShapes.end();
/* 171 */     Gdx.gl.glDisable(3042);
/*     */   }
/*     */ 
/*     */   
/*     */   private void disableDebug(Actor actor, Actor except) {
/* 176 */     if (actor == except)
/* 177 */       return;  actor.setDebug(false);
/* 178 */     if (actor instanceof Group) {
/* 179 */       SnapshotArray<Actor> children = ((Group)actor).children;
/* 180 */       for (int i = 0, n = children.size; i < n; i++) {
/* 181 */         disableDebug((Actor)children.get(i), except);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void act() {
/* 187 */     act(Math.min(Gdx.graphics.getDeltaTime(), 0.033333335F));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void act(float delta) {
/* 195 */     for (int pointer = 0, n = this.pointerOverActors.length; pointer < n; pointer++) {
/* 196 */       Actor overLast = this.pointerOverActors[pointer];
/*     */       
/* 198 */       if (!this.pointerTouched[pointer]) {
/* 199 */         if (overLast != null) {
/* 200 */           this.pointerOverActors[pointer] = null;
/* 201 */           screenToStageCoordinates(this.tempCoords.set(this.pointerScreenX[pointer], this.pointerScreenY[pointer]));
/*     */           
/* 203 */           InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 204 */           event.setType(InputEvent.Type.exit);
/* 205 */           event.setStage(this);
/* 206 */           event.setStageX(this.tempCoords.x);
/* 207 */           event.setStageY(this.tempCoords.y);
/* 208 */           event.setRelatedActor(overLast);
/* 209 */           event.setPointer(pointer);
/* 210 */           overLast.fire(event);
/* 211 */           Pools.free(event);
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/* 216 */         this.pointerOverActors[pointer] = fireEnterAndExit(overLast, this.pointerScreenX[pointer], this.pointerScreenY[pointer], pointer);
/*     */       } 
/*     */     } 
/* 219 */     Application.ApplicationType type = Gdx.app.getType();
/* 220 */     if (type == Application.ApplicationType.Desktop || type == Application.ApplicationType.Applet || type == Application.ApplicationType.WebGL)
/*     */     {
/* 222 */       this.mouseOverActor = fireEnterAndExit(this.mouseOverActor, this.mouseScreenX, this.mouseScreenY, -1);
/*     */     }
/*     */ 
/*     */     
/* 226 */     this.root.act(delta);
/*     */   }
/*     */   
/*     */   @Null
/*     */   private Actor fireEnterAndExit(@Null Actor overLast, int screenX, int screenY, int pointer) {
/* 231 */     screenToStageCoordinates(this.tempCoords.set(screenX, screenY));
/* 232 */     Actor over = hit(this.tempCoords.x, this.tempCoords.y, true);
/* 233 */     if (over == overLast) return overLast;
/*     */ 
/*     */     
/* 236 */     if (overLast != null) {
/* 237 */       InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 238 */       event.setStage(this);
/* 239 */       event.setStageX(this.tempCoords.x);
/* 240 */       event.setStageY(this.tempCoords.y);
/* 241 */       event.setPointer(pointer);
/* 242 */       event.setType(InputEvent.Type.exit);
/* 243 */       event.setRelatedActor(over);
/* 244 */       overLast.fire(event);
/* 245 */       Pools.free(event);
/*     */     } 
/*     */     
/* 248 */     if (over != null) {
/* 249 */       InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 250 */       event.setStage(this);
/* 251 */       event.setStageX(this.tempCoords.x);
/* 252 */       event.setStageY(this.tempCoords.y);
/* 253 */       event.setPointer(pointer);
/* 254 */       event.setType(InputEvent.Type.enter);
/* 255 */       event.setRelatedActor(overLast);
/* 256 */       over.fire(event);
/* 257 */       Pools.free(event);
/*     */     } 
/* 259 */     return over;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean touchDown(int screenX, int screenY, int pointer, int button) {
/* 265 */     if (!isInsideViewport(screenX, screenY)) return false;
/*     */     
/* 267 */     this.pointerTouched[pointer] = true;
/* 268 */     this.pointerScreenX[pointer] = screenX;
/* 269 */     this.pointerScreenY[pointer] = screenY;
/*     */     
/* 271 */     screenToStageCoordinates(this.tempCoords.set(screenX, screenY));
/*     */     
/* 273 */     InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 274 */     event.setType(InputEvent.Type.touchDown);
/* 275 */     event.setStage(this);
/* 276 */     event.setStageX(this.tempCoords.x);
/* 277 */     event.setStageY(this.tempCoords.y);
/* 278 */     event.setPointer(pointer);
/* 279 */     event.setButton(button);
/*     */     
/* 281 */     Actor target = hit(this.tempCoords.x, this.tempCoords.y, true);
/* 282 */     if (target == null) {
/* 283 */       if (this.root.getTouchable() == Touchable.enabled) this.root.fire(event); 
/*     */     } else {
/* 285 */       target.fire(event);
/*     */     } 
/* 287 */     boolean handled = event.isHandled();
/* 288 */     Pools.free(event);
/* 289 */     return handled;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean touchDragged(int screenX, int screenY, int pointer) {
/* 295 */     this.pointerScreenX[pointer] = screenX;
/* 296 */     this.pointerScreenY[pointer] = screenY;
/* 297 */     this.mouseScreenX = screenX;
/* 298 */     this.mouseScreenY = screenY;
/*     */     
/* 300 */     if (this.touchFocuses.size == 0) return false;
/*     */     
/* 302 */     screenToStageCoordinates(this.tempCoords.set(screenX, screenY));
/*     */     
/* 304 */     InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 305 */     event.setType(InputEvent.Type.touchDragged);
/* 306 */     event.setStage(this);
/* 307 */     event.setStageX(this.tempCoords.x);
/* 308 */     event.setStageY(this.tempCoords.y);
/* 309 */     event.setPointer(pointer);
/*     */     
/* 311 */     SnapshotArray<TouchFocus> touchFocuses = this.touchFocuses;
/* 312 */     TouchFocus[] focuses = (TouchFocus[])touchFocuses.begin();
/* 313 */     for (int i = 0, n = touchFocuses.size; i < n; i++) {
/* 314 */       TouchFocus focus = focuses[i];
/* 315 */       if (focus.pointer == pointer && 
/* 316 */         touchFocuses.contains(focus, true)) {
/* 317 */         event.setTarget(focus.target);
/* 318 */         event.setListenerActor(focus.listenerActor);
/* 319 */         if (focus.listener.handle(event)) event.handle(); 
/*     */       } 
/* 321 */     }  touchFocuses.end();
/*     */     
/* 323 */     boolean handled = event.isHandled();
/* 324 */     Pools.free(event);
/* 325 */     return handled;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean touchUp(int screenX, int screenY, int pointer, int button) {
/* 331 */     this.pointerTouched[pointer] = false;
/* 332 */     this.pointerScreenX[pointer] = screenX;
/* 333 */     this.pointerScreenY[pointer] = screenY;
/*     */     
/* 335 */     if (this.touchFocuses.size == 0) return false;
/*     */     
/* 337 */     screenToStageCoordinates(this.tempCoords.set(screenX, screenY));
/*     */     
/* 339 */     InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 340 */     event.setType(InputEvent.Type.touchUp);
/* 341 */     event.setStage(this);
/* 342 */     event.setStageX(this.tempCoords.x);
/* 343 */     event.setStageY(this.tempCoords.y);
/* 344 */     event.setPointer(pointer);
/* 345 */     event.setButton(button);
/*     */     
/* 347 */     SnapshotArray<TouchFocus> touchFocuses = this.touchFocuses;
/* 348 */     TouchFocus[] focuses = (TouchFocus[])touchFocuses.begin();
/* 349 */     for (int i = 0, n = touchFocuses.size; i < n; i++) {
/* 350 */       TouchFocus focus = focuses[i];
/* 351 */       if (focus.pointer == pointer && focus.button == button && 
/* 352 */         touchFocuses.removeValue(focus, true)) {
/* 353 */         event.setTarget(focus.target);
/* 354 */         event.setListenerActor(focus.listenerActor);
/* 355 */         if (focus.listener.handle(event)) event.handle(); 
/* 356 */         Pools.free(focus);
/*     */       } 
/* 358 */     }  touchFocuses.end();
/*     */     
/* 360 */     boolean handled = event.isHandled();
/* 361 */     Pools.free(event);
/* 362 */     return handled;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean mouseMoved(int screenX, int screenY) {
/* 368 */     this.mouseScreenX = screenX;
/* 369 */     this.mouseScreenY = screenY;
/*     */     
/* 371 */     if (!isInsideViewport(screenX, screenY)) return false;
/*     */     
/* 373 */     screenToStageCoordinates(this.tempCoords.set(screenX, screenY));
/*     */     
/* 375 */     InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 376 */     event.setStage(this);
/* 377 */     event.setType(InputEvent.Type.mouseMoved);
/* 378 */     event.setStageX(this.tempCoords.x);
/* 379 */     event.setStageY(this.tempCoords.y);
/*     */     
/* 381 */     Actor target = hit(this.tempCoords.x, this.tempCoords.y, true);
/* 382 */     if (target == null) target = this.root;
/*     */     
/* 384 */     target.fire(event);
/* 385 */     boolean handled = event.isHandled();
/* 386 */     Pools.free(event);
/* 387 */     return handled;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean scrolled(float amountX, float amountY) {
/* 393 */     Actor target = (this.scrollFocus == null) ? this.root : this.scrollFocus;
/*     */     
/* 395 */     screenToStageCoordinates(this.tempCoords.set(this.mouseScreenX, this.mouseScreenY));
/*     */     
/* 397 */     InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 398 */     event.setStage(this);
/* 399 */     event.setType(InputEvent.Type.scrolled);
/* 400 */     event.setScrollAmountX(amountX);
/* 401 */     event.setScrollAmountY(amountY);
/* 402 */     event.setStageX(this.tempCoords.x);
/* 403 */     event.setStageY(this.tempCoords.y);
/* 404 */     target.fire(event);
/* 405 */     boolean handled = event.isHandled();
/* 406 */     Pools.free(event);
/* 407 */     return handled;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean keyDown(int keyCode) {
/* 413 */     Actor target = (this.keyboardFocus == null) ? this.root : this.keyboardFocus;
/* 414 */     InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 415 */     event.setStage(this);
/* 416 */     event.setType(InputEvent.Type.keyDown);
/* 417 */     event.setKeyCode(keyCode);
/* 418 */     target.fire(event);
/* 419 */     boolean handled = event.isHandled();
/* 420 */     Pools.free(event);
/* 421 */     return handled;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean keyUp(int keyCode) {
/* 427 */     Actor target = (this.keyboardFocus == null) ? this.root : this.keyboardFocus;
/* 428 */     InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 429 */     event.setStage(this);
/* 430 */     event.setType(InputEvent.Type.keyUp);
/* 431 */     event.setKeyCode(keyCode);
/* 432 */     target.fire(event);
/* 433 */     boolean handled = event.isHandled();
/* 434 */     Pools.free(event);
/* 435 */     return handled;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean keyTyped(char character) {
/* 441 */     Actor target = (this.keyboardFocus == null) ? this.root : this.keyboardFocus;
/* 442 */     InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 443 */     event.setStage(this);
/* 444 */     event.setType(InputEvent.Type.keyTyped);
/* 445 */     event.setCharacter(character);
/* 446 */     target.fire(event);
/* 447 */     boolean handled = event.isHandled();
/* 448 */     Pools.free(event);
/* 449 */     return handled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTouchFocus(EventListener listener, Actor listenerActor, Actor target, int pointer, int button) {
/* 457 */     TouchFocus focus = (TouchFocus)Pools.obtain(TouchFocus.class);
/* 458 */     focus.listenerActor = listenerActor;
/* 459 */     focus.target = target;
/* 460 */     focus.listener = listener;
/* 461 */     focus.pointer = pointer;
/* 462 */     focus.button = button;
/* 463 */     this.touchFocuses.add(focus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeTouchFocus(EventListener listener, Actor listenerActor, Actor target, int pointer, int button) {
/* 469 */     SnapshotArray<TouchFocus> touchFocuses = this.touchFocuses;
/* 470 */     for (int i = touchFocuses.size - 1; i >= 0; i--) {
/* 471 */       TouchFocus focus = (TouchFocus)touchFocuses.get(i);
/* 472 */       if (focus.listener == listener && focus.listenerActor == listenerActor && focus.target == target && focus.pointer == pointer && focus.button == button) {
/*     */         
/* 474 */         touchFocuses.removeIndex(i);
/* 475 */         Pools.free(focus);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelTouchFocus(Actor listenerActor) {
/* 485 */     InputEvent event = null;
/* 486 */     SnapshotArray<TouchFocus> touchFocuses = this.touchFocuses;
/* 487 */     TouchFocus[] items = (TouchFocus[])touchFocuses.begin();
/* 488 */     for (int i = 0, n = touchFocuses.size; i < n; i++) {
/* 489 */       TouchFocus focus = items[i];
/* 490 */       if (focus.listenerActor == listenerActor && 
/* 491 */         touchFocuses.removeValue(focus, true)) {
/*     */         
/* 493 */         if (event == null) {
/* 494 */           event = (InputEvent)Pools.obtain(InputEvent.class);
/* 495 */           event.setStage(this);
/* 496 */           event.setType(InputEvent.Type.touchUp);
/* 497 */           event.setStageX(-2.1474836E9F);
/* 498 */           event.setStageY(-2.1474836E9F);
/*     */         } 
/*     */         
/* 501 */         event.setTarget(focus.target);
/* 502 */         event.setListenerActor(focus.listenerActor);
/* 503 */         event.setPointer(focus.pointer);
/* 504 */         event.setButton(focus.button);
/* 505 */         focus.listener.handle(event);
/*     */       } 
/*     */     } 
/* 508 */     touchFocuses.end();
/*     */     
/* 510 */     if (event != null) Pools.free(event);
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelTouchFocus() {
/* 517 */     cancelTouchFocusExcept(null, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelTouchFocusExcept(@Null EventListener exceptListener, @Null Actor exceptActor) {
/* 523 */     InputEvent event = (InputEvent)Pools.obtain(InputEvent.class);
/* 524 */     event.setStage(this);
/* 525 */     event.setType(InputEvent.Type.touchUp);
/* 526 */     event.setStageX(-2.1474836E9F);
/* 527 */     event.setStageY(-2.1474836E9F);
/*     */ 
/*     */ 
/*     */     
/* 531 */     SnapshotArray<TouchFocus> touchFocuses = this.touchFocuses;
/* 532 */     TouchFocus[] items = (TouchFocus[])touchFocuses.begin();
/* 533 */     for (int i = 0, n = touchFocuses.size; i < n; i++) {
/* 534 */       TouchFocus focus = items[i];
/* 535 */       if ((focus.listener != exceptListener || focus.listenerActor != exceptActor) && 
/* 536 */         touchFocuses.removeValue(focus, true)) {
/* 537 */         event.setTarget(focus.target);
/* 538 */         event.setListenerActor(focus.listenerActor);
/* 539 */         event.setPointer(focus.pointer);
/* 540 */         event.setButton(focus.button);
/* 541 */         focus.listener.handle(event);
/*     */       } 
/*     */     } 
/* 544 */     touchFocuses.end();
/*     */     
/* 546 */     Pools.free(event);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addActor(Actor actor) {
/* 552 */     this.root.addActor(actor);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addAction(Action action) {
/* 558 */     this.root.addAction(action);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<Actor> getActors() {
/* 564 */     return (Array<Actor>)this.root.children;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addListener(EventListener listener) {
/* 570 */     return this.root.addListener(listener);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeListener(EventListener listener) {
/* 576 */     return this.root.removeListener(listener);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addCaptureListener(EventListener listener) {
/* 582 */     return this.root.addCaptureListener(listener);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean removeCaptureListener(EventListener listener) {
/* 588 */     return this.root.removeCaptureListener(listener);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 593 */     unfocusAll();
/* 594 */     this.root.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void unfocusAll() {
/* 599 */     setScrollFocus(null);
/* 600 */     setKeyboardFocus(null);
/* 601 */     cancelTouchFocus();
/*     */   }
/*     */ 
/*     */   
/*     */   public void unfocus(Actor actor) {
/* 606 */     cancelTouchFocus(actor);
/* 607 */     if (this.scrollFocus != null && this.scrollFocus.isDescendantOf(actor)) setScrollFocus(null); 
/* 608 */     if (this.keyboardFocus != null && this.keyboardFocus.isDescendantOf(actor)) setKeyboardFocus(null);
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setKeyboardFocus(@Null Actor actor) {
/* 615 */     if (this.keyboardFocus == actor) return true; 
/* 616 */     FocusListener.FocusEvent event = (FocusListener.FocusEvent)Pools.obtain(FocusListener.FocusEvent.class);
/* 617 */     event.setStage(this);
/* 618 */     event.setType(FocusListener.FocusEvent.Type.keyboard);
/* 619 */     Actor oldKeyboardFocus = this.keyboardFocus;
/* 620 */     if (oldKeyboardFocus != null) {
/* 621 */       event.setFocused(false);
/* 622 */       event.setRelatedActor(actor);
/* 623 */       oldKeyboardFocus.fire((Event)event);
/*     */     } 
/* 625 */     boolean success = !event.isCancelled();
/* 626 */     if (success) {
/* 627 */       this.keyboardFocus = actor;
/* 628 */       if (actor != null) {
/* 629 */         event.setFocused(true);
/* 630 */         event.setRelatedActor(oldKeyboardFocus);
/* 631 */         actor.fire((Event)event);
/* 632 */         success = !event.isCancelled();
/* 633 */         if (!success) this.keyboardFocus = oldKeyboardFocus; 
/*     */       } 
/*     */     } 
/* 636 */     Pools.free(event);
/* 637 */     return success;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public Actor getKeyboardFocus() {
/* 643 */     return this.keyboardFocus;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setScrollFocus(@Null Actor actor) {
/* 650 */     if (this.scrollFocus == actor) return true; 
/* 651 */     FocusListener.FocusEvent event = (FocusListener.FocusEvent)Pools.obtain(FocusListener.FocusEvent.class);
/* 652 */     event.setStage(this);
/* 653 */     event.setType(FocusListener.FocusEvent.Type.scroll);
/* 654 */     Actor oldScrollFocus = this.scrollFocus;
/* 655 */     if (oldScrollFocus != null) {
/* 656 */       event.setFocused(false);
/* 657 */       event.setRelatedActor(actor);
/* 658 */       oldScrollFocus.fire((Event)event);
/*     */     } 
/* 660 */     boolean success = !event.isCancelled();
/* 661 */     if (success) {
/* 662 */       this.scrollFocus = actor;
/* 663 */       if (actor != null) {
/* 664 */         event.setFocused(true);
/* 665 */         event.setRelatedActor(oldScrollFocus);
/* 666 */         actor.fire((Event)event);
/* 667 */         success = !event.isCancelled();
/* 668 */         if (!success) this.scrollFocus = oldScrollFocus; 
/*     */       } 
/*     */     } 
/* 671 */     Pools.free(event);
/* 672 */     return success;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public Actor getScrollFocus() {
/* 678 */     return this.scrollFocus;
/*     */   }
/*     */   
/*     */   public Batch getBatch() {
/* 682 */     return this.batch;
/*     */   }
/*     */   
/*     */   public Viewport getViewport() {
/* 686 */     return this.viewport;
/*     */   }
/*     */   
/*     */   public void setViewport(Viewport viewport) {
/* 690 */     this.viewport = viewport;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getWidth() {
/* 695 */     return this.viewport.getWorldWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getHeight() {
/* 700 */     return this.viewport.getWorldHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public Camera getCamera() {
/* 705 */     return this.viewport.getCamera();
/*     */   }
/*     */ 
/*     */   
/*     */   public Group getRoot() {
/* 710 */     return this.root;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRoot(Group root) {
/* 716 */     if (root.parent != null) root.parent.removeActor(root, false); 
/* 717 */     this.root = root;
/* 718 */     root.setParent(null);
/* 719 */     root.setStage(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   public Actor hit(float stageX, float stageY, boolean touchable) {
/* 728 */     this.root.parentToLocalCoordinates(this.tempCoords.set(stageX, stageY));
/* 729 */     return this.root.hit(this.tempCoords.x, this.tempCoords.y, touchable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 screenToStageCoordinates(Vector2 screenCoords) {
/* 735 */     this.viewport.unproject(screenCoords);
/* 736 */     return screenCoords;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 stageToScreenCoordinates(Vector2 stageCoords) {
/* 742 */     this.viewport.project(stageCoords);
/* 743 */     stageCoords.y = Gdx.graphics.getHeight() - stageCoords.y;
/* 744 */     return stageCoords;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 toScreenCoordinates(Vector2 coords, Matrix4 transformMatrix) {
/* 752 */     return this.viewport.toScreenCoordinates(coords, transformMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateScissors(Rectangle localRect, Rectangle scissorRect) {
/*     */     Matrix4 transformMatrix;
/* 759 */     if (this.debugShapes != null && this.debugShapes.isDrawing()) {
/* 760 */       transformMatrix = this.debugShapes.getTransformMatrix();
/*     */     } else {
/* 762 */       transformMatrix = this.batch.getTransformMatrix();
/* 763 */     }  this.viewport.calculateScissors(transformMatrix, localRect, scissorRect);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setActionsRequestRendering(boolean actionsRequestRendering) {
/* 770 */     this.actionsRequestRendering = actionsRequestRendering;
/*     */   }
/*     */   
/*     */   public boolean getActionsRequestRendering() {
/* 774 */     return this.actionsRequestRendering;
/*     */   }
/*     */ 
/*     */   
/*     */   public Color getDebugColor() {
/* 779 */     return this.debugColor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDebugInvisible(boolean debugInvisible) {
/* 784 */     this.debugInvisible = debugInvisible;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDebugAll(boolean debugAll) {
/* 789 */     if (this.debugAll == debugAll)
/* 790 */       return;  this.debugAll = debugAll;
/* 791 */     if (debugAll) {
/* 792 */       debug = true;
/*     */     } else {
/* 794 */       this.root.setDebug(false, true);
/*     */     } 
/*     */   }
/*     */   public boolean isDebugAll() {
/* 798 */     return this.debugAll;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDebugUnderMouse(boolean debugUnderMouse) {
/* 803 */     if (this.debugUnderMouse == debugUnderMouse)
/* 804 */       return;  this.debugUnderMouse = debugUnderMouse;
/* 805 */     if (debugUnderMouse) {
/* 806 */       debug = true;
/*     */     } else {
/* 808 */       this.root.setDebug(false, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDebugParentUnderMouse(boolean debugParentUnderMouse) {
/* 814 */     if (this.debugParentUnderMouse == debugParentUnderMouse)
/* 815 */       return;  this.debugParentUnderMouse = debugParentUnderMouse;
/* 816 */     if (debugParentUnderMouse) {
/* 817 */       debug = true;
/*     */     } else {
/* 819 */       this.root.setDebug(false, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDebugTableUnderMouse(@Null Table.Debug debugTableUnderMouse) {
/* 826 */     if (debugTableUnderMouse == null) debugTableUnderMouse = Table.Debug.none; 
/* 827 */     if (this.debugTableUnderMouse == debugTableUnderMouse)
/* 828 */       return;  this.debugTableUnderMouse = debugTableUnderMouse;
/* 829 */     if (debugTableUnderMouse != Table.Debug.none) {
/* 830 */       debug = true;
/*     */     } else {
/* 832 */       this.root.setDebug(false, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDebugTableUnderMouse(boolean debugTableUnderMouse) {
/* 838 */     setDebugTableUnderMouse(debugTableUnderMouse ? Table.Debug.all : Table.Debug.none);
/*     */   }
/*     */   
/*     */   public void dispose() {
/* 842 */     clear();
/* 843 */     if (this.ownsBatch) this.batch.dispose(); 
/* 844 */     if (this.debugShapes != null) {
/* 845 */       this.debugShapes.dispose();
/*     */     }
/*     */   }
/*     */   
/*     */   protected boolean isInsideViewport(int screenX, int screenY) {
/* 850 */     int x0 = this.viewport.getScreenX();
/* 851 */     int x1 = x0 + this.viewport.getScreenWidth();
/* 852 */     int y0 = this.viewport.getScreenY();
/* 853 */     int y1 = y0 + this.viewport.getScreenHeight();
/* 854 */     screenY = Gdx.graphics.getHeight() - 1 - screenY;
/* 855 */     return (screenX >= x0 && screenX < x1 && screenY >= y0 && screenY < y1);
/*     */   }
/*     */   
/*     */   public static final class TouchFocus implements Pool.Poolable {
/*     */     EventListener listener;
/*     */     Actor listenerActor;
/*     */     Actor target;
/*     */     int pointer;
/*     */     int button;
/*     */     
/*     */     public void reset() {
/* 866 */       this.listenerActor = null;
/* 867 */       this.listener = null;
/* 868 */       this.target = null;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\Stage.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */