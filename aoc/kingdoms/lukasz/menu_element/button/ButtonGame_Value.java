/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ public class ButtonGame_Value
/*    */   extends ButtonGame {
/*    */   public int id;
/*    */   
/*    */   public ButtonGame_Value(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, int id) {
/*  8 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable);
/*    */     
/* 10 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 15 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonGame_Value.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */