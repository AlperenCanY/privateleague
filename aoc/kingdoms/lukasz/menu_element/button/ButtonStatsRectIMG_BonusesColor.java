/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ 
/*    */ public class ButtonStatsRectIMG_BonusesColor
/*    */   extends ButtonStatsRectIMG_Bonuses {
/*    */   public Color bonusColors;
/*    */   
/*    */   public ButtonStatsRectIMG_BonusesColor(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, Color nColor) {
/* 10 */     super(sText, sText2, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth);
/*    */     
/* 12 */     this.bonusColors = nColor;
/*    */   }
/*    */ 
/*    */   
/*    */   public Color getColorBonus() {
/* 17 */     return this.bonusColors;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_BonusesColor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */