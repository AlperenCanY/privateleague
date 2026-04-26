/*      */ package com.badlogic.gdx.math;
/*      */ 
/*      */ import com.badlogic.gdx.math.collision.BoundingBox;
/*      */ import com.badlogic.gdx.math.collision.Ray;
/*      */ import com.badlogic.gdx.utils.Array;
/*      */ import com.badlogic.gdx.utils.FloatArray;
/*      */ import java.util.Arrays;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class Intersector
/*      */ {
/*   36 */   private static final Vector3 v0 = new Vector3();
/*   37 */   private static final Vector3 v1 = new Vector3();
/*   38 */   private static final Vector3 v2 = new Vector3();
/*   39 */   private static final FloatArray floatArray = new FloatArray();
/*   40 */   private static final FloatArray floatArray2 = new FloatArray();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isPointInTriangle(Vector3 point, Vector3 t1, Vector3 t2, Vector3 t3) {
/*   49 */     v0.set(t1).sub(point);
/*   50 */     v1.set(t2).sub(point);
/*   51 */     v2.set(t3).sub(point);
/*      */     
/*   53 */     float ab = v0.dot(v1);
/*   54 */     float ac = v0.dot(v2);
/*   55 */     float bc = v1.dot(v2);
/*   56 */     float cc = v2.dot(v2);
/*      */     
/*   58 */     if (bc * ac - cc * ab < 0.0F) return false; 
/*   59 */     float bb = v1.dot(v1);
/*   60 */     if (ab * bc - ac * bb < 0.0F) return false; 
/*   61 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean isPointInTriangle(Vector2 p, Vector2 a, Vector2 b, Vector2 c) {
/*   66 */     float px1 = p.x - a.x;
/*   67 */     float py1 = p.y - a.y;
/*   68 */     boolean side12 = ((b.x - a.x) * py1 - (b.y - a.y) * px1 > 0.0F);
/*   69 */     if ((((c.x - a.x) * py1 - (c.y - a.y) * px1 > 0.0F)) == side12) return false; 
/*   70 */     if ((((c.x - b.x) * (p.y - b.y) - (c.y - b.y) * (p.x - b.x) > 0.0F)) != side12) return false; 
/*   71 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean isPointInTriangle(float px, float py, float ax, float ay, float bx, float by, float cx, float cy) {
/*   76 */     float px1 = px - ax;
/*   77 */     float py1 = py - ay;
/*   78 */     boolean side12 = ((bx - ax) * py1 - (by - ay) * px1 > 0.0F);
/*   79 */     if ((((cx - ax) * py1 - (cy - ay) * px1 > 0.0F)) == side12) return false; 
/*   80 */     if ((((cx - bx) * (py - by) - (cy - by) * (px - bx) > 0.0F)) != side12) return false; 
/*   81 */     return true;
/*      */   }
/*      */   
/*      */   public static boolean intersectSegmentPlane(Vector3 start, Vector3 end, Plane plane, Vector3 intersection) {
/*   85 */     Vector3 dir = v0.set(end).sub(start);
/*   86 */     float denom = dir.dot(plane.getNormal());
/*   87 */     if (denom == 0.0F) return false; 
/*   88 */     float t = -(start.dot(plane.getNormal()) + plane.getD()) / denom;
/*   89 */     if (t < 0.0F || t > 1.0F) return false;
/*      */     
/*   91 */     intersection.set(start).add(dir.scl(t));
/*   92 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int pointLineSide(Vector2 linePoint1, Vector2 linePoint2, Vector2 point) {
/*   99 */     return (int)Math.signum((linePoint2.x - linePoint1.x) * (point.y - linePoint1.y) - (linePoint2.y - linePoint1.y) * (point.x - linePoint1.x));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static int pointLineSide(float linePoint1X, float linePoint1Y, float linePoint2X, float linePoint2Y, float pointX, float pointY) {
/*  105 */     return 
/*  106 */       (int)Math.signum((linePoint2X - linePoint1X) * (pointY - linePoint1Y) - (linePoint2Y - linePoint1Y) * (pointX - linePoint1X));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isPointInPolygon(Array<Vector2> polygon, Vector2 point) {
/*  113 */     Vector2 last = (Vector2)polygon.peek();
/*  114 */     float x = point.x, y = point.y;
/*  115 */     boolean oddNodes = false;
/*  116 */     for (int i = 0; i < polygon.size; i++) {
/*  117 */       Vector2 vertex = (Vector2)polygon.get(i);
/*  118 */       if (((vertex.y < y && last.y >= y) || (last.y < y && vertex.y >= y)) && 
/*  119 */         vertex.x + (y - vertex.y) / (last.y - vertex.y) * (last.x - vertex.x) < x) oddNodes = !oddNodes;
/*      */       
/*  121 */       last = vertex;
/*      */     } 
/*  123 */     return oddNodes;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean isPointInPolygon(float[] polygon, int offset, int count, float x, float y) {
/*  130 */     boolean oddNodes = false;
/*  131 */     float sx = polygon[offset], sy = polygon[offset + 1], y1 = sy;
/*  132 */     int yi = offset + 3;
/*  133 */     for (int n = offset + count; yi < n; yi += 2) {
/*  134 */       float y2 = polygon[yi];
/*  135 */       if ((y2 < y && y1 >= y) || (y1 < y && y2 >= y)) {
/*  136 */         float x2 = polygon[yi - 1];
/*  137 */         if (x2 + (y - y2) / (y1 - y2) * (polygon[yi - 3] - x2) < x) oddNodes = !oddNodes; 
/*      */       } 
/*  139 */       y1 = y2;
/*      */     } 
/*  141 */     if (((sy < y && y1 >= y) || (y1 < y && sy >= y)) && 
/*  142 */       sx + (y - sy) / (y1 - sy) * (polygon[yi - 3] - sx) < x) oddNodes = !oddNodes;
/*      */     
/*  144 */     return oddNodes;
/*      */   }
/*      */   
/*  147 */   private static final Vector2 ip = new Vector2();
/*  148 */   private static final Vector2 ep1 = new Vector2();
/*  149 */   private static final Vector2 ep2 = new Vector2();
/*  150 */   private static final Vector2 s = new Vector2();
/*  151 */   private static final Vector2 e = new Vector2();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectPolygons(Polygon p1, Polygon p2, Polygon overlap) {
/*  160 */     if ((p1.getVertices()).length == 0 || (p2.getVertices()).length == 0) {
/*  161 */       return false;
/*      */     }
/*  163 */     Vector2 ip = Intersector.ip, ep1 = Intersector.ep1, ep2 = Intersector.ep2, s = Intersector.s, e = Intersector.e;
/*  164 */     FloatArray floatArray = Intersector.floatArray, floatArray2 = Intersector.floatArray2;
/*  165 */     floatArray.clear();
/*  166 */     floatArray2.clear();
/*  167 */     floatArray2.addAll(p1.getTransformedVertices());
/*  168 */     float[] vertices2 = p2.getTransformedVertices();
/*  169 */     for (int i = 0, last = vertices2.length - 2; i <= last; i += 2) {
/*  170 */       ep1.set(vertices2[i], vertices2[i + 1]);
/*      */       
/*  172 */       if (i < last) {
/*  173 */         ep2.set(vertices2[i + 2], vertices2[i + 3]);
/*      */       } else {
/*  175 */         ep2.set(vertices2[0], vertices2[1]);
/*  176 */       }  if (floatArray2.size == 0) return false; 
/*  177 */       s.set(floatArray2.get(floatArray2.size - 2), floatArray2.get(floatArray2.size - 1));
/*  178 */       for (int j = 0; j < floatArray2.size; j += 2) {
/*  179 */         e.set(floatArray2.get(j), floatArray2.get(j + 1));
/*      */         
/*  181 */         boolean side = (pointLineSide(ep2, ep1, s) > 0);
/*  182 */         if (pointLineSide(ep2, ep1, e) > 0) {
/*  183 */           if (!side) {
/*  184 */             intersectLines(s, e, ep1, ep2, ip);
/*  185 */             if (floatArray.size < 2 || floatArray.get(floatArray.size - 2) != ip.x || floatArray
/*  186 */               .get(floatArray.size - 1) != ip.y) {
/*  187 */               floatArray.add(ip.x);
/*  188 */               floatArray.add(ip.y);
/*      */             } 
/*      */           } 
/*  191 */           floatArray.add(e.x);
/*  192 */           floatArray.add(e.y);
/*  193 */         } else if (side) {
/*  194 */           intersectLines(s, e, ep1, ep2, ip);
/*  195 */           floatArray.add(ip.x);
/*  196 */           floatArray.add(ip.y);
/*      */         } 
/*  198 */         s.set(e.x, e.y);
/*      */       } 
/*  200 */       floatArray2.clear();
/*  201 */       floatArray2.addAll(floatArray);
/*  202 */       floatArray.clear();
/*      */     } 
/*  204 */     if (floatArray2.size != 0) {
/*  205 */       if (overlap != null)
/*  206 */         if ((overlap.getVertices()).length == floatArray2.size) {
/*  207 */           System.arraycopy(floatArray2.items, 0, overlap.getVertices(), 0, floatArray2.size);
/*      */         } else {
/*  209 */           overlap.setVertices(floatArray2.toArray());
/*      */         }  
/*  211 */       return true;
/*      */     } 
/*  213 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean intersectPolygons(FloatArray polygon1, FloatArray polygon2) {
/*  218 */     if (isPointInPolygon(polygon1.items, 0, polygon1.size, polygon2.items[0], polygon2.items[1])) return true; 
/*  219 */     if (isPointInPolygon(polygon2.items, 0, polygon2.size, polygon1.items[0], polygon1.items[1])) return true; 
/*  220 */     return intersectPolygonEdges(polygon1, polygon2);
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean intersectPolygonEdges(FloatArray polygon1, FloatArray polygon2) {
/*  225 */     int last1 = polygon1.size - 2, last2 = polygon2.size - 2;
/*  226 */     float[] p1 = polygon1.items, p2 = polygon2.items;
/*  227 */     float x1 = p1[last1], y1 = p1[last1 + 1];
/*  228 */     for (int i = 0; i <= last1; i += 2) {
/*  229 */       float x2 = p1[i], y2 = p1[i + 1];
/*  230 */       float x3 = p2[last2], y3 = p2[last2 + 1];
/*  231 */       for (int j = 0; j <= last2; j += 2) {
/*  232 */         float x4 = p2[j], y4 = p2[j + 1];
/*  233 */         if (intersectSegments(x1, y1, x2, y2, x3, y3, x4, y4, null)) return true; 
/*  234 */         x3 = x4;
/*  235 */         y3 = y4;
/*      */       } 
/*  237 */       x1 = x2;
/*  238 */       y1 = y2;
/*      */     } 
/*  240 */     return false;
/*      */   }
/*      */   
/*  243 */   static Vector2 v2a = new Vector2();
/*  244 */   static Vector2 v2b = new Vector2();
/*  245 */   static Vector2 v2c = new Vector2();
/*  246 */   static Vector2 v2d = new Vector2();
/*      */ 
/*      */   
/*      */   public static float distanceLinePoint(float startX, float startY, float endX, float endY, float pointX, float pointY) {
/*  250 */     float normalLength = (float)Math.sqrt(((endX - startX) * (endX - startX) + (endY - startY) * (endY - startY)));
/*  251 */     return Math.abs((pointX - startX) * (endY - startY) - (pointY - startY) * (endX - startX)) / normalLength;
/*      */   }
/*      */ 
/*      */   
/*      */   public static float distanceSegmentPoint(float startX, float startY, float endX, float endY, float pointX, float pointY) {
/*  256 */     return nearestSegmentPoint(startX, startY, endX, endY, pointX, pointY, v2a).dst(pointX, pointY);
/*      */   }
/*      */ 
/*      */   
/*      */   public static float distanceSegmentPoint(Vector2 start, Vector2 end, Vector2 point) {
/*  261 */     return nearestSegmentPoint(start, end, point, v2a).dst(point);
/*      */   }
/*      */ 
/*      */   
/*      */   public static Vector2 nearestSegmentPoint(Vector2 start, Vector2 end, Vector2 point, Vector2 nearest) {
/*  266 */     float length2 = start.dst2(end);
/*  267 */     if (length2 == 0.0F) return nearest.set(start); 
/*  268 */     float t = ((point.x - start.x) * (end.x - start.x) + (point.y - start.y) * (end.y - start.y)) / length2;
/*  269 */     if (t < 0.0F) return nearest.set(start); 
/*  270 */     if (t > 1.0F) return nearest.set(end); 
/*  271 */     return nearest.set(start.x + t * (end.x - start.x), start.y + t * (end.y - start.y));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static Vector2 nearestSegmentPoint(float startX, float startY, float endX, float endY, float pointX, float pointY, Vector2 nearest) {
/*  277 */     float xDiff = endX - startX;
/*  278 */     float yDiff = endY - startY;
/*  279 */     float length2 = xDiff * xDiff + yDiff * yDiff;
/*  280 */     if (length2 == 0.0F) return nearest.set(startX, startY); 
/*  281 */     float t = ((pointX - startX) * (endX - startX) + (pointY - startY) * (endY - startY)) / length2;
/*  282 */     if (t < 0.0F) return nearest.set(startX, startY); 
/*  283 */     if (t > 1.0F) return nearest.set(endX, endY); 
/*  284 */     return nearest.set(startX + t * (endX - startX), startY + t * (endY - startY));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectSegmentCircle(Vector2 start, Vector2 end, Vector2 center, float squareRadius) {
/*  294 */     tmp.set(end.x - start.x, end.y - start.y, 0.0F);
/*  295 */     tmp1.set(center.x - start.x, center.y - start.y, 0.0F);
/*  296 */     float l = tmp.len();
/*  297 */     float u = tmp1.dot(tmp.nor());
/*  298 */     if (u <= 0.0F) {
/*  299 */       tmp2.set(start.x, start.y, 0.0F);
/*  300 */     } else if (u >= l) {
/*  301 */       tmp2.set(end.x, end.y, 0.0F);
/*      */     } else {
/*  303 */       tmp3.set(tmp.scl(u));
/*  304 */       tmp2.set(tmp3.x + start.x, tmp3.y + start.y, 0.0F);
/*      */     } 
/*      */     
/*  307 */     float x = center.x - tmp2.x;
/*  308 */     float y = center.y - tmp2.y;
/*      */     
/*  310 */     return (x * x + y * y <= squareRadius);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectSegmentCircle(Vector2 start, Vector2 end, Circle circle, MinimumTranslationVector mtv) {
/*  320 */     v2a.set(end).sub(start);
/*  321 */     v2b.set(circle.x - start.x, circle.y - start.y);
/*  322 */     float len = v2a.len();
/*  323 */     float u = v2b.dot(v2a.nor());
/*  324 */     if (u <= 0.0F) {
/*  325 */       v2c.set(start);
/*  326 */     } else if (u >= len) {
/*  327 */       v2c.set(end);
/*      */     } else {
/*  329 */       v2d.set(v2a.scl(u));
/*  330 */       v2c.set(v2d).add(start);
/*      */     } 
/*      */     
/*  333 */     v2a.set(v2c.x - circle.x, v2c.y - circle.y);
/*      */     
/*  335 */     if (mtv != null)
/*      */     {
/*  337 */       if (v2a.equals(Vector2.Zero)) {
/*  338 */         v2d.set(end.y - start.y, start.x - end.x);
/*  339 */         mtv.normal.set(v2d).nor();
/*  340 */         mtv.depth = circle.radius;
/*      */       } else {
/*  342 */         mtv.normal.set(v2a).nor();
/*  343 */         mtv.depth = circle.radius - v2a.len();
/*      */       } 
/*      */     }
/*      */     
/*  347 */     return (v2a.len2() <= circle.radius * circle.radius);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float intersectRayRay(Vector2 start1, Vector2 direction1, Vector2 start2, Vector2 direction2) {
/*  360 */     float difx = start2.x - start1.x;
/*  361 */     float dify = start2.y - start1.y;
/*  362 */     float d1xd2 = direction1.x * direction2.y - direction1.y * direction2.x;
/*  363 */     if (d1xd2 == 0.0F) {
/*  364 */       return Float.POSITIVE_INFINITY;
/*      */     }
/*  366 */     float d2sx = direction2.x / d1xd2;
/*  367 */     float d2sy = direction2.y / d1xd2;
/*  368 */     return difx * d2sy - dify * d2sx;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRayPlane(Ray ray, Plane plane, Vector3 intersection) {
/*  376 */     float denom = ray.direction.dot(plane.getNormal());
/*  377 */     if (denom != 0.0F) {
/*  378 */       float t = -(ray.origin.dot(plane.getNormal()) + plane.getD()) / denom;
/*  379 */       if (t < 0.0F) return false;
/*      */       
/*  381 */       if (intersection != null) intersection.set(ray.origin).add(v0.set(ray.direction).scl(t)); 
/*  382 */       return true;
/*  383 */     }  if (plane.testPoint(ray.origin) == Plane.PlaneSide.OnPlane) {
/*  384 */       if (intersection != null) intersection.set(ray.origin); 
/*  385 */       return true;
/*      */     } 
/*  387 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float intersectLinePlane(float x, float y, float z, float x2, float y2, float z2, Plane plane, Vector3 intersection) {
/*  395 */     Vector3 direction = tmp.set(x2, y2, z2).sub(x, y, z);
/*  396 */     Vector3 origin = tmp2.set(x, y, z);
/*  397 */     float denom = direction.dot(plane.getNormal());
/*  398 */     if (denom != 0.0F) {
/*  399 */       float t = -(origin.dot(plane.getNormal()) + plane.getD()) / denom;
/*  400 */       if (intersection != null) intersection.set(origin).add(direction.scl(t)); 
/*  401 */       return t;
/*  402 */     }  if (plane.testPoint(origin) == Plane.PlaneSide.OnPlane) {
/*  403 */       if (intersection != null) intersection.set(origin); 
/*  404 */       return 0.0F;
/*      */     } 
/*      */     
/*  407 */     return -1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectPlanes(Plane a, Plane b, Plane c, Vector3 intersection) {
/*  413 */     tmp1.set(a.normal).crs(b.normal);
/*  414 */     tmp2.set(b.normal).crs(c.normal);
/*  415 */     tmp3.set(c.normal).crs(a.normal);
/*      */     
/*  417 */     float f = -a.normal.dot(tmp2);
/*  418 */     if (Math.abs(f) < 1.0E-6F) {
/*  419 */       return false;
/*      */     }
/*      */     
/*  422 */     tmp1.scl(c.d);
/*  423 */     tmp2.scl(a.d);
/*  424 */     tmp3.scl(b.d);
/*      */     
/*  426 */     intersection.set(tmp1.x + tmp2.x + tmp3.x, tmp1.y + tmp2.y + tmp3.y, tmp1.z + tmp2.z + tmp3.z);
/*  427 */     intersection.scl(1.0F / f);
/*  428 */     return true;
/*      */   }
/*      */   
/*  431 */   private static final Plane p = new Plane(new Vector3(), 0.0F);
/*  432 */   private static final Vector3 i = new Vector3();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRayTriangle(Ray ray, Vector3 t1, Vector3 t2, Vector3 t3, Vector3 intersection) {
/*  441 */     Vector3 edge1 = v0.set(t2).sub(t1);
/*  442 */     Vector3 edge2 = v1.set(t3).sub(t1);
/*      */     
/*  444 */     Vector3 pvec = v2.set(ray.direction).crs(edge2);
/*  445 */     float det = edge1.dot(pvec);
/*  446 */     if (MathUtils.isZero(det)) {
/*  447 */       p.set(t1, t2, t3);
/*  448 */       if (p.testPoint(ray.origin) == Plane.PlaneSide.OnPlane && isPointInTriangle(ray.origin, t1, t2, t3)) {
/*  449 */         if (intersection != null) intersection.set(ray.origin); 
/*  450 */         return true;
/*      */       } 
/*  452 */       return false;
/*      */     } 
/*      */     
/*  455 */     det = 1.0F / det;
/*      */     
/*  457 */     Vector3 tvec = i.set(ray.origin).sub(t1);
/*  458 */     float u = tvec.dot(pvec) * det;
/*  459 */     if (u < 0.0F || u > 1.0F) return false;
/*      */     
/*  461 */     Vector3 qvec = tvec.crs(edge1);
/*  462 */     float v = ray.direction.dot(qvec) * det;
/*  463 */     if (v < 0.0F || u + v > 1.0F) return false;
/*      */     
/*  465 */     float t = edge2.dot(qvec) * det;
/*  466 */     if (t < 0.0F) return false;
/*      */     
/*  468 */     if (intersection != null) {
/*  469 */       if (t <= 1.0E-6F) {
/*  470 */         intersection.set(ray.origin);
/*      */       } else {
/*  472 */         ray.getEndPoint(intersection, t);
/*      */       } 
/*      */     }
/*      */     
/*  476 */     return true;
/*      */   }
/*      */   
/*  479 */   private static final Vector3 dir = new Vector3();
/*  480 */   private static final Vector3 start = new Vector3();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRaySphere(Ray ray, Vector3 center, float radius, Vector3 intersection) {
/*  489 */     float len = ray.direction.dot(center.x - ray.origin.x, center.y - ray.origin.y, center.z - ray.origin.z);
/*  490 */     if (len < 0.0F)
/*  491 */       return false; 
/*  492 */     float dst2 = center.dst2(ray.origin.x + ray.direction.x * len, ray.origin.y + ray.direction.y * len, ray.origin.z + ray.direction.z * len);
/*      */     
/*  494 */     float r2 = radius * radius;
/*  495 */     if (dst2 > r2) return false; 
/*  496 */     if (intersection != null) intersection.set(ray.direction).scl(len - (float)Math.sqrt((r2 - dst2))).add(ray.origin); 
/*  497 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRayBounds(Ray ray, BoundingBox box, Vector3 intersection) {
/*  515 */     if (box.contains(ray.origin)) {
/*  516 */       if (intersection != null) intersection.set(ray.origin); 
/*  517 */       return true;
/*      */     } 
/*  519 */     float lowest = 0.0F;
/*  520 */     boolean hit = false;
/*      */ 
/*      */     
/*  523 */     if (ray.origin.x <= box.min.x && ray.direction.x > 0.0F) {
/*  524 */       float t = (box.min.x - ray.origin.x) / ray.direction.x;
/*  525 */       if (t >= 0.0F) {
/*  526 */         v2.set(ray.direction).scl(t).add(ray.origin);
/*  527 */         if (v2.y >= box.min.y && v2.y <= box.max.y && v2.z >= box.min.z && v2.z <= box.max.z && (!hit || t < lowest)) {
/*  528 */           hit = true;
/*  529 */           lowest = t;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  534 */     if (ray.origin.x >= box.max.x && ray.direction.x < 0.0F) {
/*  535 */       float t = (box.max.x - ray.origin.x) / ray.direction.x;
/*  536 */       if (t >= 0.0F) {
/*  537 */         v2.set(ray.direction).scl(t).add(ray.origin);
/*  538 */         if (v2.y >= box.min.y && v2.y <= box.max.y && v2.z >= box.min.z && v2.z <= box.max.z && (!hit || t < lowest)) {
/*  539 */           hit = true;
/*  540 */           lowest = t;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  545 */     if (ray.origin.y <= box.min.y && ray.direction.y > 0.0F) {
/*  546 */       float t = (box.min.y - ray.origin.y) / ray.direction.y;
/*  547 */       if (t >= 0.0F) {
/*  548 */         v2.set(ray.direction).scl(t).add(ray.origin);
/*  549 */         if (v2.x >= box.min.x && v2.x <= box.max.x && v2.z >= box.min.z && v2.z <= box.max.z && (!hit || t < lowest)) {
/*  550 */           hit = true;
/*  551 */           lowest = t;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  556 */     if (ray.origin.y >= box.max.y && ray.direction.y < 0.0F) {
/*  557 */       float t = (box.max.y - ray.origin.y) / ray.direction.y;
/*  558 */       if (t >= 0.0F) {
/*  559 */         v2.set(ray.direction).scl(t).add(ray.origin);
/*  560 */         if (v2.x >= box.min.x && v2.x <= box.max.x && v2.z >= box.min.z && v2.z <= box.max.z && (!hit || t < lowest)) {
/*  561 */           hit = true;
/*  562 */           lowest = t;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  567 */     if (ray.origin.z <= box.min.z && ray.direction.z > 0.0F) {
/*  568 */       float t = (box.min.z - ray.origin.z) / ray.direction.z;
/*  569 */       if (t >= 0.0F) {
/*  570 */         v2.set(ray.direction).scl(t).add(ray.origin);
/*  571 */         if (v2.x >= box.min.x && v2.x <= box.max.x && v2.y >= box.min.y && v2.y <= box.max.y && (!hit || t < lowest)) {
/*  572 */           hit = true;
/*  573 */           lowest = t;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  578 */     if (ray.origin.z >= box.max.z && ray.direction.z < 0.0F) {
/*  579 */       float t = (box.max.z - ray.origin.z) / ray.direction.z;
/*  580 */       if (t >= 0.0F) {
/*  581 */         v2.set(ray.direction).scl(t).add(ray.origin);
/*  582 */         if (v2.x >= box.min.x && v2.x <= box.max.x && v2.y >= box.min.y && v2.y <= box.max.y && (!hit || t < lowest)) {
/*  583 */           hit = true;
/*  584 */           lowest = t;
/*      */         } 
/*      */       } 
/*      */     } 
/*  588 */     if (hit && intersection != null) {
/*  589 */       intersection.set(ray.direction).scl(lowest).add(ray.origin);
/*  590 */       if (intersection.x < box.min.x) {
/*  591 */         intersection.x = box.min.x;
/*  592 */       } else if (intersection.x > box.max.x) {
/*  593 */         intersection.x = box.max.x;
/*      */       } 
/*  595 */       if (intersection.y < box.min.y) {
/*  596 */         intersection.y = box.min.y;
/*  597 */       } else if (intersection.y > box.max.y) {
/*  598 */         intersection.y = box.max.y;
/*      */       } 
/*  600 */       if (intersection.z < box.min.z) {
/*  601 */         intersection.z = box.min.z;
/*  602 */       } else if (intersection.z > box.max.z) {
/*  603 */         intersection.z = box.max.z;
/*      */       } 
/*      */     } 
/*  606 */     return hit;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRayBoundsFast(Ray ray, BoundingBox box) {
/*  612 */     return intersectRayBoundsFast(ray, box.getCenter(tmp1), box.getDimensions(tmp2));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRayBoundsFast(Ray ray, Vector3 center, Vector3 dimensions) {
/*  620 */     float divX = 1.0F / ray.direction.x;
/*  621 */     float divY = 1.0F / ray.direction.y;
/*  622 */     float divZ = 1.0F / ray.direction.z;
/*      */     
/*  624 */     float minx = (center.x - dimensions.x * 0.5F - ray.origin.x) * divX;
/*  625 */     float maxx = (center.x + dimensions.x * 0.5F - ray.origin.x) * divX;
/*  626 */     if (minx > maxx) {
/*  627 */       float t = minx;
/*  628 */       minx = maxx;
/*  629 */       maxx = t;
/*      */     } 
/*      */     
/*  632 */     float miny = (center.y - dimensions.y * 0.5F - ray.origin.y) * divY;
/*  633 */     float maxy = (center.y + dimensions.y * 0.5F - ray.origin.y) * divY;
/*  634 */     if (miny > maxy) {
/*  635 */       float t = miny;
/*  636 */       miny = maxy;
/*  637 */       maxy = t;
/*      */     } 
/*      */     
/*  640 */     float minz = (center.z - dimensions.z * 0.5F - ray.origin.z) * divZ;
/*  641 */     float maxz = (center.z + dimensions.z * 0.5F - ray.origin.z) * divZ;
/*  642 */     if (minz > maxz) {
/*  643 */       float t = minz;
/*  644 */       minz = maxz;
/*  645 */       maxz = t;
/*      */     } 
/*      */     
/*  648 */     float min = Math.max(Math.max(minx, miny), minz);
/*  649 */     float max = Math.min(Math.min(maxx, maxy), maxz);
/*      */     
/*  651 */     return (max >= 0.0F && max >= min);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRayOrientedBoundsFast(Ray ray, BoundingBox bounds, Matrix4 matrix) {
/*  660 */     float tMin = 0.0F;
/*  661 */     float tMax = Float.MAX_VALUE;
/*      */ 
/*      */     
/*  664 */     Vector3 oBBposition = matrix.getTranslation(tmp);
/*  665 */     Vector3 delta = oBBposition.sub(ray.origin);
/*      */ 
/*      */     
/*  668 */     Vector3 xaxis = tmp1;
/*  669 */     tmp1.set(matrix.val[0], matrix.val[1], matrix.val[2]);
/*  670 */     float e = xaxis.dot(delta);
/*  671 */     float f = ray.direction.dot(xaxis);
/*      */     
/*  673 */     if (Math.abs(f) > 1.0E-6F) {
/*  674 */       float t1 = (e + bounds.min.x) / f;
/*  675 */       float t2 = (e + bounds.max.x) / f;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  680 */       if (t1 > t2) {
/*  681 */         float w = t1;
/*  682 */         t1 = t2;
/*  683 */         t2 = w;
/*      */       } 
/*      */       
/*  686 */       if (t2 < tMax) {
/*  687 */         tMax = t2;
/*      */       }
/*      */       
/*  690 */       if (t1 > tMin) {
/*  691 */         tMin = t1;
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  697 */       if (tMax < tMin) {
/*  698 */         return false;
/*      */       }
/*      */     }
/*  701 */     else if (-e + bounds.min.x > 0.0F || -e + bounds.max.x < 0.0F) {
/*  702 */       return false;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  707 */     Vector3 yaxis = tmp2;
/*  708 */     tmp2.set(matrix.val[4], matrix.val[5], matrix.val[6]);
/*      */     
/*  710 */     e = yaxis.dot(delta);
/*  711 */     f = ray.direction.dot(yaxis);
/*      */     
/*  713 */     if (Math.abs(f) > 1.0E-6F) {
/*  714 */       float t1 = (e + bounds.min.y) / f;
/*  715 */       float t2 = (e + bounds.max.y) / f;
/*      */       
/*  717 */       if (t1 > t2) {
/*  718 */         float w = t1;
/*  719 */         t1 = t2;
/*  720 */         t2 = w;
/*      */       } 
/*  722 */       if (t2 < tMax) {
/*  723 */         tMax = t2;
/*      */       }
/*  725 */       if (t1 > tMin) {
/*  726 */         tMin = t1;
/*      */       }
/*  728 */       if (tMin > tMax) {
/*  729 */         return false;
/*      */       }
/*      */     }
/*  732 */     else if (-e + bounds.min.y > 0.0F || -e + bounds.max.y < 0.0F) {
/*  733 */       return false;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  738 */     Vector3 zaxis = tmp3;
/*  739 */     tmp3.set(matrix.val[8], matrix.val[9], matrix.val[10]);
/*      */     
/*  741 */     e = zaxis.dot(delta);
/*  742 */     f = ray.direction.dot(zaxis);
/*      */     
/*  744 */     if (Math.abs(f) > 1.0E-6F) {
/*  745 */       float t1 = (e + bounds.min.z) / f;
/*  746 */       float t2 = (e + bounds.max.z) / f;
/*      */       
/*  748 */       if (t1 > t2) {
/*  749 */         float w = t1;
/*  750 */         t1 = t2;
/*  751 */         t2 = w;
/*      */       } 
/*  753 */       if (t2 < tMax) {
/*  754 */         tMax = t2;
/*      */       }
/*  756 */       if (t1 > tMin) {
/*  757 */         tMin = t1;
/*      */       }
/*  759 */       if (tMin > tMax) {
/*  760 */         return false;
/*      */       }
/*  762 */     } else if (-e + bounds.min.z > 0.0F || -e + bounds.max.z < 0.0F) {
/*  763 */       return false;
/*      */     } 
/*      */     
/*  766 */     return true;
/*      */   }
/*      */   
/*  769 */   static Vector3 best = new Vector3();
/*  770 */   static Vector3 tmp = new Vector3();
/*  771 */   static Vector3 tmp1 = new Vector3();
/*  772 */   static Vector3 tmp2 = new Vector3();
/*  773 */   static Vector3 tmp3 = new Vector3();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRayTriangles(Ray ray, float[] triangles, Vector3 intersection) {
/*  781 */     float min_dist = Float.MAX_VALUE;
/*  782 */     boolean hit = false;
/*      */     
/*  784 */     if (triangles.length % 9 != 0) throw new RuntimeException("triangles array size is not a multiple of 9");
/*      */     
/*  786 */     for (int i = 0; i < triangles.length; i += 9) {
/*  787 */       boolean result = intersectRayTriangle(ray, tmp1.set(triangles[i], triangles[i + 1], triangles[i + 2]), tmp2
/*  788 */           .set(triangles[i + 3], triangles[i + 4], triangles[i + 5]), tmp3
/*  789 */           .set(triangles[i + 6], triangles[i + 7], triangles[i + 8]), tmp);
/*      */       
/*  791 */       if (result) {
/*  792 */         float dist = ray.origin.dst2(tmp);
/*  793 */         if (dist < min_dist) {
/*  794 */           min_dist = dist;
/*  795 */           best.set(tmp);
/*  796 */           hit = true;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  801 */     if (!hit) {
/*  802 */       return false;
/*      */     }
/*  804 */     if (intersection != null) intersection.set(best); 
/*  805 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRayTriangles(Ray ray, float[] vertices, short[] indices, int vertexSize, Vector3 intersection) {
/*  816 */     float min_dist = Float.MAX_VALUE;
/*  817 */     boolean hit = false;
/*      */     
/*  819 */     if (indices.length % 3 != 0) throw new RuntimeException("triangle list size is not a multiple of 3");
/*      */     
/*  821 */     for (int i = 0; i < indices.length; i += 3) {
/*  822 */       int i1 = indices[i] * vertexSize;
/*  823 */       int i2 = indices[i + 1] * vertexSize;
/*  824 */       int i3 = indices[i + 2] * vertexSize;
/*      */       
/*  826 */       boolean result = intersectRayTriangle(ray, tmp1.set(vertices[i1], vertices[i1 + 1], vertices[i1 + 2]), tmp2
/*  827 */           .set(vertices[i2], vertices[i2 + 1], vertices[i2 + 2]), tmp3
/*  828 */           .set(vertices[i3], vertices[i3 + 1], vertices[i3 + 2]), tmp);
/*      */       
/*  830 */       if (result) {
/*  831 */         float dist = ray.origin.dst2(tmp);
/*  832 */         if (dist < min_dist) {
/*  833 */           min_dist = dist;
/*  834 */           best.set(tmp);
/*  835 */           hit = true;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  840 */     if (!hit) {
/*  841 */       return false;
/*      */     }
/*  843 */     if (intersection != null) intersection.set(best); 
/*  844 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRayTriangles(Ray ray, List<Vector3> triangles, Vector3 intersection) {
/*  853 */     float min_dist = Float.MAX_VALUE;
/*  854 */     boolean hit = false;
/*      */     
/*  856 */     if (triangles.size() % 3 != 0) throw new RuntimeException("triangle list size is not a multiple of 3");
/*      */     
/*  858 */     for (int i = 0; i < triangles.size(); i += 3) {
/*  859 */       boolean result = intersectRayTriangle(ray, triangles.get(i), triangles.get(i + 1), triangles.get(i + 2), tmp);
/*      */       
/*  861 */       if (result) {
/*  862 */         float dist = ray.origin.dst2(tmp);
/*  863 */         if (dist < min_dist) {
/*  864 */           min_dist = dist;
/*  865 */           best.set(tmp);
/*  866 */           hit = true;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  871 */     if (!hit) {
/*  872 */       return false;
/*      */     }
/*  874 */     if (intersection != null) intersection.set(best); 
/*  875 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectBoundsPlaneFast(BoundingBox box, Plane plane) {
/*  882 */     return intersectBoundsPlaneFast(box.getCenter(tmp1), box.getDimensions(tmp2).scl(0.5F), plane.normal, plane.d);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectBoundsPlaneFast(Vector3 center, Vector3 halfDimensions, Vector3 normal, float distance) {
/*  894 */     float radius = halfDimensions.x * Math.abs(normal.x) + halfDimensions.y * Math.abs(normal.y) + halfDimensions.z * Math.abs(normal.z);
/*      */ 
/*      */     
/*  897 */     float s = normal.dot(center) - distance;
/*      */ 
/*      */     
/*  900 */     return (Math.abs(s) <= radius);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectLines(Vector2 p1, Vector2 p2, Vector2 p3, Vector2 p4, Vector2 intersection) {
/*  911 */     float x1 = p1.x, y1 = p1.y, x2 = p2.x, y2 = p2.y, x3 = p3.x, y3 = p3.y, x4 = p4.x, y4 = p4.y;
/*      */     
/*  913 */     float d = (y4 - y3) * (x2 - x1) - (x4 - x3) * (y2 - y1);
/*  914 */     if (d == 0.0F) return false;
/*      */     
/*  916 */     if (intersection != null) {
/*  917 */       float ua = ((x4 - x3) * (y1 - y3) - (y4 - y3) * (x1 - x3)) / d;
/*  918 */       intersection.set(x1 + (x2 - x1) * ua, y1 + (y2 - y1) * ua);
/*      */     } 
/*  920 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectLines(float x1, float y1, float x2, float y2, float x3, float y3, float x4, float y4, Vector2 intersection) {
/*  928 */     float d = (y4 - y3) * (x2 - x1) - (x4 - x3) * (y2 - y1);
/*  929 */     if (d == 0.0F) return false;
/*      */     
/*  931 */     if (intersection != null) {
/*  932 */       float ua = ((x4 - x3) * (y1 - y3) - (y4 - y3) * (x1 - x3)) / d;
/*  933 */       intersection.set(x1 + (x2 - x1) * ua, y1 + (y2 - y1) * ua);
/*      */     } 
/*  935 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectLinePolygon(Vector2 p1, Vector2 p2, Polygon polygon) {
/*  943 */     float[] vertices = polygon.getTransformedVertices();
/*  944 */     float x1 = p1.x, y1 = p1.y, x2 = p2.x, y2 = p2.y;
/*  945 */     int n = vertices.length;
/*  946 */     float x3 = vertices[n - 2], y3 = vertices[n - 1];
/*  947 */     for (int i = 0; i < n; i += 2) {
/*  948 */       float x4 = vertices[i], y4 = vertices[i + 1];
/*  949 */       float d = (y4 - y3) * (x2 - x1) - (x4 - x3) * (y2 - y1);
/*  950 */       if (d != 0.0F) {
/*  951 */         float yd = y1 - y3;
/*  952 */         float xd = x1 - x3;
/*  953 */         float ua = ((x4 - x3) * yd - (y4 - y3) * xd) / d;
/*  954 */         if (ua >= 0.0F && ua <= 1.0F) {
/*  955 */           return true;
/*      */         }
/*      */       } 
/*  958 */       x3 = x4;
/*  959 */       y3 = y4;
/*      */     } 
/*  961 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectRectangles(Rectangle rectangle1, Rectangle rectangle2, Rectangle intersection) {
/*  968 */     if (rectangle1.overlaps(rectangle2)) {
/*  969 */       intersection.x = Math.max(rectangle1.x, rectangle2.x);
/*  970 */       intersection.width = Math.min(rectangle1.x + rectangle1.width, rectangle2.x + rectangle2.width) - intersection.x;
/*  971 */       intersection.y = Math.max(rectangle1.y, rectangle2.y);
/*  972 */       intersection.height = Math.min(rectangle1.y + rectangle1.height, rectangle2.y + rectangle2.height) - intersection.y;
/*  973 */       return true;
/*      */     } 
/*  975 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectSegmentRectangle(float startX, float startY, float endX, float endY, Rectangle rectangle) {
/*  986 */     float rectangleEndX = rectangle.x + rectangle.width;
/*  987 */     float rectangleEndY = rectangle.y + rectangle.height;
/*      */     
/*  989 */     if (intersectSegments(startX, startY, endX, endY, rectangle.x, rectangle.y, rectangle.x, rectangleEndY, null)) return true;
/*      */     
/*  991 */     if (intersectSegments(startX, startY, endX, endY, rectangle.x, rectangle.y, rectangleEndX, rectangle.y, null)) return true;
/*      */     
/*  993 */     if (intersectSegments(startX, startY, endX, endY, rectangleEndX, rectangle.y, rectangleEndX, rectangleEndY, null)) {
/*  994 */       return true;
/*      */     }
/*  996 */     if (intersectSegments(startX, startY, endX, endY, rectangle.x, rectangleEndY, rectangleEndX, rectangleEndY, null)) {
/*  997 */       return true;
/*      */     }
/*  999 */     return rectangle.contains(startX, startY);
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean intersectSegmentRectangle(Vector2 start, Vector2 end, Rectangle rectangle) {
/* 1004 */     return intersectSegmentRectangle(start.x, start.y, end.x, end.y, rectangle);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectSegmentPolygon(Vector2 p1, Vector2 p2, Polygon polygon) {
/* 1012 */     float[] vertices = polygon.getTransformedVertices();
/* 1013 */     float x1 = p1.x, y1 = p1.y, x2 = p2.x, y2 = p2.y;
/* 1014 */     int n = vertices.length;
/* 1015 */     float x3 = vertices[n - 2], y3 = vertices[n - 1];
/* 1016 */     for (int i = 0; i < n; i += 2) {
/* 1017 */       float x4 = vertices[i], y4 = vertices[i + 1];
/* 1018 */       float d = (y4 - y3) * (x2 - x1) - (x4 - x3) * (y2 - y1);
/* 1019 */       if (d != 0.0F) {
/* 1020 */         float yd = y1 - y3;
/* 1021 */         float xd = x1 - x3;
/* 1022 */         float ua = ((x4 - x3) * yd - (y4 - y3) * xd) / d;
/* 1023 */         if (ua >= 0.0F && ua <= 1.0F) {
/* 1024 */           float ub = ((x2 - x1) * yd - (y2 - y1) * xd) / d;
/* 1025 */           if (ub >= 0.0F && ub <= 1.0F) {
/* 1026 */             return true;
/*      */           }
/*      */         } 
/*      */       } 
/* 1030 */       x3 = x4;
/* 1031 */       y3 = y4;
/*      */     } 
/* 1033 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectSegments(Vector2 p1, Vector2 p2, Vector2 p3, Vector2 p4, Vector2 intersection) {
/* 1044 */     float x1 = p1.x, y1 = p1.y, x2 = p2.x, y2 = p2.y, x3 = p3.x, y3 = p3.y, x4 = p4.x, y4 = p4.y;
/*      */     
/* 1046 */     float d = (y4 - y3) * (x2 - x1) - (x4 - x3) * (y2 - y1);
/* 1047 */     if (d == 0.0F) return false;
/*      */     
/* 1049 */     float yd = y1 - y3;
/* 1050 */     float xd = x1 - x3;
/* 1051 */     float ua = ((x4 - x3) * yd - (y4 - y3) * xd) / d;
/* 1052 */     if (ua < 0.0F || ua > 1.0F) return false;
/*      */     
/* 1054 */     float ub = ((x2 - x1) * yd - (y2 - y1) * xd) / d;
/* 1055 */     if (ub < 0.0F || ub > 1.0F) return false;
/*      */     
/* 1057 */     if (intersection != null) intersection.set(x1 + (x2 - x1) * ua, y1 + (y2 - y1) * ua); 
/* 1058 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean intersectSegments(float x1, float y1, float x2, float y2, float x3, float y3, float x4, float y4, Vector2 intersection) {
/* 1064 */     float d = (y4 - y3) * (x2 - x1) - (x4 - x3) * (y2 - y1);
/* 1065 */     if (d == 0.0F) return false;
/*      */     
/* 1067 */     float yd = y1 - y3;
/* 1068 */     float xd = x1 - x3;
/* 1069 */     float ua = ((x4 - x3) * yd - (y4 - y3) * xd) / d;
/* 1070 */     if (ua < 0.0F || ua > 1.0F) return false;
/*      */     
/* 1072 */     float ub = ((x2 - x1) * yd - (y2 - y1) * xd) / d;
/* 1073 */     if (ub < 0.0F || ub > 1.0F) return false;
/*      */     
/* 1075 */     if (intersection != null) intersection.set(x1 + (x2 - x1) * ua, y1 + (y2 - y1) * ua); 
/* 1076 */     return true;
/*      */   }
/*      */   
/*      */   static float det(float a, float b, float c, float d) {
/* 1080 */     return a * d - b * c;
/*      */   }
/*      */   
/*      */   static double detd(double a, double b, double c, double d) {
/* 1084 */     return a * d - b * c;
/*      */   }
/*      */   
/*      */   public static boolean overlaps(Circle c1, Circle c2) {
/* 1088 */     return c1.overlaps(c2);
/*      */   }
/*      */   
/*      */   public static boolean overlaps(Rectangle r1, Rectangle r2) {
/* 1092 */     return r1.overlaps(r2);
/*      */   }
/*      */   
/*      */   public static boolean overlaps(Circle c, Rectangle r) {
/* 1096 */     float closestX = c.x;
/* 1097 */     float closestY = c.y;
/*      */     
/* 1099 */     if (c.x < r.x) {
/* 1100 */       closestX = r.x;
/* 1101 */     } else if (c.x > r.x + r.width) {
/* 1102 */       closestX = r.x + r.width;
/*      */     } 
/*      */     
/* 1105 */     if (c.y < r.y) {
/* 1106 */       closestY = r.y;
/* 1107 */     } else if (c.y > r.y + r.height) {
/* 1108 */       closestY = r.y + r.height;
/*      */     } 
/*      */     
/* 1111 */     closestX -= c.x;
/* 1112 */     closestX *= closestX;
/* 1113 */     closestY -= c.y;
/* 1114 */     closestY *= closestY;
/*      */     
/* 1116 */     return (closestX + closestY < c.radius * c.radius);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean overlapConvexPolygons(Polygon p1, Polygon p2) {
/* 1124 */     return overlapConvexPolygons(p1, p2, (MinimumTranslationVector)null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean overlapConvexPolygons(Polygon p1, Polygon p2, MinimumTranslationVector mtv) {
/* 1135 */     return overlapConvexPolygons(p1.getTransformedVertices(), p2.getTransformedVertices(), mtv);
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean overlapConvexPolygons(float[] verts1, float[] verts2, MinimumTranslationVector mtv) {
/* 1140 */     return overlapConvexPolygons(verts1, 0, verts1.length, verts2, 0, verts2.length, mtv);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean overlapConvexPolygons(float[] verts1, int offset1, int count1, float[] verts2, int offset2, int count2, MinimumTranslationVector mtv) {
/* 1157 */     if (mtv != null) {
/* 1158 */       mtv.depth = Float.MAX_VALUE;
/* 1159 */       mtv.normal.setZero();
/*      */     } 
/* 1161 */     boolean overlaps = overlapsOnAxisOfShape(verts2, offset2, count2, verts1, offset1, count1, mtv, true);
/* 1162 */     if (overlaps) {
/* 1163 */       overlaps = overlapsOnAxisOfShape(verts1, offset1, count1, verts2, offset2, count2, mtv, false);
/*      */     }
/*      */     
/* 1166 */     if (!overlaps) {
/* 1167 */       if (mtv != null) {
/* 1168 */         mtv.depth = 0.0F;
/* 1169 */         mtv.normal.setZero();
/*      */       } 
/* 1171 */       return false;
/*      */     } 
/* 1173 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static boolean overlapsOnAxisOfShape(float[] verts1, int offset1, int count1, float[] verts2, int offset2, int count2, MinimumTranslationVector mtv, boolean shapesShifted) {
/* 1185 */     int endA = offset1 + count1;
/* 1186 */     int endB = offset2 + count2;
/*      */     
/* 1188 */     for (int i = offset1; i < endA; i += 2) {
/* 1189 */       float x1 = verts1[i];
/* 1190 */       float y1 = verts1[i + 1];
/* 1191 */       float x2 = verts1[(i + 2) % count1];
/* 1192 */       float y2 = verts1[(i + 3) % count1];
/*      */ 
/*      */       
/* 1195 */       float axisX = y1 - y2;
/* 1196 */       float axisY = -(x1 - x2);
/*      */       
/* 1198 */       float len = (float)Math.sqrt((axisX * axisX + axisY * axisY));
/*      */       
/* 1200 */       axisX /= len;
/* 1201 */       axisY /= len;
/* 1202 */       float minA = Float.MAX_VALUE;
/* 1203 */       float maxA = -3.4028235E38F;
/*      */       
/* 1205 */       for (int v = offset1; v < endA; v += 2) {
/* 1206 */         float p = verts1[v] * axisX + verts1[v + 1] * axisY;
/* 1207 */         minA = Math.min(minA, p);
/* 1208 */         maxA = Math.max(maxA, p);
/*      */       } 
/*      */       
/* 1211 */       float minB = Float.MAX_VALUE;
/* 1212 */       float maxB = -3.4028235E38F;
/*      */ 
/*      */       
/* 1215 */       for (int j = offset2; j < endB; j += 2) {
/* 1216 */         float p = verts2[j] * axisX + verts2[j + 1] * axisY;
/* 1217 */         minB = Math.min(minB, p);
/* 1218 */         maxB = Math.max(maxB, p);
/*      */       } 
/*      */       
/* 1221 */       if (maxA < minB || maxB < minA) {
/* 1222 */         return false;
/*      */       }
/* 1224 */       if (mtv != null) {
/* 1225 */         float o = Math.min(maxA, maxB) - Math.max(minA, minB);
/* 1226 */         boolean aContainsB = (minA < minB && maxA > maxB);
/* 1227 */         boolean bContainsA = (minB < minA && maxB > maxA);
/*      */         
/* 1229 */         float mins = 0.0F;
/* 1230 */         float maxs = 0.0F;
/* 1231 */         if (aContainsB || bContainsA) {
/* 1232 */           mins = Math.abs(minA - minB);
/* 1233 */           maxs = Math.abs(maxA - maxB);
/* 1234 */           o += Math.min(mins, maxs);
/*      */         } 
/*      */         
/* 1237 */         if (mtv.depth > o) {
/* 1238 */           mtv.depth = o;
/*      */           
/* 1240 */           if (shapesShifted) {
/* 1241 */             boolean condition = (minA < minB);
/* 1242 */             axisX = condition ? axisX : -axisX;
/* 1243 */             axisY = condition ? axisY : -axisY;
/*      */           } else {
/* 1245 */             boolean condition = (minA > minB);
/* 1246 */             axisX = condition ? axisX : -axisX;
/* 1247 */             axisY = condition ? axisY : -axisY;
/*      */           } 
/*      */           
/* 1250 */           if (aContainsB || bContainsA) {
/* 1251 */             boolean bool = (mins > maxs) ? true : false;
/* 1252 */             axisX = bool ? axisX : -axisX;
/* 1253 */             axisY = bool ? axisY : -axisY;
/*      */           } 
/*      */           
/* 1256 */           mtv.normal.set(axisX, axisY);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1261 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void splitTriangle(float[] triangle, Plane plane, SplitTriangle split) {
/* 1281 */     int stride = triangle.length / 3;
/* 1282 */     boolean r1 = (plane.testPoint(triangle[0], triangle[1], triangle[2]) == Plane.PlaneSide.Back);
/* 1283 */     boolean r2 = (plane.testPoint(triangle[0 + stride], triangle[1 + stride], triangle[2 + stride]) == Plane.PlaneSide.Back);
/* 1284 */     boolean r3 = (plane.testPoint(triangle[0 + stride * 2], triangle[1 + stride * 2], triangle[2 + stride * 2]) == Plane.PlaneSide.Back);
/*      */ 
/*      */     
/* 1287 */     split.reset();
/*      */ 
/*      */     
/* 1290 */     if (r1 == r2 && r2 == r3) {
/* 1291 */       split.total = 1;
/* 1292 */       if (r1) {
/* 1293 */         split.numBack = 1;
/* 1294 */         System.arraycopy(triangle, 0, split.back, 0, triangle.length);
/*      */       } else {
/* 1296 */         split.numFront = 1;
/* 1297 */         System.arraycopy(triangle, 0, split.front, 0, triangle.length);
/*      */       } 
/*      */       
/*      */       return;
/*      */     } 
/*      */     
/* 1303 */     split.total = 3;
/* 1304 */     split.numFront = (r1 ? 0 : 1) + (r2 ? 0 : 1) + (r3 ? 0 : 1);
/* 1305 */     split.numBack = split.total - split.numFront;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1310 */     split.setSide(!r1);
/*      */ 
/*      */     
/* 1313 */     int first = 0;
/* 1314 */     int second = stride;
/* 1315 */     if (r1 != r2) {
/*      */       
/* 1317 */       splitEdge(triangle, first, second, stride, plane, split.edgeSplit, 0);
/*      */ 
/*      */       
/* 1320 */       split.add(triangle, first, stride);
/* 1321 */       split.add(split.edgeSplit, 0, stride);
/*      */ 
/*      */       
/* 1324 */       split.setSide(!split.getSide());
/* 1325 */       split.add(split.edgeSplit, 0, stride);
/*      */     } else {
/*      */       
/* 1328 */       split.add(triangle, first, stride);
/*      */     } 
/*      */ 
/*      */     
/* 1332 */     first = stride;
/* 1333 */     second = stride + stride;
/* 1334 */     if (r2 != r3) {
/*      */       
/* 1336 */       splitEdge(triangle, first, second, stride, plane, split.edgeSplit, 0);
/*      */ 
/*      */       
/* 1339 */       split.add(triangle, first, stride);
/* 1340 */       split.add(split.edgeSplit, 0, stride);
/*      */ 
/*      */       
/* 1343 */       split.setSide(!split.getSide());
/* 1344 */       split.add(split.edgeSplit, 0, stride);
/*      */     } else {
/*      */       
/* 1347 */       split.add(triangle, first, stride);
/*      */     } 
/*      */ 
/*      */     
/* 1351 */     first = stride + stride;
/* 1352 */     second = 0;
/* 1353 */     if (r3 != r1) {
/*      */       
/* 1355 */       splitEdge(triangle, first, second, stride, plane, split.edgeSplit, 0);
/*      */ 
/*      */       
/* 1358 */       split.add(triangle, first, stride);
/* 1359 */       split.add(split.edgeSplit, 0, stride);
/*      */ 
/*      */       
/* 1362 */       split.setSide(!split.getSide());
/* 1363 */       split.add(split.edgeSplit, 0, stride);
/*      */     } else {
/*      */       
/* 1366 */       split.add(triangle, first, stride);
/*      */     } 
/*      */ 
/*      */     
/* 1370 */     if (split.numFront == 2) {
/* 1371 */       System.arraycopy(split.front, stride * 2, split.front, stride * 3, stride * 2);
/* 1372 */       System.arraycopy(split.front, 0, split.front, stride * 5, stride);
/*      */     } else {
/* 1374 */       System.arraycopy(split.back, stride * 2, split.back, stride * 3, stride * 2);
/* 1375 */       System.arraycopy(split.back, 0, split.back, stride * 5, stride);
/*      */     } 
/*      */   }
/*      */   
/* 1379 */   static Vector3 intersection = new Vector3();
/*      */   
/*      */   private static void splitEdge(float[] vertices, int s, int e, int stride, Plane plane, float[] split, int offset) {
/* 1382 */     float t = intersectLinePlane(vertices[s], vertices[s + 1], vertices[s + 2], vertices[e], vertices[e + 1], vertices[e + 2], plane, intersection);
/*      */     
/* 1384 */     split[offset + 0] = intersection.x;
/* 1385 */     split[offset + 1] = intersection.y;
/* 1386 */     split[offset + 2] = intersection.z;
/* 1387 */     for (int i = 3; i < stride; i++) {
/* 1388 */       float a = vertices[s + i];
/* 1389 */       float b = vertices[e + i];
/* 1390 */       split[offset + i] = a + t * (b - a);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static class SplitTriangle {
/*      */     public float[] front;
/*      */     public float[] back;
/*      */     float[] edgeSplit;
/*      */     public int numFront;
/*      */     public int numBack;
/*      */     public int total;
/*      */     boolean frontCurrent = false;
/* 1402 */     int frontOffset = 0;
/* 1403 */     int backOffset = 0;
/*      */ 
/*      */ 
/*      */     
/*      */     public SplitTriangle(int numAttributes) {
/* 1408 */       this.front = new float[numAttributes * 3 * 2];
/* 1409 */       this.back = new float[numAttributes * 3 * 2];
/* 1410 */       this.edgeSplit = new float[numAttributes];
/*      */     }
/*      */ 
/*      */     
/*      */     public String toString() {
/* 1415 */       return "SplitTriangle [front=" + Arrays.toString(this.front) + ", back=" + Arrays.toString(this.back) + ", numFront=" + this.numFront + ", numBack=" + this.numBack + ", total=" + this.total + "]";
/*      */     }
/*      */ 
/*      */     
/*      */     void setSide(boolean front) {
/* 1420 */       this.frontCurrent = front;
/*      */     }
/*      */     
/*      */     boolean getSide() {
/* 1424 */       return this.frontCurrent;
/*      */     }
/*      */     
/*      */     void add(float[] vertex, int offset, int stride) {
/* 1428 */       if (this.frontCurrent) {
/* 1429 */         System.arraycopy(vertex, offset, this.front, this.frontOffset, stride);
/* 1430 */         this.frontOffset += stride;
/*      */       } else {
/* 1432 */         System.arraycopy(vertex, offset, this.back, this.backOffset, stride);
/* 1433 */         this.backOffset += stride;
/*      */       } 
/*      */     }
/*      */     
/*      */     void reset() {
/* 1438 */       this.frontCurrent = false;
/* 1439 */       this.frontOffset = 0;
/* 1440 */       this.backOffset = 0;
/* 1441 */       this.numFront = 0;
/* 1442 */       this.numBack = 0;
/* 1443 */       this.total = 0;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static class MinimumTranslationVector
/*      */   {
/* 1450 */     public Vector2 normal = new Vector2();
/*      */     
/* 1452 */     public float depth = 0.0F;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\Intersector.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */