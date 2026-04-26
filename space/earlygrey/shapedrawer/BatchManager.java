/*     */ package space.earlygrey.shapedrawer;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.math.Matrix4;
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
/*     */ class BatchManager
/*     */ {
/*     */   protected final Batch batch;
/*     */   protected TextureRegion r;
/*     */   protected float floatBits;
/*     */   protected float[] verts;
/*     */   protected int vertexCount;
/*  33 */   protected float pixelSize = 1.0F, halfPixelSize = 0.5F * this.pixelSize;
/*  34 */   protected float offset = 0.001F * this.pixelSize;
/*     */   
/*     */   protected boolean cacheDraws = false;
/*  37 */   protected static final Matrix4 mat4 = new Matrix4();
/*     */   
/*  39 */   Drawing drawing = null;
/*     */   
/*     */   static final int DEFAULT_VERTEX_CACHE_SIZE = 2000;
/*     */   static final int VERTEX_SIZE = 5;
/*     */   static final int QUAD_PUSH_SIZE = 20;
/*     */   
/*     */   BatchManager(Batch batch, TextureRegion region) {
/*  46 */     this.batch = batch;
/*  47 */     this.verts = new float[2000];
/*  48 */     setTextureRegion(region);
/*  49 */     setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/*  54 */     update(true);
/*     */   }
/*     */   
/*     */   public void update(boolean updatePixelSize) {
/*  58 */     if (updatePixelSize) updatePixelSize(); 
/*     */   }
/*     */   
/*     */   public float updatePixelSize() {
/*  62 */     Matrix4 trans = getBatch().getTransformMatrix(), proj = getBatch().getProjectionMatrix();
/*  63 */     mat4.set(proj).mul(trans);
/*  64 */     float scaleX = mat4.getScaleX();
/*  65 */     float worldWidth = 2.0F / scaleX;
/*  66 */     float newPixelSize = worldWidth / Gdx.graphics.getWidth();
/*  67 */     return setPixelSize(newPixelSize);
/*     */   }
/*     */ 
/*     */   
/*     */   public float setPixelSize(float pixelSize) {
/*  72 */     float oldPixelSize = this.pixelSize;
/*  73 */     this.pixelSize = pixelSize;
/*  74 */     this.halfPixelSize = 0.5F * pixelSize;
/*  75 */     this.offset = 0.001F * pixelSize;
/*  76 */     return oldPixelSize;
/*     */   }
/*     */   
/*     */   public TextureRegion setTextureRegion(TextureRegion region) {
/*  80 */     TextureRegion oldRegion = this.r;
/*  81 */     this.r = region;
/*  82 */     setTextureRegionUV();
/*  83 */     return oldRegion;
/*     */   }
/*     */   
/*     */   private void setTextureRegionUV() {
/*  87 */     if (this.r != null) {
/*  88 */       float u = 0.5F * (this.r.getU() + this.r.getU2());
/*  89 */       float v = 0.5F * (this.r.getV() + this.r.getV2());
/*  90 */       for (int i = 0; i < this.verts.length; i += 5) {
/*  91 */         this.verts[i + 3] = u;
/*  92 */         this.verts[i + 4] = v;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public float setColor(Color color) {
/*  98 */     return setColor(color.toFloatBits());
/*     */   }
/*     */   
/*     */   public float setColor(float floatBits) {
/* 102 */     float oldColor = getPackedColor();
/* 103 */     this.floatBits = floatBits;
/* 104 */     return oldColor;
/*     */   }
/*     */   
/*     */   public float getPackedColor() {
/* 108 */     return this.floatBits;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isCachingDraws() {
/* 116 */     return this.cacheDraws;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean startCaching() {
/* 125 */     boolean wasCaching = isCachingDraws();
/* 126 */     this.cacheDraws = true;
/* 127 */     return wasCaching;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void endCaching() {
/* 134 */     this.cacheDraws = false;
/* 135 */     if (this.vertexCount > 0) pushToBatch();
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPixelSize() {
/* 142 */     return this.pixelSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public Batch getBatch() {
/* 147 */     return this.batch;
/*     */   }
/*     */   
/*     */   public TextureRegion getRegion() {
/* 151 */     return this.r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void startRecording() {
/* 160 */     this.drawing = createDrawing();
/*     */   }
/*     */   
/*     */   Drawing createDrawing() {
/* 164 */     return new Drawing(this);
/*     */   }
/*     */   
/*     */   Drawing stopRecording() {
/* 168 */     pushToBatch();
/* 169 */     this.drawing.finalise();
/* 170 */     Drawing returnVal = this.drawing;
/* 171 */     this.drawing = null;
/* 172 */     return returnVal;
/*     */   }
/*     */   
/*     */   boolean isRecording() {
/* 176 */     return (this.drawing != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void pushVertex() {
/* 184 */     this.vertexCount++;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void pushQuad() {
/* 193 */     this.vertexCount += 4;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void pushTriangle() {
/* 202 */     x4(x3());
/* 203 */     y4(y3());
/* 204 */     pushQuad();
/*     */   }
/*     */   
/*     */   void ensureSpaceForTriangle() {
/* 208 */     ensureSpace(4);
/*     */   }
/*     */   void ensureSpaceForQuad() {
/* 211 */     ensureSpace(4);
/*     */   }
/*     */   void ensureSpace(int vertices) {
/* 214 */     if (vertices * 5 > this.verts.length) {
/* 215 */       increaseCacheSize(vertices * 5);
/* 216 */     } else if (verticesRemaining() < vertices) {
/* 217 */       pushToBatch();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void increaseCacheSize(int minSize) {
/* 223 */     pushToBatch();
/* 224 */     int newSize = this.verts.length;
/* 225 */     while (minSize > newSize) {
/* 226 */       newSize *= 2;
/*     */     }
/* 228 */     this.verts = new float[newSize];
/* 229 */     setTextureRegionUV();
/*     */   }
/*     */   
/*     */   int verticesRemaining() {
/* 233 */     return (this.verts.length - 20 * this.vertexCount) / 5;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void pushToBatch() {
/* 240 */     if (this.vertexCount == 0)
/* 241 */       return;  if (isRecording()) {
/* 242 */       this.drawing.pushVertices(this.verts, getVerticesArrayIndex());
/*     */     } else {
/* 244 */       if (this.r == null) throw new IllegalStateException("The texture region is null. Please set a texture region first (e.g. in the constructor or by calling setTextureRegion(TextureRegion region))"); 
/* 245 */       this.batch.draw(this.r.getTexture(), this.verts, 0, getVerticesArrayIndex());
/*     */     } 
/* 247 */     this.vertexCount = 0;
/*     */   }
/*     */   
/*     */   int getVerticesArrayIndex() {
/* 251 */     return 5 * this.vertexCount;
/*     */   }
/*     */   
/* 254 */   protected void x1(float x1) { this.verts[getVerticesArrayIndex() + 0] = x1; }
/* 255 */   protected void y1(float y1) { this.verts[getVerticesArrayIndex() + 1] = y1; }
/* 256 */   protected void x2(float x2) { this.verts[getVerticesArrayIndex() + 5] = x2; }
/* 257 */   protected void y2(float y2) { this.verts[getVerticesArrayIndex() + 6] = y2; }
/* 258 */   protected void x3(float x3) { this.verts[getVerticesArrayIndex() + 10] = x3; }
/* 259 */   protected void y3(float y3) { this.verts[getVerticesArrayIndex() + 11] = y3; }
/* 260 */   protected void x4(float x4) { this.verts[getVerticesArrayIndex() + 15] = x4; }
/* 261 */   protected void y4(float y4) { this.verts[getVerticesArrayIndex() + 16] = y4; }
/* 262 */   protected float x1() { return this.verts[getVerticesArrayIndex() + 0]; }
/* 263 */   protected float y1() { return this.verts[getVerticesArrayIndex() + 1]; }
/* 264 */   protected float x2() { return this.verts[getVerticesArrayIndex() + 5]; }
/* 265 */   protected float y2() { return this.verts[getVerticesArrayIndex() + 6]; }
/* 266 */   protected float x3() { return this.verts[getVerticesArrayIndex() + 10]; }
/* 267 */   protected float y3() { return this.verts[getVerticesArrayIndex() + 11]; }
/* 268 */   protected float x4() { return this.verts[getVerticesArrayIndex() + 15]; }
/* 269 */   protected float y4() { return this.verts[getVerticesArrayIndex() + 16]; }
/* 270 */   void color1(float c) { this.verts[getVerticesArrayIndex() + 2] = c; }
/* 271 */   void color2(float c) { this.verts[getVerticesArrayIndex() + 7] = c; }
/* 272 */   void color3(float c) { this.verts[getVerticesArrayIndex() + 12] = c; } void color4(float c) {
/* 273 */     this.verts[getVerticesArrayIndex() + 17] = c;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\BatchManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */