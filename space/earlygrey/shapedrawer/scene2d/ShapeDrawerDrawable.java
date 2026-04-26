/*    */ package space.earlygrey.shapedrawer.scene2d;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.g2d.Batch;
/*    */ import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable;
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
/*    */ 
/*    */ public abstract class ShapeDrawerDrawable
/*    */   extends BaseDrawable
/*    */ {
/*    */   public transient ShapeDrawer shapeDrawer;
/*    */   
/*    */   public ShapeDrawerDrawable() {}
/*    */   
/*    */   public ShapeDrawerDrawable(ShapeDrawer shapeDrawer) {
/* 28 */     this.shapeDrawer = shapeDrawer;
/*    */   }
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
/*    */   public void draw(Batch batch, float x, float y, float width, float height) {
/* 44 */     if (this.shapeDrawer == null) {
/* 45 */       throw new NullPointerException("shapeDrawer must be defined before the Drawable can be drawn.");
/*    */     }
/* 47 */     if (!batch.equals(this.shapeDrawer.getBatch())) {
/* 48 */       throw new IllegalArgumentException("Argument \"batch\" does not match \"shapeDrawer.batch\"");
/*    */     }
/* 50 */     drawShapes(this.shapeDrawer, x, y, width, height);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public abstract void drawShapes(ShapeDrawer paramShapeDrawer, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ShapeDrawer getShapeDrawer() {
/* 69 */     return this.shapeDrawer;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void setShapeDrawer(ShapeDrawer shapeDrawer) {
/* 78 */     this.shapeDrawer = shapeDrawer;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\scene2d\ShapeDrawerDrawable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */