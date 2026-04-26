/*      */ package com.badlogic.gdx.scenes.scene2d.ui;
/*      */ 
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.Batch;
/*      */ import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
/*      */ import com.badlogic.gdx.math.Rectangle;
/*      */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*      */ import com.badlogic.gdx.scenes.scene2d.Group;
/*      */ import com.badlogic.gdx.scenes.scene2d.Touchable;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.Layout;
/*      */ import com.badlogic.gdx.utils.Array;
/*      */ import com.badlogic.gdx.utils.Null;
/*      */ import com.badlogic.gdx.utils.Pool;
/*      */ import com.badlogic.gdx.utils.Pools;
/*      */ import com.badlogic.gdx.utils.SnapshotArray;
/*      */ import java.util.Arrays;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Table
/*      */   extends WidgetGroup
/*      */ {
/*   49 */   public static Color debugTableColor = new Color(0.0F, 0.0F, 1.0F, 1.0F);
/*   50 */   public static Color debugCellColor = new Color(1.0F, 0.0F, 0.0F, 1.0F);
/*   51 */   public static Color debugActorColor = new Color(0.0F, 1.0F, 0.0F, 1.0F);
/*      */   
/*   53 */   static final Pool<Cell> cellPool = new Pool<Cell>() {
/*      */       protected Cell newObject() {
/*   55 */         return new Cell<>();
/*      */       }
/*      */     };
/*      */   private static float[] columnWeightedWidth;
/*      */   private static float[] rowWeightedHeight;
/*      */   private int columns;
/*      */   private int rows;
/*      */   private boolean implicitEndRow;
/*   63 */   private final Array<Cell> cells = new Array(4); private final Cell cellDefaults; private Cell rowDefaults; private boolean sizeInvalid = true; private float[] columnMinWidth; private float[] rowMinHeight; private float[] columnPrefWidth; private float[] rowPrefHeight;
/*      */   private float tableMinWidth;
/*   65 */   private final Array<Cell> columnDefaults = new Array(2);
/*      */   
/*      */   private float tableMinHeight;
/*      */   
/*      */   private float tablePrefWidth;
/*      */   
/*      */   private float tablePrefHeight;
/*      */   private float[] columnWidth;
/*      */   private float[] rowHeight;
/*      */   private float[] expandWidth;
/*      */   private float[] expandHeight;
/*   76 */   Value padTop = backgroundTop; Value padLeft = backgroundLeft; Value padBottom = backgroundBottom; Value padRight = backgroundRight;
/*   77 */   int align = 1;
/*      */   
/*   79 */   Debug debug = Debug.none; Array<DebugRect> debugRects;
/*      */   @Null
/*      */   Drawable background;
/*      */   private boolean clip;
/*      */   @Null
/*      */   private Skin skin;
/*      */   boolean round = true;
/*      */   
/*      */   public Table() {
/*   88 */     this((Skin)null);
/*      */   }
/*      */ 
/*      */   
/*      */   public Table(@Null Skin skin) {
/*   93 */     this.skin = skin;
/*      */     
/*   95 */     this.cellDefaults = obtainCell();
/*      */     
/*   97 */     setTransform(false);
/*   98 */     setTouchable(Touchable.childrenOnly);
/*      */   }
/*      */   
/*      */   private Cell obtainCell() {
/*  102 */     Cell cell = (Cell)cellPool.obtain();
/*  103 */     cell.setTable(this);
/*  104 */     return cell;
/*      */   }
/*      */   
/*      */   public void draw(Batch batch, float parentAlpha) {
/*  108 */     validate();
/*  109 */     if (isTransform()) {
/*  110 */       applyTransform(batch, computeTransform());
/*  111 */       drawBackground(batch, parentAlpha, 0.0F, 0.0F);
/*  112 */       if (this.clip) {
/*  113 */         batch.flush();
/*  114 */         float padLeft = this.padLeft.get((Actor)this), padBottom = this.padBottom.get((Actor)this);
/*  115 */         if (clipBegin(padLeft, padBottom, getWidth() - padLeft - this.padRight.get((Actor)this), 
/*  116 */             getHeight() - padBottom - this.padTop.get((Actor)this))) {
/*  117 */           drawChildren(batch, parentAlpha);
/*  118 */           batch.flush();
/*  119 */           clipEnd();
/*      */         } 
/*      */       } else {
/*  122 */         drawChildren(batch, parentAlpha);
/*  123 */       }  resetTransform(batch);
/*      */     } else {
/*  125 */       drawBackground(batch, parentAlpha, getX(), getY());
/*  126 */       super.draw(batch, parentAlpha);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void drawBackground(Batch batch, float parentAlpha, float x, float y) {
/*  133 */     if (this.background == null)
/*  134 */       return;  Color color = getColor();
/*  135 */     batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/*  136 */     this.background.draw(batch, x, y, getWidth(), getHeight());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setBackground(String drawableName) {
/*  143 */     if (this.skin == null) throw new IllegalStateException("Table must have a skin set to use this method."); 
/*  144 */     setBackground(this.skin.getDrawable(drawableName));
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBackground(@Null Drawable background) {
/*  149 */     if (this.background == background)
/*  150 */       return;  float padTopOld = getPadTop(), padLeftOld = getPadLeft(), padBottomOld = getPadBottom(), padRightOld = getPadRight();
/*  151 */     this.background = background;
/*  152 */     float padTopNew = getPadTop(), padLeftNew = getPadLeft(), padBottomNew = getPadBottom(), padRightNew = getPadRight();
/*  153 */     if (padTopOld + padBottomOld != padTopNew + padBottomNew || padLeftOld + padRightOld != padLeftNew + padRightNew) {
/*  154 */       invalidateHierarchy();
/*  155 */     } else if (padTopOld != padTopNew || padLeftOld != padLeftNew || padBottomOld != padBottomNew || padRightOld != padRightNew) {
/*  156 */       invalidate();
/*      */     } 
/*      */   }
/*      */   
/*      */   public Table background(@Null Drawable background) {
/*  161 */     setBackground(background);
/*  162 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table background(String drawableName) {
/*  167 */     setBackground(drawableName);
/*  168 */     return this;
/*      */   }
/*      */   @Null
/*      */   public Drawable getBackground() {
/*  172 */     return this.background;
/*      */   }
/*      */   @Null
/*      */   public Actor hit(float x, float y, boolean touchable) {
/*  176 */     if (this.clip) {
/*  177 */       if (touchable && getTouchable() == Touchable.disabled) return null; 
/*  178 */       if (x < 0.0F || x >= getWidth() || y < 0.0F || y >= getHeight()) return null; 
/*      */     } 
/*  180 */     return super.hit(x, y, touchable);
/*      */   }
/*      */ 
/*      */   
/*      */   public Table clip() {
/*  185 */     setClip(true);
/*  186 */     return this;
/*      */   }
/*      */   
/*      */   public Table clip(boolean enabled) {
/*  190 */     setClip(enabled);
/*  191 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setClip(boolean enabled) {
/*  197 */     this.clip = enabled;
/*  198 */     setTransform(enabled);
/*  199 */     invalidate();
/*      */   }
/*      */   
/*      */   public boolean getClip() {
/*  203 */     return this.clip;
/*      */   }
/*      */   
/*      */   public void invalidate() {
/*  207 */     this.sizeInvalid = true;
/*  208 */     super.invalidate();
/*      */   }
/*      */ 
/*      */   
/*      */   public <T extends Actor> Cell<T> add(@Null T actor) {
/*  213 */     Cell<T> cell = obtainCell();
/*  214 */     cell.actor = (Actor)actor;
/*      */ 
/*      */     
/*  217 */     if (this.implicitEndRow) {
/*  218 */       this.implicitEndRow = false;
/*  219 */       this.rows--;
/*  220 */       ((Cell)this.cells.peek()).endRow = false;
/*      */     } 
/*      */     
/*  223 */     int cellCount = this.cells.size;
/*  224 */     if (cellCount > 0) {
/*      */       
/*  226 */       Cell lastCell = (Cell)this.cells.peek();
/*  227 */       if (!lastCell.endRow) {
/*  228 */         cell.column = lastCell.column + lastCell.colspan.intValue();
/*  229 */         cell.row = lastCell.row;
/*      */       } else {
/*  231 */         cell.column = 0;
/*  232 */         cell.row = lastCell.row + 1;
/*      */       } 
/*      */       
/*  235 */       if (cell.row > 0) {
/*  236 */         Object[] cells = this.cells.items;
/*      */         
/*  238 */         for (int i = cellCount - 1; i >= 0; i--) {
/*  239 */           Cell other = (Cell)cells[i];
/*  240 */           for (int column = other.column, nn = column + other.colspan.intValue(); column < nn; column++) {
/*  241 */             if (column == cell.column) {
/*  242 */               cell.cellAboveIndex = i;
/*      */               // Byte code: goto -> 230
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } else {
/*  249 */       cell.column = 0;
/*  250 */       cell.row = 0;
/*      */     } 
/*  252 */     this.cells.add(cell);
/*      */     
/*  254 */     cell.set(this.cellDefaults);
/*  255 */     if (cell.column < this.columnDefaults.size) cell.merge((Cell)this.columnDefaults.get(cell.column)); 
/*  256 */     cell.merge(this.rowDefaults);
/*      */     
/*  258 */     if (actor != null) addActor((Actor)actor);
/*      */     
/*  260 */     return cell;
/*      */   }
/*      */   
/*      */   public Table add(Actor... actors) {
/*  264 */     for (int i = 0, n = actors.length; i < n; i++)
/*  265 */       add(actors[i]); 
/*  266 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Cell<Label> add(@Null CharSequence text) {
/*  272 */     if (this.skin == null) throw new IllegalStateException("Table must have a skin set to use this method."); 
/*  273 */     return add(new Label(text, this.skin));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Cell<Label> add(@Null CharSequence text, String labelStyleName) {
/*  279 */     if (this.skin == null) throw new IllegalStateException("Table must have a skin set to use this method."); 
/*  280 */     return add(new Label(text, this.skin.<Label.LabelStyle>get(labelStyleName, Label.LabelStyle.class)));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Cell<Label> add(@Null CharSequence text, String fontName, @Null Color color) {
/*  286 */     if (this.skin == null) throw new IllegalStateException("Table must have a skin set to use this method."); 
/*  287 */     return add(new Label(text, new Label.LabelStyle(this.skin.getFont(fontName), color)));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Cell<Label> add(@Null CharSequence text, String fontName, String colorName) {
/*  293 */     if (this.skin == null) throw new IllegalStateException("Table must have a skin set to use this method."); 
/*  294 */     return add(new Label(text, new Label.LabelStyle(this.skin.getFont(fontName), this.skin.getColor(colorName))));
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell add() {
/*  299 */     return add((Actor)null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Cell<Stack> stack(@Null Actor... actors) {
/*  305 */     Stack stack = new Stack();
/*  306 */     if (actors != null)
/*  307 */       for (int i = 0, n = actors.length; i < n; i++) {
/*  308 */         stack.addActor(actors[i]);
/*      */       } 
/*  310 */     return add(stack);
/*      */   }
/*      */   
/*      */   public boolean removeActor(Actor actor) {
/*  314 */     return removeActor(actor, true);
/*      */   }
/*      */   
/*      */   public boolean removeActor(Actor actor, boolean unfocus) {
/*  318 */     if (!super.removeActor(actor, unfocus)) return false; 
/*  319 */     Cell<Actor> cell = getCell(actor);
/*  320 */     if (cell != null) cell.actor = null; 
/*  321 */     return true;
/*      */   }
/*      */   
/*      */   public Actor removeActorAt(int index, boolean unfocus) {
/*  325 */     Actor actor = super.removeActorAt(index, unfocus);
/*  326 */     Cell<Actor> cell = getCell(actor);
/*  327 */     if (cell != null) cell.actor = null; 
/*  328 */     return actor;
/*      */   }
/*      */ 
/*      */   
/*      */   public void clearChildren(boolean unfocus) {
/*  333 */     Object[] cells = this.cells.items;
/*  334 */     for (int i = this.cells.size - 1; i >= 0; i--) {
/*  335 */       Cell cell = (Cell)cells[i];
/*  336 */       Actor actor = cell.actor;
/*  337 */       if (actor != null) actor.remove(); 
/*      */     } 
/*  339 */     cellPool.freeAll(this.cells);
/*  340 */     this.cells.clear();
/*  341 */     this.rows = 0;
/*  342 */     this.columns = 0;
/*  343 */     if (this.rowDefaults != null) cellPool.free(this.rowDefaults); 
/*  344 */     this.rowDefaults = null;
/*  345 */     this.implicitEndRow = false;
/*      */     
/*  347 */     super.clearChildren(unfocus);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void reset() {
/*  353 */     clearChildren();
/*  354 */     this.padTop = backgroundTop;
/*  355 */     this.padLeft = backgroundLeft;
/*  356 */     this.padBottom = backgroundBottom;
/*  357 */     this.padRight = backgroundRight;
/*  358 */     this.align = 1;
/*  359 */     debug(Debug.none);
/*  360 */     this.cellDefaults.reset();
/*  361 */     for (int i = 0, n = this.columnDefaults.size; i < n; i++) {
/*  362 */       Cell columnCell = (Cell)this.columnDefaults.get(i);
/*  363 */       if (columnCell != null) cellPool.free(columnCell); 
/*      */     } 
/*  365 */     this.columnDefaults.clear();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Cell row() {
/*  371 */     if (this.cells.size > 0) {
/*  372 */       if (!this.implicitEndRow) {
/*  373 */         if (((Cell)this.cells.peek()).endRow) return this.rowDefaults; 
/*  374 */         endRow();
/*      */       } 
/*  376 */       invalidate();
/*      */     } 
/*  378 */     this.implicitEndRow = false;
/*  379 */     if (this.rowDefaults != null) cellPool.free(this.rowDefaults); 
/*  380 */     this.rowDefaults = obtainCell();
/*  381 */     this.rowDefaults.clear();
/*  382 */     return this.rowDefaults;
/*      */   }
/*      */   
/*      */   private void endRow() {
/*  386 */     Object[] cells = this.cells.items;
/*  387 */     int rowColumns = 0;
/*  388 */     for (int i = this.cells.size - 1; i >= 0; i--) {
/*  389 */       Cell cell = (Cell)cells[i];
/*  390 */       if (cell.endRow)
/*  391 */         break;  rowColumns += cell.colspan.intValue();
/*      */     } 
/*  393 */     this.columns = Math.max(this.columns, rowColumns);
/*  394 */     this.rows++;
/*  395 */     ((Cell)this.cells.peek()).endRow = true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Cell columnDefaults(int column) {
/*  401 */     Cell cell = (this.columnDefaults.size > column) ? (Cell)this.columnDefaults.get(column) : null;
/*  402 */     if (cell == null) {
/*  403 */       cell = obtainCell();
/*  404 */       cell.clear();
/*  405 */       if (column >= this.columnDefaults.size) {
/*  406 */         for (int i = this.columnDefaults.size; i < column; i++)
/*  407 */           this.columnDefaults.add(null); 
/*  408 */         this.columnDefaults.add(cell);
/*      */       } else {
/*  410 */         this.columnDefaults.set(column, cell);
/*      */       } 
/*  412 */     }  return cell;
/*      */   }
/*      */   
/*      */   @Null
/*      */   public <T extends Actor> Cell<T> getCell(T actor) {
/*  417 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/*  418 */     Object[] cells = this.cells.items;
/*  419 */     for (int i = 0, n = this.cells.size; i < n; i++) {
/*  420 */       Cell<T> c = (Cell)cells[i];
/*  421 */       if (c.actor == actor) return c; 
/*      */     } 
/*  423 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Array<Cell> getCells() {
/*  428 */     return this.cells;
/*      */   }
/*      */   
/*      */   public float getPrefWidth() {
/*  432 */     if (this.sizeInvalid) computeSize(); 
/*  433 */     float width = this.tablePrefWidth;
/*  434 */     if (this.background != null) return Math.max(width, this.background.getMinWidth()); 
/*  435 */     return width;
/*      */   }
/*      */   
/*      */   public float getPrefHeight() {
/*  439 */     if (this.sizeInvalid) computeSize(); 
/*  440 */     float height = this.tablePrefHeight;
/*  441 */     if (this.background != null) return Math.max(height, this.background.getMinHeight()); 
/*  442 */     return height;
/*      */   }
/*      */   
/*      */   public float getMinWidth() {
/*  446 */     if (this.sizeInvalid) computeSize(); 
/*  447 */     return this.tableMinWidth;
/*      */   }
/*      */   
/*      */   public float getMinHeight() {
/*  451 */     if (this.sizeInvalid) computeSize(); 
/*  452 */     return this.tableMinHeight;
/*      */   }
/*      */ 
/*      */   
/*      */   public Cell defaults() {
/*  457 */     return this.cellDefaults;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table pad(Value pad) {
/*  462 */     if (pad == null) throw new IllegalArgumentException("pad cannot be null."); 
/*  463 */     this.padTop = pad;
/*  464 */     this.padLeft = pad;
/*  465 */     this.padBottom = pad;
/*  466 */     this.padRight = pad;
/*  467 */     this.sizeInvalid = true;
/*  468 */     return this;
/*      */   }
/*      */   
/*      */   public Table pad(Value top, Value left, Value bottom, Value right) {
/*  472 */     if (top == null) throw new IllegalArgumentException("top cannot be null."); 
/*  473 */     if (left == null) throw new IllegalArgumentException("left cannot be null."); 
/*  474 */     if (bottom == null) throw new IllegalArgumentException("bottom cannot be null."); 
/*  475 */     if (right == null) throw new IllegalArgumentException("right cannot be null."); 
/*  476 */     this.padTop = top;
/*  477 */     this.padLeft = left;
/*  478 */     this.padBottom = bottom;
/*  479 */     this.padRight = right;
/*  480 */     this.sizeInvalid = true;
/*  481 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table padTop(Value padTop) {
/*  486 */     if (padTop == null) throw new IllegalArgumentException("padTop cannot be null."); 
/*  487 */     this.padTop = padTop;
/*  488 */     this.sizeInvalid = true;
/*  489 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table padLeft(Value padLeft) {
/*  494 */     if (padLeft == null) throw new IllegalArgumentException("padLeft cannot be null."); 
/*  495 */     this.padLeft = padLeft;
/*  496 */     this.sizeInvalid = true;
/*  497 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table padBottom(Value padBottom) {
/*  502 */     if (padBottom == null) throw new IllegalArgumentException("padBottom cannot be null."); 
/*  503 */     this.padBottom = padBottom;
/*  504 */     this.sizeInvalid = true;
/*  505 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table padRight(Value padRight) {
/*  510 */     if (padRight == null) throw new IllegalArgumentException("padRight cannot be null."); 
/*  511 */     this.padRight = padRight;
/*  512 */     this.sizeInvalid = true;
/*  513 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table pad(float pad) {
/*  518 */     pad(Value.Fixed.valueOf(pad));
/*  519 */     return this;
/*      */   }
/*      */   
/*      */   public Table pad(float top, float left, float bottom, float right) {
/*  523 */     this.padTop = Value.Fixed.valueOf(top);
/*  524 */     this.padLeft = Value.Fixed.valueOf(left);
/*  525 */     this.padBottom = Value.Fixed.valueOf(bottom);
/*  526 */     this.padRight = Value.Fixed.valueOf(right);
/*  527 */     this.sizeInvalid = true;
/*  528 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table padTop(float padTop) {
/*  533 */     this.padTop = Value.Fixed.valueOf(padTop);
/*  534 */     this.sizeInvalid = true;
/*  535 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table padLeft(float padLeft) {
/*  540 */     this.padLeft = Value.Fixed.valueOf(padLeft);
/*  541 */     this.sizeInvalid = true;
/*  542 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table padBottom(float padBottom) {
/*  547 */     this.padBottom = Value.Fixed.valueOf(padBottom);
/*  548 */     this.sizeInvalid = true;
/*  549 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table padRight(float padRight) {
/*  554 */     this.padRight = Value.Fixed.valueOf(padRight);
/*  555 */     this.sizeInvalid = true;
/*  556 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Table align(int align) {
/*  562 */     this.align = align;
/*  563 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table center() {
/*  568 */     this.align = 1;
/*  569 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table top() {
/*  574 */     this.align |= 0x2;
/*  575 */     this.align &= 0xFFFFFFFB;
/*  576 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table left() {
/*  581 */     this.align |= 0x8;
/*  582 */     this.align &= 0xFFFFFFEF;
/*  583 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table bottom() {
/*  588 */     this.align |= 0x4;
/*  589 */     this.align &= 0xFFFFFFFD;
/*  590 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table right() {
/*  595 */     this.align |= 0x10;
/*  596 */     this.align &= 0xFFFFFFF7;
/*  597 */     return this;
/*      */   }
/*      */   
/*      */   public void setDebug(boolean enabled) {
/*  601 */     debug(enabled ? Debug.all : Debug.none);
/*      */   }
/*      */   
/*      */   public Table debug() {
/*  605 */     super.debug();
/*  606 */     return this;
/*      */   }
/*      */   
/*      */   public Table debugAll() {
/*  610 */     super.debugAll();
/*  611 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table debugTable() {
/*  616 */     super.setDebug(true);
/*  617 */     if (this.debug != Debug.table) {
/*  618 */       this.debug = Debug.table;
/*  619 */       invalidate();
/*      */     } 
/*  621 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table debugCell() {
/*  626 */     super.setDebug(true);
/*  627 */     if (this.debug != Debug.cell) {
/*  628 */       this.debug = Debug.cell;
/*  629 */       invalidate();
/*      */     } 
/*  631 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table debugActor() {
/*  636 */     super.setDebug(true);
/*  637 */     if (this.debug != Debug.actor) {
/*  638 */       this.debug = Debug.actor;
/*  639 */       invalidate();
/*      */     } 
/*  641 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Table debug(Debug debug) {
/*  646 */     super.setDebug((debug != Debug.none));
/*  647 */     if (this.debug != debug) {
/*  648 */       this.debug = debug;
/*  649 */       if (debug == Debug.none) {
/*  650 */         clearDebugRects();
/*      */       } else {
/*  652 */         invalidate();
/*      */       } 
/*  654 */     }  return this;
/*      */   }
/*      */   
/*      */   public Debug getTableDebug() {
/*  658 */     return this.debug;
/*      */   }
/*      */   
/*      */   public Value getPadTopValue() {
/*  662 */     return this.padTop;
/*      */   }
/*      */   
/*      */   public float getPadTop() {
/*  666 */     return this.padTop.get((Actor)this);
/*      */   }
/*      */   
/*      */   public Value getPadLeftValue() {
/*  670 */     return this.padLeft;
/*      */   }
/*      */   
/*      */   public float getPadLeft() {
/*  674 */     return this.padLeft.get((Actor)this);
/*      */   }
/*      */   
/*      */   public Value getPadBottomValue() {
/*  678 */     return this.padBottom;
/*      */   }
/*      */   
/*      */   public float getPadBottom() {
/*  682 */     return this.padBottom.get((Actor)this);
/*      */   }
/*      */   
/*      */   public Value getPadRightValue() {
/*  686 */     return this.padRight;
/*      */   }
/*      */   
/*      */   public float getPadRight() {
/*  690 */     return this.padRight.get((Actor)this);
/*      */   }
/*      */ 
/*      */   
/*      */   public float getPadX() {
/*  695 */     return this.padLeft.get((Actor)this) + this.padRight.get((Actor)this);
/*      */   }
/*      */ 
/*      */   
/*      */   public float getPadY() {
/*  700 */     return this.padTop.get((Actor)this) + this.padBottom.get((Actor)this);
/*      */   }
/*      */   
/*      */   public int getAlign() {
/*  704 */     return this.align;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getRow(float y) {
/*  710 */     int n = this.cells.size;
/*  711 */     if (n == 0) return -1; 
/*  712 */     y += getPadTop();
/*  713 */     Object[] cells = this.cells.items;
/*  714 */     for (int i = 0, row = 0; i < n; ) {
/*  715 */       Cell c = (Cell)cells[i++];
/*  716 */       if (c.actorY + c.computedPadTop < y) return row; 
/*  717 */       if (c.endRow) row++; 
/*      */     } 
/*  719 */     return -1;
/*      */   }
/*      */   
/*      */   public void setSkin(@Null Skin skin) {
/*  723 */     this.skin = skin;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setRound(boolean round) {
/*  728 */     this.round = round;
/*      */   }
/*      */   
/*      */   public int getRows() {
/*  732 */     return this.rows;
/*      */   }
/*      */   
/*      */   public int getColumns() {
/*  736 */     return this.columns;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getRowHeight(int rowIndex) {
/*  741 */     if (this.rowHeight == null) return 0.0F; 
/*  742 */     return this.rowHeight[rowIndex];
/*      */   }
/*      */ 
/*      */   
/*      */   public float getRowMinHeight(int rowIndex) {
/*  747 */     if (this.sizeInvalid) computeSize(); 
/*  748 */     return this.rowMinHeight[rowIndex];
/*      */   }
/*      */ 
/*      */   
/*      */   public float getRowPrefHeight(int rowIndex) {
/*  753 */     if (this.sizeInvalid) computeSize(); 
/*  754 */     return this.rowPrefHeight[rowIndex];
/*      */   }
/*      */ 
/*      */   
/*      */   public float getColumnWidth(int columnIndex) {
/*  759 */     if (this.columnWidth == null) return 0.0F; 
/*  760 */     return this.columnWidth[columnIndex];
/*      */   }
/*      */ 
/*      */   
/*      */   public float getColumnMinWidth(int columnIndex) {
/*  765 */     if (this.sizeInvalid) computeSize(); 
/*  766 */     return this.columnMinWidth[columnIndex];
/*      */   }
/*      */ 
/*      */   
/*      */   public float getColumnPrefWidth(int columnIndex) {
/*  771 */     if (this.sizeInvalid) computeSize(); 
/*  772 */     return this.columnPrefWidth[columnIndex];
/*      */   }
/*      */   
/*      */   private float[] ensureSize(float[] array, int size) {
/*  776 */     if (array == null || array.length < size) return new float[size]; 
/*  777 */     Arrays.fill(array, 0, size, 0.0F);
/*  778 */     return array;
/*      */   }
/*      */   
/*      */   private void computeSize() {
/*  782 */     this.sizeInvalid = false;
/*      */     
/*  784 */     Object[] cells = this.cells.items;
/*  785 */     int cellCount = this.cells.size;
/*      */ 
/*      */     
/*  788 */     if (cellCount > 0 && !((Cell)cells[cellCount - 1]).endRow) {
/*  789 */       endRow();
/*  790 */       this.implicitEndRow = true;
/*      */     } 
/*      */     
/*  793 */     int columns = this.columns, rows = this.rows;
/*  794 */     float[] columnMinWidth = this.columnMinWidth = ensureSize(this.columnMinWidth, columns);
/*  795 */     float[] rowMinHeight = this.rowMinHeight = ensureSize(this.rowMinHeight, rows);
/*  796 */     float[] columnPrefWidth = this.columnPrefWidth = ensureSize(this.columnPrefWidth, columns);
/*  797 */     float[] rowPrefHeight = this.rowPrefHeight = ensureSize(this.rowPrefHeight, rows);
/*  798 */     float[] columnWidth = this.columnWidth = ensureSize(this.columnWidth, columns);
/*  799 */     float[] rowHeight = this.rowHeight = ensureSize(this.rowHeight, rows);
/*  800 */     float[] expandWidth = this.expandWidth = ensureSize(this.expandWidth, columns);
/*  801 */     float[] expandHeight = this.expandHeight = ensureSize(this.expandHeight, rows);
/*      */     
/*  803 */     float spaceRightLast = 0.0F;
/*  804 */     for (int i = 0; i < cellCount; i++) {
/*  805 */       Cell c = (Cell)cells[i];
/*  806 */       int column = c.column, row = c.row, colspan = c.colspan.intValue();
/*  807 */       Actor a = c.actor;
/*      */ 
/*      */       
/*  810 */       if (c.expandY.intValue() != 0 && expandHeight[row] == 0.0F) expandHeight[row] = c.expandY.intValue(); 
/*  811 */       if (colspan == 1 && c.expandX.intValue() != 0 && expandWidth[column] == 0.0F) expandWidth[column] = c.expandX.intValue();
/*      */ 
/*      */ 
/*      */       
/*  815 */       c.computedPadLeft = c.padLeft.get(a) + ((column == 0) ? 0.0F : Math.max(0.0F, c.spaceLeft.get(a) - spaceRightLast));
/*  816 */       c.computedPadTop = c.padTop.get(a);
/*  817 */       if (c.cellAboveIndex != -1) {
/*  818 */         Cell above = (Cell)cells[c.cellAboveIndex];
/*  819 */         c.computedPadTop += Math.max(0.0F, c.spaceTop.get(a) - above.spaceBottom.get(a));
/*      */       } 
/*  821 */       float spaceRight = c.spaceRight.get(a);
/*  822 */       c.computedPadRight = c.padRight.get(a) + ((column + colspan == columns) ? 0.0F : spaceRight);
/*  823 */       c.computedPadBottom = c.padBottom.get(a) + ((row == rows - 1) ? 0.0F : c.spaceBottom.get(a));
/*  824 */       spaceRightLast = spaceRight;
/*      */ 
/*      */       
/*  827 */       float prefWidth = c.prefWidth.get(a), prefHeight = c.prefHeight.get(a);
/*  828 */       float minWidth = c.minWidth.get(a), minHeight = c.minHeight.get(a);
/*  829 */       float maxWidth = c.maxWidth.get(a), maxHeight = c.maxHeight.get(a);
/*  830 */       if (prefWidth < minWidth) prefWidth = minWidth; 
/*  831 */       if (prefHeight < minHeight) prefHeight = minHeight; 
/*  832 */       if (maxWidth > 0.0F && prefWidth > maxWidth) prefWidth = maxWidth; 
/*  833 */       if (maxHeight > 0.0F && prefHeight > maxHeight) prefHeight = maxHeight; 
/*  834 */       if (this.round) {
/*  835 */         minWidth = (float)Math.ceil(minWidth);
/*  836 */         minHeight = (float)Math.ceil(minHeight);
/*  837 */         prefWidth = (float)Math.ceil(prefWidth);
/*  838 */         prefHeight = (float)Math.ceil(prefHeight);
/*      */       } 
/*      */       
/*  841 */       if (colspan == 1) {
/*  842 */         float f = c.computedPadLeft + c.computedPadRight;
/*  843 */         columnPrefWidth[column] = Math.max(columnPrefWidth[column], prefWidth + f);
/*  844 */         columnMinWidth[column] = Math.max(columnMinWidth[column], minWidth + f);
/*      */       } 
/*  846 */       float f1 = c.computedPadTop + c.computedPadBottom;
/*  847 */       rowPrefHeight[row] = Math.max(rowPrefHeight[row], prefHeight + f1);
/*  848 */       rowMinHeight[row] = Math.max(rowMinHeight[row], minHeight + f1);
/*      */     } 
/*      */     
/*  851 */     float uniformMinWidth = 0.0F, uniformMinHeight = 0.0F;
/*  852 */     float uniformPrefWidth = 0.0F, uniformPrefHeight = 0.0F; int j;
/*  853 */     label131: for (j = 0; j < cellCount; j++) {
/*  854 */       Cell c = (Cell)cells[j];
/*  855 */       int column = c.column;
/*      */ 
/*      */       
/*  858 */       int expandX = c.expandX.intValue();
/*      */       
/*  860 */       if (expandX != 0) {
/*  861 */         int nn = column + c.colspan.intValue(); int ii;
/*  862 */         for (ii = column; ii < nn; ii++)
/*  863 */         { if (expandWidth[ii] != 0.0F)
/*  864 */             continue label131;  }  for (ii = column; ii < nn; ii++) {
/*  865 */           expandWidth[ii] = expandX;
/*      */         }
/*      */       } 
/*      */       
/*  869 */       if (c.uniformX == Boolean.TRUE && c.colspan.intValue() == 1) {
/*  870 */         float f = c.computedPadLeft + c.computedPadRight;
/*  871 */         uniformMinWidth = Math.max(uniformMinWidth, columnMinWidth[column] - f);
/*  872 */         uniformPrefWidth = Math.max(uniformPrefWidth, columnPrefWidth[column] - f);
/*      */       } 
/*  874 */       if (c.uniformY == Boolean.TRUE) {
/*  875 */         float f = c.computedPadTop + c.computedPadBottom;
/*  876 */         uniformMinHeight = Math.max(uniformMinHeight, rowMinHeight[c.row] - f);
/*  877 */         uniformPrefHeight = Math.max(uniformPrefHeight, rowPrefHeight[c.row] - f);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  882 */     if (uniformPrefWidth > 0.0F || uniformPrefHeight > 0.0F) {
/*  883 */       for (j = 0; j < cellCount; j++) {
/*  884 */         Cell c = (Cell)cells[j];
/*  885 */         if (uniformPrefWidth > 0.0F && c.uniformX == Boolean.TRUE && c.colspan.intValue() == 1) {
/*  886 */           float f = c.computedPadLeft + c.computedPadRight;
/*  887 */           columnMinWidth[c.column] = uniformMinWidth + f;
/*  888 */           columnPrefWidth[c.column] = uniformPrefWidth + f;
/*      */         } 
/*  890 */         if (uniformPrefHeight > 0.0F && c.uniformY == Boolean.TRUE) {
/*  891 */           float f = c.computedPadTop + c.computedPadBottom;
/*  892 */           rowMinHeight[c.row] = uniformMinHeight + f;
/*  893 */           rowPrefHeight[c.row] = uniformPrefHeight + f;
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  899 */     for (j = 0; j < cellCount; j++) {
/*  900 */       Cell c = (Cell)cells[j];
/*  901 */       int colspan = c.colspan.intValue();
/*  902 */       if (colspan != 1) {
/*  903 */         int column = c.column;
/*      */         
/*  905 */         Actor a = c.actor;
/*  906 */         float minWidth = c.minWidth.get(a), prefWidth = c.prefWidth.get(a), maxWidth = c.maxWidth.get(a);
/*  907 */         if (prefWidth < minWidth) prefWidth = minWidth; 
/*  908 */         if (maxWidth > 0.0F && prefWidth > maxWidth) prefWidth = maxWidth; 
/*  909 */         if (this.round) {
/*  910 */           minWidth = (float)Math.ceil(minWidth);
/*  911 */           prefWidth = (float)Math.ceil(prefWidth);
/*      */         } 
/*      */         
/*  914 */         float spannedMinWidth = -(c.computedPadLeft + c.computedPadRight), spannedPrefWidth = spannedMinWidth;
/*  915 */         float totalExpandWidth = 0.0F;
/*  916 */         for (int ii = column, nn = ii + colspan; ii < nn; ii++) {
/*  917 */           spannedMinWidth += columnMinWidth[ii];
/*  918 */           spannedPrefWidth += columnPrefWidth[ii];
/*  919 */           totalExpandWidth += expandWidth[ii];
/*      */         } 
/*      */         
/*  922 */         float extraMinWidth = Math.max(0.0F, minWidth - spannedMinWidth);
/*  923 */         float extraPrefWidth = Math.max(0.0F, prefWidth - spannedPrefWidth);
/*  924 */         for (int m = column, n = m + colspan; m < n; m++) {
/*  925 */           float ratio = (totalExpandWidth == 0.0F) ? (1.0F / colspan) : (expandWidth[m] / totalExpandWidth);
/*  926 */           columnMinWidth[m] = columnMinWidth[m] + extraMinWidth * ratio;
/*  927 */           columnPrefWidth[m] = columnPrefWidth[m] + extraPrefWidth * ratio;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  932 */     float hpadding = this.padLeft.get((Actor)this) + this.padRight.get((Actor)this);
/*  933 */     float vpadding = this.padTop.get((Actor)this) + this.padBottom.get((Actor)this);
/*  934 */     this.tableMinWidth = hpadding;
/*  935 */     this.tablePrefWidth = hpadding; int k;
/*  936 */     for (k = 0; k < columns; k++) {
/*  937 */       this.tableMinWidth += columnMinWidth[k];
/*  938 */       this.tablePrefWidth += columnPrefWidth[k];
/*      */     } 
/*  940 */     this.tableMinHeight = vpadding;
/*  941 */     this.tablePrefHeight = vpadding;
/*  942 */     for (k = 0; k < rows; k++) {
/*  943 */       this.tableMinHeight += rowMinHeight[k];
/*  944 */       this.tablePrefHeight += Math.max(rowMinHeight[k], rowPrefHeight[k]);
/*      */     } 
/*  946 */     this.tablePrefWidth = Math.max(this.tableMinWidth, this.tablePrefWidth);
/*  947 */     this.tablePrefHeight = Math.max(this.tableMinHeight, this.tablePrefHeight);
/*      */   }
/*      */ 
/*      */   
/*      */   public void layout() {
/*      */     float[] columnWeightedWidth, rowWeightedHeight;
/*  953 */     if (this.sizeInvalid) computeSize();
/*      */     
/*  955 */     float layoutWidth = getWidth(), layoutHeight = getHeight();
/*  956 */     int columns = this.columns, rows = this.rows;
/*  957 */     float[] columnWidth = this.columnWidth, rowHeight = this.rowHeight;
/*  958 */     float padLeft = this.padLeft.get((Actor)this), hpadding = padLeft + this.padRight.get((Actor)this);
/*  959 */     float padTop = this.padTop.get((Actor)this), vpadding = padTop + this.padBottom.get((Actor)this);
/*      */ 
/*      */ 
/*      */     
/*  963 */     float totalGrowWidth = this.tablePrefWidth - this.tableMinWidth;
/*  964 */     if (totalGrowWidth == 0.0F) {
/*  965 */       columnWeightedWidth = this.columnMinWidth;
/*      */     } else {
/*  967 */       float extraWidth = Math.min(totalGrowWidth, Math.max(0.0F, layoutWidth - this.tableMinWidth));
/*  968 */       columnWeightedWidth = Table.columnWeightedWidth = ensureSize(Table.columnWeightedWidth, columns);
/*  969 */       float[] columnMinWidth = this.columnMinWidth, columnPrefWidth = this.columnPrefWidth;
/*  970 */       for (int i2 = 0; i2 < columns; i2++) {
/*  971 */         float growWidth = columnPrefWidth[i2] - columnMinWidth[i2];
/*  972 */         float growRatio = growWidth / totalGrowWidth;
/*  973 */         columnWeightedWidth[i2] = columnMinWidth[i2] + extraWidth * growRatio;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  978 */     float totalGrowHeight = this.tablePrefHeight - this.tableMinHeight;
/*  979 */     if (totalGrowHeight == 0.0F) {
/*  980 */       rowWeightedHeight = this.rowMinHeight;
/*      */     } else {
/*  982 */       rowWeightedHeight = Table.rowWeightedHeight = ensureSize(Table.rowWeightedHeight, rows);
/*  983 */       float extraHeight = Math.min(totalGrowHeight, Math.max(0.0F, layoutHeight - this.tableMinHeight));
/*  984 */       float[] rowMinHeight = this.rowMinHeight, rowPrefHeight = this.rowPrefHeight;
/*  985 */       for (int i2 = 0; i2 < rows; i2++) {
/*  986 */         float growHeight = rowPrefHeight[i2] - rowMinHeight[i2];
/*  987 */         float growRatio = growHeight / totalGrowHeight;
/*  988 */         rowWeightedHeight[i2] = rowMinHeight[i2] + extraHeight * growRatio;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  993 */     Object[] cells = this.cells.items;
/*  994 */     int cellCount = this.cells.size;
/*  995 */     for (int i = 0; i < cellCount; i++) {
/*  996 */       Cell c = (Cell)cells[i];
/*  997 */       int column = c.column, row = c.row;
/*  998 */       Actor a = c.actor;
/*      */       
/* 1000 */       float spannedWeightedWidth = 0.0F;
/* 1001 */       int colspan = c.colspan.intValue();
/* 1002 */       for (int ii = column, nn = ii + colspan; ii < nn; ii++)
/* 1003 */         spannedWeightedWidth += columnWeightedWidth[ii]; 
/* 1004 */       float weightedHeight = rowWeightedHeight[row];
/*      */       
/* 1006 */       float prefWidth = c.prefWidth.get(a), prefHeight = c.prefHeight.get(a);
/* 1007 */       float minWidth = c.minWidth.get(a), minHeight = c.minHeight.get(a);
/* 1008 */       float maxWidth = c.maxWidth.get(a), maxHeight = c.maxHeight.get(a);
/* 1009 */       if (prefWidth < minWidth) prefWidth = minWidth; 
/* 1010 */       if (prefHeight < minHeight) prefHeight = minHeight; 
/* 1011 */       if (maxWidth > 0.0F && prefWidth > maxWidth) prefWidth = maxWidth; 
/* 1012 */       if (maxHeight > 0.0F && prefHeight > maxHeight) prefHeight = maxHeight;
/*      */       
/* 1014 */       c.actorWidth = Math.min(spannedWeightedWidth - c.computedPadLeft - c.computedPadRight, prefWidth);
/* 1015 */       c.actorHeight = Math.min(weightedHeight - c.computedPadTop - c.computedPadBottom, prefHeight);
/*      */       
/* 1017 */       if (colspan == 1) columnWidth[column] = Math.max(columnWidth[column], spannedWeightedWidth); 
/* 1018 */       rowHeight[row] = Math.max(rowHeight[row], weightedHeight);
/*      */     } 
/*      */ 
/*      */     
/* 1022 */     float[] expandWidth = this.expandWidth, expandHeight = this.expandHeight;
/* 1023 */     float totalExpand = 0.0F; int j;
/* 1024 */     for (j = 0; j < columns; j++)
/* 1025 */       totalExpand += expandWidth[j]; 
/* 1026 */     if (totalExpand > 0.0F) {
/* 1027 */       float extra = layoutWidth - hpadding;
/* 1028 */       for (int i2 = 0; i2 < columns; i2++)
/* 1029 */         extra -= columnWidth[i2]; 
/* 1030 */       if (extra > 0.0F) {
/* 1031 */         float used = 0.0F;
/* 1032 */         int lastIndex = 0;
/* 1033 */         for (int i3 = 0; i3 < columns; i3++) {
/* 1034 */           if (expandWidth[i3] != 0.0F) {
/* 1035 */             float amount = extra * expandWidth[i3] / totalExpand;
/* 1036 */             columnWidth[i3] = columnWidth[i3] + amount;
/* 1037 */             used += amount;
/* 1038 */             lastIndex = i3;
/*      */           } 
/* 1040 */         }  columnWidth[lastIndex] = columnWidth[lastIndex] + extra - used;
/*      */       } 
/*      */     } 
/*      */     
/* 1044 */     totalExpand = 0.0F;
/* 1045 */     for (j = 0; j < rows; j++)
/* 1046 */       totalExpand += expandHeight[j]; 
/* 1047 */     if (totalExpand > 0.0F) {
/* 1048 */       float extra = layoutHeight - vpadding;
/* 1049 */       for (int i2 = 0; i2 < rows; i2++)
/* 1050 */         extra -= rowHeight[i2]; 
/* 1051 */       if (extra > 0.0F) {
/* 1052 */         float used = 0.0F;
/* 1053 */         int lastIndex = 0;
/* 1054 */         for (int i3 = 0; i3 < rows; i3++) {
/* 1055 */           if (expandHeight[i3] != 0.0F) {
/* 1056 */             float amount = extra * expandHeight[i3] / totalExpand;
/* 1057 */             rowHeight[i3] = rowHeight[i3] + amount;
/* 1058 */             used += amount;
/* 1059 */             lastIndex = i3;
/*      */           } 
/* 1061 */         }  rowHeight[lastIndex] = rowHeight[lastIndex] + extra - used;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1066 */     for (j = 0; j < cellCount; j++) {
/* 1067 */       Cell c = (Cell)cells[j];
/* 1068 */       int colspan = c.colspan.intValue();
/* 1069 */       if (colspan != 1) {
/*      */         
/* 1071 */         float extraWidth = 0.0F; int column, nn;
/* 1072 */         for (column = c.column, nn = column + colspan; column < nn; column++)
/* 1073 */           extraWidth += columnWeightedWidth[column] - columnWidth[column]; 
/* 1074 */         extraWidth -= Math.max(0.0F, c.computedPadLeft + c.computedPadRight);
/*      */         
/* 1076 */         extraWidth /= colspan;
/* 1077 */         if (extraWidth > 0.0F) {
/* 1078 */           for (column = c.column, nn = column + colspan; column < nn; column++) {
/* 1079 */             columnWidth[column] = columnWidth[column] + extraWidth;
/*      */           }
/*      */         }
/*      */       } 
/*      */     } 
/* 1084 */     float tableWidth = hpadding, tableHeight = vpadding; int k;
/* 1085 */     for (k = 0; k < columns; k++)
/* 1086 */       tableWidth += columnWidth[k]; 
/* 1087 */     for (k = 0; k < rows; k++) {
/* 1088 */       tableHeight += rowHeight[k];
/*      */     }
/*      */     
/* 1091 */     int align = this.align;
/* 1092 */     float x = padLeft;
/* 1093 */     if ((align & 0x10) != 0) {
/* 1094 */       x += layoutWidth - tableWidth;
/* 1095 */     } else if ((align & 0x8) == 0) {
/* 1096 */       x += (layoutWidth - tableWidth) / 2.0F;
/*      */     } 
/* 1098 */     float y = padTop;
/* 1099 */     if ((align & 0x4) != 0) {
/* 1100 */       y += layoutHeight - tableHeight;
/* 1101 */     } else if ((align & 0x2) == 0) {
/* 1102 */       y += (layoutHeight - tableHeight) / 2.0F;
/*      */     } 
/*      */     
/* 1105 */     float currentX = x, currentY = y;
/* 1106 */     for (int m = 0; m < cellCount; m++) {
/* 1107 */       Cell c = (Cell)cells[m];
/*      */       
/* 1109 */       float spannedCellWidth = 0.0F;
/* 1110 */       for (int column = c.column, nn = column + c.colspan.intValue(); column < nn; column++)
/* 1111 */         spannedCellWidth += columnWidth[column]; 
/* 1112 */       spannedCellWidth -= c.computedPadLeft + c.computedPadRight;
/*      */       
/* 1114 */       currentX += c.computedPadLeft;
/*      */       
/* 1116 */       float fillX = c.fillX.floatValue(), fillY = c.fillY.floatValue();
/* 1117 */       if (fillX > 0.0F) {
/* 1118 */         c.actorWidth = Math.max(spannedCellWidth * fillX, c.minWidth.get(c.actor));
/* 1119 */         float maxWidth = c.maxWidth.get(c.actor);
/* 1120 */         if (maxWidth > 0.0F) c.actorWidth = Math.min(c.actorWidth, maxWidth); 
/*      */       } 
/* 1122 */       if (fillY > 0.0F) {
/* 1123 */         c.actorHeight = Math.max(rowHeight[c.row] * fillY - c.computedPadTop - c.computedPadBottom, c.minHeight.get(c.actor));
/* 1124 */         float maxHeight = c.maxHeight.get(c.actor);
/* 1125 */         if (maxHeight > 0.0F) c.actorHeight = Math.min(c.actorHeight, maxHeight);
/*      */       
/*      */       } 
/* 1128 */       align = c.align.intValue();
/* 1129 */       if ((align & 0x8) != 0) {
/* 1130 */         c.actorX = currentX;
/* 1131 */       } else if ((align & 0x10) != 0) {
/* 1132 */         c.actorX = currentX + spannedCellWidth - c.actorWidth;
/*      */       } else {
/* 1134 */         c.actorX = currentX + (spannedCellWidth - c.actorWidth) / 2.0F;
/*      */       } 
/* 1136 */       if ((align & 0x2) != 0) {
/* 1137 */         c.actorY = c.computedPadTop;
/* 1138 */       } else if ((align & 0x4) != 0) {
/* 1139 */         c.actorY = rowHeight[c.row] - c.actorHeight - c.computedPadBottom;
/*      */       } else {
/* 1141 */         c.actorY = (rowHeight[c.row] - c.actorHeight + c.computedPadTop - c.computedPadBottom) / 2.0F;
/* 1142 */       }  c.actorY = layoutHeight - currentY - c.actorY - c.actorHeight;
/*      */       
/* 1144 */       if (this.round) {
/* 1145 */         c.actorWidth = (float)Math.ceil(c.actorWidth);
/* 1146 */         c.actorHeight = (float)Math.ceil(c.actorHeight);
/* 1147 */         c.actorX = (float)Math.floor(c.actorX);
/* 1148 */         c.actorY = (float)Math.floor(c.actorY);
/*      */       } 
/*      */       
/* 1151 */       if (c.actor != null) c.actor.setBounds(c.actorX, c.actorY, c.actorWidth, c.actorHeight);
/*      */       
/* 1153 */       if (c.endRow) {
/* 1154 */         currentX = x;
/* 1155 */         currentY += rowHeight[c.row];
/*      */       } else {
/* 1157 */         currentX += spannedCellWidth + c.computedPadRight;
/*      */       } 
/*      */     } 
/*      */     
/* 1161 */     SnapshotArray snapshotArray = getChildren();
/* 1162 */     Actor[] children = (Actor[])((Array)snapshotArray).items;
/* 1163 */     for (int i1 = 0, n = ((Array)snapshotArray).size; i1 < n; i1++) {
/* 1164 */       Object child = children[i1];
/* 1165 */       if (child instanceof Layout) ((Layout)child).validate();
/*      */     
/*      */     } 
/*      */     
/* 1169 */     if (this.debug != Debug.none) addDebugRects(x, y, tableWidth - hpadding, tableHeight - vpadding); 
/*      */   }
/*      */   
/*      */   private void addDebugRects(float currentX, float currentY, float width, float height) {
/* 1173 */     clearDebugRects();
/* 1174 */     if (this.debug == Debug.table || this.debug == Debug.all) {
/*      */       
/* 1176 */       addDebugRect(0.0F, 0.0F, getWidth(), getHeight(), debugTableColor);
/*      */       
/* 1178 */       addDebugRect(currentX, getHeight() - currentY, width, -height, debugTableColor);
/*      */     } 
/* 1180 */     float x = currentX;
/* 1181 */     for (int i = 0, n = this.cells.size; i < n; i++) {
/* 1182 */       Cell c = (Cell)this.cells.get(i);
/*      */ 
/*      */       
/* 1185 */       if (this.debug == Debug.actor || this.debug == Debug.all) {
/* 1186 */         addDebugRect(c.actorX, c.actorY, c.actorWidth, c.actorHeight, debugActorColor);
/*      */       }
/*      */       
/* 1189 */       float spannedCellWidth = 0.0F;
/* 1190 */       for (int column = c.column, nn = column + c.colspan.intValue(); column < nn; column++)
/* 1191 */         spannedCellWidth += this.columnWidth[column]; 
/* 1192 */       spannedCellWidth -= c.computedPadLeft + c.computedPadRight;
/* 1193 */       currentX += c.computedPadLeft;
/* 1194 */       if (this.debug == Debug.cell || this.debug == Debug.all) {
/* 1195 */         float h = this.rowHeight[c.row] - c.computedPadTop - c.computedPadBottom;
/* 1196 */         float y = currentY + c.computedPadTop;
/* 1197 */         addDebugRect(currentX, getHeight() - y, spannedCellWidth, -h, debugCellColor);
/*      */       } 
/*      */       
/* 1200 */       if (c.endRow) {
/* 1201 */         currentX = x;
/* 1202 */         currentY += this.rowHeight[c.row];
/*      */       } else {
/* 1204 */         currentX += spannedCellWidth + c.computedPadRight;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   private void clearDebugRects() {
/* 1209 */     if (this.debugRects == null) this.debugRects = new Array(); 
/* 1210 */     DebugRect.pool.freeAll(this.debugRects);
/* 1211 */     this.debugRects.clear();
/*      */   }
/*      */   
/*      */   private void addDebugRect(float x, float y, float w, float h, Color color) {
/* 1215 */     DebugRect rect = (DebugRect)DebugRect.pool.obtain();
/* 1216 */     rect.color = color;
/* 1217 */     rect.set(x, y, w, h);
/* 1218 */     this.debugRects.add(rect);
/*      */   }
/*      */   
/*      */   public void drawDebug(ShapeRenderer shapes) {
/* 1222 */     if (isTransform()) {
/* 1223 */       applyTransform(shapes, computeTransform());
/* 1224 */       drawDebugRects(shapes);
/* 1225 */       if (this.clip) {
/* 1226 */         shapes.flush();
/* 1227 */         float x = 0.0F, y = 0.0F, width = getWidth(), height = getHeight();
/* 1228 */         if (this.background != null) {
/* 1229 */           x = this.padLeft.get((Actor)this);
/* 1230 */           y = this.padBottom.get((Actor)this);
/* 1231 */           width -= x + this.padRight.get((Actor)this);
/* 1232 */           height -= y + this.padTop.get((Actor)this);
/*      */         } 
/* 1234 */         if (clipBegin(x, y, width, height)) {
/* 1235 */           drawDebugChildren(shapes);
/* 1236 */           clipEnd();
/*      */         } 
/*      */       } else {
/* 1239 */         drawDebugChildren(shapes);
/* 1240 */       }  resetTransform(shapes);
/*      */     } else {
/* 1242 */       drawDebugRects(shapes);
/* 1243 */       super.drawDebug(shapes);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void drawDebugBounds(ShapeRenderer shapes) {}
/*      */   
/*      */   private void drawDebugRects(ShapeRenderer shapes) {
/* 1251 */     if (this.debugRects == null || !getDebug())
/* 1252 */       return;  shapes.set(ShapeRenderer.ShapeType.Line);
/* 1253 */     if (getStage() != null) shapes.setColor(getStage().getDebugColor()); 
/* 1254 */     float x = 0.0F, y = 0.0F;
/* 1255 */     if (!isTransform()) {
/* 1256 */       x = getX();
/* 1257 */       y = getY();
/*      */     } 
/* 1259 */     for (int i = 0, n = this.debugRects.size; i < n; i++) {
/* 1260 */       DebugRect debugRect = (DebugRect)this.debugRects.get(i);
/* 1261 */       shapes.setColor(debugRect.color);
/* 1262 */       shapes.rect(x + debugRect.x, y + debugRect.y, debugRect.width, debugRect.height);
/*      */     } 
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Skin getSkin() {
/* 1268 */     return this.skin;
/*      */   }
/*      */   
/*      */   public static class DebugRect
/*      */     extends Rectangle {
/* 1273 */     static Pool<DebugRect> pool = Pools.get(DebugRect.class);
/*      */     Color color;
/*      */   }
/*      */   
/*      */   public enum Debug
/*      */   {
/* 1279 */     none, all, table, cell, actor;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 1284 */   public static Value backgroundTop = new Value() {
/*      */       public float get(@Null Actor context) {
/* 1286 */         Drawable background = ((Table)context).background;
/* 1287 */         return (background == null) ? 0.0F : background.getTopHeight();
/*      */       }
/*      */     };
/*      */ 
/*      */ 
/*      */   
/* 1293 */   public static Value backgroundLeft = new Value() {
/*      */       public float get(@Null Actor context) {
/* 1295 */         Drawable background = ((Table)context).background;
/* 1296 */         return (background == null) ? 0.0F : background.getLeftWidth();
/*      */       }
/*      */     };
/*      */ 
/*      */ 
/*      */   
/* 1302 */   public static Value backgroundBottom = new Value() {
/*      */       public float get(@Null Actor context) {
/* 1304 */         Drawable background = ((Table)context).background;
/* 1305 */         return (background == null) ? 0.0F : background.getBottomHeight();
/*      */       }
/*      */     };
/*      */ 
/*      */ 
/*      */   
/* 1311 */   public static Value backgroundRight = new Value() {
/*      */       public float get(@Null Actor context) {
/* 1313 */         Drawable background = ((Table)context).background;
/* 1314 */         return (background == null) ? 0.0F : background.getRightWidth();
/*      */       }
/*      */     };
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Table.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */