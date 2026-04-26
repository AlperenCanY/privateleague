/*     */ package com.badlogic.gdx.math;
/*     */ 
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Pool;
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
/*     */ public class Bresenham2
/*     */ {
/*  29 */   private final Array<GridPoint2> points = new Array();
/*  30 */   private final Pool<GridPoint2> pool = new Pool<GridPoint2>()
/*     */     {
/*     */       protected GridPoint2 newObject() {
/*  33 */         return new GridPoint2();
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<GridPoint2> line(GridPoint2 start, GridPoint2 end) {
/*  42 */     return line(start.x, start.y, end.x, end.y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<GridPoint2> line(int startX, int startY, int endX, int endY) {
/*  52 */     this.pool.freeAll(this.points);
/*  53 */     this.points.clear();
/*  54 */     return line(startX, startY, endX, endY, this.pool, this.points);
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
/*     */   
/*     */   public Array<GridPoint2> line(int startX, int startY, int endX, int endY, Pool<GridPoint2> pool, Array<GridPoint2> output) {
/*  67 */     int w = endX - startX;
/*  68 */     int h = endY - startY;
/*  69 */     int dx1 = 0, dy1 = 0, dx2 = 0, dy2 = 0;
/*  70 */     if (w < 0) {
/*  71 */       dx1 = -1;
/*  72 */       dx2 = -1;
/*  73 */     } else if (w > 0) {
/*  74 */       dx1 = 1;
/*  75 */       dx2 = 1;
/*     */     } 
/*  77 */     if (h < 0) {
/*  78 */       dy1 = -1;
/*  79 */     } else if (h > 0) {
/*  80 */       dy1 = 1;
/*  81 */     }  int longest = Math.abs(w);
/*  82 */     int shortest = Math.abs(h);
/*  83 */     if (longest < shortest) {
/*  84 */       longest = Math.abs(h);
/*  85 */       shortest = Math.abs(w);
/*  86 */       if (h < 0)
/*  87 */       { dy2 = -1; }
/*  88 */       else if (h > 0) { dy2 = 1; }
/*  89 */        dx2 = 0;
/*     */     } 
/*  91 */     int shortest2 = shortest << 1;
/*  92 */     int longest2 = longest << 1;
/*  93 */     int numerator = 0;
/*  94 */     for (int i = 0; i <= longest; i++) {
/*  95 */       GridPoint2 point = (GridPoint2)pool.obtain();
/*  96 */       point.set(startX, startY);
/*  97 */       output.add(point);
/*  98 */       numerator += shortest2;
/*  99 */       if (numerator > longest) {
/* 100 */         numerator -= longest2;
/* 101 */         startX += dx1;
/* 102 */         startY += dy1;
/*     */       } else {
/* 104 */         startX += dx2;
/* 105 */         startY += dy2;
/*     */       } 
/*     */     } 
/* 108 */     return output;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\Bresenham2.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */