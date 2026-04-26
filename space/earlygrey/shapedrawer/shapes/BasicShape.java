/*    */ package space.earlygrey.shapedrawer.shapes;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import space.earlygrey.shapedrawer.JoinType;
/*    */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*    */ import space.earlygrey.shapedrawer.ShapeUtils;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class BasicShape<T extends BasicShape>
/*    */ {
/*    */   final ShapeDrawer drawer;
/* 14 */   final ShapeUtils.ConstantLineWidth CONSTANT_LINE_WIDTH = new ShapeUtils.ConstantLineWidth();
/*    */   
/*    */   ShapeUtils.LineWidthFunction lineWidth;
/*    */   
/*    */   JoinType joinType;
/*    */   float color;
/*    */   boolean filled;
/*    */   
/*    */   BasicShape(ShapeDrawer drawer) {
/* 23 */     this.drawer = drawer;
/*    */   }
/*    */   
/*    */   void reset(boolean filled) {
/* 27 */     this.filled = filled;
/* 28 */     this.lineWidth = (ShapeUtils.LineWidthFunction)this.CONSTANT_LINE_WIDTH.width(this.drawer.getDefaultLineWidth());
/* 29 */     this.joinType = JoinType.POINTY;
/* 30 */     this.color = this.drawer.getPackedColor();
/*    */   }
/*    */   
/*    */   void draw(Runnable drawCall) {
/* 34 */     float c = this.drawer.setColor(this.color);
/* 35 */     drawCall.run();
/* 36 */     this.drawer.setColor(c);
/*    */   }
/*    */   
/*    */   void setLineWidth(float width) {
/* 40 */     this.lineWidth = (ShapeUtils.LineWidthFunction)this.CONSTANT_LINE_WIDTH.width(width);
/*    */   }
/*    */   
/*    */   abstract T joinType(JoinType paramJoinType);
/*    */   
/*    */   abstract T lineWidth(float paramFloat);
/*    */   
/*    */   abstract T color(Color paramColor);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\BasicShape.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */