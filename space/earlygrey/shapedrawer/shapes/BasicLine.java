/*    */ package space.earlygrey.shapedrawer.shapes;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ import space.earlygrey.shapedrawer.JoinType;
/*    */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*    */ 
/*    */ public class BasicLine
/*    */   extends BasicShape<BasicLine>
/*    */   implements Shape.Line {
/*    */   private Vector2 from;
/*    */   private Vector2 to;
/*    */   private float startColor;
/*    */   private float endColor;
/*    */   boolean snap;
/*    */   
/*    */   protected BasicLine(ShapeDrawer drawer) {
/* 18 */     super(drawer);
/* 19 */     this.from = new Vector2();
/* 20 */     this.to = new Vector2();
/*    */   }
/*    */ 
/*    */   
/*    */   void reset(boolean filled) {
/* 25 */     super.reset(filled);
/* 26 */     this.from.setZero();
/* 27 */     this.to.setZero();
/* 28 */     this.startColor = this.drawer.getPackedColor();
/* 29 */     this.endColor = this.drawer.getPackedColor();
/* 30 */     this.snap = this.drawer.isDefaultSnap();
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine from(float x, float y) {
/* 35 */     this.from.set(x, y);
/* 36 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine to(float x, float y) {
/* 41 */     this.to.set(x, y);
/* 42 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine from(Vector2 from) {
/* 47 */     this.from.set(from);
/* 48 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine to(Vector2 to) {
/* 53 */     this.to.set(to);
/* 54 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine joinType(JoinType joinType) {
/* 59 */     this.joinType = joinType;
/* 60 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine lineWidth(float width) {
/* 65 */     setLineWidth(width);
/* 66 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine color(Color color) {
/* 71 */     startColor(color);
/* 72 */     endColor(color);
/* 73 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine startColor(Color startColor) {
/* 78 */     this.startColor = startColor.toFloatBits();
/* 79 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine endColor(Color endColor) {
/* 84 */     this.endColor = endColor.toFloatBits();
/* 85 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicLine snap(boolean snap) {
/* 90 */     this.snap = snap;
/* 91 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw() {
/* 96 */     this.drawer.line(this.from.x, this.from.y, this.to.x, this.to.y, this.lineWidth.getWidth(0, 0.0F), this.snap, this.startColor, this.endColor);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\BasicLine.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */