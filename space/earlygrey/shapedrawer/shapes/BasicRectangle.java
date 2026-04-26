/*    */ package space.earlygrey.shapedrawer.shapes;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ import space.earlygrey.shapedrawer.JoinType;
/*    */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*    */ 
/*    */ class BasicRectangle extends BasicShape<BasicRectangle> implements Shape.OutlinedRectangle {
/*    */   float x;
/*    */   float y;
/*    */   float width;
/*    */   float height;
/*    */   float rotation;
/*    */   
/*    */   BasicRectangle(ShapeDrawer drawer) {
/* 16 */     super(drawer);
/*    */   }
/*    */ 
/*    */   
/*    */   void reset(boolean filled) {
/* 21 */     super.reset(filled);
/* 22 */     this.x = 0.0F;
/* 23 */     this.y = 0.0F;
/* 24 */     this.width = 1.0F;
/* 25 */     this.height = 1.0F;
/* 26 */     this.rotation = 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicRectangle color(Color color) {
/* 31 */     this.color = color.toFloatBits();
/* 32 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicRectangle joinType(JoinType joinType) {
/* 37 */     this.joinType = joinType;
/* 38 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public BasicRectangle lineWidth(float width) {
/* 43 */     setLineWidth(width);
/* 44 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedRectangle position(float x, float y) {
/* 49 */     this.x = x;
/* 50 */     this.y = y;
/* 51 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedRectangle position(Vector2 position) {
/* 56 */     return position(position.x, position.y);
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedRectangle size(float width, float height) {
/* 61 */     this.width = width;
/* 62 */     this.height = height;
/* 63 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedRectangle rotation(float rotation) {
/* 68 */     this.rotation = rotation;
/* 69 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public Shape.OutlinedRectangle rotate(float rotation) {
/* 74 */     this.rotation += rotation;
/* 75 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw() {
/* 80 */     if (this.filled) {
/* 81 */       draw(() -> this.drawer.filledRectangle(this.x, this.y, this.width, this.height, this.rotation));
/*    */     } else {
/* 83 */       draw(() -> this.drawer.rectangle(this.x, this.y, this.width, this.height, this.lineWidth.getWidth(0, 0.0F), this.rotation, this.joinType));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\BasicRectangle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */