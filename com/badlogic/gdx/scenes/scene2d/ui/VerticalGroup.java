/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.Touchable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Layout;
/*     */ import com.badlogic.gdx.utils.FloatArray;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VerticalGroup
/*     */   extends WidgetGroup
/*     */ {
/*     */   private float prefWidth;
/*     */   private float prefHeight;
/*     */   private float lastPrefWidth;
/*     */   private boolean sizeInvalid = true;
/*     */   private FloatArray columnSizes;
/*  45 */   private int align = 2; private int columnAlign; private boolean reverse; private boolean round = true; private boolean wrap;
/*     */   private boolean expand;
/*     */   private float space;
/*     */   
/*     */   public VerticalGroup() {
/*  50 */     setTouchable(Touchable.childrenOnly);
/*     */   }
/*     */   private float wrapSpace; private float fill; private float padTop; private float padLeft; private float padBottom; private float padRight;
/*     */   public void invalidate() {
/*  54 */     super.invalidate();
/*  55 */     this.sizeInvalid = true;
/*     */   }
/*     */   
/*     */   private void computeSize() {
/*  59 */     this.sizeInvalid = false;
/*  60 */     SnapshotArray<Actor> children = getChildren();
/*  61 */     int n = children.size;
/*  62 */     this.prefWidth = 0.0F;
/*  63 */     if (this.wrap) {
/*  64 */       this.prefHeight = 0.0F;
/*  65 */       if (this.columnSizes == null) {
/*  66 */         this.columnSizes = new FloatArray();
/*     */       } else {
/*  68 */         this.columnSizes.clear();
/*  69 */       }  FloatArray columnSizes = this.columnSizes;
/*  70 */       float space = this.space, wrapSpace = this.wrapSpace;
/*  71 */       float pad = this.padTop + this.padBottom, groupHeight = getHeight() - pad, x = 0.0F, y = 0.0F, columnWidth = 0.0F;
/*  72 */       int i = 0, incr = 1;
/*  73 */       if (this.reverse) {
/*  74 */         i = n - 1;
/*  75 */         n = -1;
/*  76 */         incr = -1;
/*     */       } 
/*  78 */       for (; i != n; i += incr) {
/*  79 */         float width, height; Actor child = (Actor)children.get(i);
/*     */ 
/*     */         
/*  82 */         if (child instanceof Layout) {
/*  83 */           Layout layout = (Layout)child;
/*  84 */           width = layout.getPrefWidth();
/*  85 */           height = layout.getPrefHeight();
/*  86 */           if (height > groupHeight) height = Math.max(groupHeight, layout.getMinHeight()); 
/*     */         } else {
/*  88 */           width = child.getWidth();
/*  89 */           height = child.getHeight();
/*     */         } 
/*     */         
/*  92 */         float incrY = height + ((y > 0.0F) ? space : 0.0F);
/*  93 */         if (y + incrY > groupHeight && y > 0.0F) {
/*  94 */           columnSizes.add(y);
/*  95 */           columnSizes.add(columnWidth);
/*  96 */           this.prefHeight = Math.max(this.prefHeight, y + pad);
/*  97 */           if (x > 0.0F) x += wrapSpace; 
/*  98 */           x += columnWidth;
/*  99 */           columnWidth = 0.0F;
/* 100 */           y = 0.0F;
/* 101 */           incrY = height;
/*     */         } 
/* 103 */         y += incrY;
/* 104 */         columnWidth = Math.max(columnWidth, width);
/*     */       } 
/* 106 */       columnSizes.add(y);
/* 107 */       columnSizes.add(columnWidth);
/* 108 */       this.prefHeight = Math.max(this.prefHeight, y + pad);
/* 109 */       if (x > 0.0F) x += wrapSpace; 
/* 110 */       this.prefWidth = Math.max(this.prefWidth, x + columnWidth);
/*     */     } else {
/* 112 */       this.prefHeight = this.padTop + this.padBottom + this.space * (n - 1);
/* 113 */       for (int i = 0; i < n; i++) {
/* 114 */         Actor child = (Actor)children.get(i);
/* 115 */         if (child instanceof Layout) {
/* 116 */           Layout layout = (Layout)child;
/* 117 */           this.prefWidth = Math.max(this.prefWidth, layout.getPrefWidth());
/* 118 */           this.prefHeight += layout.getPrefHeight();
/*     */         } else {
/* 120 */           this.prefWidth = Math.max(this.prefWidth, child.getWidth());
/* 121 */           this.prefHeight += child.getHeight();
/*     */         } 
/*     */       } 
/*     */     } 
/* 125 */     this.prefWidth += this.padLeft + this.padRight;
/* 126 */     if (this.round) {
/* 127 */       this.prefWidth = Math.round(this.prefWidth);
/* 128 */       this.prefHeight = Math.round(this.prefHeight);
/*     */     } 
/*     */   }
/*     */   public void layout() {
/*     */     float startX;
/* 133 */     if (this.sizeInvalid) computeSize();
/*     */     
/* 135 */     if (this.wrap) {
/* 136 */       layoutWrapped();
/*     */       
/*     */       return;
/*     */     } 
/* 140 */     boolean round = this.round;
/* 141 */     int align = this.align;
/* 142 */     float space = this.space, padLeft = this.padLeft, fill = this.fill;
/* 143 */     float columnWidth = (this.expand ? getWidth() : this.prefWidth) - padLeft - this.padRight, y = this.prefHeight - this.padTop + space;
/*     */     
/* 145 */     if ((align & 0x2) != 0) {
/* 146 */       y += getHeight() - this.prefHeight;
/* 147 */     } else if ((align & 0x4) == 0) {
/* 148 */       y += (getHeight() - this.prefHeight) / 2.0F;
/*     */     } 
/*     */     
/* 151 */     if ((align & 0x8) != 0) {
/* 152 */       startX = padLeft;
/* 153 */     } else if ((align & 0x10) != 0) {
/* 154 */       startX = getWidth() - this.padRight - columnWidth;
/*     */     } else {
/* 156 */       startX = padLeft + (getWidth() - padLeft - this.padRight - columnWidth) / 2.0F;
/*     */     } 
/* 158 */     align = this.columnAlign;
/*     */     
/* 160 */     SnapshotArray<Actor> children = getChildren();
/* 161 */     int i = 0, n = children.size, incr = 1;
/* 162 */     if (this.reverse) {
/* 163 */       i = n - 1;
/* 164 */       n = -1;
/* 165 */       incr = -1;
/*     */     } 
/* 167 */     for (int r = 0; i != n; i += incr) {
/* 168 */       float f1, height; Actor child = (Actor)children.get(i);
/*     */ 
/*     */       
/* 171 */       Layout layout = null;
/* 172 */       if (child instanceof Layout) {
/* 173 */         layout = (Layout)child;
/* 174 */         f1 = layout.getPrefWidth();
/* 175 */         height = layout.getPrefHeight();
/*     */       } else {
/* 177 */         f1 = child.getWidth();
/* 178 */         height = child.getHeight();
/*     */       } 
/*     */       
/* 181 */       if (fill > 0.0F) f1 = columnWidth * fill;
/*     */       
/* 183 */       if (layout != null) {
/* 184 */         f1 = Math.max(f1, layout.getMinWidth());
/* 185 */         float maxWidth = layout.getMaxWidth();
/* 186 */         if (maxWidth > 0.0F && f1 > maxWidth) f1 = maxWidth;
/*     */       
/*     */       } 
/* 189 */       float x = startX;
/* 190 */       if ((align & 0x10) != 0) {
/* 191 */         x += columnWidth - f1;
/* 192 */       } else if ((align & 0x8) == 0) {
/* 193 */         x += (columnWidth - f1) / 2.0F;
/*     */       } 
/* 195 */       y -= height + space;
/* 196 */       if (round) {
/* 197 */         child.setBounds(Math.round(x), Math.round(y), Math.round(f1), Math.round(height));
/*     */       } else {
/* 199 */         child.setBounds(x, y, f1, height);
/*     */       } 
/* 201 */       if (layout != null) layout.validate(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void layoutWrapped() {
/* 206 */     float prefWidth = getPrefWidth();
/* 207 */     if (prefWidth != this.lastPrefWidth) {
/* 208 */       this.lastPrefWidth = prefWidth;
/* 209 */       invalidateHierarchy();
/*     */     } 
/*     */     
/* 212 */     int align = this.align;
/* 213 */     boolean round = this.round;
/* 214 */     float space = this.space, padLeft = this.padLeft, fill = this.fill, wrapSpace = this.wrapSpace;
/* 215 */     float maxHeight = this.prefHeight - this.padTop - this.padBottom;
/* 216 */     float columnX = padLeft, groupHeight = getHeight();
/* 217 */     float yStart = this.prefHeight - this.padTop + space, y = 0.0F, columnWidth = 0.0F;
/*     */     
/* 219 */     if ((align & 0x10) != 0) {
/* 220 */       columnX += getWidth() - prefWidth;
/* 221 */     } else if ((align & 0x8) == 0) {
/* 222 */       columnX += (getWidth() - prefWidth) / 2.0F;
/*     */     } 
/* 224 */     if ((align & 0x2) != 0) {
/* 225 */       yStart += groupHeight - this.prefHeight;
/* 226 */     } else if ((align & 0x4) == 0) {
/* 227 */       yStart += (groupHeight - this.prefHeight) / 2.0F;
/*     */     } 
/* 229 */     groupHeight -= this.padTop;
/* 230 */     align = this.columnAlign;
/*     */     
/* 232 */     FloatArray columnSizes = this.columnSizes;
/* 233 */     SnapshotArray<Actor> children = getChildren();
/* 234 */     int i = 0, n = children.size, incr = 1;
/* 235 */     if (this.reverse) {
/* 236 */       i = n - 1;
/* 237 */       n = -1;
/* 238 */       incr = -1;
/*     */     } 
/* 240 */     for (int r = 0; i != n; i += incr) {
/* 241 */       float f1, height; Actor child = (Actor)children.get(i);
/*     */ 
/*     */       
/* 244 */       Layout layout = null;
/* 245 */       if (child instanceof Layout) {
/* 246 */         layout = (Layout)child;
/* 247 */         f1 = layout.getPrefWidth();
/* 248 */         height = layout.getPrefHeight();
/* 249 */         if (height > groupHeight) height = Math.max(groupHeight, layout.getMinHeight()); 
/*     */       } else {
/* 251 */         f1 = child.getWidth();
/* 252 */         height = child.getHeight();
/*     */       } 
/*     */       
/* 255 */       if (y - height - space < this.padBottom || r == 0) {
/* 256 */         r = Math.min(r, columnSizes.size - 2);
/* 257 */         y = yStart;
/* 258 */         if ((align & 0x4) != 0) {
/* 259 */           y -= maxHeight - columnSizes.get(r);
/* 260 */         } else if ((align & 0x2) == 0) {
/* 261 */           y -= (maxHeight - columnSizes.get(r)) / 2.0F;
/* 262 */         }  if (r > 0) {
/* 263 */           columnX += wrapSpace;
/* 264 */           columnX += columnWidth;
/*     */         } 
/* 266 */         columnWidth = columnSizes.get(r + 1);
/* 267 */         r += 2;
/*     */       } 
/*     */       
/* 270 */       if (fill > 0.0F) f1 = columnWidth * fill;
/*     */       
/* 272 */       if (layout != null) {
/* 273 */         f1 = Math.max(f1, layout.getMinWidth());
/* 274 */         float maxWidth = layout.getMaxWidth();
/* 275 */         if (maxWidth > 0.0F && f1 > maxWidth) f1 = maxWidth;
/*     */       
/*     */       } 
/* 278 */       float x = columnX;
/* 279 */       if ((align & 0x10) != 0) {
/* 280 */         x += columnWidth - f1;
/* 281 */       } else if ((align & 0x8) == 0) {
/* 282 */         x += (columnWidth - f1) / 2.0F;
/*     */       } 
/* 284 */       y -= height + space;
/* 285 */       if (round) {
/* 286 */         child.setBounds(Math.round(x), Math.round(y), Math.round(f1), Math.round(height));
/*     */       } else {
/* 288 */         child.setBounds(x, y, f1, height);
/*     */       } 
/* 290 */       if (layout != null) layout.validate(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 295 */     if (this.sizeInvalid) computeSize(); 
/* 296 */     return this.prefWidth;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 300 */     if (this.wrap) return 0.0F; 
/* 301 */     if (this.sizeInvalid) computeSize(); 
/* 302 */     return this.prefHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRound(boolean round) {
/* 307 */     this.round = round;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup reverse() {
/* 312 */     this.reverse = true;
/* 313 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup reverse(boolean reverse) {
/* 318 */     this.reverse = reverse;
/* 319 */     return this;
/*     */   }
/*     */   
/*     */   public boolean getReverse() {
/* 323 */     return this.reverse;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup space(float space) {
/* 328 */     this.space = space;
/* 329 */     return this;
/*     */   }
/*     */   
/*     */   public float getSpace() {
/* 333 */     return this.space;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup wrapSpace(float wrapSpace) {
/* 338 */     this.wrapSpace = wrapSpace;
/* 339 */     return this;
/*     */   }
/*     */   
/*     */   public float getWrapSpace() {
/* 343 */     return this.wrapSpace;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup pad(float pad) {
/* 348 */     this.padTop = pad;
/* 349 */     this.padLeft = pad;
/* 350 */     this.padBottom = pad;
/* 351 */     this.padRight = pad;
/* 352 */     return this;
/*     */   }
/*     */   
/*     */   public VerticalGroup pad(float top, float left, float bottom, float right) {
/* 356 */     this.padTop = top;
/* 357 */     this.padLeft = left;
/* 358 */     this.padBottom = bottom;
/* 359 */     this.padRight = right;
/* 360 */     return this;
/*     */   }
/*     */   
/*     */   public VerticalGroup padTop(float padTop) {
/* 364 */     this.padTop = padTop;
/* 365 */     return this;
/*     */   }
/*     */   
/*     */   public VerticalGroup padLeft(float padLeft) {
/* 369 */     this.padLeft = padLeft;
/* 370 */     return this;
/*     */   }
/*     */   
/*     */   public VerticalGroup padBottom(float padBottom) {
/* 374 */     this.padBottom = padBottom;
/* 375 */     return this;
/*     */   }
/*     */   
/*     */   public VerticalGroup padRight(float padRight) {
/* 379 */     this.padRight = padRight;
/* 380 */     return this;
/*     */   }
/*     */   
/*     */   public float getPadTop() {
/* 384 */     return this.padTop;
/*     */   }
/*     */   
/*     */   public float getPadLeft() {
/* 388 */     return this.padLeft;
/*     */   }
/*     */   
/*     */   public float getPadBottom() {
/* 392 */     return this.padBottom;
/*     */   }
/*     */   
/*     */   public float getPadRight() {
/* 396 */     return this.padRight;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public VerticalGroup align(int align) {
/* 402 */     this.align = align;
/* 403 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup center() {
/* 408 */     this.align = 1;
/* 409 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup top() {
/* 414 */     this.align |= 0x2;
/* 415 */     this.align &= 0xFFFFFFFB;
/* 416 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup left() {
/* 421 */     this.align |= 0x8;
/* 422 */     this.align &= 0xFFFFFFEF;
/* 423 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup bottom() {
/* 428 */     this.align |= 0x4;
/* 429 */     this.align &= 0xFFFFFFFD;
/* 430 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup right() {
/* 435 */     this.align |= 0x10;
/* 436 */     this.align &= 0xFFFFFFF7;
/* 437 */     return this;
/*     */   }
/*     */   
/*     */   public int getAlign() {
/* 441 */     return this.align;
/*     */   }
/*     */   
/*     */   public VerticalGroup fill() {
/* 445 */     this.fill = 1.0F;
/* 446 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup fill(float fill) {
/* 451 */     this.fill = fill;
/* 452 */     return this;
/*     */   }
/*     */   
/*     */   public float getFill() {
/* 456 */     return this.fill;
/*     */   }
/*     */   
/*     */   public VerticalGroup expand() {
/* 460 */     this.expand = true;
/* 461 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup expand(boolean expand) {
/* 466 */     this.expand = expand;
/* 467 */     return this;
/*     */   }
/*     */   
/*     */   public boolean getExpand() {
/* 471 */     return this.expand;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup grow() {
/* 476 */     this.expand = true;
/* 477 */     this.fill = 1.0F;
/* 478 */     return this;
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
/*     */   public VerticalGroup wrap() {
/* 492 */     this.wrap = true;
/* 493 */     return this;
/*     */   }
/*     */   
/*     */   public VerticalGroup wrap(boolean wrap) {
/* 497 */     this.wrap = wrap;
/* 498 */     return this;
/*     */   }
/*     */   
/*     */   public boolean getWrap() {
/* 502 */     return this.wrap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VerticalGroup columnAlign(int columnAlign) {
/* 509 */     this.columnAlign = columnAlign;
/* 510 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup columnCenter() {
/* 515 */     this.columnAlign = 1;
/* 516 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public VerticalGroup columnTop() {
/* 522 */     this.columnAlign |= 0x2;
/* 523 */     this.columnAlign &= 0xFFFFFFFB;
/* 524 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup columnLeft() {
/* 529 */     this.columnAlign |= 0x8;
/* 530 */     this.columnAlign &= 0xFFFFFFEF;
/* 531 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public VerticalGroup columnBottom() {
/* 537 */     this.columnAlign |= 0x4;
/* 538 */     this.columnAlign &= 0xFFFFFFFD;
/* 539 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalGroup columnRight() {
/* 544 */     this.columnAlign |= 0x10;
/* 545 */     this.columnAlign &= 0xFFFFFFF7;
/* 546 */     return this;
/*     */   }
/*     */   
/*     */   protected void drawDebugBounds(ShapeRenderer shapes) {
/* 550 */     super.drawDebugBounds(shapes);
/* 551 */     if (!getDebug())
/* 552 */       return;  shapes.set(ShapeRenderer.ShapeType.Line);
/* 553 */     if (getStage() != null) shapes.setColor(getStage().getDebugColor()); 
/* 554 */     shapes.rect(getX() + this.padLeft, getY() + this.padBottom, getOriginX(), getOriginY(), getWidth() - this.padLeft - this.padRight, 
/* 555 */         getHeight() - this.padBottom - this.padTop, getScaleX(), getScaleY(), getRotation());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\VerticalGroup.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */