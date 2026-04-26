/*    */ package space.earlygrey.shapedrawer.shapes;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ import space.earlygrey.shapedrawer.JoinType;
/*    */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*    */ 
/*    */ public class BasicArc
/*    */   extends BasicShape<BasicArc>
/*    */   implements Shape.Arc
/*    */ {
/*    */   Vector2 centre;
/*    */   float radius;
/*    */   float startAngle;
/*    */   float radians;
/*    */   int sides;
/*    */   
/*    */   protected BasicArc(ShapeDrawer drawer) {
/* 19 */     super(drawer);
/* 20 */     this.centre = new Vector2();
/*    */   }
/*    */ 
/*    */   
/*    */   void reset(boolean filled) {
/* 25 */     super.reset(filled);
/* 26 */     this.centre.setZero();
/* 27 */     this.radians = 3.1415927F;
/* 28 */     this.startAngle = 0.0F;
/* 29 */     this.radius = 1.0F;
/* 30 */     this.sides = 6;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicArc color(Color color) {
/* 35 */     this.color = color.toFloatBits();
/* 36 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicArc joinType(JoinType joinType) {
/* 41 */     this.joinType = joinType;
/* 42 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicArc lineWidth(float width) {
/* 47 */     setLineWidth(width);
/* 48 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicArc centre(float x, float y) {
/* 53 */     this.centre.set(x, y);
/* 54 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicArc centre(Vector2 centre) {
/* 59 */     this.centre.set(centre);
/* 60 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicArc radius(float radius) {
/* 65 */     this.radius = radius;
/* 66 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicArc startAngle(float startAngle) {
/* 71 */     this.startAngle = startAngle;
/* 72 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicArc radians(float radians) {
/* 77 */     this.radians = radians;
/* 78 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicArc sides(int sides) {
/* 83 */     this.sides = sides;
/* 84 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw() {
/* 89 */     if (this.filled) {
/* 90 */       draw(() -> this.drawer.sector(this.centre.x, this.centre.y, this.radius, this.startAngle, this.radians, this.sides));
/*    */     } else {
/* 92 */       draw(() -> this.drawer.arc(this.centre.x, this.centre.y, this.radius, this.startAngle, this.radians, this.lineWidth.getWidth(0, 0.0F), this.joinType, this.sides));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\BasicArc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */