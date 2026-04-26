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
/*     */ public class ConvexHull
/*     */ {
/*  26 */   private final IntArray quicksortStack = new IntArray();
/*     */   private float[] sortedPoints;
/*  28 */   private final FloatArray hull = new FloatArray();
/*  29 */   private final IntArray indices = new IntArray();
/*  30 */   private final ShortArray originalIndices = new ShortArray(false, 0);
/*     */ 
/*     */   
/*     */   public FloatArray computePolygon(FloatArray points, boolean sorted) {
/*  34 */     return computePolygon(points.items, 0, points.size, sorted);
/*     */   }
/*     */ 
/*     */   
/*     */   public FloatArray computePolygon(float[] polygon, boolean sorted) {
/*  39 */     return computePolygon(polygon, 0, polygon.length, sorted);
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
/*     */   public FloatArray computePolygon(float[] points, int offset, int count, boolean sorted) {
/*  51 */     int end = offset + count;
/*     */     
/*  53 */     if (!sorted) {
/*  54 */       if (this.sortedPoints == null || this.sortedPoints.length < count) this.sortedPoints = new float[count]; 
/*  55 */       System.arraycopy(points, offset, this.sortedPoints, 0, count);
/*  56 */       points = this.sortedPoints;
/*  57 */       offset = 0;
/*  58 */       sort(points, count);
/*     */     } 
/*     */     
/*  61 */     FloatArray hull = this.hull;
/*  62 */     hull.clear();
/*     */     
/*     */     int i;
/*  65 */     for (i = offset; i < end; i += 2) {
/*  66 */       float x = points[i];
/*  67 */       float y = points[i + 1];
/*  68 */       while (hull.size >= 4 && ccw(x, y) <= 0.0F)
/*  69 */         hull.size -= 2; 
/*  70 */       hull.add(x);
/*  71 */       hull.add(y);
/*     */     } 
/*     */     
/*     */     int t;
/*  75 */     for (i = end - 4, t = hull.size + 2; i >= offset; i -= 2) {
/*  76 */       float x = points[i];
/*  77 */       float y = points[i + 1];
/*  78 */       while (hull.size >= t && ccw(x, y) <= 0.0F)
/*  79 */         hull.size -= 2; 
/*  80 */       hull.add(x);
/*  81 */       hull.add(y);
/*     */     } 
/*     */     
/*  84 */     return hull;
/*     */   }
/*     */ 
/*     */   
/*     */   public IntArray computeIndices(FloatArray points, boolean sorted, boolean yDown) {
/*  89 */     return computeIndices(points.items, 0, points.size, sorted, yDown);
/*     */   }
/*     */ 
/*     */   
/*     */   public IntArray computeIndices(float[] polygon, boolean sorted, boolean yDown) {
/*  94 */     return computeIndices(polygon, 0, polygon.length, sorted, yDown);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public IntArray computeIndices(float[] points, int offset, int count, boolean sorted, boolean yDown) {
/* 100 */     if (count > 32767) throw new IllegalArgumentException("count must be <= 32767"); 
/* 101 */     int end = offset + count;
/*     */     
/* 103 */     if (!sorted) {
/* 104 */       if (this.sortedPoints == null || this.sortedPoints.length < count) this.sortedPoints = new float[count]; 
/* 105 */       System.arraycopy(points, offset, this.sortedPoints, 0, count);
/* 106 */       points = this.sortedPoints;
/* 107 */       offset = 0;
/* 108 */       sortWithIndices(points, count, yDown);
/*     */     } 
/*     */     
/* 111 */     IntArray indices = this.indices;
/* 112 */     indices.clear();
/*     */     
/* 114 */     FloatArray hull = this.hull;
/* 115 */     hull.clear();
/*     */     
/*     */     int i, index;
/* 118 */     for (i = offset, index = i / 2; i < end; i += 2, index++) {
/* 119 */       float x = points[i];
/* 120 */       float y = points[i + 1];
/* 121 */       while (hull.size >= 4 && ccw(x, y) <= 0.0F) {
/* 122 */         hull.size -= 2;
/* 123 */         indices.size--;
/*     */       } 
/* 125 */       hull.add(x);
/* 126 */       hull.add(y);
/* 127 */       indices.add(index);
/*     */     } 
/*     */     
/*     */     int t;
/* 131 */     for (i = end - 4, index = i / 2, t = hull.size + 2; i >= offset; i -= 2, index--) {
/* 132 */       float x = points[i];
/* 133 */       float y = points[i + 1];
/* 134 */       while (hull.size >= t && ccw(x, y) <= 0.0F) {
/* 135 */         hull.size -= 2;
/* 136 */         indices.size--;
/*     */       } 
/* 138 */       hull.add(x);
/* 139 */       hull.add(y);
/* 140 */       indices.add(index);
/*     */     } 
/*     */ 
/*     */     
/* 144 */     if (!sorted) {
/* 145 */       short[] originalIndicesArray = this.originalIndices.items;
/* 146 */       int[] indicesArray = indices.items;
/* 147 */       for (int j = 0, n = indices.size; j < n; j++) {
/* 148 */         indicesArray[j] = originalIndicesArray[indicesArray[j]];
/*     */       }
/*     */     } 
/* 151 */     return indices;
/*     */   }
/*     */ 
/*     */   
/*     */   private float ccw(float p3x, float p3y) {
/* 156 */     FloatArray hull = this.hull;
/* 157 */     int size = hull.size;
/* 158 */     float p1x = hull.get(size - 4);
/* 159 */     float p1y = hull.get(size - 3);
/* 160 */     float p2x = hull.get(size - 2);
/* 161 */     float p2y = hull.peek();
/* 162 */     return (p2x - p1x) * (p3y - p1y) - (p2y - p1y) * (p3x - p1x);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void sort(float[] values, int count) {
/* 168 */     int lower = 0;
/* 169 */     int upper = count - 1;
/* 170 */     IntArray stack = this.quicksortStack;
/* 171 */     stack.add(lower);
/* 172 */     stack.add(upper - 1);
/* 173 */     while (stack.size > 0) {
/* 174 */       upper = stack.pop();
/* 175 */       lower = stack.pop();
/* 176 */       if (upper <= lower)
/* 177 */         continue;  int i = quicksortPartition(values, lower, upper);
/* 178 */       if (i - lower > upper - i) {
/* 179 */         stack.add(lower);
/* 180 */         stack.add(i - 2);
/*     */       } 
/* 182 */       stack.add(i + 2);
/* 183 */       stack.add(upper);
/* 184 */       if (upper - i >= i - lower) {
/* 185 */         stack.add(lower);
/* 186 */         stack.add(i - 2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private int quicksortPartition(float[] values, int lower, int upper) {
/* 192 */     float x = values[lower];
/* 193 */     float y = values[lower + 1];
/* 194 */     int up = upper;
/* 195 */     int down = lower;
/*     */     
/* 197 */     while (down < up) {
/* 198 */       while (down < up && values[down] <= x)
/* 199 */         down += 2; 
/* 200 */       while (values[up] > x || (values[up] == x && values[up + 1] < y))
/* 201 */         up -= 2; 
/* 202 */       if (down < up) {
/* 203 */         float temp = values[down];
/* 204 */         values[down] = values[up];
/* 205 */         values[up] = temp;
/*     */         
/* 207 */         temp = values[down + 1];
/* 208 */         values[down + 1] = values[up + 1];
/* 209 */         values[up + 1] = temp;
/*     */       } 
/*     */     } 
/* 212 */     if (x > values[up] || (x == values[up] && y < values[up + 1])) {
/* 213 */       values[lower] = values[up];
/* 214 */       values[up] = x;
/*     */       
/* 216 */       values[lower + 1] = values[up + 1];
/* 217 */       values[up + 1] = y;
/*     */     } 
/* 219 */     return up;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void sortWithIndices(float[] values, int count, boolean yDown) {
/* 225 */     int pointCount = count / 2;
/* 226 */     this.originalIndices.clear();
/* 227 */     this.originalIndices.ensureCapacity(pointCount);
/* 228 */     short[] originalIndicesArray = this.originalIndices.items; short i;
/* 229 */     for (i = 0; i < pointCount; i = (short)(i + 1)) {
/* 230 */       originalIndicesArray[i] = i;
/*     */     }
/* 232 */     int lower = 0;
/* 233 */     int upper = count - 1;
/* 234 */     IntArray stack = this.quicksortStack;
/* 235 */     stack.add(lower);
/* 236 */     stack.add(upper - 1);
/* 237 */     while (stack.size > 0) {
/* 238 */       upper = stack.pop();
/* 239 */       lower = stack.pop();
/* 240 */       if (upper <= lower)
/* 241 */         continue;  int j = quicksortPartitionWithIndices(values, lower, upper, yDown, originalIndicesArray);
/* 242 */       if (j - lower > upper - j) {
/* 243 */         stack.add(lower);
/* 244 */         stack.add(j - 2);
/*     */       } 
/* 246 */       stack.add(j + 2);
/* 247 */       stack.add(upper);
/* 248 */       if (upper - j >= j - lower) {
/* 249 */         stack.add(lower);
/* 250 */         stack.add(j - 2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int quicksortPartitionWithIndices(float[] values, int lower, int upper, boolean yDown, short[] originalIndices) {
/* 257 */     float x = values[lower];
/* 258 */     float y = values[lower + 1];
/* 259 */     int up = upper;
/* 260 */     int down = lower;
/*     */ 
/*     */     
/* 263 */     while (down < up) {
/* 264 */       while (down < up && values[down] <= x)
/* 265 */         down += 2; 
/* 266 */       if (yDown) {
/* 267 */         while (values[up] > x || (values[up] == x && values[up + 1] < y))
/* 268 */           up -= 2; 
/*     */       } else {
/* 270 */         while (values[up] > x || (values[up] == x && values[up + 1] > y))
/* 271 */           up -= 2; 
/*     */       } 
/* 273 */       if (down < up) {
/* 274 */         float temp = values[down];
/* 275 */         values[down] = values[up];
/* 276 */         values[up] = temp;
/*     */         
/* 278 */         temp = values[down + 1];
/* 279 */         values[down + 1] = values[up + 1];
/* 280 */         values[up + 1] = temp;
/*     */         
/* 282 */         short tempIndex = originalIndices[down / 2];
/* 283 */         originalIndices[down / 2] = originalIndices[up / 2];
/* 284 */         originalIndices[up / 2] = tempIndex;
/*     */       } 
/*     */     } 
/* 287 */     if (x > values[up] || (x == values[up] && (yDown ? (y < values[up + 1]) : (y > values[up + 1])))) {
/* 288 */       values[lower] = values[up];
/* 289 */       values[up] = x;
/*     */       
/* 291 */       values[lower + 1] = values[up + 1];
/* 292 */       values[up + 1] = y;
/*     */       
/* 294 */       short tempIndex = originalIndices[lower / 2];
/* 295 */       originalIndices[lower / 2] = originalIndices[up / 2];
/* 296 */       originalIndices[up / 2] = tempIndex;
/*     */     } 
/* 298 */     return up;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\ConvexHull.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */