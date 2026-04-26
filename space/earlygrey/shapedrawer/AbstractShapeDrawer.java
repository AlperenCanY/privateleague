/*     */ package space.earlygrey.shapedrawer;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.PolygonBatch;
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
/*     */ public abstract class AbstractShapeDrawer
/*     */ {
/*     */   final BatchManager batchManager;
/*  26 */   float defaultLineWidth = 1.0F;
/*     */   
/*     */   boolean defaultSnap = false;
/*     */   
/*  30 */   protected static final Matrix4 mat4 = new Matrix4();
/*  31 */   protected static final float[] trianglePathPoints = new float[6];
/*     */ 
/*     */ 
/*     */   
/*     */   protected final LineDrawer lineDrawer;
/*     */ 
/*     */ 
/*     */   
/*     */   protected final PathDrawer pathDrawer;
/*     */ 
/*     */ 
/*     */   
/*     */   protected final PolygonDrawer polygonDrawer;
/*     */ 
/*     */   
/*     */   protected final FilledPolygonDrawer filledPolygonDrawer;
/*     */ 
/*     */   
/*     */   private SideEstimator sideEstimator;
/*     */ 
/*     */ 
/*     */   
/*     */   AbstractShapeDrawer(Batch batch, TextureRegion region, SideEstimator sideEstimator) {
/*  54 */     if (batch instanceof PolygonBatch) {
/*  55 */       PolygonBatchManager manager = new PolygonBatchManager((PolygonBatch)batch, region);
/*  56 */       this.filledPolygonDrawer = new FilledPolygonDrawer.PolygonBatchFilledPolygonDrawer(manager, this);
/*  57 */       this.batchManager = manager;
/*     */     } else {
/*  59 */       this.batchManager = new BatchManager(batch, region);
/*  60 */       this.filledPolygonDrawer = new FilledPolygonDrawer.BatchFilledPolygonDrawer(this.batchManager, this);
/*     */     } 
/*     */     
/*  63 */     this.lineDrawer = new LineDrawer(this.batchManager, this);
/*  64 */     this.pathDrawer = new PathDrawer(this.batchManager, this);
/*  65 */     this.polygonDrawer = new PolygonDrawer(this.batchManager, this);
/*     */     
/*  67 */     this.sideEstimator = sideEstimator;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void startRecording() {
/*  75 */     this.batchManager.startRecording();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Drawing stopRecording() {
/*  83 */     return this.batchManager.stopRecording();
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
/*     */ 
/*     */   
/*     */   public void update() {
/*  98 */     update(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(boolean updatePixelSize) {
/* 109 */     if (updatePixelSize) updatePixelSize();
/*     */   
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
/*     */   public float updatePixelSize() {
/* 122 */     Matrix4 trans = getBatch().getTransformMatrix(), proj = getBatch().getProjectionMatrix();
/* 123 */     mat4.set(proj).mul(trans);
/* 124 */     float scaleX = mat4.getScaleX();
/* 125 */     float worldWidth = 2.0F / scaleX;
/* 126 */     float newPixelSize = worldWidth / Gdx.graphics.getWidth();
/* 127 */     return setPixelSize(newPixelSize);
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isJoinNecessary(float lineWidth) {
/* 143 */     return (lineWidth > 3.0F * getPixelSize());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isJoinNecessary() {
/* 150 */     return isJoinNecessary(getDefaultLineWidth());
/*     */   }
/*     */   
/*     */   protected int estimateSidesRequired(float radiusX, float radiusY) {
/* 154 */     return this.sideEstimator.estimateSidesRequired(getPixelSize(), radiusX, radiusY);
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
/*     */   public final SideEstimator getSideEstimator() {
/* 166 */     return this.sideEstimator;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SideEstimator setSideEstimator(SideEstimator sideEstimator) {
/* 176 */     SideEstimator oldSideEstimator = this.sideEstimator;
/* 177 */     this.sideEstimator = sideEstimator;
/* 178 */     return oldSideEstimator;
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
/*     */   public float setPixelSize(float pixelSize) {
/* 191 */     return this.batchManager.setPixelSize(pixelSize);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPixelSize() {
/* 198 */     return this.batchManager.getPixelSize();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Batch getBatch() {
/* 205 */     return this.batchManager.getBatch();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureRegion getRegion() {
/* 212 */     return this.batchManager.getRegion();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getDefaultLineWidth() {
/* 219 */     return this.defaultLineWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float setDefaultLineWidth(float defaultLineWidth) {
/* 229 */     float oldWidth = this.defaultLineWidth;
/* 230 */     this.defaultLineWidth = defaultLineWidth;
/* 231 */     return oldWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isDefaultSnap() {
/* 238 */     return this.defaultSnap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setDefaultSnap(boolean defaultSnap) {
/* 248 */     boolean oldSnap = this.defaultSnap;
/* 249 */     this.defaultSnap = defaultSnap;
/* 250 */     return oldSnap;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureRegion setTextureRegion(TextureRegion region) {
/* 260 */     return this.batchManager.setTextureRegion(region);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float setColor(Color color) {
/* 271 */     return setColor(color.toFloatBits());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float setColor(float floatBits) {
/* 282 */     return this.batchManager.setColor(floatBits);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPackedColor() {
/* 289 */     return this.batchManager.getPackedColor();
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
/*     */   public float setColor(float r, float g, float b, float a) {
/* 302 */     return setColor(Color.toFloatBits(r, g, b, a));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\AbstractShapeDrawer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */