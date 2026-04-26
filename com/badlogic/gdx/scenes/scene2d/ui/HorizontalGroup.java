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
/*     */ public class HorizontalGroup
/*     */   extends WidgetGroup
/*     */ {
/*     */   private float prefWidth;
/*     */   private float prefHeight;
/*     */   private float lastPrefHeight;
/*     */   private boolean sizeInvalid = true;
/*     */   private FloatArray rowSizes;
/*  45 */   private int align = 8; private int rowAlign; private boolean reverse; private boolean round = true; private boolean wrap;
/*     */   private boolean wrapReverse;
/*     */   private boolean expand;
/*     */   
/*     */   public HorizontalGroup() {
/*  50 */     setTouchable(Touchable.childrenOnly);
/*     */   }
/*     */   private float space; private float wrapSpace; private float fill; private float padTop; private float padLeft; private float padBottom; private float padRight;
/*     */   public void invalidate() {
/*  54 */     super.invalidate();
/*  55 */     this.sizeInvalid = true;
/*     */   }
/*     */   
/*     */   private void computeSize() {
/*  59 */     this.sizeInvalid = false;
/*  60 */     SnapshotArray<Actor> children = getChildren();
/*  61 */     int n = children.size;
/*  62 */     this.prefHeight = 0.0F;
/*  63 */     if (this.wrap) {
/*  64 */       this.prefWidth = 0.0F;
/*  65 */       if (this.rowSizes == null) {
/*  66 */         this.rowSizes = new FloatArray();
/*     */       } else {
/*  68 */         this.rowSizes.clear();
/*  69 */       }  FloatArray rowSizes = this.rowSizes;
/*  70 */       float space = this.space, wrapSpace = this.wrapSpace;
/*  71 */       float pad = this.padLeft + this.padRight, groupWidth = getWidth() - pad, x = 0.0F, y = 0.0F, rowHeight = 0.0F;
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
/*  85 */           if (width > groupWidth) width = Math.max(groupWidth, layout.getMinWidth()); 
/*  86 */           height = layout.getPrefHeight();
/*     */         } else {
/*  88 */           width = child.getWidth();
/*  89 */           height = child.getHeight();
/*     */         } 
/*     */         
/*  92 */         float incrX = width + ((x > 0.0F) ? space : 0.0F);
/*  93 */         if (x + incrX > groupWidth && x > 0.0F) {
/*  94 */           rowSizes.add(x);
/*  95 */           rowSizes.add(rowHeight);
/*  96 */           this.prefWidth = Math.max(this.prefWidth, x + pad);
/*  97 */           if (y > 0.0F) y += wrapSpace; 
/*  98 */           y += rowHeight;
/*  99 */           rowHeight = 0.0F;
/* 100 */           x = 0.0F;
/* 101 */           incrX = width;
/*     */         } 
/* 103 */         x += incrX;
/* 104 */         rowHeight = Math.max(rowHeight, height);
/*     */       } 
/* 106 */       rowSizes.add(x);
/* 107 */       rowSizes.add(rowHeight);
/* 108 */       this.prefWidth = Math.max(this.prefWidth, x + pad);
/* 109 */       if (y > 0.0F) y += wrapSpace; 
/* 110 */       this.prefHeight = Math.max(this.prefHeight, y + rowHeight);
/*     */     } else {
/* 112 */       this.prefWidth = this.padLeft + this.padRight + this.space * (n - 1);
/* 113 */       for (int i = 0; i < n; i++) {
/* 114 */         Actor child = (Actor)children.get(i);
/* 115 */         if (child instanceof Layout) {
/* 116 */           Layout layout = (Layout)child;
/* 117 */           this.prefWidth += layout.getPrefWidth();
/* 118 */           this.prefHeight = Math.max(this.prefHeight, layout.getPrefHeight());
/*     */         } else {
/* 120 */           this.prefWidth += child.getWidth();
/* 121 */           this.prefHeight = Math.max(this.prefHeight, child.getHeight());
/*     */         } 
/*     */       } 
/*     */     } 
/* 125 */     this.prefHeight += this.padTop + this.padBottom;
/* 126 */     if (this.round) {
/* 127 */       this.prefWidth = Math.round(this.prefWidth);
/* 128 */       this.prefHeight = Math.round(this.prefHeight);
/*     */     } 
/*     */   }
/*     */   public void layout() {
/*     */     float startY;
/* 133 */     if (this.sizeInvalid) computeSize();
/*     */     
/* 135 */     if (this.wrap) {
/* 136 */       layoutWrapped();
/*     */       
/*     */       return;
/*     */     } 
/* 140 */     boolean round = this.round;
/* 141 */     int align = this.align;
/* 142 */     float space = this.space, padBottom = this.padBottom, fill = this.fill;
/* 143 */     float rowHeight = (this.expand ? getHeight() : this.prefHeight) - this.padTop - padBottom, x = this.padLeft;
/*     */     
/* 145 */     if ((align & 0x10) != 0) {
/* 146 */       x += getWidth() - this.prefWidth;
/* 147 */     } else if ((align & 0x8) == 0) {
/* 148 */       x += (getWidth() - this.prefWidth) / 2.0F;
/*     */     } 
/*     */     
/* 151 */     if ((align & 0x4) != 0) {
/* 152 */       startY = padBottom;
/* 153 */     } else if ((align & 0x2) != 0) {
/* 154 */       startY = getHeight() - this.padTop - rowHeight;
/*     */     } else {
/* 156 */       startY = padBottom + (getHeight() - padBottom - this.padTop - rowHeight) / 2.0F;
/*     */     } 
/* 158 */     align = this.rowAlign;
/*     */     
/* 160 */     SnapshotArray<Actor> children = getChildren();
/* 161 */     int i = 0, n = children.size, incr = 1;
/* 162 */     if (this.reverse) {
/* 163 */       i = n - 1;
/* 164 */       n = -1;
/* 165 */       incr = -1;
/*     */     } 
/* 167 */     for (int r = 0; i != n; i += incr) {
/* 168 */       float width, f1; Actor child = (Actor)children.get(i);
/*     */ 
/*     */       
/* 171 */       Layout layout = null;
/* 172 */       if (child instanceof Layout) {
/* 173 */         layout = (Layout)child;
/* 174 */         width = layout.getPrefWidth();
/* 175 */         f1 = layout.getPrefHeight();
/*     */       } else {
/* 177 */         width = child.getWidth();
/* 178 */         f1 = child.getHeight();
/*     */       } 
/*     */       
/* 181 */       if (fill > 0.0F) f1 = rowHeight * fill;
/*     */       
/* 183 */       if (layout != null) {
/* 184 */         f1 = Math.max(f1, layout.getMinHeight());
/* 185 */         float maxHeight = layout.getMaxHeight();
/* 186 */         if (maxHeight > 0.0F && f1 > maxHeight) f1 = maxHeight;
/*     */       
/*     */       } 
/* 189 */       float y = startY;
/* 190 */       if ((align & 0x2) != 0) {
/* 191 */         y += rowHeight - f1;
/* 192 */       } else if ((align & 0x4) == 0) {
/* 193 */         y += (rowHeight - f1) / 2.0F;
/*     */       } 
/* 195 */       if (round) {
/* 196 */         child.setBounds(Math.round(x), Math.round(y), Math.round(width), Math.round(f1));
/*     */       } else {
/* 198 */         child.setBounds(x, y, width, f1);
/* 199 */       }  x += width + space;
/*     */       
/* 201 */       if (layout != null) layout.validate(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void layoutWrapped() {
/* 206 */     float prefHeight = getPrefHeight();
/* 207 */     if (prefHeight != this.lastPrefHeight) {
/* 208 */       this.lastPrefHeight = prefHeight;
/* 209 */       invalidateHierarchy();
/*     */     } 
/*     */     
/* 212 */     int align = this.align;
/* 213 */     boolean round = this.round;
/* 214 */     float space = this.space, fill = this.fill, wrapSpace = this.wrapSpace;
/* 215 */     float maxWidth = this.prefWidth - this.padLeft - this.padRight;
/* 216 */     float rowY = prefHeight - this.padTop, groupWidth = getWidth(), xStart = this.padLeft, x = 0.0F, rowHeight = 0.0F, rowDir = -1.0F;
/*     */     
/* 218 */     if ((align & 0x2) != 0) {
/* 219 */       rowY += getHeight() - prefHeight;
/* 220 */     } else if ((align & 0x4) == 0) {
/* 221 */       rowY += (getHeight() - prefHeight) / 2.0F;
/* 222 */     }  if (this.wrapReverse) {
/* 223 */       rowY -= prefHeight + this.rowSizes.get(1);
/* 224 */       rowDir = 1.0F;
/*     */     } 
/*     */     
/* 227 */     if ((align & 0x10) != 0) {
/* 228 */       xStart += groupWidth - this.prefWidth;
/* 229 */     } else if ((align & 0x8) == 0) {
/* 230 */       xStart += (groupWidth - this.prefWidth) / 2.0F;
/*     */     } 
/* 232 */     groupWidth -= this.padRight;
/* 233 */     align = this.rowAlign;
/*     */     
/* 235 */     FloatArray rowSizes = this.rowSizes;
/* 236 */     SnapshotArray<Actor> children = getChildren();
/* 237 */     int i = 0, n = children.size, incr = 1;
/* 238 */     if (this.reverse) {
/* 239 */       i = n - 1;
/* 240 */       n = -1;
/* 241 */       incr = -1;
/*     */     } 
/* 243 */     for (int r = 0; i != n; i += incr) {
/* 244 */       float width, f1; Actor child = (Actor)children.get(i);
/*     */ 
/*     */       
/* 247 */       Layout layout = null;
/* 248 */       if (child instanceof Layout) {
/* 249 */         layout = (Layout)child;
/* 250 */         width = layout.getPrefWidth();
/* 251 */         if (width > groupWidth) width = Math.max(groupWidth, layout.getMinWidth()); 
/* 252 */         f1 = layout.getPrefHeight();
/*     */       } else {
/* 254 */         width = child.getWidth();
/* 255 */         f1 = child.getHeight();
/*     */       } 
/*     */       
/* 258 */       if (x + width > groupWidth || r == 0) {
/* 259 */         r = Math.min(r, rowSizes.size - 2);
/* 260 */         x = xStart;
/* 261 */         if ((align & 0x10) != 0) {
/* 262 */           x += maxWidth - rowSizes.get(r);
/* 263 */         } else if ((align & 0x8) == 0) {
/* 264 */           x += (maxWidth - rowSizes.get(r)) / 2.0F;
/* 265 */         }  rowHeight = rowSizes.get(r + 1);
/* 266 */         if (r > 0) rowY += wrapSpace * rowDir; 
/* 267 */         rowY += rowHeight * rowDir;
/* 268 */         r += 2;
/*     */       } 
/*     */       
/* 271 */       if (fill > 0.0F) f1 = rowHeight * fill;
/*     */       
/* 273 */       if (layout != null) {
/* 274 */         f1 = Math.max(f1, layout.getMinHeight());
/* 275 */         float maxHeight = layout.getMaxHeight();
/* 276 */         if (maxHeight > 0.0F && f1 > maxHeight) f1 = maxHeight;
/*     */       
/*     */       } 
/* 279 */       float y = rowY;
/* 280 */       if ((align & 0x2) != 0) {
/* 281 */         y += rowHeight - f1;
/* 282 */       } else if ((align & 0x4) == 0) {
/* 283 */         y += (rowHeight - f1) / 2.0F;
/*     */       } 
/* 285 */       if (round) {
/* 286 */         child.setBounds(Math.round(x), Math.round(y), Math.round(width), Math.round(f1));
/*     */       } else {
/* 288 */         child.setBounds(x, y, width, f1);
/* 289 */       }  x += width + space;
/*     */       
/* 291 */       if (layout != null) layout.validate(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 296 */     if (this.wrap) return 0.0F; 
/* 297 */     if (this.sizeInvalid) computeSize(); 
/* 298 */     return this.prefWidth;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 302 */     if (this.sizeInvalid) computeSize(); 
/* 303 */     return this.prefHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRound(boolean round) {
/* 308 */     this.round = round;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup reverse() {
/* 313 */     this.reverse = true;
/* 314 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup reverse(boolean reverse) {
/* 319 */     this.reverse = reverse;
/* 320 */     return this;
/*     */   }
/*     */   
/*     */   public boolean getReverse() {
/* 324 */     return this.reverse;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup wrapReverse() {
/* 329 */     this.wrapReverse = true;
/* 330 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup wrapReverse(boolean wrapReverse) {
/* 335 */     this.wrapReverse = wrapReverse;
/* 336 */     return this;
/*     */   }
/*     */   
/*     */   public boolean getWrapReverse() {
/* 340 */     return this.wrapReverse;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup space(float space) {
/* 345 */     this.space = space;
/* 346 */     return this;
/*     */   }
/*     */   
/*     */   public float getSpace() {
/* 350 */     return this.space;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup wrapSpace(float wrapSpace) {
/* 355 */     this.wrapSpace = wrapSpace;
/* 356 */     return this;
/*     */   }
/*     */   
/*     */   public float getWrapSpace() {
/* 360 */     return this.wrapSpace;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup pad(float pad) {
/* 365 */     this.padTop = pad;
/* 366 */     this.padLeft = pad;
/* 367 */     this.padBottom = pad;
/* 368 */     this.padRight = pad;
/* 369 */     return this;
/*     */   }
/*     */   
/*     */   public HorizontalGroup pad(float top, float left, float bottom, float right) {
/* 373 */     this.padTop = top;
/* 374 */     this.padLeft = left;
/* 375 */     this.padBottom = bottom;
/* 376 */     this.padRight = right;
/* 377 */     return this;
/*     */   }
/*     */   
/*     */   public HorizontalGroup padTop(float padTop) {
/* 381 */     this.padTop = padTop;
/* 382 */     return this;
/*     */   }
/*     */   
/*     */   public HorizontalGroup padLeft(float padLeft) {
/* 386 */     this.padLeft = padLeft;
/* 387 */     return this;
/*     */   }
/*     */   
/*     */   public HorizontalGroup padBottom(float padBottom) {
/* 391 */     this.padBottom = padBottom;
/* 392 */     return this;
/*     */   }
/*     */   
/*     */   public HorizontalGroup padRight(float padRight) {
/* 396 */     this.padRight = padRight;
/* 397 */     return this;
/*     */   }
/*     */   
/*     */   public float getPadTop() {
/* 401 */     return this.padTop;
/*     */   }
/*     */   
/*     */   public float getPadLeft() {
/* 405 */     return this.padLeft;
/*     */   }
/*     */   
/*     */   public float getPadBottom() {
/* 409 */     return this.padBottom;
/*     */   }
/*     */   
/*     */   public float getPadRight() {
/* 413 */     return this.padRight;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public HorizontalGroup align(int align) {
/* 419 */     this.align = align;
/* 420 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup center() {
/* 425 */     this.align = 1;
/* 426 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup top() {
/* 431 */     this.align |= 0x2;
/* 432 */     this.align &= 0xFFFFFFFB;
/* 433 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup left() {
/* 438 */     this.align |= 0x8;
/* 439 */     this.align &= 0xFFFFFFEF;
/* 440 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup bottom() {
/* 445 */     this.align |= 0x4;
/* 446 */     this.align &= 0xFFFFFFFD;
/* 447 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup right() {
/* 452 */     this.align |= 0x10;
/* 453 */     this.align &= 0xFFFFFFF7;
/* 454 */     return this;
/*     */   }
/*     */   
/*     */   public int getAlign() {
/* 458 */     return this.align;
/*     */   }
/*     */   
/*     */   public HorizontalGroup fill() {
/* 462 */     this.fill = 1.0F;
/* 463 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup fill(float fill) {
/* 468 */     this.fill = fill;
/* 469 */     return this;
/*     */   }
/*     */   
/*     */   public float getFill() {
/* 473 */     return this.fill;
/*     */   }
/*     */   
/*     */   public HorizontalGroup expand() {
/* 477 */     this.expand = true;
/* 478 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup expand(boolean expand) {
/* 483 */     this.expand = expand;
/* 484 */     return this;
/*     */   }
/*     */   
/*     */   public boolean getExpand() {
/* 488 */     return this.expand;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup grow() {
/* 493 */     this.expand = true;
/* 494 */     this.fill = 1.0F;
/* 495 */     return this;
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
/*     */   public HorizontalGroup wrap() {
/* 509 */     this.wrap = true;
/* 510 */     return this;
/*     */   }
/*     */   
/*     */   public HorizontalGroup wrap(boolean wrap) {
/* 514 */     this.wrap = wrap;
/* 515 */     return this;
/*     */   }
/*     */   
/*     */   public boolean getWrap() {
/* 519 */     return this.wrap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HorizontalGroup rowAlign(int rowAlign) {
/* 526 */     this.rowAlign = rowAlign;
/* 527 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup rowCenter() {
/* 532 */     this.rowAlign = 1;
/* 533 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup rowTop() {
/* 538 */     this.rowAlign |= 0x2;
/* 539 */     this.rowAlign &= 0xFFFFFFFB;
/* 540 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public HorizontalGroup rowLeft() {
/* 546 */     this.rowAlign |= 0x8;
/* 547 */     this.rowAlign &= 0xFFFFFFEF;
/* 548 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public HorizontalGroup rowBottom() {
/* 553 */     this.rowAlign |= 0x4;
/* 554 */     this.rowAlign &= 0xFFFFFFFD;
/* 555 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public HorizontalGroup rowRight() {
/* 561 */     this.rowAlign |= 0x10;
/* 562 */     this.rowAlign &= 0xFFFFFFF7;
/* 563 */     return this;
/*     */   }
/*     */   
/*     */   protected void drawDebugBounds(ShapeRenderer shapes) {
/* 567 */     super.drawDebugBounds(shapes);
/* 568 */     if (!getDebug())
/* 569 */       return;  shapes.set(ShapeRenderer.ShapeType.Line);
/* 570 */     if (getStage() != null) shapes.setColor(getStage().getDebugColor()); 
/* 571 */     shapes.rect(getX() + this.padLeft, getY() + this.padBottom, getOriginX(), getOriginY(), getWidth() - this.padLeft - this.padRight, 
/* 572 */         getHeight() - this.padBottom - this.padTop, getScaleX(), getScaleY(), getRotation());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\HorizontalGroup.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */