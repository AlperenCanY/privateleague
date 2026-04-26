/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.Touchable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Layout;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Container<T extends Actor>
/*     */   extends WidgetGroup
/*     */ {
/*     */   @Null
/*     */   private T actor;
/*  22 */   private Value minWidth = Value.minWidth, minHeight = Value.minHeight;
/*  23 */   private Value prefWidth = Value.prefWidth, prefHeight = Value.prefHeight;
/*  24 */   private Value maxWidth = Value.zero, maxHeight = Value.zero;
/*  25 */   private Value padTop = Value.zero; private Value padLeft = Value.zero; private Value padBottom = Value.zero; private Value padRight = Value.zero; private float fillX;
/*     */   private float fillY;
/*     */   private int align;
/*     */   @Null
/*     */   private Drawable background;
/*     */   private boolean clip;
/*     */   private boolean round = true;
/*     */   
/*     */   public Container() {
/*  34 */     setTouchable(Touchable.childrenOnly);
/*  35 */     setTransform(false);
/*     */   }
/*     */   
/*     */   public Container(@Null T actor) {
/*  39 */     this();
/*  40 */     setActor(actor);
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/*  44 */     validate();
/*  45 */     if (isTransform()) {
/*  46 */       applyTransform(batch, computeTransform());
/*  47 */       drawBackground(batch, parentAlpha, 0.0F, 0.0F);
/*  48 */       if (this.clip) {
/*  49 */         batch.flush();
/*  50 */         float padLeft = this.padLeft.get((Actor)this), padBottom = this.padBottom.get((Actor)this);
/*  51 */         if (clipBegin(padLeft, padBottom, getWidth() - padLeft - this.padRight.get((Actor)this), 
/*  52 */             getHeight() - padBottom - this.padTop.get((Actor)this))) {
/*  53 */           drawChildren(batch, parentAlpha);
/*  54 */           batch.flush();
/*  55 */           clipEnd();
/*     */         } 
/*     */       } else {
/*  58 */         drawChildren(batch, parentAlpha);
/*  59 */       }  resetTransform(batch);
/*     */     } else {
/*  61 */       drawBackground(batch, parentAlpha, getX(), getY());
/*  62 */       super.draw(batch, parentAlpha);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawBackground(Batch batch, float parentAlpha, float x, float y) {
/*  69 */     if (this.background == null)
/*  70 */       return;  Color color = getColor();
/*  71 */     batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/*  72 */     this.background.draw(batch, x, y, getWidth(), getHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBackground(@Null Drawable background) {
/*  78 */     setBackground(background, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBackground(@Null Drawable background, boolean adjustPadding) {
/*  86 */     if (this.background == background)
/*  87 */       return;  this.background = background;
/*  88 */     if (adjustPadding) {
/*  89 */       if (background == null) {
/*  90 */         pad(Value.zero);
/*     */       } else {
/*  92 */         pad(background.getTopHeight(), background.getLeftWidth(), background.getBottomHeight(), background.getRightWidth());
/*  93 */       }  invalidate();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> background(@Null Drawable background) {
/*  99 */     setBackground(background);
/* 100 */     return this;
/*     */   }
/*     */   @Null
/*     */   public Drawable getBackground() {
/* 104 */     return this.background;
/*     */   }
/*     */   public void layout() {
/*     */     float width, height;
/* 108 */     if (this.actor == null)
/*     */       return; 
/* 110 */     float padLeft = this.padLeft.get((Actor)this), padBottom = this.padBottom.get((Actor)this);
/* 111 */     float containerWidth = getWidth() - padLeft - this.padRight.get((Actor)this);
/* 112 */     float containerHeight = getHeight() - padBottom - this.padTop.get((Actor)this);
/* 113 */     float minWidth = this.minWidth.get((Actor)this.actor), minHeight = this.minHeight.get((Actor)this.actor);
/* 114 */     float prefWidth = this.prefWidth.get((Actor)this.actor), prefHeight = this.prefHeight.get((Actor)this.actor);
/* 115 */     float maxWidth = this.maxWidth.get((Actor)this.actor), maxHeight = this.maxHeight.get((Actor)this.actor);
/*     */ 
/*     */     
/* 118 */     if (this.fillX > 0.0F) {
/* 119 */       width = containerWidth * this.fillX;
/*     */     } else {
/* 121 */       width = Math.min(prefWidth, containerWidth);
/* 122 */     }  if (width < minWidth) width = minWidth; 
/* 123 */     if (maxWidth > 0.0F && width > maxWidth) width = maxWidth;
/*     */ 
/*     */     
/* 126 */     if (this.fillY > 0.0F) {
/* 127 */       height = containerHeight * this.fillY;
/*     */     } else {
/* 129 */       height = Math.min(prefHeight, containerHeight);
/* 130 */     }  if (height < minHeight) height = minHeight; 
/* 131 */     if (maxHeight > 0.0F && height > maxHeight) height = maxHeight;
/*     */     
/* 133 */     float x = padLeft;
/* 134 */     if ((this.align & 0x10) != 0) {
/* 135 */       x += containerWidth - width;
/* 136 */     } else if ((this.align & 0x8) == 0) {
/* 137 */       x += (containerWidth - width) / 2.0F;
/*     */     } 
/* 139 */     float y = padBottom;
/* 140 */     if ((this.align & 0x2) != 0) {
/* 141 */       y += containerHeight - height;
/* 142 */     } else if ((this.align & 0x4) == 0) {
/* 143 */       y += (containerHeight - height) / 2.0F;
/*     */     } 
/* 145 */     if (this.round) {
/* 146 */       x = Math.round(x);
/* 147 */       y = Math.round(y);
/* 148 */       width = Math.round(width);
/* 149 */       height = Math.round(height);
/*     */     } 
/*     */     
/* 152 */     this.actor.setBounds(x, y, width, height);
/* 153 */     if (this.actor instanceof Layout) ((Layout)this.actor).validate(); 
/*     */   }
/*     */   
/*     */   public void setCullingArea(Rectangle cullingArea) {
/* 157 */     super.setCullingArea(cullingArea);
/* 158 */     if (this.fillX == 1.0F && this.fillY == 1.0F && this.actor instanceof Cullable) ((Cullable)this.actor).setCullingArea(cullingArea);
/*     */   
/*     */   }
/*     */   
/*     */   public void setActor(@Null T actor) {
/* 163 */     if (actor == this) throw new IllegalArgumentException("actor cannot be the Container."); 
/* 164 */     if (actor == this.actor)
/* 165 */       return;  if (this.actor != null) super.removeActor((Actor)this.actor); 
/* 166 */     this.actor = actor;
/* 167 */     if (actor != null) super.addActor((Actor)actor); 
/*     */   }
/*     */   
/*     */   @Null
/*     */   public T getActor() {
/* 172 */     return this.actor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void addActor(Actor actor) {
/* 179 */     throw new UnsupportedOperationException("Use Container#setActor.");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void addActorAt(int index, Actor actor) {
/* 186 */     throw new UnsupportedOperationException("Use Container#setActor.");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void addActorBefore(Actor actorBefore, Actor actor) {
/* 193 */     throw new UnsupportedOperationException("Use Container#setActor.");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void addActorAfter(Actor actorAfter, Actor actor) {
/* 200 */     throw new UnsupportedOperationException("Use Container#setActor.");
/*     */   }
/*     */   
/*     */   public boolean removeActor(Actor actor) {
/* 204 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 205 */     if (actor != this.actor) return false; 
/* 206 */     setActor((T)null);
/* 207 */     return true;
/*     */   }
/*     */   
/*     */   public boolean removeActor(Actor actor, boolean unfocus) {
/* 211 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 212 */     if (actor != this.actor) return false; 
/* 213 */     this.actor = null;
/* 214 */     return super.removeActor(actor, unfocus);
/*     */   }
/*     */   
/*     */   public Actor removeActorAt(int index, boolean unfocus) {
/* 218 */     Actor actor = super.removeActorAt(index, unfocus);
/* 219 */     if (actor == this.actor) this.actor = null; 
/* 220 */     return actor;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> size(Value size) {
/* 225 */     if (size == null) throw new IllegalArgumentException("size cannot be null."); 
/* 226 */     this.minWidth = size;
/* 227 */     this.minHeight = size;
/* 228 */     this.prefWidth = size;
/* 229 */     this.prefHeight = size;
/* 230 */     this.maxWidth = size;
/* 231 */     this.maxHeight = size;
/* 232 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> size(Value width, Value height) {
/* 237 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/* 238 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/* 239 */     this.minWidth = width;
/* 240 */     this.minHeight = height;
/* 241 */     this.prefWidth = width;
/* 242 */     this.prefHeight = height;
/* 243 */     this.maxWidth = width;
/* 244 */     this.maxHeight = height;
/* 245 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> size(float size) {
/* 250 */     size(Value.Fixed.valueOf(size));
/* 251 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> size(float width, float height) {
/* 256 */     size(Value.Fixed.valueOf(width), Value.Fixed.valueOf(height));
/* 257 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> width(Value width) {
/* 262 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/* 263 */     this.minWidth = width;
/* 264 */     this.prefWidth = width;
/* 265 */     this.maxWidth = width;
/* 266 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> width(float width) {
/* 271 */     width(Value.Fixed.valueOf(width));
/* 272 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> height(Value height) {
/* 277 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/* 278 */     this.minHeight = height;
/* 279 */     this.prefHeight = height;
/* 280 */     this.maxHeight = height;
/* 281 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> height(float height) {
/* 286 */     height(Value.Fixed.valueOf(height));
/* 287 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> minSize(Value size) {
/* 292 */     if (size == null) throw new IllegalArgumentException("size cannot be null."); 
/* 293 */     this.minWidth = size;
/* 294 */     this.minHeight = size;
/* 295 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> minSize(Value width, Value height) {
/* 300 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/* 301 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/* 302 */     this.minWidth = width;
/* 303 */     this.minHeight = height;
/* 304 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> minWidth(Value minWidth) {
/* 308 */     if (minWidth == null) throw new IllegalArgumentException("minWidth cannot be null."); 
/* 309 */     this.minWidth = minWidth;
/* 310 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> minHeight(Value minHeight) {
/* 314 */     if (minHeight == null) throw new IllegalArgumentException("minHeight cannot be null."); 
/* 315 */     this.minHeight = minHeight;
/* 316 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> minSize(float size) {
/* 321 */     minSize(Value.Fixed.valueOf(size));
/* 322 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> minSize(float width, float height) {
/* 327 */     minSize(Value.Fixed.valueOf(width), Value.Fixed.valueOf(height));
/* 328 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> minWidth(float minWidth) {
/* 332 */     this.minWidth = Value.Fixed.valueOf(minWidth);
/* 333 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> minHeight(float minHeight) {
/* 337 */     this.minHeight = Value.Fixed.valueOf(minHeight);
/* 338 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> prefSize(Value size) {
/* 343 */     if (size == null) throw new IllegalArgumentException("size cannot be null."); 
/* 344 */     this.prefWidth = size;
/* 345 */     this.prefHeight = size;
/* 346 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> prefSize(Value width, Value height) {
/* 351 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/* 352 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/* 353 */     this.prefWidth = width;
/* 354 */     this.prefHeight = height;
/* 355 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> prefWidth(Value prefWidth) {
/* 359 */     if (prefWidth == null) throw new IllegalArgumentException("prefWidth cannot be null."); 
/* 360 */     this.prefWidth = prefWidth;
/* 361 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> prefHeight(Value prefHeight) {
/* 365 */     if (prefHeight == null) throw new IllegalArgumentException("prefHeight cannot be null."); 
/* 366 */     this.prefHeight = prefHeight;
/* 367 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> prefSize(float width, float height) {
/* 372 */     prefSize(Value.Fixed.valueOf(width), Value.Fixed.valueOf(height));
/* 373 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> prefSize(float size) {
/* 378 */     prefSize(Value.Fixed.valueOf(size));
/* 379 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> prefWidth(float prefWidth) {
/* 383 */     this.prefWidth = Value.Fixed.valueOf(prefWidth);
/* 384 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> prefHeight(float prefHeight) {
/* 388 */     this.prefHeight = Value.Fixed.valueOf(prefHeight);
/* 389 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> maxSize(Value size) {
/* 394 */     if (size == null) throw new IllegalArgumentException("size cannot be null."); 
/* 395 */     this.maxWidth = size;
/* 396 */     this.maxHeight = size;
/* 397 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> maxSize(Value width, Value height) {
/* 402 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/* 403 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/* 404 */     this.maxWidth = width;
/* 405 */     this.maxHeight = height;
/* 406 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> maxWidth(Value maxWidth) {
/* 410 */     if (maxWidth == null) throw new IllegalArgumentException("maxWidth cannot be null."); 
/* 411 */     this.maxWidth = maxWidth;
/* 412 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> maxHeight(Value maxHeight) {
/* 416 */     if (maxHeight == null) throw new IllegalArgumentException("maxHeight cannot be null."); 
/* 417 */     this.maxHeight = maxHeight;
/* 418 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> maxSize(float size) {
/* 423 */     maxSize(Value.Fixed.valueOf(size));
/* 424 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> maxSize(float width, float height) {
/* 429 */     maxSize(Value.Fixed.valueOf(width), Value.Fixed.valueOf(height));
/* 430 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> maxWidth(float maxWidth) {
/* 434 */     this.maxWidth = Value.Fixed.valueOf(maxWidth);
/* 435 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> maxHeight(float maxHeight) {
/* 439 */     this.maxHeight = Value.Fixed.valueOf(maxHeight);
/* 440 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> pad(Value pad) {
/* 445 */     if (pad == null) throw new IllegalArgumentException("pad cannot be null."); 
/* 446 */     this.padTop = pad;
/* 447 */     this.padLeft = pad;
/* 448 */     this.padBottom = pad;
/* 449 */     this.padRight = pad;
/* 450 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> pad(Value top, Value left, Value bottom, Value right) {
/* 454 */     if (top == null) throw new IllegalArgumentException("top cannot be null."); 
/* 455 */     if (left == null) throw new IllegalArgumentException("left cannot be null."); 
/* 456 */     if (bottom == null) throw new IllegalArgumentException("bottom cannot be null."); 
/* 457 */     if (right == null) throw new IllegalArgumentException("right cannot be null."); 
/* 458 */     this.padTop = top;
/* 459 */     this.padLeft = left;
/* 460 */     this.padBottom = bottom;
/* 461 */     this.padRight = right;
/* 462 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> padTop(Value padTop) {
/* 466 */     if (padTop == null) throw new IllegalArgumentException("padTop cannot be null."); 
/* 467 */     this.padTop = padTop;
/* 468 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> padLeft(Value padLeft) {
/* 472 */     if (padLeft == null) throw new IllegalArgumentException("padLeft cannot be null."); 
/* 473 */     this.padLeft = padLeft;
/* 474 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> padBottom(Value padBottom) {
/* 478 */     if (padBottom == null) throw new IllegalArgumentException("padBottom cannot be null."); 
/* 479 */     this.padBottom = padBottom;
/* 480 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> padRight(Value padRight) {
/* 484 */     if (padRight == null) throw new IllegalArgumentException("padRight cannot be null."); 
/* 485 */     this.padRight = padRight;
/* 486 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> pad(float pad) {
/* 491 */     Value value = Value.Fixed.valueOf(pad);
/* 492 */     this.padTop = value;
/* 493 */     this.padLeft = value;
/* 494 */     this.padBottom = value;
/* 495 */     this.padRight = value;
/* 496 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> pad(float top, float left, float bottom, float right) {
/* 500 */     this.padTop = Value.Fixed.valueOf(top);
/* 501 */     this.padLeft = Value.Fixed.valueOf(left);
/* 502 */     this.padBottom = Value.Fixed.valueOf(bottom);
/* 503 */     this.padRight = Value.Fixed.valueOf(right);
/* 504 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> padTop(float padTop) {
/* 508 */     this.padTop = Value.Fixed.valueOf(padTop);
/* 509 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> padLeft(float padLeft) {
/* 513 */     this.padLeft = Value.Fixed.valueOf(padLeft);
/* 514 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> padBottom(float padBottom) {
/* 518 */     this.padBottom = Value.Fixed.valueOf(padBottom);
/* 519 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> padRight(float padRight) {
/* 523 */     this.padRight = Value.Fixed.valueOf(padRight);
/* 524 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> fill() {
/* 529 */     this.fillX = 1.0F;
/* 530 */     this.fillY = 1.0F;
/* 531 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> fillX() {
/* 536 */     this.fillX = 1.0F;
/* 537 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> fillY() {
/* 542 */     this.fillY = 1.0F;
/* 543 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> fill(float x, float y) {
/* 547 */     this.fillX = x;
/* 548 */     this.fillY = y;
/* 549 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> fill(boolean x, boolean y) {
/* 554 */     this.fillX = x ? 1.0F : 0.0F;
/* 555 */     this.fillY = y ? 1.0F : 0.0F;
/* 556 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> fill(boolean fill) {
/* 561 */     this.fillX = fill ? 1.0F : 0.0F;
/* 562 */     this.fillY = fill ? 1.0F : 0.0F;
/* 563 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Container<T> align(int align) {
/* 569 */     this.align = align;
/* 570 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> center() {
/* 575 */     this.align = 1;
/* 576 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> top() {
/* 581 */     this.align |= 0x2;
/* 582 */     this.align &= 0xFFFFFFFB;
/* 583 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> left() {
/* 588 */     this.align |= 0x8;
/* 589 */     this.align &= 0xFFFFFFEF;
/* 590 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> bottom() {
/* 595 */     this.align |= 0x4;
/* 596 */     this.align &= 0xFFFFFFFD;
/* 597 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> right() {
/* 602 */     this.align |= 0x10;
/* 603 */     this.align &= 0xFFFFFFF7;
/* 604 */     return this;
/*     */   }
/*     */   
/*     */   public float getMinWidth() {
/* 608 */     return this.minWidth.get((Actor)this.actor) + this.padLeft.get((Actor)this) + this.padRight.get((Actor)this);
/*     */   }
/*     */   
/*     */   public Value getMinHeightValue() {
/* 612 */     return this.minHeight;
/*     */   }
/*     */   
/*     */   public float getMinHeight() {
/* 616 */     return this.minHeight.get((Actor)this.actor) + this.padTop.get((Actor)this) + this.padBottom.get((Actor)this);
/*     */   }
/*     */   
/*     */   public Value getPrefWidthValue() {
/* 620 */     return this.prefWidth;
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 624 */     float v = this.prefWidth.get((Actor)this.actor);
/* 625 */     if (this.background != null) v = Math.max(v, this.background.getMinWidth()); 
/* 626 */     return Math.max(getMinWidth(), v + this.padLeft.get((Actor)this) + this.padRight.get((Actor)this));
/*     */   }
/*     */   
/*     */   public Value getPrefHeightValue() {
/* 630 */     return this.prefHeight;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 634 */     float v = this.prefHeight.get((Actor)this.actor);
/* 635 */     if (this.background != null) v = Math.max(v, this.background.getMinHeight()); 
/* 636 */     return Math.max(getMinHeight(), v + this.padTop.get((Actor)this) + this.padBottom.get((Actor)this));
/*     */   }
/*     */   
/*     */   public Value getMaxWidthValue() {
/* 640 */     return this.maxWidth;
/*     */   }
/*     */   
/*     */   public float getMaxWidth() {
/* 644 */     float v = this.maxWidth.get((Actor)this.actor);
/* 645 */     if (v > 0.0F) v += this.padLeft.get((Actor)this) + this.padRight.get((Actor)this); 
/* 646 */     return v;
/*     */   }
/*     */   
/*     */   public Value getMaxHeightValue() {
/* 650 */     return this.maxHeight;
/*     */   }
/*     */   
/*     */   public float getMaxHeight() {
/* 654 */     float v = this.maxHeight.get((Actor)this.actor);
/* 655 */     if (v > 0.0F) v += this.padTop.get((Actor)this) + this.padBottom.get((Actor)this); 
/* 656 */     return v;
/*     */   }
/*     */   
/*     */   public Value getPadTopValue() {
/* 660 */     return this.padTop;
/*     */   }
/*     */   
/*     */   public float getPadTop() {
/* 664 */     return this.padTop.get((Actor)this);
/*     */   }
/*     */   
/*     */   public Value getPadLeftValue() {
/* 668 */     return this.padLeft;
/*     */   }
/*     */   
/*     */   public float getPadLeft() {
/* 672 */     return this.padLeft.get((Actor)this);
/*     */   }
/*     */   
/*     */   public Value getPadBottomValue() {
/* 676 */     return this.padBottom;
/*     */   }
/*     */   
/*     */   public float getPadBottom() {
/* 680 */     return this.padBottom.get((Actor)this);
/*     */   }
/*     */   
/*     */   public Value getPadRightValue() {
/* 684 */     return this.padRight;
/*     */   }
/*     */   
/*     */   public float getPadRight() {
/* 688 */     return this.padRight.get((Actor)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPadX() {
/* 693 */     return this.padLeft.get((Actor)this) + this.padRight.get((Actor)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPadY() {
/* 698 */     return this.padTop.get((Actor)this) + this.padBottom.get((Actor)this);
/*     */   }
/*     */   
/*     */   public float getFillX() {
/* 702 */     return this.fillX;
/*     */   }
/*     */   
/*     */   public float getFillY() {
/* 706 */     return this.fillY;
/*     */   }
/*     */   
/*     */   public int getAlign() {
/* 710 */     return this.align;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRound(boolean round) {
/* 715 */     this.round = round;
/*     */   }
/*     */ 
/*     */   
/*     */   public Container<T> clip() {
/* 720 */     setClip(true);
/* 721 */     return this;
/*     */   }
/*     */   
/*     */   public Container<T> clip(boolean enabled) {
/* 725 */     setClip(enabled);
/* 726 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setClip(boolean enabled) {
/* 732 */     this.clip = enabled;
/* 733 */     setTransform(enabled);
/* 734 */     invalidate();
/*     */   }
/*     */   
/*     */   public boolean getClip() {
/* 738 */     return this.clip;
/*     */   }
/*     */   @Null
/*     */   public Actor hit(float x, float y, boolean touchable) {
/* 742 */     if (this.clip) {
/* 743 */       if (touchable && getTouchable() == Touchable.disabled) return null; 
/* 744 */       if (x < 0.0F || x >= getWidth() || y < 0.0F || y >= getHeight()) return null; 
/*     */     } 
/* 746 */     return super.hit(x, y, touchable);
/*     */   }
/*     */   
/*     */   public void drawDebug(ShapeRenderer shapes) {
/* 750 */     validate();
/* 751 */     if (isTransform()) {
/* 752 */       applyTransform(shapes, computeTransform());
/* 753 */       if (this.clip) {
/* 754 */         shapes.flush();
/* 755 */         float padLeft = this.padLeft.get((Actor)this), padBottom = this.padBottom.get((Actor)this);
/*     */         
/* 757 */         boolean draw = (this.background == null) ? clipBegin(0.0F, 0.0F, getWidth(), getHeight()) : clipBegin(padLeft, padBottom, getWidth() - padLeft - this.padRight.get((Actor)this), 
/* 758 */             getHeight() - padBottom - this.padTop.get((Actor)this));
/* 759 */         if (draw) {
/* 760 */           drawDebugChildren(shapes);
/* 761 */           clipEnd();
/*     */         } 
/*     */       } else {
/* 764 */         drawDebugChildren(shapes);
/* 765 */       }  resetTransform(shapes);
/*     */     } else {
/* 767 */       super.drawDebug(shapes);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Container.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */