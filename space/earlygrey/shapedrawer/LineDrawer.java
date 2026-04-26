/*    */ package space.earlygrey.shapedrawer;
/*    */ 
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class LineDrawer
/*    */   extends DrawerTemplate<BatchManager>
/*    */ {
/* 16 */   private final Vector2 l = new Vector2(), startOffset = new Vector2(), endOffset = new Vector2();
/*    */   
/*    */   LineDrawer(BatchManager batchManager, AbstractShapeDrawer drawer) {
/* 19 */     super(batchManager, drawer);
/*    */   }
/*    */   
/*    */   void line(float x1, float y1, float x2, float y2, float lineWidth, boolean snap, float c1, float c2) {
/* 23 */     pushLine(x1, y1, x2, y2, lineWidth, snap, c1, c2);
/* 24 */     this.batchManager.pushToBatch();
/*    */   }
/*    */   
/*    */   void line(float x1, float y1, float x2, float y2, float startLineWidth, float endLineWidth, boolean snap) {
/* 28 */     pushLine(x1, y1, x2, y2, startLineWidth, endLineWidth, snap, this.batchManager.floatBits, this.batchManager.floatBits);
/* 29 */     this.batchManager.pushToBatch();
/*    */   }
/*    */   
/*    */   void pushLine(float x1, float y1, float x2, float y2, float lineWidth, boolean snap) {
/* 33 */     pushLine(x1, y1, x2, y2, lineWidth, snap, this.batchManager.floatBits, this.batchManager.floatBits);
/*    */   }
/*    */   
/*    */   void pushLine(float x1, float y1, float x2, float y2, float startLineWidth, float endLineWidth, boolean snap) {
/* 37 */     pushLine(x1, y1, x2, y2, startLineWidth, endLineWidth, snap, this.batchManager.floatBits, this.batchManager.floatBits);
/*    */   }
/*    */   
/*    */   void pushLine(float x1, float y1, float x2, float y2, float lineWidth, boolean snap, float c1, float c2) {
/* 41 */     pushLine(x1, y1, x2, y2, lineWidth, lineWidth, snap, c1, c2);
/*    */   }
/*    */ 
/*    */   
/*    */   void pushLine(float x1, float y1, float x2, float y2, float startLineWidth, float endLineWidth, boolean snap, float c1, float c2) {
/* 46 */     this.batchManager.ensureSpaceForQuad();
/*    */     
/* 48 */     this.l.set(x2 - x1, y2 - y1);
/*    */     
/* 50 */     if (snap) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 56 */       float offset = this.batchManager.offset;
/* 57 */       float pixelSize = this.batchManager.pixelSize, halfPixelSize = this.batchManager.halfPixelSize;
/* 58 */       x1 = ShapeUtils.snap(x1, pixelSize, halfPixelSize) - Math.signum(this.l.x) * offset;
/* 59 */       y1 = ShapeUtils.snap(y1, pixelSize, halfPixelSize) - Math.signum(this.l.y) * offset;
/* 60 */       x2 = ShapeUtils.snap(x2, pixelSize, halfPixelSize) + Math.signum(this.l.x) * offset;
/* 61 */       y2 = ShapeUtils.snap(y2, pixelSize, halfPixelSize) + Math.signum(this.l.y) * offset;
/*    */     } 
/*    */     
/* 64 */     if (ShapeUtils.epsilonEquals(x1, x2)) {
/* 65 */       this.startOffset.set(startLineWidth / 2.0F, 0.0F);
/* 66 */       this.endOffset.set(endLineWidth / 2.0F, 0.0F);
/* 67 */     } else if (ShapeUtils.epsilonEquals(y1, y2)) {
/* 68 */       this.startOffset.set(0.0F, startLineWidth / 2.0F);
/* 69 */       this.endOffset.set(0.0F, endLineWidth / 2.0F);
/*    */     } else {
/*    */       
/* 72 */       this.startOffset.set(this.l).setLength(startLineWidth / 2.0F);
/* 73 */       this.startOffset.set(-this.startOffset.y, this.startOffset.x);
/*    */       
/* 75 */       this.endOffset.set(this.l).setLength(endLineWidth / 2.0F);
/* 76 */       this.endOffset.set(-this.endOffset.y, this.endOffset.x);
/*    */     } 
/*    */     
/* 79 */     x1(x1 + this.startOffset.x);
/* 80 */     y1(y1 + this.startOffset.y);
/* 81 */     x2(x1 - this.startOffset.x);
/* 82 */     y2(y1 - this.startOffset.y);
/*    */     
/* 84 */     x3(x2 - this.endOffset.x);
/* 85 */     y3(y2 - this.endOffset.y);
/* 86 */     x4(x2 + this.endOffset.x);
/* 87 */     y4(y2 + this.endOffset.y);
/*    */     
/* 89 */     color1(c1);
/* 90 */     color2(c1);
/* 91 */     color3(c2);
/* 92 */     color4(c2);
/*    */     
/* 94 */     this.batchManager.pushQuad();
/* 95 */     if (!this.batchManager.isCachingDraws()) this.batchManager.pushToBatch(); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\LineDrawer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */