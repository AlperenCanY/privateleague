/*     */ package space.earlygrey.shapedrawer;
/*     */ 
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Drawing
/*     */ {
/*     */   BatchManager batchManager;
/*     */   Array<float[]> vertexBatches;
/*     */   private float[] tmpVertices;
/*     */   private float offsetX;
/*     */   private float offsetY;
/*  19 */   private float scaleX = 1.0F, scaleY = 1.0F;
/*     */   
/*     */   Drawing(BatchManager batchManager) {
/*  22 */     this.batchManager = batchManager;
/*  23 */     this.vertexBatches = new Array();
/*     */   }
/*     */   
/*     */   public void draw() {
/*  27 */     draw(this.offsetX, this.offsetY);
/*     */   }
/*     */   
/*     */   public void draw(float x, float y) {
/*  31 */     draw(x, y, this.scaleX, this.scaleY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(float x, float y, float scaleX, float scaleY) {
/*  38 */     if (this.batchManager.r == null) throw new IllegalStateException("The texture region is null. Please set a texture region first (e.g. in the constructor or by calling setTextureRegion(TextureRegion region))"); 
/*  39 */     for (int i = 0; i < this.vertexBatches.size; i++) {
/*  40 */       float[] vertices = (float[])this.vertexBatches.get(i);
/*  41 */       getBatchManager().getBatch().draw(this.batchManager.r.getTexture(), applyTransformation(vertices, x, y, scaleX, scaleY), 0, vertices.length);
/*     */     } 
/*     */   }
/*     */   
/*     */   void pushVertices(float[] vertices, int count) {
/*  46 */     float[] copy = new float[count];
/*  47 */     System.arraycopy(vertices, 0, copy, 0, count);
/*  48 */     this.vertexBatches.add(copy);
/*     */   }
/*     */   
/*     */   void finalise() {
/*  52 */     this.vertexBatches.setSize(this.vertexBatches.size);
/*  53 */     int max = 0;
/*  54 */     for (int i = 0; i < this.vertexBatches.size; i++) {
/*  55 */       float[] vertices = (float[])this.vertexBatches.get(i);
/*  56 */       if (vertices.length > max) {
/*  57 */         max = vertices.length;
/*     */       }
/*     */     } 
/*  60 */     this.tmpVertices = new float[max];
/*     */   }
/*     */   
/*     */   float[] applyTransformation(float[] vertices, float x, float y, float scaleX, float scaleY) {
/*  64 */     if (!needsTransforming(x, y, scaleX, scaleY)) {
/*  65 */       return vertices;
/*     */     }
/*  67 */     for (int i = 0; i < vertices.length; i += 5) {
/*  68 */       this.tmpVertices[i] = x + scaleX * vertices[i];
/*  69 */       this.tmpVertices[i + 1] = y + scaleY * vertices[i + 1];
/*  70 */       this.tmpVertices[i + 2] = vertices[i + 2];
/*  71 */       this.tmpVertices[i + 3] = vertices[i + 3];
/*  72 */       this.tmpVertices[i + 4] = vertices[i + 4];
/*     */     } 
/*  74 */     return this.tmpVertices;
/*     */   }
/*     */   
/*     */   boolean needsTransforming(float x, float y, float scaleX, float scaleY) {
/*  78 */     return (x != 0.0F || y != 0.0F || scaleX != 1.0F || scaleY != 1.0F);
/*     */   }
/*     */   
/*     */   BatchManager getBatchManager() {
/*  82 */     return this.batchManager;
/*     */   }
/*     */   
/*     */   public float getOffsetX() {
/*  86 */     return this.offsetX;
/*     */   }
/*     */   
/*     */   public void setOffset(float offsetX, float offsetY) {
/*  90 */     this.offsetX = offsetX;
/*  91 */     this.offsetY = offsetY;
/*     */   }
/*     */   
/*     */   public float getOffsetY() {
/*  95 */     return this.offsetY;
/*     */   }
/*     */   
/*     */   public float getScaleX() {
/*  99 */     return this.scaleX;
/*     */   }
/*     */   
/*     */   public void setScaleX(float scaleX, float scaleY) {
/* 103 */     this.scaleX = scaleX;
/* 104 */     this.scaleY = scaleY;
/*     */   }
/*     */   
/*     */   public float getScaleY() {
/* 108 */     return this.scaleY;
/*     */   }
/*     */   
/*     */   static class PolygonDrawing
/*     */     extends Drawing {
/*     */     Array<short[]> triangleBatches;
/*     */     
/*     */     PolygonDrawing(PolygonBatchManager batchManager) {
/* 116 */       super(batchManager);
/* 117 */       this.triangleBatches = new Array();
/*     */     }
/*     */ 
/*     */     
/*     */     public void draw(float x, float y, float scaleX, float scaleY) {
/* 122 */       if (this.batchManager.r == null) throw new IllegalStateException("The texture region is null. Please set a texture region first (e.g. in the constructor or by calling setTextureRegion(TextureRegion region))"); 
/* 123 */       for (int i = 0; i < this.vertexBatches.size; i++) {
/* 124 */         float[] vertices = (float[])this.vertexBatches.get(i);
/* 125 */         short[] triangles = (short[])this.triangleBatches.get(i);
/* 126 */         getBatchManager().getBatch().draw(this.batchManager.r.getTexture(), applyTransformation(vertices, x, y, scaleX, scaleY), 0, vertices.length, triangles, 0, triangles.length);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     PolygonBatchManager getBatchManager() {
/* 133 */       return (PolygonBatchManager)super.getBatchManager();
/*     */     }
/*     */ 
/*     */     
/*     */     void pushVertices(float[] vertices, int count) {
/* 138 */       super.pushVertices(vertices, count);
/* 139 */       short[] triangles = new short[getBatchManager().getTrianglesArrayOffset()];
/* 140 */       System.arraycopy((getBatchManager()).triangles, 0, triangles, 0, triangles.length);
/* 141 */       this.triangleBatches.add(triangles);
/*     */     }
/*     */ 
/*     */     
/*     */     void finalise() {
/* 146 */       super.finalise();
/* 147 */       this.triangleBatches.setSize(this.triangleBatches.size);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\Drawing.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */