/*     */ package space.earlygrey.shapedrawer;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.PolygonBatch;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ 
/*     */ 
/*     */ class PolygonBatchManager
/*     */   extends BatchManager
/*     */ {
/*     */   protected short[] triangles;
/*  12 */   protected int triangleCount = 0;
/*     */   
/*     */   PolygonBatchManager(PolygonBatch batch, TextureRegion region) {
/*  15 */     super((Batch)batch, region);
/*     */ 
/*     */ 
/*     */     
/*  19 */     int trianglesLength = (int)Math.ceil((this.verts.length / 5 * 3));
/*  20 */     this.triangles = new short[trianglesLength];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PolygonBatch getBatch() {
/*  27 */     return (PolygonBatch)super.getBatch();
/*     */   }
/*     */ 
/*     */   
/*     */   Drawing createDrawing() {
/*  32 */     return new Drawing.PolygonDrawing(this);
/*     */   }
/*     */ 
/*     */   
/*     */   void pushQuad() {
/*  37 */     pushTriangleIndices((short)this.vertexCount, (short)(this.vertexCount + 1), (short)(this.vertexCount + 2));
/*  38 */     pushTriangleIndices((short)this.vertexCount, (short)(this.vertexCount + 2), (short)(this.vertexCount + 3));
/*  39 */     super.pushQuad();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   void pushTriangle() {
/*  45 */     pushTriangleIndices((short)this.vertexCount, (short)(this.vertexCount + 1), (short)(this.vertexCount + 2));
/*  46 */     this.vertexCount += 3;
/*     */   }
/*     */   
/*     */   void pushTriangleIndices(short t1, short t2, short t3) {
/*  50 */     int t = getTrianglesArrayOffset();
/*  51 */     this.triangles[t] = t1;
/*  52 */     this.triangles[t + 1] = t2;
/*  53 */     this.triangles[t + 2] = t3;
/*  54 */     this.triangleCount++;
/*     */   }
/*     */   
/*     */   protected void pushVertexData(float[] vertices, short[] triangles, int trianglesArrayCount, float color) {
/*  58 */     pushVertexData(vertices, triangles, trianglesArrayCount, color, 0.0F, 0.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void pushVertexData(float[] vertices, short[] triangles, int trianglesArrayCount, float color, float offsetX, float offsetY, float scaleX, float scaleY) {
/*  64 */     int v = getVerticesArrayIndex();
/*     */     
/*  66 */     int t = getTrianglesArrayOffset(); int j, n;
/*  67 */     for (j = 0, n = trianglesArrayCount; j < n; j++) {
/*  68 */       this.triangles[t + j] = (short)(this.vertexCount + triangles[j]);
/*     */     }
/*  70 */     this.triangleCount += trianglesArrayCount / 3;
/*     */     
/*  72 */     for (j = 0; j < vertices.length; j += 2) {
/*  73 */       float x = scaleX * vertices[j] + offsetX, y = scaleY * vertices[j + 1] + offsetY;
/*  74 */       this.verts[v + 0] = x;
/*  75 */       this.verts[v + 1] = y;
/*  76 */       this.verts[v + 2] = color;
/*  77 */       v += 5;
/*     */     } 
/*  79 */     this.vertexCount += vertices.length / 2;
/*     */   }
/*     */ 
/*     */   
/*     */   void ensureSpaceForTriangle() {
/*  84 */     ensureSpace(3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void pushToBatch() {
/*  93 */     if (this.vertexCount == 0)
/*  94 */       return;  if (isRecording()) {
/*  95 */       this.drawing.pushVertices(this.verts, getVerticesArrayIndex());
/*     */     } else {
/*  97 */       getBatch().draw(this.r.getTexture(), this.verts, 0, getVerticesArrayIndex(), this.triangles, 0, getTrianglesArrayOffset());
/*     */     } 
/*     */     
/* 100 */     this.vertexCount = 0;
/* 101 */     this.triangleCount = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   void increaseCacheSize(int minSize) {
/* 106 */     super.increaseCacheSize(minSize);
/* 107 */     int trianglesLength = (int)Math.ceil((this.verts.length / 5 * 3));
/* 108 */     this.triangles = new short[trianglesLength];
/*     */   }
/*     */   
/*     */   int getTrianglesArrayOffset() {
/* 112 */     return 3 * this.triangleCount;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\PolygonBatchManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */