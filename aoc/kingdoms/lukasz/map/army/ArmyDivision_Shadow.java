/*    */ package aoc.kingdoms.lukasz.map.army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArmyDivision_Shadow
/*    */ {
/*    */   public String sArmy;
/*    */   public int iProvinceID;
/*    */   public int iArmyWidth;
/* 15 */   public int extraY = 0;
/*    */   
/*    */   public ArmyDivision_Shadow(String sArmy, int iProvinceID, int extraY) {
/* 18 */     this.sArmy = sArmy;
/* 19 */     this.iProvinceID = iProvinceID;
/* 20 */     this.extraY = extraY;
/*    */     
/* 22 */     updateArmyWidth_Just();
/*    */   }
/*    */ 
/*    */   
/*    */   protected final void updateArmyWidth_Just() {
/*    */     try {
/* 28 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*    */       
/* 30 */       glyphLayout.setText(Renderer.fontArmy_GlyphLayout, this.sArmy);
/* 31 */       this.iArmyWidth = (int)glyphLayout.width;
/*    */       return;
/* 33 */     } catch (Exception ex) {
/* 34 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 37 */       this.iArmyWidth = CFG.PADDING;
/*    */       return;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\army\ArmyDivision_Shadow.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */