/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.math.EarClippingTriangulator;
/*     */ import com.badlogic.gdx.math.Intersector;
/*     */ import com.badlogic.gdx.math.Polygon;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.ShortArray;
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
/*     */ public class RepeatablePolygonSprite
/*     */ {
/*     */   private TextureRegion region;
/*     */   private float density;
/*     */   private boolean dirty = true;
/*  37 */   private Array<float[]> parts = new Array();
/*     */   
/*  39 */   private Array<float[]> vertices = new Array();
/*  40 */   private Array<short[]> indices = new Array();
/*     */   private int cols;
/*     */   private int rows;
/*     */   private float gridWidth;
/*     */   private float gridHeight;
/*  45 */   public float x = 0.0F;
/*  46 */   public float y = 0.0F;
/*  47 */   private Color color = Color.WHITE;
/*  48 */   private Vector2 offset = new Vector2();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPolygon(TextureRegion region, float[] vertices) {
/*  57 */     setPolygon(region, vertices, -1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPolygon(TextureRegion region, float[] vertices, float density) {
/*  68 */     this.region = region;
/*     */     
/*  70 */     vertices = offset(vertices);
/*     */     
/*  72 */     Polygon polygon = new Polygon(vertices);
/*  73 */     Polygon tmpPoly = new Polygon();
/*  74 */     Polygon intersectionPoly = new Polygon();
/*  75 */     EarClippingTriangulator triangulator = new EarClippingTriangulator();
/*     */ 
/*     */ 
/*     */     
/*  79 */     Rectangle boundRect = polygon.getBoundingRectangle();
/*     */     
/*  81 */     if (density == -1.0F) density = boundRect.getWidth() / region.getRegionWidth();
/*     */     
/*  83 */     float regionAspectRatio = region.getRegionHeight() / region.getRegionWidth();
/*  84 */     this.cols = (int)Math.ceil(density);
/*  85 */     this.gridWidth = boundRect.getWidth() / density;
/*  86 */     this.gridHeight = regionAspectRatio * this.gridWidth;
/*  87 */     this.rows = (int)Math.ceil((boundRect.getHeight() / this.gridHeight));
/*     */     
/*  89 */     for (int col = 0; col < this.cols; col++) {
/*  90 */       for (int row = 0; row < this.rows; row++) {
/*  91 */         float[] verts = new float[8];
/*  92 */         int idx = 0;
/*  93 */         verts[idx++] = col * this.gridWidth;
/*  94 */         verts[idx++] = row * this.gridHeight;
/*  95 */         verts[idx++] = col * this.gridWidth;
/*  96 */         verts[idx++] = (row + 1) * this.gridHeight;
/*  97 */         verts[idx++] = (col + 1) * this.gridWidth;
/*  98 */         verts[idx++] = (row + 1) * this.gridHeight;
/*  99 */         verts[idx++] = (col + 1) * this.gridWidth;
/* 100 */         verts[idx] = row * this.gridHeight;
/* 101 */         tmpPoly.setVertices(verts);
/*     */         
/* 103 */         Intersector.intersectPolygons(polygon, tmpPoly, intersectionPoly);
/* 104 */         verts = intersectionPoly.getVertices();
/* 105 */         if (verts.length > 0) {
/* 106 */           this.parts.add(snapToGrid(verts));
/* 107 */           ShortArray arr = triangulator.computeTriangles(verts);
/* 108 */           this.indices.add(arr.toArray());
/*     */         }
/*     */         else {
/*     */           
/* 112 */           this.parts.add(null);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 117 */     buildVertices();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float[] snapToGrid(float[] vertices) {
/* 128 */     for (int i = 0; i < vertices.length; i += 2) {
/* 129 */       float numX = vertices[i] / this.gridWidth % 1.0F;
/* 130 */       float numY = vertices[i + 1] / this.gridHeight % 1.0F;
/* 131 */       if (numX > 0.99F || numX < 0.01F) {
/* 132 */         vertices[i] = this.gridWidth * Math.round(vertices[i] / this.gridWidth);
/*     */       }
/* 134 */       if (numY > 0.99F || numY < 0.01F) {
/* 135 */         vertices[i + 1] = this.gridHeight * Math.round(vertices[i + 1] / this.gridHeight);
/*     */       }
/*     */     } 
/*     */     
/* 139 */     return vertices;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private float[] offset(float[] vertices) {
/* 149 */     this.offset.set(vertices[0], vertices[1]); int i;
/* 150 */     for (i = 0; i < vertices.length - 1; i += 2) {
/* 151 */       if (this.offset.x > vertices[i]) {
/* 152 */         this.offset.x = vertices[i];
/*     */       }
/* 154 */       if (this.offset.y > vertices[i + 1]) {
/* 155 */         this.offset.y = vertices[i + 1];
/*     */       }
/*     */     } 
/* 158 */     for (i = 0; i < vertices.length; i += 2) {
/* 159 */       vertices[i] = vertices[i] - this.offset.x;
/* 160 */       vertices[i + 1] = vertices[i + 1] - this.offset.y;
/*     */     } 
/*     */     
/* 163 */     return vertices;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void buildVertices() {
/* 170 */     this.vertices.clear();
/* 171 */     for (int i = 0; i < this.parts.size; i++) {
/* 172 */       float[] verts = (float[])this.parts.get(i);
/* 173 */       if (verts != null) {
/*     */         
/* 175 */         float[] fullVerts = new float[5 * verts.length / 2];
/* 176 */         int idx = 0;
/*     */         
/* 178 */         int col = i / this.rows;
/* 179 */         int row = i % this.rows;
/*     */         
/* 181 */         for (int j = 0; j < verts.length; j += 2) {
/* 182 */           fullVerts[idx++] = verts[j] + this.offset.x + this.x;
/* 183 */           fullVerts[idx++] = verts[j + 1] + this.offset.y + this.y;
/*     */           
/* 185 */           fullVerts[idx++] = this.color.toFloatBits();
/*     */           
/* 187 */           float u = verts[j] % this.gridWidth / this.gridWidth;
/* 188 */           float v = verts[j + 1] % this.gridHeight / this.gridHeight;
/* 189 */           if (verts[j] == col * this.gridWidth) u = 0.0F; 
/* 190 */           if (verts[j] == (col + 1) * this.gridWidth) u = 1.0F; 
/* 191 */           if (verts[j + 1] == row * this.gridHeight) v = 0.0F; 
/* 192 */           if (verts[j + 1] == (row + 1) * this.gridHeight) v = 1.0F; 
/* 193 */           u = this.region.getU() + (this.region.getU2() - this.region.getU()) * u;
/* 194 */           v = this.region.getV() + (this.region.getV2() - this.region.getV()) * v;
/* 195 */           fullVerts[idx++] = u;
/* 196 */           fullVerts[idx++] = v;
/*     */         } 
/* 198 */         this.vertices.add(fullVerts);
/*     */       } 
/* 200 */     }  this.dirty = false;
/*     */   }
/*     */   
/*     */   public void draw(PolygonSpriteBatch batch) {
/* 204 */     if (this.dirty) {
/* 205 */       buildVertices();
/*     */     }
/* 207 */     for (int i = 0; i < this.vertices.size; i++) {
/* 208 */       batch.draw(this.region.getTexture(), (float[])this.vertices.get(i), 0, ((float[])this.vertices.get(i)).length, (short[])this.indices.get(i), 0, ((short[])this.indices.get(i)).length);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(Color color) {
/* 216 */     this.color = color;
/* 217 */     this.dirty = true;
/*     */   }
/*     */   
/*     */   public void setPosition(float x, float y) {
/* 221 */     this.x = x;
/* 222 */     this.y = y;
/* 223 */     this.dirty = true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\RepeatablePolygonSprite.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */