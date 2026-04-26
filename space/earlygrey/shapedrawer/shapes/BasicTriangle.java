/*    */ package space.earlygrey.shapedrawer.shapes;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ import space.earlygrey.shapedrawer.JoinType;
/*    */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*    */ 
/*    */ class BasicTriangle
/*    */   extends BasicShape<BasicTriangle>
/*    */   implements Shape.OutlinedTriangle {
/*    */   Vector2 a;
/*    */   Vector2 b;
/*    */   Vector2 c;
/*    */   
/*    */   BasicTriangle(ShapeDrawer drawer) {
/* 16 */     super(drawer);
/* 17 */     this.a = new Vector2();
/* 18 */     this.b = new Vector2();
/* 19 */     this.c = new Vector2();
/*    */   }
/*    */ 
/*    */   
/*    */   void reset(boolean filled) {
/* 24 */     super.reset(filled);
/* 25 */     this.a.set(0.0F, 0.0F);
/* 26 */     this.b.set(0.5F, 1.0F);
/* 27 */     this.c.set(1.0F, 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicTriangle color(Color color) {
/* 32 */     this.color = color.toFloatBits();
/* 33 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicTriangle joinType(JoinType joinType) {
/* 38 */     this.joinType = joinType;
/* 39 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicTriangle lineWidth(float width) {
/* 44 */     setLineWidth(width);
/* 45 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedTriangle a(float x, float y) {
/* 50 */     this.a.set(x, y);
/* 51 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedTriangle b(float x, float y) {
/* 56 */     this.b.set(x, y);
/* 57 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedTriangle c(float x, float y) {
/* 62 */     this.c.set(x, y);
/* 63 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedTriangle a(Vector2 a) {
/* 68 */     this.a.set(a);
/* 69 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedTriangle b(Vector2 b) {
/* 74 */     this.b.set(b);
/* 75 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedTriangle c(Vector2 c) {
/* 80 */     this.c.set(c);
/* 81 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw() {
/* 86 */     if (this.filled) {
/* 87 */       draw(() -> this.drawer.filledTriangle(this.a, this.b, this.c));
/*    */     } else {
/* 89 */       draw(() -> this.drawer.triangle(this.a, this.b, this.c, this.lineWidth.getWidth(0, 0.0F), this.joinType, this.color));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\BasicTriangle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */