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
/*    */ public class Pen
/*    */   extends Utensil
/*    */ {
/*    */   final BasicLine LINE;
/*    */   
/*    */   public Pen(ShapeDrawer drawer) {
/* 19 */     super(drawer);
/* 20 */     this.LINE = new BasicLine(drawer);
/*    */   }
/*    */ 
/*    */   
/*    */   boolean filled() {
/* 25 */     return false;
/*    */   }
/*    */   
/*    */   public Shape.Line<?> line() {
/* 29 */     this.LINE.reset(false);
/* 30 */     return this.LINE;
/*    */   }
/*    */   
/*    */   public Shape.PolyLine<?> polyLine() {
/* 34 */     this.POLYLINE.reset(false);
/* 35 */     this.POLYLINE.setOpen(true);
/* 36 */     return this.POLYLINE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedPolygon<?> polygon() {
/* 41 */     this.POLYLINE.reset(filled());
/* 42 */     return this.POLYLINE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedRegularPolygon<?> regularPolygon() {
/* 47 */     this.REGULAR_POLYGON.reset(false);
/* 48 */     return this.REGULAR_POLYGON;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedCircle<?> circle() {
/* 53 */     this.CIRCLE.reset(false);
/* 54 */     return this.CIRCLE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedEllipse<?> ellipse() {
/* 59 */     this.ELLIPSE.reset(false);
/* 60 */     return this.ELLIPSE;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedRectangle<?> rectangle() {
/* 65 */     this.RECTANGLE.reset(false);
/* 66 */     return this.RECTANGLE;
/*    */   }
/*    */   
/*    */   public Shape.Arc<?> arc() {
/* 70 */     this.ARC.reset(false);
/* 71 */     return this.ARC;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedTriangle<?> triangle() {
/* 76 */     this.TRIANGLE.reset(false);
/* 77 */     return this.TRIANGLE;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\Pen.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */