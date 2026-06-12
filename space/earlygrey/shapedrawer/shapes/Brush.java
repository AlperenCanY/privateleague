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


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\space\earlygrey\shapedrawer\shapes\Brush.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */