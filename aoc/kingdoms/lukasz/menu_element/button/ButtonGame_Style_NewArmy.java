/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ public class ButtonGame_Style_NewArmy
/*    */   extends ButtonGame_Style
/*    */ {
/*    */   public int iArmyID;
/*    */   public int iUnitID;
/*    */   public boolean add;
/*    */   
/*    */   public ButtonGame_Style_NewArmy(int iUnitID, int iArmyID, boolean add, String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, int nHeight, boolean isClickable) {
/* 11 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, nHeight, isClickable);
/*    */     
/* 13 */     this.iUnitID = iUnitID;
/* 14 */     this.iArmyID = iArmyID;
/* 15 */     this.add = add;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getValue1() {
/* 20 */     return this.iUnitID;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getValue2() {
/* 25 */     return this.iArmyID;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 30 */     return this.add ? 1 : 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame_Style_NewArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */