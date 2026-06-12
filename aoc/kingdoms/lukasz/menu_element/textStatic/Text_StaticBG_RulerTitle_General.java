/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ public class Text_StaticBG_RulerTitle_General
/*    */   extends Text_StaticBG_RulerTitle {
/*    */   public String key;
/*    */   public int iProvinceID;
/*    */   public int iCivID;
/*    */   
/*    */   public Text_StaticBG_RulerTitle_General(String sText, int iPosX, int iPosY, int iWidth, int iHeight, int iProvinceID, int iCivID) {
/* 10 */     super(sText, iPosX, iPosY, iWidth, iHeight);
/* 11 */     this.iProvinceID = iProvinceID;
/* 12 */     this.iCivID = iCivID;
/*    */   }
/*    */   
/*    */   public Text_StaticBG_RulerTitle_General(String sText, int iPosX, int iPosY, int iWidth, int iHeight, String key, int iProvinceID, int iCivID) {
/* 16 */     super(sText, iPosX, iPosY, iWidth, iHeight);
/* 17 */     this.key = key;
/* 18 */     this.iProvinceID = iProvinceID;
/* 19 */     this.iCivID = iCivID;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_RulerTitle_General.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */