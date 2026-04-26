/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Texture;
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
/*     */ public class TextureRegion
/*     */ {
/*     */   Texture texture;
/*     */   float u;
/*     */   float v;
/*     */   float u2;
/*     */   float v2;
/*     */   int regionWidth;
/*     */   int regionHeight;
/*     */   
/*     */   public TextureRegion() {}
/*     */   
/*     */   public TextureRegion(Texture texture) {
/*  37 */     if (texture == null) throw new IllegalArgumentException("texture cannot be null."); 
/*  38 */     this.texture = texture;
/*  39 */     setRegion(0, 0, texture.getWidth(), texture.getHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureRegion(Texture texture, int width, int height) {
/*  45 */     this.texture = texture;
/*  46 */     setRegion(0, 0, width, height);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureRegion(Texture texture, int x, int y, int width, int height) {
/*  52 */     this.texture = texture;
/*  53 */     setRegion(x, y, width, height);
/*     */   }
/*     */   
/*     */   public TextureRegion(Texture texture, float u, float v, float u2, float v2) {
/*  57 */     this.texture = texture;
/*  58 */     setRegion(u, v, u2, v2);
/*     */   }
/*     */ 
/*     */   
/*     */   public TextureRegion(TextureRegion region) {
/*  63 */     setRegion(region);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureRegion(TextureRegion region, int x, int y, int width, int height) {
/*  71 */     setRegion(region, x, y, width, height);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRegion(Texture texture) {
/*  76 */     this.texture = texture;
/*  77 */     setRegion(0, 0, texture.getWidth(), texture.getHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRegion(int x, int y, int width, int height) {
/*  83 */     float invTexWidth = 1.0F / this.texture.getWidth();
/*  84 */     float invTexHeight = 1.0F / this.texture.getHeight();
/*  85 */     setRegion(x * invTexWidth, y * invTexHeight, (x + width) * invTexWidth, (y + height) * invTexHeight);
/*  86 */     this.regionWidth = Math.abs(width);
/*  87 */     this.regionHeight = Math.abs(height);
/*     */   }
/*     */   
/*     */   public void setRegion(float u, float v, float u2, float v2) {
/*  91 */     int texWidth = this.texture.getWidth(), texHeight = this.texture.getHeight();
/*  92 */     this.regionWidth = Math.round(Math.abs(u2 - u) * texWidth);
/*  93 */     this.regionHeight = Math.round(Math.abs(v2 - v) * texHeight);
/*     */ 
/*     */     
/*  96 */     if (this.regionWidth == 1 && this.regionHeight == 1) {
/*  97 */       float adjustX = 0.25F / texWidth;
/*  98 */       u += adjustX;
/*  99 */       u2 -= adjustX;
/* 100 */       float adjustY = 0.25F / texHeight;
/* 101 */       v += adjustY;
/* 102 */       v2 -= adjustY;
/*     */     } 
/*     */     
/* 105 */     this.u = u;
/* 106 */     this.v = v;
/* 107 */     this.u2 = u2;
/* 108 */     this.v2 = v2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRegion(TextureRegion region) {
/* 113 */     this.texture = region.texture;
/* 114 */     setRegion(region.u, region.v, region.u2, region.v2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRegion(TextureRegion region, int x, int y, int width, int height) {
/* 119 */     this.texture = region.texture;
/* 120 */     setRegion(region.getRegionX() + x, region.getRegionY() + y, width, height);
/*     */   }
/*     */   
/*     */   public Texture getTexture() {
/* 124 */     return this.texture;
/*     */   }
/*     */   
/*     */   public void setTexture(Texture texture) {
/* 128 */     this.texture = texture;
/*     */   }
/*     */   
/*     */   public float getU() {
/* 132 */     return this.u;
/*     */   }
/*     */   
/*     */   public void setU(float u) {
/* 136 */     this.u = u;
/* 137 */     this.regionWidth = Math.round(Math.abs(this.u2 - u) * this.texture.getWidth());
/*     */   }
/*     */   
/*     */   public float getV() {
/* 141 */     return this.v;
/*     */   }
/*     */   
/*     */   public void setV(float v) {
/* 145 */     this.v = v;
/* 146 */     this.regionHeight = Math.round(Math.abs(this.v2 - v) * this.texture.getHeight());
/*     */   }
/*     */   
/*     */   public float getU2() {
/* 150 */     return this.u2;
/*     */   }
/*     */   
/*     */   public void setU2(float u2) {
/* 154 */     this.u2 = u2;
/* 155 */     this.regionWidth = Math.round(Math.abs(u2 - this.u) * this.texture.getWidth());
/*     */   }
/*     */   
/*     */   public float getV2() {
/* 159 */     return this.v2;
/*     */   }
/*     */   
/*     */   public void setV2(float v2) {
/* 163 */     this.v2 = v2;
/* 164 */     this.regionHeight = Math.round(Math.abs(v2 - this.v) * this.texture.getHeight());
/*     */   }
/*     */   
/*     */   public int getRegionX() {
/* 168 */     return Math.round(this.u * this.texture.getWidth());
/*     */   }
/*     */   
/*     */   public void setRegionX(int x) {
/* 172 */     setU(x / this.texture.getWidth());
/*     */   }
/*     */   
/*     */   public int getRegionY() {
/* 176 */     return Math.round(this.v * this.texture.getHeight());
/*     */   }
/*     */   
/*     */   public void setRegionY(int y) {
/* 180 */     setV(y / this.texture.getHeight());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRegionWidth() {
/* 185 */     return this.regionWidth;
/*     */   }
/*     */   
/*     */   public void setRegionWidth(int width) {
/* 189 */     if (isFlipX()) {
/* 190 */       setU(this.u2 + width / this.texture.getWidth());
/*     */     } else {
/* 192 */       setU2(this.u + width / this.texture.getWidth());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRegionHeight() {
/* 198 */     return this.regionHeight;
/*     */   }
/*     */   
/*     */   public void setRegionHeight(int height) {
/* 202 */     if (isFlipY()) {
/* 203 */       setV(this.v2 + height / this.texture.getHeight());
/*     */     } else {
/* 205 */       setV2(this.v + height / this.texture.getHeight());
/*     */     } 
/*     */   }
/*     */   
/*     */   public void flip(boolean x, boolean y) {
/* 210 */     if (x) {
/* 211 */       float temp = this.u;
/* 212 */       this.u = this.u2;
/* 213 */       this.u2 = temp;
/*     */     } 
/* 215 */     if (y) {
/* 216 */       float temp = this.v;
/* 217 */       this.v = this.v2;
/* 218 */       this.v2 = temp;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isFlipX() {
/* 223 */     return (this.u > this.u2);
/*     */   }
/*     */   
/*     */   public boolean isFlipY() {
/* 227 */     return (this.v > this.v2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void scroll(float xAmount, float yAmount) {
/* 235 */     if (xAmount != 0.0F) {
/* 236 */       float width = (this.u2 - this.u) * this.texture.getWidth();
/* 237 */       this.u = (this.u + xAmount) % 1.0F;
/* 238 */       this.u2 = this.u + width / this.texture.getWidth();
/*     */     } 
/* 240 */     if (yAmount != 0.0F) {
/* 241 */       float height = (this.v2 - this.v) * this.texture.getHeight();
/* 242 */       this.v = (this.v + yAmount) % 1.0F;
/* 243 */       this.v2 = this.v + height / this.texture.getHeight();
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
/*     */   public TextureRegion[][] split(int tileWidth, int tileHeight) {
/* 256 */     int x = getRegionX();
/* 257 */     int y = getRegionY();
/* 258 */     int width = this.regionWidth;
/* 259 */     int height = this.regionHeight;
/*     */     
/* 261 */     int rows = height / tileHeight;
/* 262 */     int cols = width / tileWidth;
/*     */     
/* 264 */     int startX = x;
/* 265 */     TextureRegion[][] tiles = new TextureRegion[rows][cols];
/* 266 */     for (int row = 0; row < rows; row++, y += tileHeight) {
/* 267 */       x = startX;
/* 268 */       for (int col = 0; col < cols; col++, x += tileWidth) {
/* 269 */         tiles[row][col] = new TextureRegion(this.texture, x, y, tileWidth, tileHeight);
/*     */       }
/*     */     } 
/*     */     
/* 273 */     return tiles;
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
/*     */   public static TextureRegion[][] split(Texture texture, int tileWidth, int tileHeight) {
/* 285 */     TextureRegion region = new TextureRegion(texture);
/* 286 */     return region.split(tileWidth, tileHeight);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\TextureRegion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */