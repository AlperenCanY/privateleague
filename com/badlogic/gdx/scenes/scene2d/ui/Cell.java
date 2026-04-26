/*      */ package com.badlogic.gdx.scenes.scene2d.ui;
/*      */ 
/*      */ import com.badlogic.gdx.Files;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*      */ import com.badlogic.gdx.utils.Null;
/*      */ import com.badlogic.gdx.utils.Pool;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Cell<T extends Actor>
/*      */   implements Pool.Poolable
/*      */ {
/*   15 */   private static final Float zerof = Float.valueOf(0.0F); private static final Float onef = Float.valueOf(1.0F);
/*   16 */   private static final Integer zeroi = Integer.valueOf(0), onei = Integer.valueOf(1);
/*   17 */   private static final Integer centeri = onei, topi = Integer.valueOf(2), bottomi = Integer.valueOf(4), lefti = Integer.valueOf(8); private static Files files; private static Cell defaults; Value minWidth; Value minHeight; Value prefWidth; Value prefHeight; Value maxWidth; Value maxHeight; Value spaceTop; Value spaceLeft; Value spaceBottom; Value spaceRight; Value padTop; Value padLeft; Value padBottom; Value padRight; Float fillX;
/*   18 */   private static final Integer righti = Integer.valueOf(16);
/*      */   
/*      */   Float fillY;
/*      */   
/*      */   Integer align;
/*      */   
/*      */   Integer expandX;
/*      */   
/*      */   Integer expandY;
/*      */   
/*      */   Integer colspan;
/*      */   
/*      */   Boolean uniformX;
/*      */   
/*      */   Boolean uniformY;
/*      */   
/*      */   @Null
/*      */   Actor actor;
/*      */   
/*      */   float actorX;
/*      */   float actorY;
/*      */   float actorWidth;
/*      */   float actorHeight;
/*      */   private Table table;
/*      */   boolean endRow;
/*      */   int column;
/*      */   int row;
/*   45 */   int cellAboveIndex = -1; float computedPadTop; float computedPadLeft; float computedPadBottom; float computedPadRight; public Cell() {
/*   46 */     Cell defaults = defaults();
/*   47 */     if (defaults != null) set(defaults); 
/*      */   }
/*      */   
/*      */   public void setTable(Table table) {
/*   51 */     this.table = table;
/*      */   }
/*      */ 
/*      */   
/*      */   public <A extends Actor> Cell<A> setActor(@Null A newActor) {
/*   56 */     if (this.actor != newActor) {
/*   57 */       if (this.actor != null && this.actor.getParent() == this.table) this.actor.remove(); 
/*   58 */       this.actor = (Actor)newActor;
/*   59 */       if (newActor != null) this.table.addActor((Actor)newActor); 
/*      */     } 
/*   61 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> clearActor() {
/*   66 */     setActor(null);
/*   67 */     return this;
/*      */   }
/*      */   
/*      */   @Null
/*      */   public T getActor() {
/*   72 */     return (T)this.actor;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasActor() {
/*   77 */     return (this.actor != null);
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> size(Value size) {
/*   82 */     if (size == null) throw new IllegalArgumentException("size cannot be null."); 
/*   83 */     this.minWidth = size;
/*   84 */     this.minHeight = size;
/*   85 */     this.prefWidth = size;
/*   86 */     this.prefHeight = size;
/*   87 */     this.maxWidth = size;
/*   88 */     this.maxHeight = size;
/*   89 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> size(Value width, Value height) {
/*   94 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/*   95 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/*   96 */     this.minWidth = width;
/*   97 */     this.minHeight = height;
/*   98 */     this.prefWidth = width;
/*   99 */     this.prefHeight = height;
/*  100 */     this.maxWidth = width;
/*  101 */     this.maxHeight = height;
/*  102 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> size(float size) {
/*  107 */     size(Value.Fixed.valueOf(size));
/*  108 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> size(float width, float height) {
/*  113 */     size(Value.Fixed.valueOf(width), Value.Fixed.valueOf(height));
/*  114 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> width(Value width) {
/*  119 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/*  120 */     this.minWidth = width;
/*  121 */     this.prefWidth = width;
/*  122 */     this.maxWidth = width;
/*  123 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> width(float width) {
/*  128 */     width(Value.Fixed.valueOf(width));
/*  129 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> height(Value height) {
/*  134 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/*  135 */     this.minHeight = height;
/*  136 */     this.prefHeight = height;
/*  137 */     this.maxHeight = height;
/*  138 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> height(float height) {
/*  143 */     height(Value.Fixed.valueOf(height));
/*  144 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> minSize(Value size) {
/*  149 */     if (size == null) throw new IllegalArgumentException("size cannot be null."); 
/*  150 */     this.minWidth = size;
/*  151 */     this.minHeight = size;
/*  152 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> minSize(Value width, Value height) {
/*  157 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/*  158 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/*  159 */     this.minWidth = width;
/*  160 */     this.minHeight = height;
/*  161 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> minWidth(Value minWidth) {
/*  165 */     if (minWidth == null) throw new IllegalArgumentException("minWidth cannot be null."); 
/*  166 */     this.minWidth = minWidth;
/*  167 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> minHeight(Value minHeight) {
/*  171 */     if (minHeight == null) throw new IllegalArgumentException("minHeight cannot be null."); 
/*  172 */     this.minHeight = minHeight;
/*  173 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> minSize(float size) {
/*  178 */     minSize(Value.Fixed.valueOf(size));
/*  179 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> minSize(float width, float height) {
/*  184 */     minSize(Value.Fixed.valueOf(width), Value.Fixed.valueOf(height));
/*  185 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> minWidth(float minWidth) {
/*  189 */     this.minWidth = Value.Fixed.valueOf(minWidth);
/*  190 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> minHeight(float minHeight) {
/*  194 */     this.minHeight = Value.Fixed.valueOf(minHeight);
/*  195 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> prefSize(Value size) {
/*  200 */     if (size == null) throw new IllegalArgumentException("size cannot be null."); 
/*  201 */     this.prefWidth = size;
/*  202 */     this.prefHeight = size;
/*  203 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> prefSize(Value width, Value height) {
/*  208 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/*  209 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/*  210 */     this.prefWidth = width;
/*  211 */     this.prefHeight = height;
/*  212 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> prefWidth(Value prefWidth) {
/*  216 */     if (prefWidth == null) throw new IllegalArgumentException("prefWidth cannot be null."); 
/*  217 */     this.prefWidth = prefWidth;
/*  218 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> prefHeight(Value prefHeight) {
/*  222 */     if (prefHeight == null) throw new IllegalArgumentException("prefHeight cannot be null."); 
/*  223 */     this.prefHeight = prefHeight;
/*  224 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> prefSize(float width, float height) {
/*  229 */     prefSize(Value.Fixed.valueOf(width), Value.Fixed.valueOf(height));
/*  230 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> prefSize(float size) {
/*  235 */     prefSize(Value.Fixed.valueOf(size));
/*  236 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> prefWidth(float prefWidth) {
/*  240 */     this.prefWidth = Value.Fixed.valueOf(prefWidth);
/*  241 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> prefHeight(float prefHeight) {
/*  245 */     this.prefHeight = Value.Fixed.valueOf(prefHeight);
/*  246 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> maxSize(Value size) {
/*  251 */     if (size == null) throw new IllegalArgumentException("size cannot be null."); 
/*  252 */     this.maxWidth = size;
/*  253 */     this.maxHeight = size;
/*  254 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> maxSize(Value width, Value height) {
/*  259 */     if (width == null) throw new IllegalArgumentException("width cannot be null."); 
/*  260 */     if (height == null) throw new IllegalArgumentException("height cannot be null."); 
/*  261 */     this.maxWidth = width;
/*  262 */     this.maxHeight = height;
/*  263 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> maxWidth(Value maxWidth) {
/*  268 */     if (maxWidth == null) throw new IllegalArgumentException("maxWidth cannot be null."); 
/*  269 */     this.maxWidth = maxWidth;
/*  270 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> maxHeight(Value maxHeight) {
/*  275 */     if (maxHeight == null) throw new IllegalArgumentException("maxHeight cannot be null."); 
/*  276 */     this.maxHeight = maxHeight;
/*  277 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> maxSize(float size) {
/*  282 */     maxSize(Value.Fixed.valueOf(size));
/*  283 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> maxSize(float width, float height) {
/*  288 */     maxSize(Value.Fixed.valueOf(width), Value.Fixed.valueOf(height));
/*  289 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> maxWidth(float maxWidth) {
/*  294 */     this.maxWidth = Value.Fixed.valueOf(maxWidth);
/*  295 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> maxHeight(float maxHeight) {
/*  300 */     this.maxHeight = Value.Fixed.valueOf(maxHeight);
/*  301 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> space(Value space) {
/*  306 */     if (space == null) throw new IllegalArgumentException("space cannot be null."); 
/*  307 */     this.spaceTop = space;
/*  308 */     this.spaceLeft = space;
/*  309 */     this.spaceBottom = space;
/*  310 */     this.spaceRight = space;
/*  311 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> space(Value top, Value left, Value bottom, Value right) {
/*  315 */     if (top == null) throw new IllegalArgumentException("top cannot be null."); 
/*  316 */     if (left == null) throw new IllegalArgumentException("left cannot be null."); 
/*  317 */     if (bottom == null) throw new IllegalArgumentException("bottom cannot be null."); 
/*  318 */     if (right == null) throw new IllegalArgumentException("right cannot be null."); 
/*  319 */     this.spaceTop = top;
/*  320 */     this.spaceLeft = left;
/*  321 */     this.spaceBottom = bottom;
/*  322 */     this.spaceRight = right;
/*  323 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> spaceTop(Value spaceTop) {
/*  327 */     if (spaceTop == null) throw new IllegalArgumentException("spaceTop cannot be null."); 
/*  328 */     this.spaceTop = spaceTop;
/*  329 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> spaceLeft(Value spaceLeft) {
/*  333 */     if (spaceLeft == null) throw new IllegalArgumentException("spaceLeft cannot be null."); 
/*  334 */     this.spaceLeft = spaceLeft;
/*  335 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> spaceBottom(Value spaceBottom) {
/*  339 */     if (spaceBottom == null) throw new IllegalArgumentException("spaceBottom cannot be null."); 
/*  340 */     this.spaceBottom = spaceBottom;
/*  341 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> spaceRight(Value spaceRight) {
/*  345 */     if (spaceRight == null) throw new IllegalArgumentException("spaceRight cannot be null."); 
/*  346 */     this.spaceRight = spaceRight;
/*  347 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> space(float space) {
/*  352 */     if (space < 0.0F) throw new IllegalArgumentException("space cannot be < 0: " + space); 
/*  353 */     space(Value.Fixed.valueOf(space));
/*  354 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> space(float top, float left, float bottom, float right) {
/*  359 */     if (top < 0.0F) throw new IllegalArgumentException("top cannot be < 0: " + top); 
/*  360 */     if (left < 0.0F) throw new IllegalArgumentException("left cannot be < 0: " + left); 
/*  361 */     if (bottom < 0.0F) throw new IllegalArgumentException("bottom cannot be < 0: " + bottom); 
/*  362 */     if (right < 0.0F) throw new IllegalArgumentException("right cannot be < 0: " + right); 
/*  363 */     space(Value.Fixed.valueOf(top), Value.Fixed.valueOf(left), Value.Fixed.valueOf(bottom), Value.Fixed.valueOf(right));
/*  364 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> spaceTop(float spaceTop) {
/*  369 */     if (spaceTop < 0.0F) throw new IllegalArgumentException("spaceTop cannot be < 0: " + spaceTop); 
/*  370 */     this.spaceTop = Value.Fixed.valueOf(spaceTop);
/*  371 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> spaceLeft(float spaceLeft) {
/*  376 */     if (spaceLeft < 0.0F) throw new IllegalArgumentException("spaceLeft cannot be < 0: " + spaceLeft); 
/*  377 */     this.spaceLeft = Value.Fixed.valueOf(spaceLeft);
/*  378 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> spaceBottom(float spaceBottom) {
/*  383 */     if (spaceBottom < 0.0F) throw new IllegalArgumentException("spaceBottom cannot be < 0: " + spaceBottom); 
/*  384 */     this.spaceBottom = Value.Fixed.valueOf(spaceBottom);
/*  385 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> spaceRight(float spaceRight) {
/*  390 */     if (spaceRight < 0.0F) throw new IllegalArgumentException("spaceRight cannot be < 0: " + spaceRight); 
/*  391 */     this.spaceRight = Value.Fixed.valueOf(spaceRight);
/*  392 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> pad(Value pad) {
/*  397 */     if (pad == null) throw new IllegalArgumentException("pad cannot be null."); 
/*  398 */     this.padTop = pad;
/*  399 */     this.padLeft = pad;
/*  400 */     this.padBottom = pad;
/*  401 */     this.padRight = pad;
/*  402 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> pad(Value top, Value left, Value bottom, Value right) {
/*  406 */     if (top == null) throw new IllegalArgumentException("top cannot be null."); 
/*  407 */     if (left == null) throw new IllegalArgumentException("left cannot be null."); 
/*  408 */     if (bottom == null) throw new IllegalArgumentException("bottom cannot be null."); 
/*  409 */     if (right == null) throw new IllegalArgumentException("right cannot be null."); 
/*  410 */     this.padTop = top;
/*  411 */     this.padLeft = left;
/*  412 */     this.padBottom = bottom;
/*  413 */     this.padRight = right;
/*  414 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> padTop(Value padTop) {
/*  418 */     if (padTop == null) throw new IllegalArgumentException("padTop cannot be null."); 
/*  419 */     this.padTop = padTop;
/*  420 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> padLeft(Value padLeft) {
/*  424 */     if (padLeft == null) throw new IllegalArgumentException("padLeft cannot be null."); 
/*  425 */     this.padLeft = padLeft;
/*  426 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> padBottom(Value padBottom) {
/*  430 */     if (padBottom == null) throw new IllegalArgumentException("padBottom cannot be null."); 
/*  431 */     this.padBottom = padBottom;
/*  432 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> padRight(Value padRight) {
/*  436 */     if (padRight == null) throw new IllegalArgumentException("padRight cannot be null."); 
/*  437 */     this.padRight = padRight;
/*  438 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> pad(float pad) {
/*  443 */     pad(Value.Fixed.valueOf(pad));
/*  444 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> pad(float top, float left, float bottom, float right) {
/*  448 */     pad(Value.Fixed.valueOf(top), Value.Fixed.valueOf(left), Value.Fixed.valueOf(bottom), Value.Fixed.valueOf(right));
/*  449 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> padTop(float padTop) {
/*  453 */     this.padTop = Value.Fixed.valueOf(padTop);
/*  454 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> padLeft(float padLeft) {
/*  458 */     this.padLeft = Value.Fixed.valueOf(padLeft);
/*  459 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> padBottom(float padBottom) {
/*  463 */     this.padBottom = Value.Fixed.valueOf(padBottom);
/*  464 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> padRight(float padRight) {
/*  468 */     this.padRight = Value.Fixed.valueOf(padRight);
/*  469 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> fill() {
/*  474 */     this.fillX = onef;
/*  475 */     this.fillY = onef;
/*  476 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> fillX() {
/*  481 */     this.fillX = onef;
/*  482 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> fillY() {
/*  487 */     this.fillY = onef;
/*  488 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> fill(float x, float y) {
/*  492 */     this.fillX = Float.valueOf(x);
/*  493 */     this.fillY = Float.valueOf(y);
/*  494 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> fill(boolean x, boolean y) {
/*  499 */     this.fillX = x ? onef : zerof;
/*  500 */     this.fillY = y ? onef : zerof;
/*  501 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> fill(boolean fill) {
/*  506 */     this.fillX = fill ? onef : zerof;
/*  507 */     this.fillY = fill ? onef : zerof;
/*  508 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Cell<T> align(int align) {
/*  514 */     this.align = Integer.valueOf(align);
/*  515 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> center() {
/*  520 */     this.align = centeri;
/*  521 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> top() {
/*  526 */     if (this.align == null) {
/*  527 */       this.align = topi;
/*      */     } else {
/*  529 */       this.align = Integer.valueOf((this.align.intValue() | 0x2) & 0xFFFFFFFB);
/*  530 */     }  return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> left() {
/*  535 */     if (this.align == null) {
/*  536 */       this.align = lefti;
/*      */     } else {
/*  538 */       this.align = Integer.valueOf((this.align.intValue() | 0x8) & 0xFFFFFFEF);
/*  539 */     }  return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> bottom() {
/*  544 */     if (this.align == null) {
/*  545 */       this.align = bottomi;
/*      */     } else {
/*  547 */       this.align = Integer.valueOf((this.align.intValue() | 0x4) & 0xFFFFFFFD);
/*  548 */     }  return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> right() {
/*  553 */     if (this.align == null) {
/*  554 */       this.align = righti;
/*      */     } else {
/*  556 */       this.align = Integer.valueOf((this.align.intValue() | 0x10) & 0xFFFFFFF7);
/*  557 */     }  return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> grow() {
/*  562 */     this.expandX = onei;
/*  563 */     this.expandY = onei;
/*  564 */     this.fillX = onef;
/*  565 */     this.fillY = onef;
/*  566 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> growX() {
/*  571 */     this.expandX = onei;
/*  572 */     this.fillX = onef;
/*  573 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> growY() {
/*  578 */     this.expandY = onei;
/*  579 */     this.fillY = onef;
/*  580 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> expand() {
/*  585 */     this.expandX = onei;
/*  586 */     this.expandY = onei;
/*  587 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> expandX() {
/*  592 */     this.expandX = onei;
/*  593 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> expandY() {
/*  598 */     this.expandY = onei;
/*  599 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> expand(int x, int y) {
/*  603 */     this.expandX = Integer.valueOf(x);
/*  604 */     this.expandY = Integer.valueOf(y);
/*  605 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> expand(boolean x, boolean y) {
/*  610 */     this.expandX = x ? onei : zeroi;
/*  611 */     this.expandY = y ? onei : zeroi;
/*  612 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> colspan(int colspan) {
/*  616 */     this.colspan = Integer.valueOf(colspan);
/*  617 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> uniform() {
/*  622 */     this.uniformX = Boolean.TRUE;
/*  623 */     this.uniformY = Boolean.TRUE;
/*  624 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> uniformX() {
/*  629 */     this.uniformX = Boolean.TRUE;
/*  630 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell<T> uniformY() {
/*  635 */     this.uniformY = Boolean.TRUE;
/*  636 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> uniform(boolean uniform) {
/*  640 */     this.uniformX = Boolean.valueOf(uniform);
/*  641 */     this.uniformY = Boolean.valueOf(uniform);
/*  642 */     return this;
/*      */   }
/*      */   
/*      */   public Cell<T> uniform(boolean x, boolean y) {
/*  646 */     this.uniformX = Boolean.valueOf(x);
/*  647 */     this.uniformY = Boolean.valueOf(y);
/*  648 */     return this;
/*      */   }
/*      */   
/*      */   public void setActorBounds(float x, float y, float width, float height) {
/*  652 */     this.actorX = x;
/*  653 */     this.actorY = y;
/*  654 */     this.actorWidth = width;
/*  655 */     this.actorHeight = height;
/*      */   }
/*      */   
/*      */   public float getActorX() {
/*  659 */     return this.actorX;
/*      */   }
/*      */   
/*      */   public void setActorX(float actorX) {
/*  663 */     this.actorX = actorX;
/*      */   }
/*      */   
/*      */   public float getActorY() {
/*  667 */     return this.actorY;
/*      */   }
/*      */   
/*      */   public void setActorY(float actorY) {
/*  671 */     this.actorY = actorY;
/*      */   }
/*      */   
/*      */   public float getActorWidth() {
/*  675 */     return this.actorWidth;
/*      */   }
/*      */   
/*      */   public void setActorWidth(float actorWidth) {
/*  679 */     this.actorWidth = actorWidth;
/*      */   }
/*      */   
/*      */   public float getActorHeight() {
/*  683 */     return this.actorHeight;
/*      */   }
/*      */   
/*      */   public void setActorHeight(float actorHeight) {
/*  687 */     this.actorHeight = actorHeight;
/*      */   }
/*      */   
/*      */   public int getColumn() {
/*  691 */     return this.column;
/*      */   }
/*      */   
/*      */   public int getRow() {
/*  695 */     return this.row;
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getMinWidthValue() {
/*  700 */     return this.minWidth;
/*      */   }
/*      */   
/*      */   public float getMinWidth() {
/*  704 */     return this.minWidth.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getMinHeightValue() {
/*  709 */     return this.minHeight;
/*      */   }
/*      */   
/*      */   public float getMinHeight() {
/*  713 */     return this.minHeight.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getPrefWidthValue() {
/*  718 */     return this.prefWidth;
/*      */   }
/*      */   
/*      */   public float getPrefWidth() {
/*  722 */     return this.prefWidth.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getPrefHeightValue() {
/*  727 */     return this.prefHeight;
/*      */   }
/*      */   
/*      */   public float getPrefHeight() {
/*  731 */     return this.prefHeight.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getMaxWidthValue() {
/*  736 */     return this.maxWidth;
/*      */   }
/*      */   
/*      */   public float getMaxWidth() {
/*  740 */     return this.maxWidth.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getMaxHeightValue() {
/*  745 */     return this.maxHeight;
/*      */   }
/*      */   
/*      */   public float getMaxHeight() {
/*  749 */     return this.maxHeight.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getSpaceTopValue() {
/*  754 */     return this.spaceTop;
/*      */   }
/*      */   
/*      */   public float getSpaceTop() {
/*  758 */     return this.spaceTop.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getSpaceLeftValue() {
/*  763 */     return this.spaceLeft;
/*      */   }
/*      */   
/*      */   public float getSpaceLeft() {
/*  767 */     return this.spaceLeft.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getSpaceBottomValue() {
/*  772 */     return this.spaceBottom;
/*      */   }
/*      */   
/*      */   public float getSpaceBottom() {
/*  776 */     return this.spaceBottom.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getSpaceRightValue() {
/*  781 */     return this.spaceRight;
/*      */   }
/*      */   
/*      */   public float getSpaceRight() {
/*  785 */     return this.spaceRight.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getPadTopValue() {
/*  790 */     return this.padTop;
/*      */   }
/*      */   
/*      */   public float getPadTop() {
/*  794 */     return this.padTop.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getPadLeftValue() {
/*  799 */     return this.padLeft;
/*      */   }
/*      */   
/*      */   public float getPadLeft() {
/*  803 */     return this.padLeft.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getPadBottomValue() {
/*  808 */     return this.padBottom;
/*      */   }
/*      */   
/*      */   public float getPadBottom() {
/*  812 */     return this.padBottom.get(this.actor);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Value getPadRightValue() {
/*  817 */     return this.padRight;
/*      */   }
/*      */   
/*      */   public float getPadRight() {
/*  821 */     return this.padRight.get(this.actor);
/*      */   }
/*      */ 
/*      */   
/*      */   public float getPadX() {
/*  826 */     return this.padLeft.get(this.actor) + this.padRight.get(this.actor);
/*      */   }
/*      */ 
/*      */   
/*      */   public float getPadY() {
/*  831 */     return this.padTop.get(this.actor) + this.padBottom.get(this.actor);
/*      */   }
/*      */   
/*      */   public float getFillX() {
/*  835 */     return this.fillX.floatValue();
/*      */   }
/*      */   
/*      */   public float getFillY() {
/*  839 */     return this.fillY.floatValue();
/*      */   }
/*      */   
/*      */   public int getAlign() {
/*  843 */     return this.align.intValue();
/*      */   }
/*      */   
/*      */   public int getExpandX() {
/*  847 */     return this.expandX.intValue();
/*      */   }
/*      */   
/*      */   public int getExpandY() {
/*  851 */     return this.expandY.intValue();
/*      */   }
/*      */   
/*      */   public int getColspan() {
/*  855 */     return this.colspan.intValue();
/*      */   }
/*      */   
/*      */   public boolean getUniformX() {
/*  859 */     return this.uniformX.booleanValue();
/*      */   }
/*      */   
/*      */   public boolean getUniformY() {
/*  863 */     return this.uniformY.booleanValue();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isEndRow() {
/*  868 */     return this.endRow;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getComputedPadTop() {
/*  873 */     return this.computedPadTop;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getComputedPadLeft() {
/*  878 */     return this.computedPadLeft;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getComputedPadBottom() {
/*  883 */     return this.computedPadBottom;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getComputedPadRight() {
/*  888 */     return this.computedPadRight;
/*      */   }
/*      */   
/*      */   public void row() {
/*  892 */     this.table.row();
/*      */   }
/*      */   
/*      */   public Table getTable() {
/*  896 */     return this.table;
/*      */   }
/*      */ 
/*      */   
/*      */   void clear() {
/*  901 */     this.minWidth = null;
/*  902 */     this.minHeight = null;
/*  903 */     this.prefWidth = null;
/*  904 */     this.prefHeight = null;
/*  905 */     this.maxWidth = null;
/*  906 */     this.maxHeight = null;
/*  907 */     this.spaceTop = null;
/*  908 */     this.spaceLeft = null;
/*  909 */     this.spaceBottom = null;
/*  910 */     this.spaceRight = null;
/*  911 */     this.padTop = null;
/*  912 */     this.padLeft = null;
/*  913 */     this.padBottom = null;
/*  914 */     this.padRight = null;
/*  915 */     this.fillX = null;
/*  916 */     this.fillY = null;
/*  917 */     this.align = null;
/*  918 */     this.expandX = null;
/*  919 */     this.expandY = null;
/*  920 */     this.colspan = null;
/*  921 */     this.uniformX = null;
/*  922 */     this.uniformY = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void reset() {
/*  927 */     this.actor = null;
/*  928 */     this.table = null;
/*  929 */     this.endRow = false;
/*  930 */     this.cellAboveIndex = -1;
/*  931 */     set(defaults());
/*      */   }
/*      */   
/*      */   void set(Cell cell) {
/*  935 */     this.minWidth = cell.minWidth;
/*  936 */     this.minHeight = cell.minHeight;
/*  937 */     this.prefWidth = cell.prefWidth;
/*  938 */     this.prefHeight = cell.prefHeight;
/*  939 */     this.maxWidth = cell.maxWidth;
/*  940 */     this.maxHeight = cell.maxHeight;
/*  941 */     this.spaceTop = cell.spaceTop;
/*  942 */     this.spaceLeft = cell.spaceLeft;
/*  943 */     this.spaceBottom = cell.spaceBottom;
/*  944 */     this.spaceRight = cell.spaceRight;
/*  945 */     this.padTop = cell.padTop;
/*  946 */     this.padLeft = cell.padLeft;
/*  947 */     this.padBottom = cell.padBottom;
/*  948 */     this.padRight = cell.padRight;
/*  949 */     this.fillX = cell.fillX;
/*  950 */     this.fillY = cell.fillY;
/*  951 */     this.align = cell.align;
/*  952 */     this.expandX = cell.expandX;
/*  953 */     this.expandY = cell.expandY;
/*  954 */     this.colspan = cell.colspan;
/*  955 */     this.uniformX = cell.uniformX;
/*  956 */     this.uniformY = cell.uniformY;
/*      */   }
/*      */   
/*      */   void merge(@Null Cell cell) {
/*  960 */     if (cell == null)
/*  961 */       return;  if (cell.minWidth != null) this.minWidth = cell.minWidth; 
/*  962 */     if (cell.minHeight != null) this.minHeight = cell.minHeight; 
/*  963 */     if (cell.prefWidth != null) this.prefWidth = cell.prefWidth; 
/*  964 */     if (cell.prefHeight != null) this.prefHeight = cell.prefHeight; 
/*  965 */     if (cell.maxWidth != null) this.maxWidth = cell.maxWidth; 
/*  966 */     if (cell.maxHeight != null) this.maxHeight = cell.maxHeight; 
/*  967 */     if (cell.spaceTop != null) this.spaceTop = cell.spaceTop; 
/*  968 */     if (cell.spaceLeft != null) this.spaceLeft = cell.spaceLeft; 
/*  969 */     if (cell.spaceBottom != null) this.spaceBottom = cell.spaceBottom; 
/*  970 */     if (cell.spaceRight != null) this.spaceRight = cell.spaceRight; 
/*  971 */     if (cell.padTop != null) this.padTop = cell.padTop; 
/*  972 */     if (cell.padLeft != null) this.padLeft = cell.padLeft; 
/*  973 */     if (cell.padBottom != null) this.padBottom = cell.padBottom; 
/*  974 */     if (cell.padRight != null) this.padRight = cell.padRight; 
/*  975 */     if (cell.fillX != null) this.fillX = cell.fillX; 
/*  976 */     if (cell.fillY != null) this.fillY = cell.fillY; 
/*  977 */     if (cell.align != null) this.align = cell.align; 
/*  978 */     if (cell.expandX != null) this.expandX = cell.expandX; 
/*  979 */     if (cell.expandY != null) this.expandY = cell.expandY; 
/*  980 */     if (cell.colspan != null) this.colspan = cell.colspan; 
/*  981 */     if (cell.uniformX != null) this.uniformX = cell.uniformX; 
/*  982 */     if (cell.uniformY != null) this.uniformY = cell.uniformY; 
/*      */   }
/*      */   
/*      */   public String toString() {
/*  986 */     return (this.actor != null) ? this.actor.toString() : super.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static Cell defaults() {
/*  992 */     if (files == null || files != Gdx.files) {
/*  993 */       files = Gdx.files;
/*  994 */       defaults = new Cell<>();
/*  995 */       defaults.minWidth = Value.minWidth;
/*  996 */       defaults.minHeight = Value.minHeight;
/*  997 */       defaults.prefWidth = Value.prefWidth;
/*  998 */       defaults.prefHeight = Value.prefHeight;
/*  999 */       defaults.maxWidth = Value.maxWidth;
/* 1000 */       defaults.maxHeight = Value.maxHeight;
/* 1001 */       defaults.spaceTop = Value.zero;
/* 1002 */       defaults.spaceLeft = Value.zero;
/* 1003 */       defaults.spaceBottom = Value.zero;
/* 1004 */       defaults.spaceRight = Value.zero;
/* 1005 */       defaults.padTop = Value.zero;
/* 1006 */       defaults.padLeft = Value.zero;
/* 1007 */       defaults.padBottom = Value.zero;
/* 1008 */       defaults.padRight = Value.zero;
/* 1009 */       defaults.fillX = zerof;
/* 1010 */       defaults.fillY = zerof;
/* 1011 */       defaults.align = centeri;
/* 1012 */       defaults.expandX = zeroi;
/* 1013 */       defaults.expandY = zeroi;
/* 1014 */       defaults.colspan = onei;
/* 1015 */       defaults.uniformX = null;
/* 1016 */       defaults.uniformY = null;
/*      */     } 
/* 1018 */     return defaults;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Cell.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */