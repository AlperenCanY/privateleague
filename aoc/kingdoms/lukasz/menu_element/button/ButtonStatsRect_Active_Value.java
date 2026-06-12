/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ 
/*    */ public class ButtonStatsRect_Active_Value
/*    */   extends ButtonStatsRect_Active {
/*    */   public int id;
/*    */   
/*    */   public ButtonStatsRect_Active_Value(String sText, int iPosX, int iPosY, int nWidth, int nHeight, int id) {
/* 10 */     super(sText, CFG.PADDING * 2, iPosX, iPosY, nWidth, nHeight, CFG.FONT_REGULAR_SMALL);
/*    */     
/* 12 */     this.id = id;
/*    */   }
/*    */   
/*    */   public ButtonStatsRect_Active_Value(String sText, int iPosX, int iPosY, int nWidth, int nHeight, int id, int iTextPos) {
/* 16 */     super(sText, iTextPos, iPosX, iPosY, nWidth, nHeight, CFG.FONT_REGULAR_SMALL);
/*    */     
/* 18 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 23 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRect_Active_Value.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */