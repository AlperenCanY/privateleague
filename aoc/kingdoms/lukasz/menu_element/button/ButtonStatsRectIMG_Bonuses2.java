/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ 
/*    */ 
/*    */ public class ButtonStatsRectIMG_Bonuses2
/*    */   extends ButtonStatsRectIMG_Bonuses
/*    */ {
/*    */   public ButtonStatsRectIMG_Bonuses2(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/* 12 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 14 */     this.imageID = imageID;
/*    */     
/* 16 */     this.maxIconWidth = maxIconWidth;
/*    */     
/* 18 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 19 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 20 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */     
/* 22 */     this.sText2 = sText2;
/* 23 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), sText2);
/* 24 */     this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Bonuses2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */