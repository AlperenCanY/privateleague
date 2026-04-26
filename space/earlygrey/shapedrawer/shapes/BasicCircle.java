/*    */ package space.earlygrey.shapedrawer.shapes;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ import space.earlygrey.shapedrawer.JoinType;
/*    */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*    */ 
/*    */ 
/*    */ public class BasicCircle
/*    */   implements Shape.OutlinedCircle
/*    */ {
/*    */   private BasicEllipse ellipse;
/*    */   
/*    */   protected BasicCircle(ShapeDrawer drawer) {
/* 15 */     this.ellipse = new BasicEllipse(drawer);
/*    */   }
/*    */   
/*    */   void reset(boolean filled) {
/* 19 */     this.ellipse.reset(filled);
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicCircle color(Color color) {
/* 24 */     this.ellipse.color(color);
/* 25 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicCircle centre(float x, float y) {
/* 30 */     this.ellipse.centre(x, y);
/* 31 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicCircle centre(Vector2 centre) {
/* 36 */     this.ellipse.centre(centre);
/* 37 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicCircle radius(float radius) {
/* 42 */     this.ellipse.radiusX(radius);
/* 43 */     this.ellipse.radiusY(radius);
/* 44 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicCircle joinType(JoinType joinType) {
/* 49 */     this.ellipse.joinType(joinType);
/* 50 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicCircle lineWidth(float width) {
/* 55 */     this.ellipse.setLineWidth(width);
/* 56 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw() {
/* 61 */     this.ellipse.draw();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\BasicCircle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */