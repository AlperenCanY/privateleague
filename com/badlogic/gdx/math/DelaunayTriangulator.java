/*     */ package com.badlogic.gdx.math;
/*     */ 
/*     */ import com.badlogic.gdx.utils.BooleanArray;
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
/*     */ public class DelaunayTriangulator
/*     */ {
/*     */   private static final float EPSILON = 1.0E-6F;
/*     */   private static final int INSIDE = 0;
/*     */   private static final int COMPLETE = 1;
/*     */   private static final int INCOMPLETE = 2;
/*  32 */   private final IntArray quicksortStack = new IntArray();
/*     */   private float[] sortedPoints;
/*  34 */   private final ShortArray triangles = new ShortArray(false, 16);
/*  35 */   private final ShortArray originalIndices = new ShortArray(false, 0);
/*  36 */   private final IntArray edges = new IntArray();
/*  37 */   private final BooleanArray complete = new BooleanArray(false, 16);
/*  38 */   private final float[] superTriangle = new float[6];
/*  39 */   private final Vector2 centroid = new Vector2();
/*     */ 
/*     */   
/*     */   public ShortArray computeTriangles(FloatArray points, boolean sorted) {
/*  43 */     return computeTriangles(points.items, 0, points.size, sorted);
/*     */   }
/*     */ 
/*     */   
/*     */   public ShortArray computeTriangles(float[] polygon, boolean sorted) {
/*  48 */     return computeTriangles(polygon, 0, polygon.length, sorted);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortArray computeTriangles(float[] points, int offset, int count, boolean sorted) {
/*  59 */     if (count > 32767) throw new IllegalArgumentException("count must be <= 32767"); 
/*  60 */     ShortArray triangles = this.triangles;
/*  61 */     triangles.clear();
/*  62 */     if (count < 6) return triangles; 
/*  63 */     triangles.ensureCapacity(count);
/*     */     
/*  65 */     if (!sorted) {
/*  66 */       if (this.sortedPoints == null || this.sortedPoints.length < count) this.sortedPoints = new float[count]; 
/*  67 */       System.arraycopy(points, offset, this.sortedPoints, 0, count);
/*  68 */       points = this.sortedPoints;
/*  69 */       offset = 0;
/*  70 */       sort(points, count);
/*     */     } 
/*     */     
/*  73 */     int end = offset + count;
/*     */ 
/*     */     
/*  76 */     float xmin = points[0], ymin = points[1];
/*  77 */     float xmax = xmin, ymax = ymin;
/*  78 */     for (int i = offset + 2; i < end; i++) {
/*  79 */       float value = points[i];
/*  80 */       if (value < xmin) xmin = value; 
/*  81 */       if (value > xmax) xmax = value; 
/*  82 */       i++;
/*  83 */       value = points[i];
/*  84 */       if (value < ymin) ymin = value; 
/*  85 */       if (value > ymax) ymax = value; 
/*     */     } 
/*  87 */     float dx = xmax - xmin, dy = ymax - ymin;
/*  88 */     float dmax = ((dx > dy) ? dx : dy) * 20.0F;
/*  89 */     float xmid = (xmax + xmin) / 2.0F, ymid = (ymax + ymin) / 2.0F;
/*     */ 
/*     */     
/*  92 */     float[] superTriangle = this.superTriangle;
/*  93 */     superTriangle[0] = xmid - dmax;
/*  94 */     superTriangle[1] = ymid - dmax;
/*  95 */     superTriangle[2] = xmid;
/*  96 */     superTriangle[3] = ymid + dmax;
/*  97 */     superTriangle[4] = xmid + dmax;
/*  98 */     superTriangle[5] = ymid - dmax;
/*     */     
/* 100 */     IntArray edges = this.edges;
/* 101 */     edges.ensureCapacity(count / 2);
/*     */     
/* 103 */     BooleanArray complete = this.complete;
/* 104 */     complete.clear();
/* 105 */     complete.ensureCapacity(count);
/*     */ 
/*     */     
/* 108 */     triangles.add(end);
/* 109 */     triangles.add(end + 2);
/* 110 */     triangles.add(end + 4);
/* 111 */     complete.add(false);
/*     */ 
/*     */     
/* 114 */     for (int pointIndex = offset; pointIndex < end; pointIndex += 2) {
/* 115 */       float x = points[pointIndex], y = points[pointIndex + 1];
/*     */ 
/*     */       
/* 118 */       short[] arrayOfShort = triangles.items;
/* 119 */       boolean[] completeArray = complete.items;
/* 120 */       for (int triangleIndex = triangles.size - 1; triangleIndex >= 0; triangleIndex -= 3) {
/* 121 */         int completeIndex = triangleIndex / 3;
/* 122 */         if (!completeArray[completeIndex]) {
/* 123 */           float x1, y1, x2, y2, x3, y3; int p1 = arrayOfShort[triangleIndex - 2];
/* 124 */           int p2 = arrayOfShort[triangleIndex - 1];
/* 125 */           int p3 = arrayOfShort[triangleIndex];
/*     */           
/* 127 */           if (p1 >= end) {
/* 128 */             int m = p1 - end;
/* 129 */             x1 = superTriangle[m];
/* 130 */             y1 = superTriangle[m + 1];
/*     */           } else {
/* 132 */             x1 = points[p1];
/* 133 */             y1 = points[p1 + 1];
/*     */           } 
/* 135 */           if (p2 >= end) {
/* 136 */             int m = p2 - end;
/* 137 */             x2 = superTriangle[m];
/* 138 */             y2 = superTriangle[m + 1];
/*     */           } else {
/* 140 */             x2 = points[p2];
/* 141 */             y2 = points[p2 + 1];
/*     */           } 
/* 143 */           if (p3 >= end) {
/* 144 */             int m = p3 - end;
/* 145 */             x3 = superTriangle[m];
/* 146 */             y3 = superTriangle[m + 1];
/*     */           } else {
/* 148 */             x3 = points[p3];
/* 149 */             y3 = points[p3 + 1];
/*     */           } 
/* 151 */           switch (circumCircle(x, y, x1, y1, x2, y2, x3, y3)) {
/*     */             case 1:
/* 153 */               completeArray[completeIndex] = true;
/*     */               break;
/*     */             case 0:
/* 156 */               edges.add(p1, p2, p2, p3);
/* 157 */               edges.add(p3, p1);
/*     */               
/* 159 */               triangles.removeRange(triangleIndex - 2, triangleIndex);
/* 160 */               complete.removeIndex(completeIndex);
/*     */               break;
/*     */           } 
/*     */         } 
/*     */       } 
/* 165 */       int[] edgesArray = edges.items;
/* 166 */       for (int k = 0, n = edges.size; k < n; k += 2) {
/*     */         
/* 168 */         int p1 = edgesArray[k];
/* 169 */         if (p1 != -1) {
/* 170 */           int p2 = edgesArray[k + 1];
/* 171 */           boolean skip = false;
/* 172 */           for (int ii = k + 2; ii < n; ii += 2) {
/* 173 */             if (p1 == edgesArray[ii + 1] && p2 == edgesArray[ii]) {
/* 174 */               skip = true;
/* 175 */               edgesArray[ii] = -1;
/*     */             } 
/*     */           } 
/* 178 */           if (!skip)
/*     */           
/*     */           { 
/* 181 */             triangles.add(p1);
/* 182 */             triangles.add(edgesArray[k + 1]);
/* 183 */             triangles.add(pointIndex);
/* 184 */             complete.add(false); } 
/*     */         } 
/* 186 */       }  edges.clear();
/*     */     } 
/*     */ 
/*     */     
/* 190 */     short[] trianglesArray = triangles.items; int j;
/* 191 */     for (j = triangles.size - 1; j >= 0; j -= 3) {
/* 192 */       if (trianglesArray[j] >= end || trianglesArray[j - 1] >= end || trianglesArray[j - 2] >= end) {
/* 193 */         triangles.removeIndex(j);
/* 194 */         triangles.removeIndex(j - 1);
/* 195 */         triangles.removeIndex(j - 2);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 200 */     if (!sorted) {
/* 201 */       short[] originalIndicesArray = this.originalIndices.items;
/* 202 */       for (int k = 0, n = triangles.size; k < n; k++) {
/* 203 */         trianglesArray[k] = (short)(originalIndicesArray[trianglesArray[k] / 2] * 2);
/*     */       }
/*     */     } 
/*     */     
/* 207 */     if (offset == 0) {
/* 208 */       int n; for (j = 0, n = triangles.size; j < n; j++)
/* 209 */         trianglesArray[j] = (short)(trianglesArray[j] / 2); 
/*     */     } else {
/* 211 */       int n; for (j = 0, n = triangles.size; j < n; j++) {
/* 212 */         trianglesArray[j] = (short)((trianglesArray[j] - offset) / 2);
/*     */       }
/*     */     } 
/* 215 */     return triangles;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private int circumCircle(float xp, float yp, float x1, float y1, float x2, float y2, float x3, float y3) {
/* 223 */     float xc, yc, y1y2 = Math.abs(y1 - y2);
/* 224 */     float y2y3 = Math.abs(y2 - y3);
/* 225 */     if (y1y2 < 1.0E-6F) {
/* 226 */       if (y2y3 < 1.0E-6F) return 2; 
/* 227 */       float m2 = -(x3 - x2) / (y3 - y2);
/* 228 */       float mx2 = (x2 + x3) / 2.0F;
/* 229 */       float my2 = (y2 + y3) / 2.0F;
/* 230 */       xc = (x2 + x1) / 2.0F;
/* 231 */       yc = m2 * (xc - mx2) + my2;
/*     */     } else {
/* 233 */       float m1 = -(x2 - x1) / (y2 - y1);
/* 234 */       float mx1 = (x1 + x2) / 2.0F;
/* 235 */       float my1 = (y1 + y2) / 2.0F;
/* 236 */       if (y2y3 < 1.0E-6F) {
/* 237 */         xc = (x3 + x2) / 2.0F;
/* 238 */         yc = m1 * (xc - mx1) + my1;
/*     */       } else {
/* 240 */         float m2 = -(x3 - x2) / (y3 - y2);
/* 241 */         float mx2 = (x2 + x3) / 2.0F;
/* 242 */         float my2 = (y2 + y3) / 2.0F;
/* 243 */         xc = (m1 * mx1 - m2 * mx2 + my2 - my1) / (m1 - m2);
/* 244 */         yc = m1 * (xc - mx1) + my1;
/*     */       } 
/*     */     } 
/*     */     
/* 248 */     float dx = x2 - xc;
/* 249 */     float dy = y2 - yc;
/* 250 */     float rsqr = dx * dx + dy * dy;
/*     */     
/* 252 */     dx = xp - xc;
/* 253 */     dx *= dx;
/* 254 */     dy = yp - yc;
/* 255 */     if (dx + dy * dy - rsqr <= 1.0E-6F) return 0; 
/* 256 */     return (xp > xc && dx > rsqr) ? 1 : 2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void sort(float[] values, int count) {
/* 262 */     int pointCount = count / 2;
/* 263 */     this.originalIndices.clear();
/* 264 */     this.originalIndices.ensureCapacity(pointCount);
/* 265 */     short[] originalIndicesArray = this.originalIndices.items; short i;
/* 266 */     for (i = 0; i < pointCount; i = (short)(i + 1)) {
/* 267 */       originalIndicesArray[i] = i;
/*     */     }
/* 269 */     int lower = 0;
/* 270 */     int upper = count - 1;
/* 271 */     IntArray stack = this.quicksortStack;
/* 272 */     stack.add(lower);
/* 273 */     stack.add(upper - 1);
/* 274 */     while (stack.size > 0) {
/* 275 */       upper = stack.pop();
/* 276 */       lower = stack.pop();
/* 277 */       if (upper <= lower)
/* 278 */         continue;  int j = quicksortPartition(values, lower, upper, originalIndicesArray);
/* 279 */       if (j - lower > upper - j) {
/* 280 */         stack.add(lower);
/* 281 */         stack.add(j - 2);
/*     */       } 
/* 283 */       stack.add(j + 2);
/* 284 */       stack.add(upper);
/* 285 */       if (upper - j >= j - lower) {
/* 286 */         stack.add(lower);
/* 287 */         stack.add(j - 2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private int quicksortPartition(float[] values, int lower, int upper, short[] originalIndices) {
/* 293 */     float value = values[lower];
/* 294 */     int up = upper;
/* 295 */     int down = lower + 2;
/*     */ 
/*     */     
/* 298 */     while (down < up) {
/* 299 */       while (down < up && values[down] <= value)
/* 300 */         down += 2; 
/* 301 */       while (values[up] > value)
/* 302 */         up -= 2; 
/* 303 */       if (down < up) {
/* 304 */         float tempValue = values[down];
/* 305 */         values[down] = values[up];
/* 306 */         values[up] = tempValue;
/*     */         
/* 308 */         tempValue = values[down + 1];
/* 309 */         values[down + 1] = values[up + 1];
/* 310 */         values[up + 1] = tempValue;
/*     */         
/* 312 */         short tempIndex = originalIndices[down / 2];
/* 313 */         originalIndices[down / 2] = originalIndices[up / 2];
/* 314 */         originalIndices[up / 2] = tempIndex;
/*     */       } 
/*     */     } 
/* 317 */     if (value > values[up]) {
/* 318 */       values[lower] = values[up];
/* 319 */       values[up] = value;
/*     */       
/* 321 */       float tempValue = values[lower + 1];
/* 322 */       values[lower + 1] = values[up + 1];
/* 323 */       values[up + 1] = tempValue;
/*     */       
/* 325 */       short tempIndex = originalIndices[lower / 2];
/* 326 */       originalIndices[lower / 2] = originalIndices[up / 2];
/* 327 */       originalIndices[up / 2] = tempIndex;
/*     */     } 
/* 329 */     return up;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void trim(ShortArray triangles, float[] points, float[] hull, int offset, int count) {
/* 335 */     short[] trianglesArray = triangles.items;
/* 336 */     for (int i = triangles.size - 1; i >= 0; i -= 3) {
/* 337 */       int p1 = trianglesArray[i - 2] * 2;
/* 338 */       int p2 = trianglesArray[i - 1] * 2;
/* 339 */       int p3 = trianglesArray[i] * 2;
/* 340 */       GeometryUtils.triangleCentroid(points[p1], points[p1 + 1], points[p2], points[p2 + 1], points[p3], points[p3 + 1], this.centroid);
/*     */       
/* 342 */       if (!Intersector.isPointInPolygon(hull, offset, count, this.centroid.x, this.centroid.y)) {
/* 343 */         triangles.removeIndex(i);
/* 344 */         triangles.removeIndex(i - 1);
/* 345 */         triangles.removeIndex(i - 2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\DelaunayTriangulator.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */