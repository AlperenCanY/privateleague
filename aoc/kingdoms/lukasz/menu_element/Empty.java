/*    */ package aoc.kingdoms.lukasz.menu_element;
/*    */ 
/*    */ public class Empty
/*    */   extends MenuElement {
/*    */   public Empty(int iPosX, int iPosY, int iWidth, int iHeight) {
/*  6 */     this.typeOfElement = MenuElement_Type.TRANSPARENT_BACKGROUND;
/*    */     
/*  8 */     setPosX(iPosX);
/*  9 */     setPosY(iPosY);
/* 10 */     setWidth(iWidth);
/* 11 */     setHeight(iHeight);
/*    */     
/* 13 */     setClickable(false);
/* 14 */     setVisible(true);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean playSFX_Hovered() {
/* 19 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\Empty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */