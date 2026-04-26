/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class NinePatch
/*     */ {
/*     */   public static final int TOP_LEFT = 0;
/*     */   public static final int TOP_CENTER = 1;
/*     */   public static final int TOP_RIGHT = 2;
/*     */   public static final int MIDDLE_LEFT = 3;
/*     */   public static final int MIDDLE_CENTER = 4;
/*     */   public static final int MIDDLE_RIGHT = 5;
/*     */   public static final int BOTTOM_LEFT = 6;
/*     */   public static final int BOTTOM_CENTER = 7;
/*     */   public static final int BOTTOM_RIGHT = 8;
/*  45 */   private static final Color tmpDrawColor = new Color(); private Texture texture; private int bottomLeft;
/*     */   private int bottomCenter;
/*     */   private int bottomRight;
/*     */   private int middleLeft;
/*     */   private int middleCenter;
/*     */   private int middleRight;
/*     */   private int topLeft;
/*  52 */   private float[] vertices = new float[180]; private int topCenter; private int topRight; private float leftWidth; private float rightWidth; private float middleWidth; private float middleHeight; private float topHeight; private float bottomHeight;
/*     */   private int idx;
/*  54 */   private final Color color = new Color(Color.WHITE);
/*  55 */   private float padLeft = -1.0F, padRight = -1.0F, padTop = -1.0F, padBottom = -1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NinePatch(Texture texture, int left, int right, int top, int bottom) {
/*  64 */     this(new TextureRegion(texture), left, right, top, bottom);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NinePatch(TextureRegion region, int left, int right, int top, int bottom) {
/*  74 */     if (region == null) throw new IllegalArgumentException("region cannot be null."); 
/*  75 */     int middleWidth = region.getRegionWidth() - left - right;
/*  76 */     int middleHeight = region.getRegionHeight() - top - bottom;
/*     */     
/*  78 */     TextureRegion[] patches = new TextureRegion[9];
/*  79 */     if (top > 0) {
/*  80 */       if (left > 0) patches[0] = new TextureRegion(region, 0, 0, left, top); 
/*  81 */       if (middleWidth > 0) patches[1] = new TextureRegion(region, left, 0, middleWidth, top); 
/*  82 */       if (right > 0) patches[2] = new TextureRegion(region, left + middleWidth, 0, right, top); 
/*     */     } 
/*  84 */     if (middleHeight > 0) {
/*  85 */       if (left > 0) patches[3] = new TextureRegion(region, 0, top, left, middleHeight); 
/*  86 */       if (middleWidth > 0) patches[4] = new TextureRegion(region, left, top, middleWidth, middleHeight); 
/*  87 */       if (right > 0) patches[5] = new TextureRegion(region, left + middleWidth, top, right, middleHeight); 
/*     */     } 
/*  89 */     if (bottom > 0) {
/*  90 */       if (left > 0) patches[6] = new TextureRegion(region, 0, top + middleHeight, left, bottom); 
/*  91 */       if (middleWidth > 0) patches[7] = new TextureRegion(region, left, top + middleHeight, middleWidth, bottom); 
/*  92 */       if (right > 0) patches[8] = new TextureRegion(region, left + middleWidth, top + middleHeight, right, bottom);
/*     */     
/*     */     } 
/*     */     
/*  96 */     if (left == 0 && middleWidth == 0) {
/*  97 */       patches[1] = patches[2];
/*  98 */       patches[4] = patches[5];
/*  99 */       patches[7] = patches[8];
/* 100 */       patches[2] = null;
/* 101 */       patches[5] = null;
/* 102 */       patches[8] = null;
/*     */     } 
/*     */     
/* 105 */     if (top == 0 && middleHeight == 0) {
/* 106 */       patches[3] = patches[6];
/* 107 */       patches[4] = patches[7];
/* 108 */       patches[5] = patches[8];
/* 109 */       patches[6] = null;
/* 110 */       patches[7] = null;
/* 111 */       patches[8] = null;
/*     */     } 
/*     */     
/* 114 */     load(patches);
/*     */   }
/*     */ 
/*     */   
/*     */   public NinePatch(Texture texture, Color color) {
/* 119 */     this(texture);
/* 120 */     setColor(color);
/*     */   }
/*     */ 
/*     */   
/*     */   public NinePatch(Texture texture) {
/* 125 */     this(new TextureRegion(texture));
/*     */   }
/*     */ 
/*     */   
/*     */   public NinePatch(TextureRegion region, Color color) {
/* 130 */     this(region);
/* 131 */     setColor(color);
/*     */   }
/*     */ 
/*     */   
/*     */   public NinePatch(TextureRegion region) {
/* 136 */     load(new TextureRegion[] { null, null, null, null, region, null, null, null, null });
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
/*     */   public NinePatch(TextureRegion... patches) {
/* 148 */     if (patches == null || patches.length != 9) throw new IllegalArgumentException("NinePatch needs nine TextureRegions");
/*     */     
/* 150 */     load(patches);
/*     */     
/* 152 */     if ((patches[0] != null && patches[0].getRegionWidth() != this.leftWidth) || (patches[3] != null && patches[3]
/* 153 */       .getRegionWidth() != this.leftWidth) || (patches[6] != null && patches[6]
/* 154 */       .getRegionWidth() != this.leftWidth)) {
/* 155 */       throw new GdxRuntimeException("Left side patches must have the same width");
/*     */     }
/* 157 */     if ((patches[2] != null && patches[2].getRegionWidth() != this.rightWidth) || (patches[5] != null && patches[5]
/* 158 */       .getRegionWidth() != this.rightWidth) || (patches[8] != null && patches[8]
/* 159 */       .getRegionWidth() != this.rightWidth)) {
/* 160 */       throw new GdxRuntimeException("Right side patches must have the same width");
/*     */     }
/* 162 */     if ((patches[6] != null && patches[6].getRegionHeight() != this.bottomHeight) || (patches[7] != null && patches[7]
/* 163 */       .getRegionHeight() != this.bottomHeight) || (patches[8] != null && patches[8]
/* 164 */       .getRegionHeight() != this.bottomHeight)) {
/* 165 */       throw new GdxRuntimeException("Bottom side patches must have the same height");
/*     */     }
/* 167 */     if ((patches[0] != null && patches[0].getRegionHeight() != this.topHeight) || (patches[1] != null && patches[1]
/* 168 */       .getRegionHeight() != this.topHeight) || (patches[2] != null && patches[2]
/* 169 */       .getRegionHeight() != this.topHeight)) {
/* 170 */       throw new GdxRuntimeException("Top side patches must have the same height");
/*     */     }
/*     */   }
/*     */   
/*     */   public NinePatch(NinePatch ninePatch) {
/* 175 */     this(ninePatch, ninePatch.color);
/*     */   }
/*     */   
/*     */   public NinePatch(NinePatch ninePatch, Color color) {
/* 179 */     this.texture = ninePatch.texture;
/*     */     
/* 181 */     this.bottomLeft = ninePatch.bottomLeft;
/* 182 */     this.bottomCenter = ninePatch.bottomCenter;
/* 183 */     this.bottomRight = ninePatch.bottomRight;
/* 184 */     this.middleLeft = ninePatch.middleLeft;
/* 185 */     this.middleCenter = ninePatch.middleCenter;
/* 186 */     this.middleRight = ninePatch.middleRight;
/* 187 */     this.topLeft = ninePatch.topLeft;
/* 188 */     this.topCenter = ninePatch.topCenter;
/* 189 */     this.topRight = ninePatch.topRight;
/*     */     
/* 191 */     this.leftWidth = ninePatch.leftWidth;
/* 192 */     this.rightWidth = ninePatch.rightWidth;
/* 193 */     this.middleWidth = ninePatch.middleWidth;
/* 194 */     this.middleHeight = ninePatch.middleHeight;
/* 195 */     this.topHeight = ninePatch.topHeight;
/* 196 */     this.bottomHeight = ninePatch.bottomHeight;
/*     */     
/* 198 */     this.padLeft = ninePatch.padLeft;
/* 199 */     this.padTop = ninePatch.padTop;
/* 200 */     this.padBottom = ninePatch.padBottom;
/* 201 */     this.padRight = ninePatch.padRight;
/*     */     
/* 203 */     this.vertices = new float[ninePatch.vertices.length];
/* 204 */     System.arraycopy(ninePatch.vertices, 0, this.vertices, 0, ninePatch.vertices.length);
/* 205 */     this.idx = ninePatch.idx;
/* 206 */     this.color.set(color);
/*     */   }
/*     */   
/*     */   private void load(TextureRegion[] patches) {
/* 210 */     if (patches[6] != null) {
/* 211 */       this.bottomLeft = add(patches[6], false, false);
/* 212 */       this.leftWidth = patches[6].getRegionWidth();
/* 213 */       this.bottomHeight = patches[6].getRegionHeight();
/*     */     } else {
/* 215 */       this.bottomLeft = -1;
/* 216 */     }  if (patches[7] != null) {
/* 217 */       this.bottomCenter = add(patches[7], (patches[6] != null || patches[8] != null), false);
/* 218 */       this.middleWidth = Math.max(this.middleWidth, patches[7].getRegionWidth());
/* 219 */       this.bottomHeight = Math.max(this.bottomHeight, patches[7].getRegionHeight());
/*     */     } else {
/* 221 */       this.bottomCenter = -1;
/* 222 */     }  if (patches[8] != null) {
/* 223 */       this.bottomRight = add(patches[8], false, false);
/* 224 */       this.rightWidth = Math.max(this.rightWidth, patches[8].getRegionWidth());
/* 225 */       this.bottomHeight = Math.max(this.bottomHeight, patches[8].getRegionHeight());
/*     */     } else {
/* 227 */       this.bottomRight = -1;
/* 228 */     }  if (patches[3] != null) {
/* 229 */       this.middleLeft = add(patches[3], false, (patches[0] != null || patches[6] != null));
/* 230 */       this.leftWidth = Math.max(this.leftWidth, patches[3].getRegionWidth());
/* 231 */       this.middleHeight = Math.max(this.middleHeight, patches[3].getRegionHeight());
/*     */     } else {
/* 233 */       this.middleLeft = -1;
/* 234 */     }  if (patches[4] != null) {
/* 235 */       this.middleCenter = add(patches[4], (patches[3] != null || patches[5] != null), (patches[1] != null || patches[7] != null));
/*     */       
/* 237 */       this.middleWidth = Math.max(this.middleWidth, patches[4].getRegionWidth());
/* 238 */       this.middleHeight = Math.max(this.middleHeight, patches[4].getRegionHeight());
/*     */     } else {
/* 240 */       this.middleCenter = -1;
/* 241 */     }  if (patches[5] != null) {
/* 242 */       this.middleRight = add(patches[5], false, (patches[2] != null || patches[8] != null));
/* 243 */       this.rightWidth = Math.max(this.rightWidth, patches[5].getRegionWidth());
/* 244 */       this.middleHeight = Math.max(this.middleHeight, patches[5].getRegionHeight());
/*     */     } else {
/* 246 */       this.middleRight = -1;
/* 247 */     }  if (patches[0] != null) {
/* 248 */       this.topLeft = add(patches[0], false, false);
/* 249 */       this.leftWidth = Math.max(this.leftWidth, patches[0].getRegionWidth());
/* 250 */       this.topHeight = Math.max(this.topHeight, patches[0].getRegionHeight());
/*     */     } else {
/* 252 */       this.topLeft = -1;
/* 253 */     }  if (patches[1] != null) {
/* 254 */       this.topCenter = add(patches[1], (patches[0] != null || patches[2] != null), false);
/* 255 */       this.middleWidth = Math.max(this.middleWidth, patches[1].getRegionWidth());
/* 256 */       this.topHeight = Math.max(this.topHeight, patches[1].getRegionHeight());
/*     */     } else {
/* 258 */       this.topCenter = -1;
/* 259 */     }  if (patches[2] != null) {
/* 260 */       this.topRight = add(patches[2], false, false);
/* 261 */       this.rightWidth = Math.max(this.rightWidth, patches[2].getRegionWidth());
/* 262 */       this.topHeight = Math.max(this.topHeight, patches[2].getRegionHeight());
/*     */     } else {
/* 264 */       this.topRight = -1;
/* 265 */     }  if (this.idx < this.vertices.length) {
/* 266 */       float[] newVertices = new float[this.idx];
/* 267 */       System.arraycopy(this.vertices, 0, newVertices, 0, this.idx);
/* 268 */       this.vertices = newVertices;
/*     */     } 
/*     */   }
/*     */   
/*     */   private int add(TextureRegion region, boolean isStretchW, boolean isStretchH) {
/* 273 */     if (this.texture == null) {
/* 274 */       this.texture = region.getTexture();
/* 275 */     } else if (this.texture != region.getTexture()) {
/* 276 */       throw new IllegalArgumentException("All regions must be from the same texture.");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 281 */     float u = region.u, v = region.v2, u2 = region.u2, v2 = region.v;
/* 282 */     if (this.texture.getMagFilter() == Texture.TextureFilter.Linear || this.texture.getMinFilter() == Texture.TextureFilter.Linear) {
/* 283 */       if (isStretchW) {
/* 284 */         float halfTexelWidth = 0.5F / this.texture.getWidth();
/* 285 */         u += halfTexelWidth;
/* 286 */         u2 -= halfTexelWidth;
/*     */       } 
/* 288 */       if (isStretchH) {
/* 289 */         float halfTexelHeight = 0.5F / this.texture.getHeight();
/* 290 */         v -= halfTexelHeight;
/* 291 */         v2 += halfTexelHeight;
/*     */       } 
/*     */     } 
/*     */     
/* 295 */     float[] vertices = this.vertices;
/* 296 */     int i = this.idx;
/* 297 */     vertices[i + 3] = u;
/* 298 */     vertices[i + 4] = v;
/*     */     
/* 300 */     vertices[i + 8] = u;
/* 301 */     vertices[i + 9] = v2;
/*     */     
/* 303 */     vertices[i + 13] = u2;
/* 304 */     vertices[i + 14] = v2;
/*     */     
/* 306 */     vertices[i + 18] = u2;
/* 307 */     vertices[i + 19] = v;
/* 308 */     this.idx += 20;
/* 309 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private void set(int idx, float x, float y, float width, float height, float color) {
/* 314 */     float fx2 = x + width;
/* 315 */     float fy2 = y + height;
/* 316 */     float[] vertices = this.vertices;
/* 317 */     vertices[idx] = x;
/* 318 */     vertices[idx + 1] = y;
/* 319 */     vertices[idx + 2] = color;
/*     */     
/* 321 */     vertices[idx + 5] = x;
/* 322 */     vertices[idx + 6] = fy2;
/* 323 */     vertices[idx + 7] = color;
/*     */     
/* 325 */     vertices[idx + 10] = fx2;
/* 326 */     vertices[idx + 11] = fy2;
/* 327 */     vertices[idx + 12] = color;
/*     */     
/* 329 */     vertices[idx + 15] = fx2;
/* 330 */     vertices[idx + 16] = y;
/* 331 */     vertices[idx + 17] = color;
/*     */   }
/*     */   
/*     */   private void prepareVertices(Batch batch, float x, float y, float width, float height) {
/* 335 */     float centerX = x + this.leftWidth;
/* 336 */     float centerY = y + this.bottomHeight;
/* 337 */     float centerWidth = width - this.rightWidth - this.leftWidth;
/* 338 */     float centerHeight = height - this.topHeight - this.bottomHeight;
/* 339 */     float rightX = x + width - this.rightWidth;
/* 340 */     float topY = y + height - this.topHeight;
/* 341 */     float c = tmpDrawColor.set(this.color).mul(batch.getColor()).toFloatBits();
/* 342 */     if (this.bottomLeft != -1) set(this.bottomLeft, x, y, this.leftWidth, this.bottomHeight, c); 
/* 343 */     if (this.bottomCenter != -1) set(this.bottomCenter, centerX, y, centerWidth, this.bottomHeight, c); 
/* 344 */     if (this.bottomRight != -1) set(this.bottomRight, rightX, y, this.rightWidth, this.bottomHeight, c); 
/* 345 */     if (this.middleLeft != -1) set(this.middleLeft, x, centerY, this.leftWidth, centerHeight, c); 
/* 346 */     if (this.middleCenter != -1) set(this.middleCenter, centerX, centerY, centerWidth, centerHeight, c); 
/* 347 */     if (this.middleRight != -1) set(this.middleRight, rightX, centerY, this.rightWidth, centerHeight, c); 
/* 348 */     if (this.topLeft != -1) set(this.topLeft, x, topY, this.leftWidth, this.topHeight, c); 
/* 349 */     if (this.topCenter != -1) set(this.topCenter, centerX, topY, centerWidth, this.topHeight, c); 
/* 350 */     if (this.topRight != -1) set(this.topRight, rightX, topY, this.rightWidth, this.topHeight, c); 
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float x, float y, float width, float height) {
/* 354 */     prepareVertices(batch, x, y, width, height);
/* 355 */     batch.draw(this.texture, this.vertices, 0, this.idx);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(Batch batch, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation) {
/* 360 */     prepareVertices(batch, x, y, width, height);
/* 361 */     float worldOriginX = x + originX, worldOriginY = y + originY;
/* 362 */     int n = this.idx;
/* 363 */     float[] vertices = this.vertices;
/* 364 */     if (rotation != 0.0F) {
/* 365 */       for (int i = 0; i < n; i += 5) {
/* 366 */         float vx = (vertices[i] - worldOriginX) * scaleX, vy = (vertices[i + 1] - worldOriginY) * scaleY;
/* 367 */         float cos = MathUtils.cosDeg(rotation), sin = MathUtils.sinDeg(rotation);
/* 368 */         vertices[i] = cos * vx - sin * vy + worldOriginX;
/* 369 */         vertices[i + 1] = sin * vx + cos * vy + worldOriginY;
/*     */       } 
/* 371 */     } else if (scaleX != 1.0F || scaleY != 1.0F) {
/* 372 */       for (int i = 0; i < n; i += 5) {
/* 373 */         vertices[i] = (vertices[i] - worldOriginX) * scaleX + worldOriginX;
/* 374 */         vertices[i + 1] = (vertices[i + 1] - worldOriginY) * scaleY + worldOriginY;
/*     */       } 
/*     */     } 
/* 377 */     batch.draw(this.texture, vertices, 0, n);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(Color color) {
/* 383 */     this.color.set(color);
/*     */   }
/*     */   
/*     */   public Color getColor() {
/* 387 */     return this.color;
/*     */   }
/*     */   
/*     */   public float getLeftWidth() {
/* 391 */     return this.leftWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLeftWidth(float leftWidth) {
/* 396 */     this.leftWidth = leftWidth;
/*     */   }
/*     */   
/*     */   public float getRightWidth() {
/* 400 */     return this.rightWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRightWidth(float rightWidth) {
/* 405 */     this.rightWidth = rightWidth;
/*     */   }
/*     */   
/*     */   public float getTopHeight() {
/* 409 */     return this.topHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTopHeight(float topHeight) {
/* 414 */     this.topHeight = topHeight;
/*     */   }
/*     */   
/*     */   public float getBottomHeight() {
/* 418 */     return this.bottomHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBottomHeight(float bottomHeight) {
/* 423 */     this.bottomHeight = bottomHeight;
/*     */   }
/*     */   
/*     */   public float getMiddleWidth() {
/* 427 */     return this.middleWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMiddleWidth(float middleWidth) {
/* 434 */     this.middleWidth = middleWidth;
/*     */   }
/*     */   
/*     */   public float getMiddleHeight() {
/* 438 */     return this.middleHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMiddleHeight(float middleHeight) {
/* 445 */     this.middleHeight = middleHeight;
/*     */   }
/*     */   
/*     */   public float getTotalWidth() {
/* 449 */     return this.leftWidth + this.middleWidth + this.rightWidth;
/*     */   }
/*     */   
/*     */   public float getTotalHeight() {
/* 453 */     return this.topHeight + this.middleHeight + this.bottomHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPadding(float left, float right, float top, float bottom) {
/* 459 */     this.padLeft = left;
/* 460 */     this.padRight = right;
/* 461 */     this.padTop = top;
/* 462 */     this.padBottom = bottom;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPadLeft() {
/* 467 */     if (this.padLeft == -1.0F) return getLeftWidth(); 
/* 468 */     return this.padLeft;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPadLeft(float left) {
/* 473 */     this.padLeft = left;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPadRight() {
/* 478 */     if (this.padRight == -1.0F) return getRightWidth(); 
/* 479 */     return this.padRight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPadRight(float right) {
/* 484 */     this.padRight = right;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPadTop() {
/* 489 */     if (this.padTop == -1.0F) return getTopHeight(); 
/* 490 */     return this.padTop;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPadTop(float top) {
/* 495 */     this.padTop = top;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPadBottom() {
/* 500 */     if (this.padBottom == -1.0F) return getBottomHeight(); 
/* 501 */     return this.padBottom;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPadBottom(float bottom) {
/* 506 */     this.padBottom = bottom;
/*     */   }
/*     */ 
/*     */   
/*     */   public void scale(float scaleX, float scaleY) {
/* 511 */     this.leftWidth *= scaleX;
/* 512 */     this.rightWidth *= scaleX;
/* 513 */     this.topHeight *= scaleY;
/* 514 */     this.bottomHeight *= scaleY;
/* 515 */     this.middleWidth *= scaleX;
/* 516 */     this.middleHeight *= scaleY;
/* 517 */     if (this.padLeft != -1.0F) this.padLeft *= scaleX; 
/* 518 */     if (this.padRight != -1.0F) this.padRight *= scaleX; 
/* 519 */     if (this.padTop != -1.0F) this.padTop *= scaleY; 
/* 520 */     if (this.padBottom != -1.0F) this.padBottom *= scaleY; 
/*     */   }
/*     */   
/*     */   public Texture getTexture() {
/* 524 */     return this.texture;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\NinePatch.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */