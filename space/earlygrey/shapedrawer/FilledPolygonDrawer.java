/*     */ package space.earlygrey.shapedrawer;
/*     */ 
/*     */ import com.badlogic.gdx.math.EarClippingTriangulator;
/*     */ import com.badlogic.gdx.utils.ShortArray;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class FilledPolygonDrawer<T extends BatchManager>
/*     */   extends DrawerTemplate<T>
/*     */ {
/*  16 */   static final EarClippingTriangulator triangulator = new EarClippingTriangulator();
/*     */   
/*     */   FilledPolygonDrawer(T batchManager, AbstractShapeDrawer drawer) {
/*  19 */     super(batchManager, drawer);
/*     */   }
/*     */   
/*     */   abstract void polygon(float paramFloat1, float paramFloat2, int paramInt, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9);
/*     */   
/*     */   abstract void polygon(float[] paramArrayOffloat, short[] paramArrayOfshort, int paramInt, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */   
/*     */   void polygon(float[] vertices, short[] triangles, int trianglesCount) {
/*  27 */     polygon(vertices, triangles, trianglesCount, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   void polygon(float[] vertices) {
/*  31 */     polygon(vertices, 0, vertices.length);
/*     */   }
/*     */   
/*     */   void polygon(float[] vertices, int offset, int count) {
/*  35 */     ShortArray triangles = triangulator.computeTriangles(vertices, offset, count);
/*  36 */     polygon(vertices, triangles);
/*     */   }
/*     */   
/*     */   void polygon(float[] vertices, ShortArray triangles) {
/*  40 */     polygon(vertices, triangles.items, triangles.size);
/*     */   }
/*     */   
/*     */   void polygon(float[] vertices, short[] triangles) {
/*  44 */     polygon(vertices, triangles, triangles.length);
/*     */   }
/*     */   
/*     */   void polygon(float[] vertices, short[] triangles, float offsetX, float offsetY) {
/*  48 */     polygon(vertices, triangles, triangles.length, offsetX, offsetY, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   void rectangle(float x, float y, float width, float height, float rotation) {
/*  52 */     float c = ((BatchManager)this.batchManager).floatBits;
/*  53 */     rectangle(x, y, width, height, rotation, c, c, c, c);
/*     */   }
/*     */   
/*     */   void rectangle(float x, float y, float width, float height, float rotation, float c1, float c2, float c3, float c4) {
/*  57 */     boolean caching = this.batchManager.isCachingDraws();
/*  58 */     this.batchManager.ensureSpaceForQuad();
/*  59 */     float cos = (float)Math.cos(rotation), sin = (float)Math.sin(rotation);
/*  60 */     float halfWidth = 0.5F * width, halfHeight = 0.5F * height;
/*  61 */     float centreX = x + halfWidth, centreY = y + halfHeight;
/*  62 */     x1(halfWidth * cos - halfHeight * sin + centreX);
/*  63 */     y1(halfWidth * sin + halfHeight * cos + centreY);
/*  64 */     x2(-halfWidth * cos - halfHeight * sin + centreX);
/*  65 */     y2(-halfWidth * sin + halfHeight * cos + centreY);
/*  66 */     x3(-halfWidth * cos - -halfHeight * sin + centreX);
/*  67 */     y3(-halfWidth * sin + -halfHeight * cos + centreY);
/*  68 */     x4(halfWidth * cos - -halfHeight * sin + centreX);
/*  69 */     y4(halfWidth * sin + -halfHeight * cos + centreY);
/*  70 */     color(c1, c2, c3, c4);
/*  71 */     this.batchManager.pushQuad();
/*  72 */     if (!caching) this.batchManager.pushToBatch(); 
/*     */   }
/*     */   
/*     */   public void triangle(float x1, float y1, float x2, float y2, float x3, float y3, float color1, float color2, float color3) {
/*  76 */     boolean caching = this.batchManager.isCachingDraws();
/*  77 */     vert1(x1, y1);
/*  78 */     vert2(x2, y2);
/*  79 */     vert3(x3, y3);
/*  80 */     color(color1, color2, color3);
/*  81 */     this.batchManager.pushTriangle();
/*  82 */     if (!caching) this.batchManager.pushToBatch(); 
/*     */   }
/*     */   
/*     */   static class BatchFilledPolygonDrawer
/*     */     extends FilledPolygonDrawer<BatchManager> {
/*     */     BatchFilledPolygonDrawer(BatchManager batchManager, AbstractShapeDrawer drawer) {
/*  88 */       super(batchManager, drawer);
/*     */     }
/*     */ 
/*     */     
/*     */     void polygon(float centreX, float centreY, int sides, float radiusX, float radiusY, float rotation, float startAngle, float radians, float innerColor, float outerColor) {
/*  93 */       if (radians == 0.0F)
/*  94 */         return;  radians = Math.min(radians, 6.2831855F);
/*     */       
/*  96 */       boolean wasCaching = this.batchManager.startCaching();
/*     */       
/*  98 */       float angleInterval = 6.2831855F / sides;
/*  99 */       float endAngle = startAngle + radians;
/*     */       
/* 101 */       float cos = (float)Math.cos(angleInterval), sin = (float)Math.sin(angleInterval);
/* 102 */       float cosRot = (float)Math.cos(rotation), sinRot = (float)Math.sin(rotation);
/*     */       
/* 104 */       int start = (int)Math.ceil((sides * startAngle / 6.2831855F));
/* 105 */       int end = (int)Math.floor((sides * endAngle / 6.2831855F)) + 1;
/*     */       
/* 107 */       if (ShapeUtils.epsilonEquals(start * angleInterval, startAngle)) start++;
/*     */       
/* 109 */       B.set(1.0F, 0.0F).rotateRad(startAngle).scl(radiusX, radiusY);
/*     */ 
/*     */       
/* 112 */       int n = end - start + 1;
/* 113 */       if (n < 2) {
/*     */ 
/*     */         
/* 116 */         this.batchManager.ensureSpaceForTriangle();
/* 117 */         A.set(1.0F, 0.0F).rotateRad(startAngle).scl(radiusX, radiusY);
/* 118 */         B.set(1.0F, 0.0F).rotateRad(endAngle).scl(radiusX, radiusY);
/* 119 */         vert1(centreX, centreY);
/* 120 */         x2(A.x * cosRot - A.y * sinRot + centreX);
/* 121 */         y2(A.x * sinRot + A.y * cosRot + centreY);
/* 122 */         x3(B.x * cosRot - B.y * sinRot + centreX);
/* 123 */         y3(B.x * sinRot + B.y * cosRot + centreY);
/* 124 */         color(innerColor, outerColor, outerColor);
/* 125 */         this.batchManager.pushTriangle();
/*     */       } else {
/*     */         
/* 128 */         dir.set(1.0F, 0.0F).rotateRad(Math.min(start * angleInterval, endAngle));
/* 129 */         C.set(dir).scl(radiusX, radiusY);
/*     */       } 
/*     */ 
/*     */       
/* 133 */       for (int i = 0; i < n - 1; i++) {
/*     */         
/* 135 */         A.set(B);
/* 136 */         B.set(C);
/* 137 */         if (i < n - 2) {
/* 138 */           dir.set(dir.x * cos - dir.y * sin, dir.x * sin + dir.y * cos);
/* 139 */           C.set(dir).scl(radiusX, radiusY);
/*     */         } else {
/* 141 */           C.set(1.0F, 0.0F).rotateRad(endAngle).scl(radiusX, radiusY);
/*     */         } 
/*     */         
/* 144 */         if (i % 2 == 0) {
/*     */           
/* 146 */           this.batchManager.ensureSpaceForQuad();
/* 147 */           vert1(centreX, centreY);
/* 148 */           x2(A.x * cosRot - A.y * sinRot + centreX);
/* 149 */           y2(A.x * sinRot + A.y * cosRot + centreY);
/* 150 */           x3(B.x * cosRot - B.y * sinRot + centreX);
/* 151 */           y3(B.x * sinRot + B.y * cosRot + centreY);
/* 152 */           x4(C.x * cosRot - C.y * sinRot + centreX);
/* 153 */           y4(C.x * sinRot + C.y * cosRot + centreY);
/* 154 */           color(innerColor, outerColor, outerColor, outerColor);
/* 155 */           this.batchManager.pushQuad();
/* 156 */         } else if (i == n - 2) {
/*     */           
/* 158 */           this.batchManager.ensureSpaceForTriangle();
/* 159 */           C.set(1.0F, 0.0F).rotateRad(endAngle).scl(radiusX, radiusY);
/* 160 */           vert1(centreX, centreY);
/* 161 */           x2(B.x * cosRot - B.y * sinRot + centreX);
/* 162 */           y2(B.x * sinRot + B.y * cosRot + centreY);
/* 163 */           x3(C.x * cosRot - C.y * sinRot + centreX);
/* 164 */           y3(C.x * sinRot + C.y * cosRot + centreY);
/* 165 */           color(innerColor, outerColor, outerColor);
/* 166 */           this.batchManager.pushTriangle();
/*     */         } 
/*     */       } 
/*     */       
/* 170 */       if (!wasCaching) this.batchManager.endCaching();
/*     */     
/*     */     }
/*     */     
/*     */     void polygon(float[] vertices, short[] triangles, int trianglesCount, float x, float y, float scaleX, float scaleY) {
/* 175 */       float c = this.batchManager.floatBits;
/* 176 */       for (int i = 0; i < trianglesCount; i += 3) {
/* 177 */         this.batchManager.ensureSpaceForTriangle();
/* 178 */         vert1(scaleX * vertices[2 * triangles[i]] + x, scaleY * vertices[2 * triangles[i] + 1] + y);
/* 179 */         vert2(scaleX * vertices[2 * triangles[i + 1]] + x, scaleY * vertices[2 * triangles[i + 1] + 1] + y);
/* 180 */         vert3(scaleX * vertices[2 * triangles[i + 2]] + x, scaleY * vertices[2 * triangles[i + 2] + 1] + y);
/* 181 */         color(c, c, c);
/* 182 */         this.batchManager.pushTriangle();
/*     */       } 
/* 184 */       this.batchManager.pushToBatch();
/*     */     }
/*     */   }
/*     */   
/*     */   static class PolygonBatchFilledPolygonDrawer
/*     */     extends FilledPolygonDrawer<PolygonBatchManager> {
/*     */     PolygonBatchFilledPolygonDrawer(PolygonBatchManager batchManager, AbstractShapeDrawer drawer) {
/* 191 */       super(batchManager, drawer);
/*     */     }
/*     */ 
/*     */     
/*     */     void polygon(float centreX, float centreY, int sides, float radiusX, float radiusY, float rotation, float startAngle, float radians, float innerColor, float outerColor) {
/* 196 */       if (radians == 0.0F)
/* 197 */         return;  radians = Math.min(radians, 6.2831855F);
/*     */       
/* 199 */       boolean wasCaching = this.batchManager.startCaching();
/*     */       
/* 201 */       float angleInterval = 6.2831855F / sides;
/* 202 */       float endAngle = startAngle + radians;
/*     */       
/* 204 */       float cos = (float)Math.cos(angleInterval), sin = (float)Math.sin(angleInterval);
/* 205 */       float cosRot = (float)Math.cos(rotation), sinRot = (float)Math.sin(rotation);
/*     */       
/* 207 */       int start = (int)Math.ceil((sides * startAngle / 6.2831855F));
/* 208 */       int end = (int)Math.floor((sides * endAngle / 6.2831855F)) + 1;
/*     */       
/* 210 */       if (ShapeUtils.epsilonEquals(start * angleInterval, startAngle)) start++;
/*     */       
/* 212 */       int n = end - start + 1;
/* 213 */       this.batchManager.ensureSpace(n + 2);
/* 214 */       int vertexOffset = this.batchManager.getVerticesArrayIndex();
/*     */ 
/*     */       
/* 217 */       vert1(centreX, centreY);
/* 218 */       color1(innerColor);
/* 219 */       this.batchManager.pushVertex();
/*     */ 
/*     */       
/* 222 */       A.set(1.0F, 0.0F).rotateRad(startAngle).scl(radiusX, radiusY);
/* 223 */       x1(A.x * cosRot - A.y * sinRot + centreX);
/* 224 */       y1(A.x * sinRot + A.y * cosRot + centreY);
/* 225 */       color1(outerColor);
/* 226 */       this.batchManager.pushVertex();
/* 227 */       this.batchManager.pushTriangleIndices((short)vertexOffset, (short)(vertexOffset + 1), (short)(vertexOffset + 2));
/*     */ 
/*     */       
/* 230 */       dir.set(1.0F, 0.0F).rotateRad(Math.min(start * angleInterval, endAngle));
/* 231 */       A.set(dir).scl(radiusX, radiusY);
/* 232 */       for (int i = 0; i < n - 1; i++) {
/* 233 */         x1(A.x * cosRot - A.y * sinRot + centreX);
/* 234 */         y1(A.x * sinRot + A.y * cosRot + centreY);
/* 235 */         color1(outerColor);
/* 236 */         this.batchManager.pushVertex();
/* 237 */         dir.set(dir.x * cos - dir.y * sin, dir.x * sin + dir.y * cos);
/* 238 */         A.set(dir).scl(radiusX, radiusY);
/*     */         
/* 240 */         this.batchManager.pushTriangleIndices((short)vertexOffset, (short)(vertexOffset + i + 2), (short)(vertexOffset + i + 3));
/*     */       } 
/*     */ 
/*     */       
/* 244 */       A.set(1.0F, 0.0F).rotateRad(endAngle).scl(radiusX, radiusY);
/* 245 */       x1(A.x * cosRot - A.y * sinRot + centreX);
/* 246 */       y1(A.x * sinRot + A.y * cosRot + centreY);
/* 247 */       color1(outerColor);
/* 248 */       this.batchManager.pushVertex();
/*     */       
/* 250 */       if (!wasCaching) this.batchManager.endCaching();
/*     */     
/*     */     }
/*     */     
/*     */     void polygon(float[] vertices, short[] triangles, int trianglesCount, float offsetX, float offsetY, float scaleX, float scaleY) {
/* 255 */       int n = vertices.length / 2;
/* 256 */       this.batchManager.ensureSpace(n);
/* 257 */       this.batchManager.pushVertexData(vertices, triangles, trianglesCount, this.batchManager.floatBits, offsetX, offsetY, scaleX, scaleY);
/*     */       
/* 259 */       this.batchManager.pushToBatch();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\FilledPolygonDrawer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */