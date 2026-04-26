/*     */ package com.badlogic.gdx.scenes.scene2d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
/*     */ import com.badlogic.gdx.math.Affine2;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.SnapshotArray;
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
/*     */ public class Group
/*     */   extends Actor
/*     */   implements Cullable
/*     */ {
/*  37 */   private static final Vector2 tmp = new Vector2();
/*     */   
/*  39 */   final SnapshotArray<Actor> children = new SnapshotArray(true, 4, Actor.class);
/*  40 */   private final Affine2 worldTransform = new Affine2();
/*  41 */   private final Matrix4 computedTransform = new Matrix4();
/*  42 */   private final Matrix4 oldTransform = new Matrix4();
/*     */   
/*     */   boolean transform = true;
/*     */   
/*     */   public void act(float delta) {
/*  47 */     super.act(delta);
/*  48 */     Actor[] actors = (Actor[])this.children.begin();
/*  49 */     for (int i = 0, n = this.children.size; i < n; i++)
/*  50 */       actors[i].act(delta); 
/*  51 */     this.children.end();
/*     */   }
/*     */   @Null
/*     */   private Rectangle cullingArea;
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/*  57 */     if (this.transform) applyTransform(batch, computeTransform()); 
/*  58 */     drawChildren(batch, parentAlpha);
/*  59 */     if (this.transform) resetTransform(batch);
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawChildren(Batch batch, float parentAlpha) {
/*  67 */     parentAlpha *= this.color.a;
/*  68 */     SnapshotArray<Actor> children = this.children;
/*  69 */     Actor[] actors = (Actor[])children.begin();
/*  70 */     Rectangle cullingArea = this.cullingArea;
/*  71 */     if (cullingArea != null) {
/*     */       
/*  73 */       float cullLeft = cullingArea.x;
/*  74 */       float cullRight = cullLeft + cullingArea.width;
/*  75 */       float cullBottom = cullingArea.y;
/*  76 */       float cullTop = cullBottom + cullingArea.height;
/*  77 */       if (this.transform) {
/*  78 */         for (int i = 0, n = children.size; i < n; i++) {
/*  79 */           Actor child = actors[i];
/*  80 */           if (child.isVisible()) {
/*  81 */             float cx = child.x, cy = child.y;
/*  82 */             if (cx <= cullRight && cy <= cullTop && cx + child.width >= cullLeft && cy + child.height >= cullBottom)
/*  83 */               child.draw(batch, parentAlpha); 
/*     */           } 
/*     */         } 
/*     */       } else {
/*  87 */         float offsetX = this.x, offsetY = this.y;
/*  88 */         this.x = 0.0F;
/*  89 */         this.y = 0.0F;
/*  90 */         for (int i = 0, n = children.size; i < n; i++) {
/*  91 */           Actor child = actors[i];
/*  92 */           if (child.isVisible()) {
/*  93 */             float cx = child.x, cy = child.y;
/*  94 */             if (cx <= cullRight && cy <= cullTop && cx + child.width >= cullLeft && cy + child.height >= cullBottom) {
/*  95 */               child.x = cx + offsetX;
/*  96 */               child.y = cy + offsetY;
/*  97 */               child.draw(batch, parentAlpha);
/*  98 */               child.x = cx;
/*  99 */               child.y = cy;
/*     */             } 
/*     */           } 
/* 102 */         }  this.x = offsetX;
/* 103 */         this.y = offsetY;
/*     */       }
/*     */     
/*     */     }
/* 107 */     else if (this.transform) {
/* 108 */       for (int i = 0, n = children.size; i < n; i++) {
/* 109 */         Actor child = actors[i];
/* 110 */         if (child.isVisible()) {
/* 111 */           child.draw(batch, parentAlpha);
/*     */         }
/*     */       } 
/*     */     } else {
/* 115 */       float offsetX = this.x, offsetY = this.y;
/* 116 */       this.x = 0.0F;
/* 117 */       this.y = 0.0F;
/* 118 */       for (int i = 0, n = children.size; i < n; i++) {
/* 119 */         Actor child = actors[i];
/* 120 */         if (child.isVisible()) {
/* 121 */           float cx = child.x, cy = child.y;
/* 122 */           child.x = cx + offsetX;
/* 123 */           child.y = cy + offsetY;
/* 124 */           child.draw(batch, parentAlpha);
/* 125 */           child.x = cx;
/* 126 */           child.y = cy;
/*     */         } 
/* 128 */       }  this.x = offsetX;
/* 129 */       this.y = offsetY;
/*     */     } 
/*     */     
/* 132 */     children.end();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawDebug(ShapeRenderer shapes) {
/* 138 */     drawDebugBounds(shapes);
/* 139 */     if (this.transform) applyTransform(shapes, computeTransform()); 
/* 140 */     drawDebugChildren(shapes);
/* 141 */     if (this.transform) resetTransform(shapes);
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawDebugChildren(ShapeRenderer shapes) {
/* 149 */     SnapshotArray<Actor> children = this.children;
/* 150 */     Actor[] actors = (Actor[])children.begin();
/*     */     
/* 152 */     if (this.transform) {
/* 153 */       for (int i = 0, n = children.size; i < n; i++) {
/* 154 */         Actor child = actors[i];
/* 155 */         if (child.isVisible() && (
/* 156 */           child.getDebug() || child instanceof Group))
/* 157 */           child.drawDebug(shapes); 
/*     */       } 
/* 159 */       shapes.flush();
/*     */     } else {
/*     */       
/* 162 */       float offsetX = this.x, offsetY = this.y;
/* 163 */       this.x = 0.0F;
/* 164 */       this.y = 0.0F;
/* 165 */       for (int i = 0, n = children.size; i < n; i++) {
/* 166 */         Actor child = actors[i];
/* 167 */         if (child.isVisible() && (
/* 168 */           child.getDebug() || child instanceof Group)) {
/* 169 */           float cx = child.x, cy = child.y;
/* 170 */           child.x = cx + offsetX;
/* 171 */           child.y = cy + offsetY;
/* 172 */           child.drawDebug(shapes);
/* 173 */           child.x = cx;
/* 174 */           child.y = cy;
/*     */         } 
/* 176 */       }  this.x = offsetX;
/* 177 */       this.y = offsetY;
/*     */     } 
/* 179 */     children.end();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Matrix4 computeTransform() {
/* 184 */     Affine2 worldTransform = this.worldTransform;
/* 185 */     float originX = this.originX, originY = this.originY;
/* 186 */     worldTransform.setToTrnRotScl(this.x + originX, this.y + originY, this.rotation, this.scaleX, this.scaleY);
/* 187 */     if (originX != 0.0F || originY != 0.0F) worldTransform.translate(-originX, -originY);
/*     */ 
/*     */     
/* 190 */     Group parentGroup = this.parent;
/* 191 */     while (parentGroup != null && 
/* 192 */       !parentGroup.transform) {
/* 193 */       parentGroup = parentGroup.parent;
/*     */     }
/* 195 */     if (parentGroup != null) worldTransform.preMul(parentGroup.worldTransform);
/*     */     
/* 197 */     this.computedTransform.set(worldTransform);
/* 198 */     return this.computedTransform;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void applyTransform(Batch batch, Matrix4 transform) {
/* 204 */     this.oldTransform.set(batch.getTransformMatrix());
/* 205 */     batch.setTransformMatrix(transform);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void resetTransform(Batch batch) {
/* 211 */     batch.setTransformMatrix(this.oldTransform);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void applyTransform(ShapeRenderer shapes, Matrix4 transform) {
/* 218 */     this.oldTransform.set(shapes.getTransformMatrix());
/* 219 */     shapes.setTransformMatrix(transform);
/* 220 */     shapes.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void resetTransform(ShapeRenderer shapes) {
/* 226 */     shapes.setTransformMatrix(this.oldTransform);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCullingArea(@Null Rectangle cullingArea) {
/* 233 */     this.cullingArea = cullingArea;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public Rectangle getCullingArea() {
/* 239 */     return this.cullingArea;
/*     */   }
/*     */   @Null
/*     */   public Actor hit(float x, float y, boolean touchable) {
/* 243 */     if (touchable && getTouchable() == Touchable.disabled) return null; 
/* 244 */     if (!isVisible()) return null; 
/* 245 */     Vector2 point = tmp;
/* 246 */     Actor[] childrenArray = (Actor[])this.children.items;
/* 247 */     for (int i = this.children.size - 1; i >= 0; i--) {
/* 248 */       Actor child = childrenArray[i];
/* 249 */       child.parentToLocalCoordinates(point.set(x, y));
/* 250 */       Actor hit = child.hit(point.x, point.y, touchable);
/* 251 */       if (hit != null) return hit; 
/*     */     } 
/* 253 */     return super.hit(x, y, touchable);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void childrenChanged() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void addActor(Actor actor) {
/* 263 */     if (actor.parent != null) {
/* 264 */       if (actor.parent == this)
/* 265 */         return;  actor.parent.removeActor(actor, false);
/*     */     } 
/* 267 */     this.children.add(actor);
/* 268 */     actor.setParent(this);
/* 269 */     actor.setStage(getStage());
/* 270 */     childrenChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addActorAt(int index, Actor actor) {
/* 277 */     if (actor.parent != null) {
/* 278 */       if (actor.parent == this)
/* 279 */         return;  actor.parent.removeActor(actor, false);
/*     */     } 
/* 281 */     if (index >= this.children.size) {
/* 282 */       this.children.add(actor);
/*     */     } else {
/* 284 */       this.children.insert(index, actor);
/* 285 */     }  actor.setParent(this);
/* 286 */     actor.setStage(getStage());
/* 287 */     childrenChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addActorBefore(Actor actorBefore, Actor actor) {
/* 293 */     if (actor.parent != null) {
/* 294 */       if (actor.parent == this)
/* 295 */         return;  actor.parent.removeActor(actor, false);
/*     */     } 
/* 297 */     int index = this.children.indexOf(actorBefore, true);
/* 298 */     this.children.insert(index, actor);
/* 299 */     actor.setParent(this);
/* 300 */     actor.setStage(getStage());
/* 301 */     childrenChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addActorAfter(Actor actorAfter, Actor actor) {
/* 308 */     if (actor.parent != null) {
/* 309 */       if (actor.parent == this)
/* 310 */         return;  actor.parent.removeActor(actor, false);
/*     */     } 
/* 312 */     int index = this.children.indexOf(actorAfter, true);
/* 313 */     if (index == this.children.size || index == -1) {
/* 314 */       this.children.add(actor);
/*     */     } else {
/* 316 */       this.children.insert(index + 1, actor);
/* 317 */     }  actor.setParent(this);
/* 318 */     actor.setStage(getStage());
/* 319 */     childrenChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeActor(Actor actor) {
/* 324 */     return removeActor(actor, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeActor(Actor actor, boolean unfocus) {
/* 329 */     int index = this.children.indexOf(actor, true);
/* 330 */     if (index == -1) return false; 
/* 331 */     removeActorAt(index, unfocus);
/* 332 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Actor removeActorAt(int index, boolean unfocus) {
/* 341 */     Actor actor = (Actor)this.children.removeIndex(index);
/* 342 */     if (unfocus) {
/* 343 */       Stage stage = getStage();
/* 344 */       if (stage != null) stage.unfocus(actor); 
/*     */     } 
/* 346 */     actor.setParent(null);
/* 347 */     actor.setStage(null);
/* 348 */     childrenChanged();
/* 349 */     return actor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearChildren() {
/* 354 */     clearChildren(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clearChildren(boolean unfocus) {
/* 359 */     Actor[] actors = (Actor[])this.children.begin();
/* 360 */     for (int i = 0, n = this.children.size; i < n; i++) {
/* 361 */       Actor child = actors[i];
/* 362 */       if (unfocus) {
/* 363 */         Stage stage = getStage();
/* 364 */         if (stage != null) stage.unfocus(child); 
/*     */       } 
/* 366 */       child.setStage(null);
/* 367 */       child.setParent(null);
/*     */     } 
/* 369 */     this.children.end();
/* 370 */     this.children.clear();
/* 371 */     childrenChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 376 */     super.clear();
/* 377 */     clearChildren(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear(boolean unfocus) {
/* 382 */     super.clear();
/* 383 */     clearChildren(unfocus);
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public <T extends Actor> T findActor(String name) {
/* 389 */     SnapshotArray<Actor> snapshotArray = this.children; int i, n;
/* 390 */     for (i = 0, n = ((Array)snapshotArray).size; i < n; i++) {
/* 391 */       if (name.equals(((Actor)snapshotArray.get(i)).getName())) return (T)snapshotArray.get(i); 
/* 392 */     }  for (i = 0, n = ((Array)snapshotArray).size; i < n; i++) {
/* 393 */       Actor child = (Actor)snapshotArray.get(i);
/* 394 */       if (child instanceof Group) {
/* 395 */         Actor actor = ((Group)child).findActor(name);
/* 396 */         if (actor != null) return (T)actor; 
/*     */       } 
/*     */     } 
/* 399 */     return null;
/*     */   }
/*     */   
/*     */   protected void setStage(Stage stage) {
/* 403 */     super.setStage(stage);
/* 404 */     Actor[] childrenArray = (Actor[])this.children.items;
/* 405 */     for (int i = 0, n = this.children.size; i < n; i++) {
/* 406 */       childrenArray[i].setStage(stage);
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean swapActor(int first, int second) {
/* 411 */     int maxIndex = this.children.size;
/* 412 */     if (first < 0 || first >= maxIndex) return false; 
/* 413 */     if (second < 0 || second >= maxIndex) return false; 
/* 414 */     this.children.swap(first, second);
/* 415 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean swapActor(Actor first, Actor second) {
/* 420 */     int firstIndex = this.children.indexOf(first, true);
/* 421 */     int secondIndex = this.children.indexOf(second, true);
/* 422 */     if (firstIndex == -1 || secondIndex == -1) return false; 
/* 423 */     this.children.swap(firstIndex, secondIndex);
/* 424 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Actor getChild(int index) {
/* 429 */     return (Actor)this.children.get(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public SnapshotArray<Actor> getChildren() {
/* 434 */     return this.children;
/*     */   }
/*     */   
/*     */   public boolean hasChildren() {
/* 438 */     return (this.children.size > 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTransform(boolean transform) {
/* 447 */     this.transform = transform;
/*     */   }
/*     */   
/*     */   public boolean isTransform() {
/* 451 */     return this.transform;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 localToDescendantCoordinates(Actor descendant, Vector2 localCoords) {
/* 457 */     Group parent = descendant.parent;
/* 458 */     if (parent == null) throw new IllegalArgumentException("Child is not a descendant: " + descendant);
/*     */     
/* 460 */     if (parent != this) localToDescendantCoordinates(parent, localCoords);
/*     */     
/* 462 */     descendant.parentToLocalCoordinates(localCoords);
/* 463 */     return localCoords;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDebug(boolean enabled, boolean recursively) {
/* 468 */     setDebug(enabled);
/* 469 */     if (recursively) {
/* 470 */       for (Array.ArrayIterator<Actor> arrayIterator = this.children.iterator(); arrayIterator.hasNext(); ) { Actor child = arrayIterator.next();
/* 471 */         if (child instanceof Group) {
/* 472 */           ((Group)child).setDebug(enabled, recursively); continue;
/*     */         } 
/* 474 */         child.setDebug(enabled); }
/*     */     
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Group debugAll() {
/* 482 */     setDebug(true, true);
/* 483 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 488 */     StringBuilder buffer = new StringBuilder(128);
/* 489 */     toString(buffer, 1);
/* 490 */     buffer.setLength(buffer.length() - 1);
/* 491 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   void toString(StringBuilder buffer, int indent) {
/* 495 */     buffer.append(super.toString());
/* 496 */     buffer.append('\n');
/*     */     
/* 498 */     Actor[] actors = (Actor[])this.children.begin();
/* 499 */     for (int i = 0, n = this.children.size; i < n; i++) {
/* 500 */       for (int ii = 0; ii < indent; ii++)
/* 501 */         buffer.append("|  "); 
/* 502 */       Actor actor = actors[i];
/* 503 */       if (actor instanceof Group) {
/* 504 */         ((Group)actor).toString(buffer, indent + 1);
/*     */       } else {
/* 506 */         buffer.append(actor);
/* 507 */         buffer.append('\n');
/*     */       } 
/*     */     } 
/* 510 */     this.children.end();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\Group.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */