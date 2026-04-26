/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.utils.NumberUtils;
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
/*     */ public class Sprite
/*     */   extends TextureRegion
/*     */ {
/*     */   static final int VERTEX_SIZE = 5;
/*     */   static final int SPRITE_SIZE = 20;
/*  39 */   final float[] vertices = new float[20]; private float x; private float y; float width; float height;
/*  40 */   private final Color color = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   
/*     */   private float originX;
/*     */   private float originY;
/*     */   private float rotation;
/*  45 */   private float scaleX = 1.0F; private float scaleY = 1.0F;
/*     */   
/*     */   private boolean dirty = true;
/*     */   private Rectangle bounds;
/*     */   
/*     */   public Sprite() {
/*  51 */     setColor(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public Sprite(Texture texture) {
/*  56 */     this(texture, 0, 0, texture.getWidth(), texture.getHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Sprite(Texture texture, int srcWidth, int srcHeight) {
/*  64 */     this(texture, 0, 0, srcWidth, srcHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Sprite(Texture texture, int srcX, int srcY, int srcWidth, int srcHeight) {
/*  71 */     if (texture == null) throw new IllegalArgumentException("texture cannot be null."); 
/*  72 */     this.texture = texture;
/*  73 */     setRegion(srcX, srcY, srcWidth, srcHeight);
/*  74 */     setColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  75 */     setSize(Math.abs(srcWidth), Math.abs(srcHeight));
/*  76 */     setOrigin(this.width / 2.0F, this.height / 2.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Sprite(TextureRegion region) {
/*  83 */     setRegion(region);
/*  84 */     setColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  85 */     setSize(region.getRegionWidth(), region.getRegionHeight());
/*  86 */     setOrigin(this.width / 2.0F, this.height / 2.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Sprite(TextureRegion region, int srcX, int srcY, int srcWidth, int srcHeight) {
/*  94 */     setRegion(region, srcX, srcY, srcWidth, srcHeight);
/*  95 */     setColor(1.0F, 1.0F, 1.0F, 1.0F);
/*  96 */     setSize(Math.abs(srcWidth), Math.abs(srcHeight));
/*  97 */     setOrigin(this.width / 2.0F, this.height / 2.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public Sprite(Sprite sprite) {
/* 102 */     set(sprite);
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Sprite sprite) {
/* 107 */     if (sprite == null) throw new IllegalArgumentException("sprite cannot be null."); 
/* 108 */     System.arraycopy(sprite.vertices, 0, this.vertices, 0, 20);
/* 109 */     this.texture = sprite.texture;
/* 110 */     this.u = sprite.u;
/* 111 */     this.v = sprite.v;
/* 112 */     this.u2 = sprite.u2;
/* 113 */     this.v2 = sprite.v2;
/* 114 */     this.x = sprite.x;
/* 115 */     this.y = sprite.y;
/* 116 */     this.width = sprite.width;
/* 117 */     this.height = sprite.height;
/* 118 */     this.regionWidth = sprite.regionWidth;
/* 119 */     this.regionHeight = sprite.regionHeight;
/* 120 */     this.originX = sprite.originX;
/* 121 */     this.originY = sprite.originY;
/* 122 */     this.rotation = sprite.rotation;
/* 123 */     this.scaleX = sprite.scaleX;
/* 124 */     this.scaleY = sprite.scaleY;
/* 125 */     this.color.set(sprite.color);
/* 126 */     this.dirty = sprite.dirty;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBounds(float x, float y, float width, float height) {
/* 132 */     this.x = x;
/* 133 */     this.y = y;
/* 134 */     this.width = width;
/* 135 */     this.height = height;
/*     */     
/* 137 */     if (this.dirty)
/* 138 */       return;  if (this.rotation != 0.0F || this.scaleX != 1.0F || this.scaleY != 1.0F) {
/* 139 */       this.dirty = true;
/*     */       
/*     */       return;
/*     */     } 
/* 143 */     float x2 = x + width;
/* 144 */     float y2 = y + height;
/* 145 */     float[] vertices = this.vertices;
/* 146 */     vertices[0] = x;
/* 147 */     vertices[1] = y;
/*     */     
/* 149 */     vertices[5] = x;
/* 150 */     vertices[6] = y2;
/*     */     
/* 152 */     vertices[10] = x2;
/* 153 */     vertices[11] = y2;
/*     */     
/* 155 */     vertices[15] = x2;
/* 156 */     vertices[16] = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSize(float width, float height) {
/* 163 */     this.width = width;
/* 164 */     this.height = height;
/*     */     
/* 166 */     if (this.dirty)
/* 167 */       return;  if (this.rotation != 0.0F || this.scaleX != 1.0F || this.scaleY != 1.0F) {
/* 168 */       this.dirty = true;
/*     */       
/*     */       return;
/*     */     } 
/* 172 */     float x2 = this.x + width;
/* 173 */     float y2 = this.y + height;
/* 174 */     float[] vertices = this.vertices;
/* 175 */     vertices[0] = this.x;
/* 176 */     vertices[1] = this.y;
/*     */     
/* 178 */     vertices[5] = this.x;
/* 179 */     vertices[6] = y2;
/*     */     
/* 181 */     vertices[10] = x2;
/* 182 */     vertices[11] = y2;
/*     */     
/* 184 */     vertices[15] = x2;
/* 185 */     vertices[16] = this.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosition(float x, float y) {
/* 192 */     this.x = x;
/* 193 */     this.y = y;
/*     */     
/* 195 */     if (this.dirty)
/* 196 */       return;  if (this.rotation != 0.0F || this.scaleX != 1.0F || this.scaleY != 1.0F) {
/* 197 */       this.dirty = true;
/*     */       
/*     */       return;
/*     */     } 
/* 201 */     float x2 = x + this.width;
/* 202 */     float y2 = y + this.height;
/* 203 */     float[] vertices = this.vertices;
/* 204 */     vertices[0] = x;
/* 205 */     vertices[1] = y;
/*     */     
/* 207 */     vertices[5] = x;
/* 208 */     vertices[6] = y2;
/*     */     
/* 210 */     vertices[10] = x2;
/* 211 */     vertices[11] = y2;
/*     */     
/* 213 */     vertices[15] = x2;
/* 214 */     vertices[16] = y;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOriginBasedPosition(float x, float y) {
/* 219 */     setPosition(x - this.originX, y - this.originY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setX(float x) {
/* 226 */     this.x = x;
/*     */     
/* 228 */     if (this.dirty)
/* 229 */       return;  if (this.rotation != 0.0F || this.scaleX != 1.0F || this.scaleY != 1.0F) {
/* 230 */       this.dirty = true;
/*     */       
/*     */       return;
/*     */     } 
/* 234 */     float x2 = x + this.width;
/* 235 */     float[] vertices = this.vertices;
/* 236 */     vertices[0] = x;
/* 237 */     vertices[5] = x;
/* 238 */     vertices[10] = x2;
/* 239 */     vertices[15] = x2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setY(float y) {
/* 246 */     this.y = y;
/*     */     
/* 248 */     if (this.dirty)
/* 249 */       return;  if (this.rotation != 0.0F || this.scaleX != 1.0F || this.scaleY != 1.0F) {
/* 250 */       this.dirty = true;
/*     */       
/*     */       return;
/*     */     } 
/* 254 */     float y2 = y + this.height;
/* 255 */     float[] vertices = this.vertices;
/* 256 */     vertices[1] = y;
/* 257 */     vertices[6] = y2;
/* 258 */     vertices[11] = y2;
/* 259 */     vertices[16] = y;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCenterX(float x) {
/* 264 */     setX(x - this.width / 2.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCenterY(float y) {
/* 269 */     setY(y - this.height / 2.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCenter(float x, float y) {
/* 274 */     setPosition(x - this.width / 2.0F, y - this.height / 2.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void translateX(float xAmount) {
/* 280 */     this.x += xAmount;
/*     */     
/* 282 */     if (this.dirty)
/* 283 */       return;  if (this.rotation != 0.0F || this.scaleX != 1.0F || this.scaleY != 1.0F) {
/* 284 */       this.dirty = true;
/*     */       
/*     */       return;
/*     */     } 
/* 288 */     float[] vertices = this.vertices;
/* 289 */     vertices[0] = vertices[0] + xAmount;
/* 290 */     vertices[5] = vertices[5] + xAmount;
/* 291 */     vertices[10] = vertices[10] + xAmount;
/* 292 */     vertices[15] = vertices[15] + xAmount;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void translateY(float yAmount) {
/* 298 */     this.y += yAmount;
/*     */     
/* 300 */     if (this.dirty)
/* 301 */       return;  if (this.rotation != 0.0F || this.scaleX != 1.0F || this.scaleY != 1.0F) {
/* 302 */       this.dirty = true;
/*     */       
/*     */       return;
/*     */     } 
/* 306 */     float[] vertices = this.vertices;
/* 307 */     vertices[1] = vertices[1] + yAmount;
/* 308 */     vertices[6] = vertices[6] + yAmount;
/* 309 */     vertices[11] = vertices[11] + yAmount;
/* 310 */     vertices[16] = vertices[16] + yAmount;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void translate(float xAmount, float yAmount) {
/* 316 */     this.x += xAmount;
/* 317 */     this.y += yAmount;
/*     */     
/* 319 */     if (this.dirty)
/* 320 */       return;  if (this.rotation != 0.0F || this.scaleX != 1.0F || this.scaleY != 1.0F) {
/* 321 */       this.dirty = true;
/*     */       
/*     */       return;
/*     */     } 
/* 325 */     float[] vertices = this.vertices;
/* 326 */     vertices[0] = vertices[0] + xAmount;
/* 327 */     vertices[1] = vertices[1] + yAmount;
/*     */     
/* 329 */     vertices[5] = vertices[5] + xAmount;
/* 330 */     vertices[6] = vertices[6] + yAmount;
/*     */     
/* 332 */     vertices[10] = vertices[10] + xAmount;
/* 333 */     vertices[11] = vertices[11] + yAmount;
/*     */     
/* 335 */     vertices[15] = vertices[15] + xAmount;
/* 336 */     vertices[16] = vertices[16] + yAmount;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(Color tint) {
/* 341 */     this.color.set(tint);
/* 342 */     float color = tint.toFloatBits();
/* 343 */     float[] vertices = this.vertices;
/* 344 */     vertices[2] = color;
/* 345 */     vertices[7] = color;
/* 346 */     vertices[12] = color;
/* 347 */     vertices[17] = color;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAlpha(float a) {
/* 352 */     this.color.a = a;
/* 353 */     float color = this.color.toFloatBits();
/* 354 */     this.vertices[2] = color;
/* 355 */     this.vertices[7] = color;
/* 356 */     this.vertices[12] = color;
/* 357 */     this.vertices[17] = color;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(float r, float g, float b, float a) {
/* 362 */     this.color.set(r, g, b, a);
/* 363 */     float color = this.color.toFloatBits();
/* 364 */     float[] vertices = this.vertices;
/* 365 */     vertices[2] = color;
/* 366 */     vertices[7] = color;
/* 367 */     vertices[12] = color;
/* 368 */     vertices[17] = color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackedColor(float packedColor) {
/* 375 */     Color.abgr8888ToColor(this.color, packedColor);
/* 376 */     float[] vertices = this.vertices;
/* 377 */     vertices[2] = packedColor;
/* 378 */     vertices[7] = packedColor;
/* 379 */     vertices[12] = packedColor;
/* 380 */     vertices[17] = packedColor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOrigin(float originX, float originY) {
/* 385 */     this.originX = originX;
/* 386 */     this.originY = originY;
/* 387 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOriginCenter() {
/* 392 */     this.originX = this.width / 2.0F;
/* 393 */     this.originY = this.height / 2.0F;
/* 394 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRotation(float degrees) {
/* 399 */     this.rotation = degrees;
/* 400 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRotation() {
/* 405 */     return this.rotation;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotate(float degrees) {
/* 411 */     if (degrees == 0.0F)
/* 412 */       return;  this.rotation += degrees;
/* 413 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotate90(boolean clockwise) {
/* 419 */     float[] vertices = this.vertices;
/*     */     
/* 421 */     if (clockwise) {
/* 422 */       float temp = vertices[4];
/* 423 */       vertices[4] = vertices[19];
/* 424 */       vertices[19] = vertices[14];
/* 425 */       vertices[14] = vertices[9];
/* 426 */       vertices[9] = temp;
/*     */       
/* 428 */       temp = vertices[3];
/* 429 */       vertices[3] = vertices[18];
/* 430 */       vertices[18] = vertices[13];
/* 431 */       vertices[13] = vertices[8];
/* 432 */       vertices[8] = temp;
/*     */     } else {
/* 434 */       float temp = vertices[4];
/* 435 */       vertices[4] = vertices[9];
/* 436 */       vertices[9] = vertices[14];
/* 437 */       vertices[14] = vertices[19];
/* 438 */       vertices[19] = temp;
/*     */       
/* 440 */       temp = vertices[3];
/* 441 */       vertices[3] = vertices[8];
/* 442 */       vertices[8] = vertices[13];
/* 443 */       vertices[13] = vertices[18];
/* 444 */       vertices[18] = temp;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScale(float scaleXY) {
/* 451 */     this.scaleX = scaleXY;
/* 452 */     this.scaleY = scaleXY;
/* 453 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScale(float scaleX, float scaleY) {
/* 459 */     this.scaleX = scaleX;
/* 460 */     this.scaleY = scaleY;
/* 461 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void scale(float amount) {
/* 468 */     this.scaleX += amount;
/* 469 */     this.scaleY += amount;
/* 470 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public float[] getVertices() {
/* 475 */     if (this.dirty) {
/* 476 */       this.dirty = false;
/*     */       
/* 478 */       float[] vertices = this.vertices;
/* 479 */       float localX = -this.originX;
/* 480 */       float localY = -this.originY;
/* 481 */       float localX2 = localX + this.width;
/* 482 */       float localY2 = localY + this.height;
/* 483 */       float worldOriginX = this.x - localX;
/* 484 */       float worldOriginY = this.y - localY;
/* 485 */       if (this.scaleX != 1.0F || this.scaleY != 1.0F) {
/* 486 */         localX *= this.scaleX;
/* 487 */         localY *= this.scaleY;
/* 488 */         localX2 *= this.scaleX;
/* 489 */         localY2 *= this.scaleY;
/*     */       } 
/* 491 */       if (this.rotation != 0.0F) {
/* 492 */         float cos = MathUtils.cosDeg(this.rotation);
/* 493 */         float sin = MathUtils.sinDeg(this.rotation);
/* 494 */         float localXCos = localX * cos;
/* 495 */         float localXSin = localX * sin;
/* 496 */         float localYCos = localY * cos;
/* 497 */         float localYSin = localY * sin;
/* 498 */         float localX2Cos = localX2 * cos;
/* 499 */         float localX2Sin = localX2 * sin;
/* 500 */         float localY2Cos = localY2 * cos;
/* 501 */         float localY2Sin = localY2 * sin;
/*     */         
/* 503 */         float x1 = localXCos - localYSin + worldOriginX;
/* 504 */         float y1 = localYCos + localXSin + worldOriginY;
/* 505 */         vertices[0] = x1;
/* 506 */         vertices[1] = y1;
/*     */         
/* 508 */         float x2 = localXCos - localY2Sin + worldOriginX;
/* 509 */         float y2 = localY2Cos + localXSin + worldOriginY;
/* 510 */         vertices[5] = x2;
/* 511 */         vertices[6] = y2;
/*     */         
/* 513 */         float x3 = localX2Cos - localY2Sin + worldOriginX;
/* 514 */         float y3 = localY2Cos + localX2Sin + worldOriginY;
/* 515 */         vertices[10] = x3;
/* 516 */         vertices[11] = y3;
/*     */         
/* 518 */         vertices[15] = x1 + x3 - x2;
/* 519 */         vertices[16] = y3 - y2 - y1;
/*     */       } else {
/* 521 */         float x1 = localX + worldOriginX;
/* 522 */         float y1 = localY + worldOriginY;
/* 523 */         float x2 = localX2 + worldOriginX;
/* 524 */         float y2 = localY2 + worldOriginY;
/*     */         
/* 526 */         vertices[0] = x1;
/* 527 */         vertices[1] = y1;
/*     */         
/* 529 */         vertices[5] = x1;
/* 530 */         vertices[6] = y2;
/*     */         
/* 532 */         vertices[10] = x2;
/* 533 */         vertices[11] = y2;
/*     */         
/* 535 */         vertices[15] = x2;
/* 536 */         vertices[16] = y1;
/*     */       } 
/*     */     } 
/* 539 */     return this.vertices;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Rectangle getBoundingRectangle() {
/* 548 */     float[] vertices = getVertices();
/*     */     
/* 550 */     float minx = vertices[0];
/* 551 */     float miny = vertices[1];
/* 552 */     float maxx = vertices[0];
/* 553 */     float maxy = vertices[1];
/*     */     
/* 555 */     minx = (minx > vertices[5]) ? vertices[5] : minx;
/* 556 */     minx = (minx > vertices[10]) ? vertices[10] : minx;
/* 557 */     minx = (minx > vertices[15]) ? vertices[15] : minx;
/*     */     
/* 559 */     maxx = (maxx < vertices[5]) ? vertices[5] : maxx;
/* 560 */     maxx = (maxx < vertices[10]) ? vertices[10] : maxx;
/* 561 */     maxx = (maxx < vertices[15]) ? vertices[15] : maxx;
/*     */     
/* 563 */     miny = (miny > vertices[6]) ? vertices[6] : miny;
/* 564 */     miny = (miny > vertices[11]) ? vertices[11] : miny;
/* 565 */     miny = (miny > vertices[16]) ? vertices[16] : miny;
/*     */     
/* 567 */     maxy = (maxy < vertices[6]) ? vertices[6] : maxy;
/* 568 */     maxy = (maxy < vertices[11]) ? vertices[11] : maxy;
/* 569 */     maxy = (maxy < vertices[16]) ? vertices[16] : maxy;
/*     */     
/* 571 */     if (this.bounds == null) this.bounds = new Rectangle(); 
/* 572 */     this.bounds.x = minx;
/* 573 */     this.bounds.y = miny;
/* 574 */     this.bounds.width = maxx - minx;
/* 575 */     this.bounds.height = maxy - miny;
/* 576 */     return this.bounds;
/*     */   }
/*     */   
/*     */   public void draw(Batch batch) {
/* 580 */     batch.draw(this.texture, getVertices(), 0, 20);
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float alphaModulation) {
/* 584 */     float oldAlpha = (getColor()).a;
/* 585 */     setAlpha(oldAlpha * alphaModulation);
/* 586 */     draw(batch);
/* 587 */     setAlpha(oldAlpha);
/*     */   }
/*     */   
/*     */   public float getX() {
/* 591 */     return this.x;
/*     */   }
/*     */   
/*     */   public float getY() {
/* 595 */     return this.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getWidth() {
/* 600 */     return this.width;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getHeight() {
/* 605 */     return this.height;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getOriginX() {
/* 611 */     return this.originX;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getOriginY() {
/* 617 */     return this.originY;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleX() {
/* 622 */     return this.scaleX;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleY() {
/* 627 */     return this.scaleY;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getColor() {
/* 633 */     int intBits = NumberUtils.floatToIntColor(this.vertices[2]);
/* 634 */     Color color = this.color;
/* 635 */     color.r = (intBits & 0xFF) / 255.0F;
/* 636 */     color.g = (intBits >>> 8 & 0xFF) / 255.0F;
/* 637 */     color.b = (intBits >>> 16 & 0xFF) / 255.0F;
/* 638 */     color.a = (intBits >>> 24 & 0xFF) / 255.0F;
/* 639 */     return color;
/*     */   }
/*     */   
/*     */   public void setRegion(float u, float v, float u2, float v2) {
/* 643 */     super.setRegion(u, v, u2, v2);
/*     */     
/* 645 */     float[] vertices = this.vertices;
/* 646 */     vertices[3] = u;
/* 647 */     vertices[4] = v2;
/*     */     
/* 649 */     vertices[8] = u;
/* 650 */     vertices[9] = v;
/*     */     
/* 652 */     vertices[13] = u2;
/* 653 */     vertices[14] = v;
/*     */     
/* 655 */     vertices[18] = u2;
/* 656 */     vertices[19] = v2;
/*     */   }
/*     */   
/*     */   public void setU(float u) {
/* 660 */     super.setU(u);
/* 661 */     this.vertices[3] = u;
/* 662 */     this.vertices[8] = u;
/*     */   }
/*     */   
/*     */   public void setV(float v) {
/* 666 */     super.setV(v);
/* 667 */     this.vertices[9] = v;
/* 668 */     this.vertices[14] = v;
/*     */   }
/*     */   
/*     */   public void setU2(float u2) {
/* 672 */     super.setU2(u2);
/* 673 */     this.vertices[13] = u2;
/* 674 */     this.vertices[18] = u2;
/*     */   }
/*     */   
/*     */   public void setV2(float v2) {
/* 678 */     super.setV2(v2);
/* 679 */     this.vertices[4] = v2;
/* 680 */     this.vertices[19] = v2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFlip(boolean x, boolean y) {
/* 687 */     boolean performX = false;
/* 688 */     boolean performY = false;
/* 689 */     if (isFlipX() != x) {
/* 690 */       performX = true;
/*     */     }
/* 692 */     if (isFlipY() != y) {
/* 693 */       performY = true;
/*     */     }
/* 695 */     flip(performX, performY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void flip(boolean x, boolean y) {
/* 702 */     super.flip(x, y);
/* 703 */     float[] vertices = this.vertices;
/* 704 */     if (x) {
/* 705 */       float temp = vertices[3];
/* 706 */       vertices[3] = vertices[13];
/* 707 */       vertices[13] = temp;
/* 708 */       temp = vertices[8];
/* 709 */       vertices[8] = vertices[18];
/* 710 */       vertices[18] = temp;
/*     */     } 
/* 712 */     if (y) {
/* 713 */       float temp = vertices[4];
/* 714 */       vertices[4] = vertices[14];
/* 715 */       vertices[14] = temp;
/* 716 */       temp = vertices[9];
/* 717 */       vertices[9] = vertices[19];
/* 718 */       vertices[19] = temp;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void scroll(float xAmount, float yAmount) {
/* 723 */     float[] vertices = this.vertices;
/* 724 */     if (xAmount != 0.0F) {
/* 725 */       float u = (vertices[3] + xAmount) % 1.0F;
/* 726 */       float u2 = u + this.width / this.texture.getWidth();
/* 727 */       this.u = u;
/* 728 */       this.u2 = u2;
/* 729 */       vertices[3] = u;
/* 730 */       vertices[8] = u;
/* 731 */       vertices[13] = u2;
/* 732 */       vertices[18] = u2;
/*     */     } 
/* 734 */     if (yAmount != 0.0F) {
/* 735 */       float v = (vertices[9] + yAmount) % 1.0F;
/* 736 */       float v2 = v + this.height / this.texture.getHeight();
/* 737 */       this.v = v;
/* 738 */       this.v2 = v2;
/* 739 */       vertices[4] = v2;
/* 740 */       vertices[9] = v;
/* 741 */       vertices[14] = v;
/* 742 */       vertices[19] = v2;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\Sprite.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */