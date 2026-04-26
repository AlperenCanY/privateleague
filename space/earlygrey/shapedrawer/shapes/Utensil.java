/*    */ package space.earlygrey.shapedrawer.shapes;
/*    */ 
/*    */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ abstract class Utensil
/*    */ {
/*    */   ShapeDrawer drawer;
/*    */   final BasicPolyline POLYLINE;
/*    */   final BasicRegularPolygon REGULAR_POLYGON;
/*    */   final BasicCircle CIRCLE;
/*    */   final BasicEllipse ELLIPSE;
/*    */   final BasicRectangle RECTANGLE;
/*    */   final BasicArc ARC;
/*    */   final BasicTriangle TRIANGLE;
/*    */   
/*    */   Utensil(ShapeDrawer drawer) {
/* 29 */     this.drawer = drawer;
/* 30 */     this.POLYLINE = new BasicPolyline(drawer);
/* 31 */     this.REGULAR_POLYGON = new BasicRegularPolygon(drawer);
/* 32 */     this.CIRCLE = new BasicCircle(drawer);
/* 33 */     this.ELLIPSE = new BasicEllipse(drawer);
/* 34 */     this.RECTANGLE = new BasicRectangle(drawer);
/* 35 */     this.ARC = new BasicArc(drawer);
/* 36 */     this.TRIANGLE = new BasicTriangle(drawer);
/*    */   }
/*    */   
/*    */   abstract boolean filled();
/*    */   
/*    */   public Shape.FilledPolygon<?> polygon() {
/* 42 */     this.POLYLINE.reset(filled());
/* 43 */     return this.POLYLINE;
/*    */   }
/*    */   
/*    */   public Shape.FilledRegularPolygon<?> regularPolygon() {
/* 47 */     this.REGULAR_POLYGON.reset(filled());
/* 48 */     return this.REGULAR_POLYGON;
/*    */   }
/*    */   
/*    */   public Shape.FilledCircle<?> circle() {
/* 52 */     this.CIRCLE.reset(filled());
/* 53 */     return this.CIRCLE;
/*    */   }
/*    */   
/*    */   public Shape.FilledEllipse<?> ellipse() {
/* 57 */     this.ELLIPSE.reset(filled());
/* 58 */     return this.ELLIPSE;
/*    */   }
/*    */   
/*    */   public Shape.FilledRectangle<?> rectangle() {
/* 62 */     this.RECTANGLE.reset(filled());
/* 63 */     return this.RECTANGLE;
/*    */   }
/*    */   
/*    */   public Shape.FilledTriangle<?> triangle() {
/* 67 */     this.TRIANGLE.reset(filled());
/* 68 */     return this.TRIANGLE;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\Utensil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */