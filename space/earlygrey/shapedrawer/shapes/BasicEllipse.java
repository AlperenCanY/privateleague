/*    */ package space.earlygrey.shapedrawer.shapes;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ import space.earlygrey.shapedrawer.JoinType;
/*    */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*    */ 
/*    */ public class BasicEllipse
/*    */   extends BasicShape
/*    */   implements Shape.OutlinedEllipse {
/*    */   Vector2 centre;
/*    */   float radiusX;
/*    */   float radiusY;
/*    */   float rotation;
/*    */   
/*    */   protected BasicEllipse(ShapeDrawer drawer) {
/* 17 */     super(drawer);
/* 18 */     this.centre = new Vector2();
/*    */   }
/*    */ 
/*    */   
/*    */   void reset(boolean filled) {
/* 23 */     super.reset(filled);
/* 24 */     this.centre.setZero();
/* 25 */     this.radiusX = 1.0F;
/* 26 */     this.radiusY = 1.0F;
/* 27 */     this.rotation = 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicEllipse color(Color color) {
/* 32 */     this.color = color.toFloatBits();
/* 33 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicEllipse centre(float x, float y) {
/* 38 */     this.centre.set(x, y);
/* 39 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicEllipse centre(Vector2 centre) {
/* 44 */     this.centre.set(centre);
/* 45 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicEllipse radiusX(float radiusX) {
/* 50 */     this.radiusX = radiusX;
/* 51 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicEllipse radiusY(float radiusY) {
/* 56 */     this.radiusY = radiusY;
/* 57 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicEllipse rotation(float rotation) {
/* 62 */     this.rotation = rotation;
/* 63 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicEllipse rotate(float rotation) {
/* 68 */     this.rotation += rotation;
/* 69 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicEllipse joinType(JoinType joinType) {
/* 74 */     this.joinType = joinType;
/* 75 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicEllipse lineWidth(float width) {
/* 80 */     setLineWidth(width);
/* 81 */     return this;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw() {
/* 87 */     float c = this.drawer.setColor(this.color);
/* 88 */     if (this.filled) {
/* 89 */       this.drawer.filledEllipse(this.centre.x, this.centre.y, this.radiusX, this.radiusY, this.rotation);
/*    */     } else {
/* 91 */       this.drawer.ellipse(this.centre.x, this.centre.y, this.radiusX, this.radiusY, this.rotation, this.lineWidth.getWidth(0, 0.0F), this.joinType);
/*    */     } 
/* 93 */     this.drawer.setColor(c);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\BasicEllipse.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */