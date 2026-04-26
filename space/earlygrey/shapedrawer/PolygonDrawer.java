/*     */ package space.earlygrey.shapedrawer;
/*     */ 
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ 
/*     */ class PolygonDrawer
/*     */   extends DrawerTemplate<BatchManager> {
/*   7 */   static final Vector2 centre = new Vector2(), radius = new Vector2();
/*     */   
/*     */   PolygonDrawer(BatchManager batchManager, AbstractShapeDrawer drawer) {
/*  10 */     super(batchManager, drawer);
/*     */   }
/*     */   
/*     */   void polygon(float centreX, float centreY, int sides, float radiusX, float radiusY, float rotation, float lineWidth, JoinType joinType, float startAngle, float radians) {
/*  14 */     if (radians == 0.0F)
/*  15 */       return;  radians = Math.min(radians, 6.2831855F);
/*     */     
/*  17 */     float halfLineWidth = 0.5F * lineWidth;
/*     */     
/*  19 */     centre.set(centreX, centreY);
/*  20 */     radius.set(radiusX, radiusY);
/*     */     
/*  22 */     boolean wasCaching = this.batchManager.startCaching();
/*  23 */     if (joinType == JoinType.NONE) {
/*  24 */       drawPolygonNoJoin(centre, sides, lineWidth, rotation, radius, startAngle, radians);
/*     */     } else {
/*  26 */       drawPolygonWithJoin(centre, sides, halfLineWidth, rotation, radius, startAngle, radians, (joinType == JoinType.SMOOTH));
/*     */     } 
/*  28 */     if (!wasCaching) this.batchManager.endCaching(); 
/*     */   }
/*     */   
/*     */   void drawPolygonNoJoin(Vector2 centre, int sides, float lineWidth, float rotation, Vector2 radius, float startAngle, float radians) {
/*  32 */     float angleInterval = 6.2831855F / sides;
/*  33 */     float endAngle = startAngle + radians;
/*     */     
/*  35 */     float cos = (float)Math.cos(angleInterval), sin = (float)Math.sin(angleInterval);
/*  36 */     float cosRot = (float)Math.cos(rotation), sinRot = (float)Math.sin(rotation);
/*     */     
/*  38 */     int start = (int)Math.ceil((sides * startAngle / 6.2831855F));
/*  39 */     int end = (int)Math.floor((sides * endAngle / 6.2831855F)) + 1;
/*     */     
/*  41 */     dir.set(1.0F, 0.0F).rotateRad(Math.min(start * angleInterval, endAngle));
/*  42 */     A.set(1.0F, 0.0F).rotateRad(startAngle).scl(radius);
/*  43 */     B.set(dir).scl(radius);
/*     */     
/*  45 */     for (int i = start; i <= end; i++) {
/*  46 */       float x1 = A.x * cosRot - A.y * sinRot + centre.x, y1 = A.x * sinRot + A.y * cosRot + centre.y;
/*  47 */       float x2 = B.x * cosRot - B.y * sinRot + centre.x, y2 = B.x * sinRot + B.y * cosRot + centre.y;
/*  48 */       this.drawer.lineDrawer.pushLine(x1, y1, x2, y2, lineWidth, false);
/*  49 */       if (i < end - 1) {
/*  50 */         A.set(B);
/*  51 */         dir.set(dir.x * cos - dir.y * sin, dir.x * sin + dir.y * cos);
/*  52 */         B.set(dir).scl(radius);
/*  53 */       } else if (i == end - 1) {
/*  54 */         A.set(B);
/*  55 */         B.set(1.0F, 0.0F).rotateRad(endAngle).scl(radius);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   void drawPolygonWithJoin(Vector2 centre, int sides, float halfLineWidth, float rotation, Vector2 radius, float startAngle, float radians, boolean smooth) {
/*     */     int start, end;
/*  62 */     float c = this.batchManager.floatBits;
/*     */     
/*  64 */     boolean full = ShapeUtils.epsilonEquals(radians, 6.2831855F);
/*     */     
/*  66 */     float angleInterval = 6.2831855F / sides;
/*  67 */     float endAngle = startAngle + radians;
/*     */     
/*  69 */     float cos = (float)Math.cos(angleInterval), sin = (float)Math.sin(angleInterval);
/*  70 */     float cosRot = (float)Math.cos(rotation), sinRot = (float)Math.sin(rotation);
/*     */ 
/*     */ 
/*     */     
/*  74 */     if (full) {
/*  75 */       start = 1;
/*  76 */       end = sides;
/*  77 */       dir.set(1.0F, 0.0F).rotateRad(start * angleInterval);
/*  78 */       A.set(1.0F, 0.0F).rotateRad((start - 2) * angleInterval).scl(radius);
/*  79 */       C.set(dir).scl(radius);
/*  80 */       B.set(1.0F, 0.0F).rotateRad((start - 1) * angleInterval).scl(radius);
/*     */     } else {
/*  82 */       start = (int)Math.ceil((sides * startAngle / 6.2831855F));
/*  83 */       if (ShapeUtils.epsilonEquals(start * angleInterval, startAngle)) start++; 
/*  84 */       end = (int)Math.floor((sides * endAngle / 6.2831855F)) + 1;
/*  85 */       end = Math.min(end, start + sides);
/*  86 */       dir.set(1.0F, 0.0F).rotateRad(Math.min(start * angleInterval, endAngle));
/*  87 */       A.set(1.0F, 0.0F).rotateRad((start - 1) * angleInterval).scl(radius);
/*  88 */       B.set(1.0F, 0.0F).rotateRad(startAngle).scl(radius);
/*  89 */       C.set(dir).scl(radius);
/*     */     } 
/*  91 */     for (int i = start; i <= end; i++) {
/*     */       
/*  93 */       this.batchManager.ensureSpaceForQuad();
/*     */       
/*  95 */       if (!full && i == start) {
/*  96 */         Joiner.prepareRadialEndpoint(B, D, E, halfLineWidth);
/*     */       }
/*  98 */       else if (smooth) {
/*  99 */         Joiner.prepareSmoothJoin(A, B, C, D, E, halfLineWidth, true);
/*     */       } else {
/* 101 */         Joiner.preparePointyJoin(A, B, C, D, E, halfLineWidth);
/*     */       } 
/*     */       
/* 104 */       vert1(E.x * cosRot - E.y * sinRot + centre.x, E.x * sinRot + E.y * cosRot + centre.y);
/* 105 */       vert2(D.x * cosRot - D.y * sinRot + centre.x, D.x * sinRot + D.y * cosRot + centre.y);
/*     */       
/* 107 */       if (full || i < end) {
/* 108 */         A.set(B);
/* 109 */         B.set(C);
/* 110 */         dir.set(dir.x * cos - dir.y * sin, dir.x * sin + dir.y * cos);
/* 111 */         C.set(dir).scl(radius);
/*     */       } else {
/* 113 */         B.set(1.0F, 0.0F).rotateRad(endAngle).scl(radius);
/*     */       } 
/*     */       
/* 116 */       if (full || i < end) {
/* 117 */         if (smooth) {
/* 118 */           Joiner.prepareSmoothJoin(A, B, C, D, E, halfLineWidth, false);
/*     */         } else {
/* 120 */           Joiner.preparePointyJoin(A, B, C, D, E, halfLineWidth);
/*     */         } 
/*     */       } else {
/* 123 */         Joiner.prepareRadialEndpoint(B, D, E, halfLineWidth);
/*     */       } 
/*     */       
/* 126 */       vert3(D.x * cosRot - D.y * sinRot + centre.x, D.x * sinRot + D.y * cosRot + centre.y);
/* 127 */       vert4(E.x * cosRot - E.y * sinRot + centre.x, E.x * sinRot + E.y * cosRot + centre.y);
/*     */       
/* 129 */       color(c, c, c, c);
/* 130 */       this.batchManager.pushQuad();
/*     */       
/* 132 */       if (smooth && (full || i < end)) drawSmoothJoinFill(A, B, C, D, E, centre, cosRot, sinRot, halfLineWidth); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\PolygonDrawer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */