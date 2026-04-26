/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ public class ButtonCurrentSituation_Value
/*    */   extends ButtonCurrentSituation {
/*    */   public int id;
/*    */   
/*    */   public ButtonCurrentSituation_Value(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, boolean row, int id) {
/*  8 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth, row);
/*    */     
/* 10 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 15 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonCurrentSituation_Value.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */