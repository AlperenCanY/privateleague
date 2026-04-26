/*    */ package space.earlygrey.shapedrawer.shapes;
/*    */ 
/*    */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*    */ 
/*    */ public class Brush
/*    */   extends Utensil
/*    */ {
/*    */   public Brush(ShapeDrawer drawer) {
/*  9 */     super(drawer);
/*    */   }
/*    */ 
/*    */   
/*    */   boolean filled() {
/* 14 */     return true;
/*    */   }
/*    */   
/*    */   public Shape.Sector sector() {
/* 18 */     this.ARC.reset(filled());
/* 19 */     return this.ARC;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\shapes\Brush.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */