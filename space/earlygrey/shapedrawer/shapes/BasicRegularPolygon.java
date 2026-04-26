/*     */ package space.earlygrey.shapedrawer.shapes;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import space.earlygrey.shapedrawer.JoinType;
/*     */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*     */ 
/*     */ class BasicRegularPolygon
/*     */   extends BasicShape<BasicRegularPolygon>
/*     */   implements Shape.OutlinedRegularPolygon
/*     */ {
/*     */   Vector2 centre;
/*     */   float scaleX;
/*     */   float scaleY;
/*     */   float rotation;
/*     */   int sides;
/*     */   
/*     */   protected BasicRegularPolygon(ShapeDrawer drawer) {
/*  19 */     super(drawer);
/*  20 */     this.centre = new Vector2();
/*     */   }
/*     */ 
/*     */   
/*     */   void reset(boolean filled) {
/*  25 */     super.reset(filled);
/*  26 */     this.centre.setZero();
/*  27 */     this.scaleX = 1.0F;
/*  28 */     this.scaleY = 1.0F;
/*  29 */     this.rotation = 0.0F;
/*  30 */     this.sides = 6;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon joinType(JoinType joinType) {
/*  35 */     this.joinType = joinType;
/*  36 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon lineWidth(float width) {
/*  41 */     setLineWidth(width);
/*  42 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon color(Color color) {
/*  47 */     this.color = color.toFloatBits();
/*  48 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon centre(Vector2 centre) {
/*  53 */     this.centre.set(centre);
/*  54 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon radiusX(float radiusX) {
/*  59 */     this.scaleX = radiusX;
/*  60 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon radiusY(float radiusY) {
/*  65 */     this.scaleY = radiusY;
/*  66 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon radius(float radius) {
/*  71 */     this.scaleX = radius;
/*  72 */     this.scaleY = radius;
/*  73 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon rotation(float rotation) {
/*  78 */     this.rotation = rotation;
/*  79 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon rotate(float rotation) {
/*  84 */     this.rotation += rotation;
/*  85 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicRegularPolygon sides(int sides) {
/*  90 */     this.sides = sides;
/*  91 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw() {
/*  96 */     float c = this.drawer.setColor(this.color);
/*  97 */     if (this.filled) {
/*  98 */       this.drawer.filledPolygon(this.centre.x, this.centre.y, this.sides, this.scaleX, this.scaleY, this.rotation);
/*     */     } else {
/* 100 */       this.drawer.polygon(this.centre.x, this.centre.y, this.sides, this.scaleX, this.scaleY, this.rotation, this.lineWidth.getWidth(0, 0.0F), this.joinType);
/*     */     } 
/* 102 */     this.drawer.setColor(c);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\BasicRegularPolygon.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */