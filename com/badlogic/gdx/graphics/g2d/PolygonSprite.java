/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.math.Rectangle;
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
/*     */ public class PolygonSprite
/*     */ {
/*     */   PolygonRegion region;
/*     */   private float x;
/*     */   private float y;
/*     */   private float width;
/*     */   private float height;
/*  29 */   private float scaleX = 1.0F; private float scaleY = 1.0F; private float rotation;
/*     */   private float originX;
/*     */   private float originY;
/*     */   private float[] vertices;
/*     */   private boolean dirty;
/*  34 */   private Rectangle bounds = new Rectangle();
/*  35 */   private final Color color = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   
/*     */   public PolygonSprite(PolygonRegion region) {
/*  38 */     setRegion(region);
/*  39 */     setSize(region.region.regionWidth, region.region.regionHeight);
/*  40 */     setOrigin(this.width / 2.0F, this.height / 2.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public PolygonSprite(PolygonSprite sprite) {
/*  45 */     set(sprite);
/*     */   }
/*     */   
/*     */   public void set(PolygonSprite sprite) {
/*  49 */     if (sprite == null) throw new IllegalArgumentException("sprite cannot be null.");
/*     */     
/*  51 */     setRegion(sprite.region);
/*     */     
/*  53 */     this.x = sprite.x;
/*  54 */     this.y = sprite.y;
/*  55 */     this.width = sprite.width;
/*  56 */     this.height = sprite.height;
/*  57 */     this.originX = sprite.originX;
/*  58 */     this.originY = sprite.originY;
/*  59 */     this.rotation = sprite.rotation;
/*  60 */     this.scaleX = sprite.scaleX;
/*  61 */     this.scaleY = sprite.scaleY;
/*  62 */     this.color.set(sprite.color);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBounds(float x, float y, float width, float height) {
/*  68 */     this.x = x;
/*  69 */     this.y = y;
/*  70 */     this.width = width;
/*  71 */     this.height = height;
/*     */     
/*  73 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSize(float width, float height) {
/*  80 */     this.width = width;
/*  81 */     this.height = height;
/*     */     
/*  83 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosition(float x, float y) {
/*  90 */     translate(x - this.x, y - this.y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setX(float x) {
/*  97 */     translateX(x - this.x);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setY(float y) {
/* 104 */     translateY(y - this.y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void translateX(float xAmount) {
/* 110 */     this.x += xAmount;
/*     */     
/* 112 */     if (this.dirty)
/*     */       return; 
/* 114 */     float[] vertices = this.vertices;
/* 115 */     for (int i = 0; i < vertices.length; i += 5) {
/* 116 */       vertices[i] = vertices[i] + xAmount;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void translateY(float yAmount) {
/* 122 */     this.y += yAmount;
/*     */     
/* 124 */     if (this.dirty)
/*     */       return; 
/* 126 */     float[] vertices = this.vertices;
/* 127 */     for (int i = 1; i < vertices.length; i += 5) {
/* 128 */       vertices[i] = vertices[i] + yAmount;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void translate(float xAmount, float yAmount) {
/* 134 */     this.x += xAmount;
/* 135 */     this.y += yAmount;
/*     */     
/* 137 */     if (this.dirty)
/*     */       return; 
/* 139 */     float[] vertices = this.vertices;
/* 140 */     for (int i = 0; i < vertices.length; i += 5) {
/* 141 */       vertices[i] = vertices[i] + xAmount;
/* 142 */       vertices[i + 1] = vertices[i + 1] + yAmount;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setColor(Color tint) {
/* 147 */     this.color.set(tint);
/* 148 */     float color = tint.toFloatBits();
/*     */     
/* 150 */     float[] vertices = this.vertices;
/* 151 */     for (int i = 2; i < vertices.length; i += 5)
/* 152 */       vertices[i] = color; 
/*     */   }
/*     */   
/*     */   public void setColor(float r, float g, float b, float a) {
/* 156 */     this.color.set(r, g, b, a);
/* 157 */     float packedColor = this.color.toFloatBits();
/* 158 */     float[] vertices = this.vertices;
/* 159 */     for (int i = 2; i < vertices.length; i += 5) {
/* 160 */       vertices[i] = packedColor;
/*     */     }
/*     */   }
/*     */   
/*     */   public void setOrigin(float originX, float originY) {
/* 165 */     this.originX = originX;
/* 166 */     this.originY = originY;
/* 167 */     this.dirty = true;
/*     */   }
/*     */   
/*     */   public void setRotation(float degrees) {
/* 171 */     this.rotation = degrees;
/* 172 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void rotate(float degrees) {
/* 177 */     this.rotation += degrees;
/* 178 */     this.dirty = true;
/*     */   }
/*     */   
/*     */   public void setScale(float scaleXY) {
/* 182 */     this.scaleX = scaleXY;
/* 183 */     this.scaleY = scaleXY;
/* 184 */     this.dirty = true;
/*     */   }
/*     */   
/*     */   public void setScale(float scaleX, float scaleY) {
/* 188 */     this.scaleX = scaleX;
/* 189 */     this.scaleY = scaleY;
/* 190 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void scale(float amount) {
/* 195 */     this.scaleX += amount;
/* 196 */     this.scaleY += amount;
/* 197 */     this.dirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public float[] getVertices() {
/* 202 */     if (!this.dirty) return this.vertices; 
/* 203 */     this.dirty = false;
/*     */     
/* 205 */     float originX = this.originX;
/* 206 */     float originY = this.originY;
/* 207 */     float scaleX = this.scaleX;
/* 208 */     float scaleY = this.scaleY;
/* 209 */     PolygonRegion region = this.region;
/* 210 */     float[] vertices = this.vertices;
/* 211 */     float[] regionVertices = region.vertices;
/*     */     
/* 213 */     float worldOriginX = this.x + originX;
/* 214 */     float worldOriginY = this.y + originY;
/* 215 */     float sX = this.width / region.region.getRegionWidth();
/* 216 */     float sY = this.height / region.region.getRegionHeight();
/* 217 */     float cos = MathUtils.cosDeg(this.rotation);
/* 218 */     float sin = MathUtils.sinDeg(this.rotation);
/*     */ 
/*     */     
/* 221 */     for (int i = 0, v = 0, n = regionVertices.length; i < n; i += 2, v += 5) {
/* 222 */       float fx = (regionVertices[i] * sX - originX) * scaleX;
/* 223 */       float fy = (regionVertices[i + 1] * sY - originY) * scaleY;
/* 224 */       vertices[v] = cos * fx - sin * fy + worldOriginX;
/* 225 */       vertices[v + 1] = sin * fx + cos * fy + worldOriginY;
/*     */     } 
/* 227 */     return vertices;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Rectangle getBoundingRectangle() {
/* 235 */     float[] vertices = getVertices();
/*     */     
/* 237 */     float minx = vertices[0];
/* 238 */     float miny = vertices[1];
/* 239 */     float maxx = vertices[0];
/* 240 */     float maxy = vertices[1];
/*     */     
/* 242 */     for (int i = 5; i < vertices.length; i += 5) {
/* 243 */       float x = vertices[i];
/* 244 */       float y = vertices[i + 1];
/* 245 */       minx = (minx > x) ? x : minx;
/* 246 */       maxx = (maxx < x) ? x : maxx;
/* 247 */       miny = (miny > y) ? y : miny;
/* 248 */       maxy = (maxy < y) ? y : maxy;
/*     */     } 
/*     */     
/* 251 */     this.bounds.x = minx;
/* 252 */     this.bounds.y = miny;
/* 253 */     this.bounds.width = maxx - minx;
/* 254 */     this.bounds.height = maxy - miny;
/* 255 */     return this.bounds;
/*     */   }
/*     */   
/*     */   public void draw(PolygonSpriteBatch spriteBatch) {
/* 259 */     PolygonRegion region = this.region;
/* 260 */     spriteBatch.draw(region.region.texture, getVertices(), 0, this.vertices.length, region.triangles, 0, region.triangles.length);
/*     */   }
/*     */   
/*     */   public void draw(PolygonSpriteBatch spriteBatch, float alphaModulation) {
/* 264 */     Color color = getColor();
/* 265 */     float oldAlpha = color.a;
/* 266 */     color.a *= alphaModulation;
/* 267 */     setColor(color);
/* 268 */     draw(spriteBatch);
/* 269 */     color.a = oldAlpha;
/* 270 */     setColor(color);
/*     */   }
/*     */   
/*     */   public float getX() {
/* 274 */     return this.x;
/*     */   }
/*     */   
/*     */   public float getY() {
/* 278 */     return this.y;
/*     */   }
/*     */   
/*     */   public float getWidth() {
/* 282 */     return this.width;
/*     */   }
/*     */   
/*     */   public float getHeight() {
/* 286 */     return this.height;
/*     */   }
/*     */   
/*     */   public float getOriginX() {
/* 290 */     return this.originX;
/*     */   }
/*     */   
/*     */   public float getOriginY() {
/* 294 */     return this.originY;
/*     */   }
/*     */   
/*     */   public float getRotation() {
/* 298 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public float getScaleX() {
/* 302 */     return this.scaleX;
/*     */   }
/*     */   
/*     */   public float getScaleY() {
/* 306 */     return this.scaleY;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getColor() {
/* 312 */     return this.color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getPackedColor() {
/* 319 */     Color.abgr8888ToColor(this.color, this.vertices[2]);
/* 320 */     return this.color;
/*     */   }
/*     */   
/*     */   public void setRegion(PolygonRegion region) {
/* 324 */     this.region = region;
/*     */     
/* 326 */     float[] regionVertices = region.vertices;
/* 327 */     float[] textureCoords = region.textureCoords;
/*     */     
/* 329 */     int verticesLength = regionVertices.length / 2 * 5;
/* 330 */     if (this.vertices == null || this.vertices.length != verticesLength) this.vertices = new float[verticesLength];
/*     */ 
/*     */     
/* 333 */     float floatColor = this.color.toFloatBits();
/* 334 */     float[] vertices = this.vertices;
/* 335 */     for (int i = 0, v = 2; v < verticesLength; i += 2, v += 5) {
/* 336 */       vertices[v] = floatColor;
/* 337 */       vertices[v + 1] = textureCoords[i];
/* 338 */       vertices[v + 2] = textureCoords[i + 1];
/*     */     } 
/*     */     
/* 341 */     this.dirty = true;
/*     */   }
/*     */   
/*     */   public PolygonRegion getRegion() {
/* 345 */     return this.region;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\PolygonSprite.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */