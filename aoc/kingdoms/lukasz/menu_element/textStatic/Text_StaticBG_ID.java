/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ public class Text_StaticBG_ID
/*    */   extends Text_StaticBG {
/*    */   public int id;
/*    */   
/*    */   public Text_StaticBG_ID(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/*  8 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 10 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 15 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_ID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */