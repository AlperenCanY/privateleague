/*     */ package space.earlygrey.shapedrawer.shapes;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.math.EarClippingTriangulator;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.FloatArray;
/*     */ import com.badlogic.gdx.utils.ShortArray;
/*     */ import space.earlygrey.shapedrawer.JoinType;
/*     */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*     */ import space.earlygrey.shapedrawer.ShapeUtils;
/*     */ 
/*     */ public class BasicPolyline
/*     */   extends BasicShape<BasicPolyline>
/*     */   implements Shape.PolyLine<BasicPolyline>
/*     */ {
/*     */   FloatArray vertices;
/*     */   float offsetX;
/*     */   float offsetY;
/*     */   float scaleX;
/*     */   float scaleY;
/*     */   boolean open;
/*  22 */   EarClippingTriangulator triangulator = new EarClippingTriangulator();
/*     */   
/*     */   BasicPolyline(ShapeDrawer drawer) {
/*  25 */     super(drawer);
/*  26 */     this.vertices = new FloatArray();
/*     */   }
/*     */ 
/*     */   
/*     */   void reset(boolean filled) {
/*  31 */     super.reset(filled);
/*  32 */     this.vertices.clear();
/*  33 */     this.open = false;
/*  34 */     this.offsetX = 0.0F;
/*  35 */     this.offsetY = 0.0F;
/*  36 */     this.scaleX = 1.0F;
/*  37 */     this.scaleY = 1.0F;
/*     */   }
/*     */   
/*     */   public BasicPolyline setOpen(boolean open) {
/*  41 */     this.open = open;
/*  42 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline color(Color color) {
/*  47 */     this.color = color.toFloatBits();
/*  48 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline joinType(JoinType joinType) {
/*  53 */     this.joinType = joinType;
/*  54 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline lineWidth(float width) {
/*  59 */     setLineWidth(width);
/*  60 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline lineWidth(ShapeUtils.LineWidthFunction width) {
/*  65 */     this.lineWidth = width;
/*  66 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T extends Vector2> BasicPolyline vertices(Iterable<T> points) {
/*  71 */     this.vertices.clear();
/*  72 */     points.forEach(p -> this.vertices.add(p.x, p.y));
/*  73 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline vertices(FloatArray points) {
/*  78 */     this.vertices.clear();
/*  79 */     this.vertices.addAll(points);
/*  80 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline vertices(float[] points) {
/*  85 */     this.vertices.clear();
/*  86 */     this.vertices.addAll(points, 0, points.length);
/*  87 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline addVertex(float x, float y) {
/*  92 */     this.vertices.add(x, y);
/*  93 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline addVertex(Vector2 vertex) {
/*  98 */     return addVertex(vertex.x, vertex.y);
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline offset(float x, float y) {
/* 103 */     this.offsetX = x;
/* 104 */     this.offsetY = y;
/* 105 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicPolyline scale(float x, float y) {
/* 110 */     this.scaleX = x;
/* 111 */     this.scaleY = y;
/* 112 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw() {
/* 117 */     if (this.filled) {
/* 118 */       ShortArray triangles = this.triangulator.computeTriangles(this.vertices.items, 0, this.vertices.size);
/* 119 */       draw(() -> this.drawer.filledPolygon(this.vertices.items, triangles.items, triangles.size, this.offsetX, this.offsetY, this.scaleX, this.scaleY));
/*     */     } else {
/* 121 */       draw(() -> this.drawer.path(this.vertices.items, 0, this.vertices.size, this.lineWidth, this.joinType, this.open, this.offsetX, this.offsetY, this.scaleX, this.scaleY));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\BasicPolyline.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */