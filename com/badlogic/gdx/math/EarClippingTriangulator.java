/*     */ package com.badlogic.gdx.math;
/*     */ 
/*     */ import com.badlogic.gdx.utils.FloatArray;
/*     */ import com.badlogic.gdx.utils.IntArray;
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
/*     */ public class EarClippingTriangulator
/*     */ {
/*     */   private static final int CONCAVE = -1;
/*     */   private static final int CONVEX = 1;
/*  46 */   private final ShortArray indicesArray = new ShortArray();
/*     */   private short[] indices;
/*     */   private float[] vertices;
/*     */   private int vertexCount;
/*  50 */   private final IntArray vertexTypes = new IntArray();
/*  51 */   private final ShortArray triangles = new ShortArray();
/*     */ 
/*     */   
/*     */   public ShortArray computeTriangles(FloatArray vertices) {
/*  55 */     return computeTriangles(vertices.items, 0, vertices.size);
/*     */   }
/*     */ 
/*     */   
/*     */   public ShortArray computeTriangles(float[] vertices) {
/*  60 */     return computeTriangles(vertices, 0, vertices.length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortArray computeTriangles(float[] vertices, int offset, int count) {
/*  68 */     this.vertices = vertices;
/*  69 */     int vertexCount = this.vertexCount = count / 2;
/*  70 */     int vertexOffset = offset / 2;
/*     */     
/*  72 */     ShortArray indicesArray = this.indicesArray;
/*  73 */     indicesArray.clear();
/*  74 */     indicesArray.ensureCapacity(vertexCount);
/*  75 */     indicesArray.size = vertexCount;
/*  76 */     short[] indices = this.indices = indicesArray.items;
/*  77 */     if (GeometryUtils.isClockwise(vertices, offset, count)) {
/*  78 */       short s; for (s = 0; s < vertexCount; s = (short)(s + 1))
/*  79 */         indices[s] = (short)(vertexOffset + s); 
/*     */     } else {
/*  81 */       for (int j = 0, k = vertexCount - 1; j < vertexCount; j++) {
/*  82 */         indices[j] = (short)(vertexOffset + k - j);
/*     */       }
/*     */     } 
/*  85 */     IntArray vertexTypes = this.vertexTypes;
/*  86 */     vertexTypes.clear();
/*  87 */     vertexTypes.ensureCapacity(vertexCount);
/*  88 */     for (int i = 0, n = vertexCount; i < n; i++) {
/*  89 */       vertexTypes.add(classifyVertex(i));
/*     */     }
/*     */     
/*  92 */     ShortArray triangles = this.triangles;
/*  93 */     triangles.clear();
/*  94 */     triangles.ensureCapacity(Math.max(0, vertexCount - 2) * 3);
/*  95 */     triangulate();
/*  96 */     return triangles;
/*     */   }
/*     */   
/*     */   private void triangulate() {
/* 100 */     int[] vertexTypes = this.vertexTypes.items;
/*     */     
/* 102 */     while (this.vertexCount > 3) {
/* 103 */       int earTipIndex = findEarTip();
/* 104 */       cutEarTip(earTipIndex);
/*     */ 
/*     */       
/* 107 */       int previousIndex = previousIndex(earTipIndex);
/* 108 */       int nextIndex = (earTipIndex == this.vertexCount) ? 0 : earTipIndex;
/* 109 */       vertexTypes[previousIndex] = classifyVertex(previousIndex);
/* 110 */       vertexTypes[nextIndex] = classifyVertex(nextIndex);
/*     */     } 
/*     */     
/* 113 */     if (this.vertexCount == 3) {
/* 114 */       ShortArray triangles = this.triangles;
/* 115 */       short[] indices = this.indices;
/* 116 */       triangles.add(indices[0]);
/* 117 */       triangles.add(indices[1]);
/* 118 */       triangles.add(indices[2]);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int classifyVertex(int index) {
/* 124 */     short[] indices = this.indices;
/* 125 */     int previous = indices[previousIndex(index)] * 2;
/* 126 */     int current = indices[index] * 2;
/* 127 */     int next = indices[nextIndex(index)] * 2;
/* 128 */     float[] vertices = this.vertices;
/* 129 */     return computeSpannedAreaSign(vertices[previous], vertices[previous + 1], vertices[current], vertices[current + 1], vertices[next], vertices[next + 1]);
/*     */   }
/*     */ 
/*     */   
/*     */   private int findEarTip() {
/* 134 */     int vertexCount = this.vertexCount;
/* 135 */     for (int i = 0; i < vertexCount; i++) {
/* 136 */       if (isEarTip(i)) return i;
/*     */     
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 145 */     int[] vertexTypes = this.vertexTypes.items;
/* 146 */     for (int j = 0; j < vertexCount; j++) {
/* 147 */       if (vertexTypes[j] != -1) return j; 
/* 148 */     }  return 0;
/*     */   }
/*     */   
/*     */   private boolean isEarTip(int earTipIndex) {
/* 152 */     int[] vertexTypes = this.vertexTypes.items;
/* 153 */     if (vertexTypes[earTipIndex] == -1) return false;
/*     */     
/* 155 */     int previousIndex = previousIndex(earTipIndex);
/* 156 */     int nextIndex = nextIndex(earTipIndex);
/* 157 */     short[] indices = this.indices;
/* 158 */     int p1 = indices[previousIndex] * 2;
/* 159 */     int p2 = indices[earTipIndex] * 2;
/* 160 */     int p3 = indices[nextIndex] * 2;
/* 161 */     float[] vertices = this.vertices;
/* 162 */     float p1x = vertices[p1], p1y = vertices[p1 + 1];
/* 163 */     float p2x = vertices[p2], p2y = vertices[p2 + 1];
/* 164 */     float p3x = vertices[p3], p3y = vertices[p3 + 1];
/*     */     
/*     */     int i;
/*     */     
/* 168 */     for (i = nextIndex(nextIndex); i != previousIndex; i = nextIndex(i)) {
/*     */ 
/*     */       
/* 171 */       if (vertexTypes[i] != 1) {
/* 172 */         int v = indices[i] * 2;
/* 173 */         float vx = vertices[v];
/* 174 */         float vy = vertices[v + 1];
/*     */ 
/*     */ 
/*     */         
/* 178 */         if (computeSpannedAreaSign(p3x, p3y, p1x, p1y, vx, vy) >= 0 && 
/* 179 */           computeSpannedAreaSign(p1x, p1y, p2x, p2y, vx, vy) >= 0 && 
/* 180 */           computeSpannedAreaSign(p2x, p2y, p3x, p3y, vx, vy) >= 0) return false;
/*     */       
/*     */       } 
/*     */     } 
/*     */     
/* 185 */     return true;
/*     */   }
/*     */   
/*     */   private void cutEarTip(int earTipIndex) {
/* 189 */     short[] indices = this.indices;
/* 190 */     ShortArray triangles = this.triangles;
/*     */     
/* 192 */     triangles.add(indices[previousIndex(earTipIndex)]);
/* 193 */     triangles.add(indices[earTipIndex]);
/* 194 */     triangles.add(indices[nextIndex(earTipIndex)]);
/*     */     
/* 196 */     this.indicesArray.removeIndex(earTipIndex);
/* 197 */     this.vertexTypes.removeIndex(earTipIndex);
/* 198 */     this.vertexCount--;
/*     */   }
/*     */   
/*     */   private int previousIndex(int index) {
/* 202 */     return ((index == 0) ? this.vertexCount : index) - 1;
/*     */   }
/*     */   
/*     */   private int nextIndex(int index) {
/* 206 */     return (index + 1) % this.vertexCount;
/*     */   }
/*     */   
/*     */   private static int computeSpannedAreaSign(float p1x, float p1y, float p2x, float p2y, float p3x, float p3y) {
/* 210 */     float area = p1x * (p3y - p2y);
/* 211 */     area += p2x * (p1y - p3y);
/* 212 */     area += p3x * (p2y - p1y);
/* 213 */     return (int)Math.signum(area);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\EarClippingTriangulator.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */