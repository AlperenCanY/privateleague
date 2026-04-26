/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ 
/*    */ public class ButtonMainReverse
/*    */   extends ButtonMain
/*    */ {
/*    */   public ButtonMainReverse(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/* 11 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getButtonBG() {
/* 16 */     return Images.buttonMenuH;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getButtonBG_Active() {
/* 21 */     return Images.buttonMenu;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 26 */     if (isActive) {
/* 27 */       return Colors.BUTTON_TEXT;
/*    */     }
/* 29 */     if (getIsHovered()) {
/* 30 */       return Colors.BUTTON_TEXT_HOVERED;
/*    */     }
/*    */     
/* 33 */     return getClickable() ? Colors.BUTTON_TEXT_ACTIVE : Colors.BUTTON_TEXT_DISABLED;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonMainReverse.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */