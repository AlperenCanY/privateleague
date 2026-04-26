/*     */ package com.badlogic.gdx.math;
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
/*     */ public final class GeometryUtils
/*     */ {
/*  25 */   private static final Vector2 tmp1 = new Vector2(), tmp2 = new Vector2(), tmp3 = new Vector2();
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
/*     */   public static Vector2 toBarycoord(Vector2 p, Vector2 a, Vector2 b, Vector2 c, Vector2 barycentricOut) {
/*  42 */     Vector2 v0 = tmp1.set(b).sub(a);
/*  43 */     Vector2 v1 = tmp2.set(c).sub(a);
/*  44 */     Vector2 v2 = tmp3.set(p).sub(a);
/*  45 */     float d00 = v0.dot(v0);
/*  46 */     float d01 = v0.dot(v1);
/*  47 */     float d11 = v1.dot(v1);
/*  48 */     float d20 = v2.dot(v0);
/*  49 */     float d21 = v2.dot(v1);
/*  50 */     float denom = d00 * d11 - d01 * d01;
/*  51 */     barycentricOut.x = (d11 * d20 - d01 * d21) / denom;
/*  52 */     barycentricOut.y = (d00 * d21 - d01 * d20) / denom;
/*  53 */     return barycentricOut;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean barycoordInsideTriangle(Vector2 barycentric) {
/*  58 */     return (barycentric.x >= 0.0F && barycentric.y >= 0.0F && barycentric.x + barycentric.y <= 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Vector2 fromBarycoord(Vector2 barycentric, Vector2 a, Vector2 b, Vector2 c, Vector2 interpolatedOut) {
/*  64 */     float u = 1.0F - barycentric.x - barycentric.y;
/*  65 */     interpolatedOut.x = u * a.x + barycentric.x * b.x + barycentric.y * c.x;
/*  66 */     interpolatedOut.y = u * a.y + barycentric.x * b.y + barycentric.y * c.y;
/*  67 */     return interpolatedOut;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static float fromBarycoord(Vector2 barycentric, float a, float b, float c) {
/*  73 */     float u = 1.0F - barycentric.x - barycentric.y;
/*  74 */     return u * a + barycentric.x * b + barycentric.y * c;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float lowestPositiveRoot(float a, float b, float c) {
/*  84 */     float det = b * b - 4.0F * a * c;
/*  85 */     if (det < 0.0F) return Float.NaN;
/*     */     
/*  87 */     float sqrtD = (float)Math.sqrt(det);
/*  88 */     float invA = 1.0F / 2.0F * a;
/*  89 */     float r1 = (-b - sqrtD) * invA;
/*  90 */     float r2 = (-b + sqrtD) * invA;
/*     */     
/*  92 */     if (r1 > r2) {
/*  93 */       float tmp = r2;
/*  94 */       r2 = r1;
/*  95 */       r1 = tmp;
/*     */     } 
/*     */     
/*  98 */     if (r1 > 0.0F) return r1; 
/*  99 */     if (r2 > 0.0F) return r2; 
/* 100 */     return Float.NaN;
/*     */   }
/*     */   
/*     */   public static boolean colinear(float x1, float y1, float x2, float y2, float x3, float y3) {
/* 104 */     float dx21 = x2 - x1, dy21 = y2 - y1;
/* 105 */     float dx32 = x3 - x2, dy32 = y3 - y2;
/* 106 */     float det = dx32 * dy21 - dx21 * dy32;
/* 107 */     return (Math.abs(det) < 1.0E-6F);
/*     */   }
/*     */   
/*     */   public static Vector2 triangleCentroid(float x1, float y1, float x2, float y2, float x3, float y3, Vector2 centroid) {
/* 111 */     centroid.x = (x1 + x2 + x3) / 3.0F;
/* 112 */     centroid.y = (y1 + y2 + y3) / 3.0F;
/* 113 */     return centroid;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Vector2 triangleCircumcenter(float x1, float y1, float x2, float y2, float x3, float y3, Vector2 circumcenter) {
/* 118 */     float dx21 = x2 - x1, dy21 = y2 - y1;
/* 119 */     float dx32 = x3 - x2, dy32 = y3 - y2;
/* 120 */     float dx13 = x1 - x3, dy13 = y1 - y3;
/* 121 */     float det = dx32 * dy21 - dx21 * dy32;
/* 122 */     if (Math.abs(det) < 1.0E-6F)
/* 123 */       throw new IllegalArgumentException("Triangle points must not be colinear."); 
/* 124 */     det *= 2.0F;
/* 125 */     float sqr1 = x1 * x1 + y1 * y1, sqr2 = x2 * x2 + y2 * y2, sqr3 = x3 * x3 + y3 * y3;
/* 126 */     circumcenter.set((sqr1 * dy32 + sqr2 * dy13 + sqr3 * dy21) / det, -(sqr1 * dx32 + sqr2 * dx13 + sqr3 * dx21) / det);
/* 127 */     return circumcenter;
/*     */   }
/*     */   
/*     */   public static float triangleCircumradius(float x1, float y1, float x2, float y2, float x3, float y3) {
/*     */     float x, y;
/* 132 */     if (Math.abs(y2 - y1) < 1.0E-6F) {
/* 133 */       float m2 = -(x3 - x2) / (y3 - y2);
/* 134 */       float mx2 = (x2 + x3) / 2.0F;
/* 135 */       float my2 = (y2 + y3) / 2.0F;
/* 136 */       x = (x2 + x1) / 2.0F;
/* 137 */       y = m2 * (x - mx2) + my2;
/* 138 */     } else if (Math.abs(y3 - y2) < 1.0E-6F) {
/* 139 */       float m1 = -(x2 - x1) / (y2 - y1);
/* 140 */       float mx1 = (x1 + x2) / 2.0F;
/* 141 */       float my1 = (y1 + y2) / 2.0F;
/* 142 */       x = (x3 + x2) / 2.0F;
/* 143 */       y = m1 * (x - mx1) + my1;
/*     */     } else {
/* 145 */       float m1 = -(x2 - x1) / (y2 - y1);
/* 146 */       float m2 = -(x3 - x2) / (y3 - y2);
/* 147 */       float mx1 = (x1 + x2) / 2.0F;
/* 148 */       float mx2 = (x2 + x3) / 2.0F;
/* 149 */       float my1 = (y1 + y2) / 2.0F;
/* 150 */       float my2 = (y2 + y3) / 2.0F;
/* 151 */       x = (m1 * mx1 - m2 * mx2 + my2 - my1) / (m1 - m2);
/* 152 */       y = m1 * (x - mx1) + my1;
/*     */     } 
/* 154 */     float dx = x1 - x, dy = y1 - y;
/* 155 */     return (float)Math.sqrt((dx * dx + dy * dy));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float triangleQuality(float x1, float y1, float x2, float y2, float x3, float y3) {
/* 163 */     float length1 = (float)Math.sqrt((x1 * x1 + y1 * y1));
/* 164 */     float length2 = (float)Math.sqrt((x2 * x2 + y2 * y2));
/* 165 */     float length3 = (float)Math.sqrt((x3 * x3 + y3 * y3));
/* 166 */     return Math.min(length1, Math.min(length2, length3)) / triangleCircumradius(x1, y1, x2, y2, x3, y3);
/*     */   }
/*     */   
/*     */   public static float triangleArea(float x1, float y1, float x2, float y2, float x3, float y3) {
/* 170 */     return Math.abs((x1 - x3) * (y2 - y1) - (x1 - x2) * (y3 - y1)) * 0.5F;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Vector2 quadrilateralCentroid(float x1, float y1, float x2, float y2, float x3, float y3, float x4, float y4, Vector2 centroid) {
/* 175 */     float avgX1 = (x1 + x2 + x3) / 3.0F;
/* 176 */     float avgY1 = (y1 + y2 + y3) / 3.0F;
/* 177 */     float avgX2 = (x1 + x4 + x3) / 3.0F;
/* 178 */     float avgY2 = (y1 + y4 + y3) / 3.0F;
/* 179 */     centroid.x = avgX1 - (avgX1 - avgX2) / 2.0F;
/* 180 */     centroid.y = avgY1 - (avgY1 - avgY2) / 2.0F;
/* 181 */     return centroid;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Vector2 polygonCentroid(float[] polygon, int offset, int count, Vector2 centroid) {
/* 186 */     if (count < 6) throw new IllegalArgumentException("A polygon must have 3 or more coordinate pairs.");
/*     */     
/* 188 */     float area = 0.0F, x = 0.0F, y = 0.0F;
/* 189 */     int last = offset + count - 2;
/* 190 */     float x1 = polygon[last], y1 = polygon[last + 1];
/* 191 */     for (int i = offset; i <= last; i += 2) {
/* 192 */       float x2 = polygon[i], y2 = polygon[i + 1];
/* 193 */       float a = x1 * y2 - x2 * y1;
/* 194 */       area += a;
/* 195 */       x += (x1 + x2) * a;
/* 196 */       y += (y1 + y2) * a;
/* 197 */       x1 = x2;
/* 198 */       y1 = y2;
/*     */     } 
/* 200 */     if (area == 0.0F) {
/* 201 */       centroid.x = 0.0F;
/* 202 */       centroid.y = 0.0F;
/*     */     } else {
/* 204 */       area *= 0.5F;
/* 205 */       centroid.x = x / 6.0F * area;
/* 206 */       centroid.y = y / 6.0F * area;
/*     */     } 
/* 208 */     return centroid;
/*     */   }
/*     */ 
/*     */   
/*     */   public static float polygonArea(float[] polygon, int offset, int count) {
/* 213 */     float area = 0.0F;
/* 214 */     int last = offset + count - 2;
/* 215 */     float x1 = polygon[last], y1 = polygon[last + 1];
/* 216 */     for (int i = offset; i <= last; i += 2) {
/* 217 */       float x2 = polygon[i], y2 = polygon[i + 1];
/* 218 */       area += x1 * y2 - x2 * y1;
/* 219 */       x1 = x2;
/* 220 */       y1 = y2;
/*     */     } 
/* 222 */     return area * 0.5F;
/*     */   }
/*     */   
/*     */   public static void ensureCCW(float[] polygon) {
/* 226 */     ensureCCW(polygon, 0, polygon.length);
/*     */   }
/*     */   
/*     */   public static void ensureCCW(float[] polygon, int offset, int count) {
/* 230 */     if (!isClockwise(polygon, offset, count))
/* 231 */       return;  int lastX = offset + count - 2;
/* 232 */     for (int i = offset, n = offset + count / 2; i < n; i += 2) {
/* 233 */       int other = lastX - i;
/* 234 */       float x = polygon[i];
/* 235 */       float y = polygon[i + 1];
/* 236 */       polygon[i] = polygon[other];
/* 237 */       polygon[i + 1] = polygon[other + 1];
/* 238 */       polygon[other] = x;
/* 239 */       polygon[other + 1] = y;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isClockwise(float[] polygon, int offset, int count) {
/* 244 */     if (count <= 2) return false; 
/* 245 */     float area = 0.0F;
/* 246 */     int last = offset + count - 2;
/* 247 */     float x1 = polygon[last], y1 = polygon[last + 1];
/* 248 */     for (int i = offset; i <= last; i += 2) {
/* 249 */       float x2 = polygon[i], y2 = polygon[i + 1];
/* 250 */       area += x1 * y2 - x2 * y1;
/* 251 */       x1 = x2;
/* 252 */       y1 = y2;
/*     */     } 
/* 254 */     return (area < 0.0F);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\GeometryUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */