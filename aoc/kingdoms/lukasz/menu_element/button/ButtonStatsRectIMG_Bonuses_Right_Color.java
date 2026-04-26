/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ 
/*    */ public class ButtonStatsRectIMG_Bonuses_Right_Color
/*    */   extends ButtonStatsRectIMG_Bonuses_Right
/*    */ {
/*    */   public Color bonusColors;
/*    */   
/*    */   public ButtonStatsRectIMG_Bonuses_Right_Color(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth) {
/* 16 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/* 17 */     this.sText_Orginal = sText;
/*    */     
/* 19 */     this.fontID2 = CFG.FONT_BOLD_SMALL;
/* 20 */     this.imageID = imageID;
/*    */     
/* 22 */     this.maxIconWidth = maxIconWidth;
/*    */     
/* 24 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 25 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 26 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */     
/* 28 */     this.sText2 = sText2;
/*    */     
/* 30 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 31 */     glyphLayout.setText(Renderer.fontMain.get(this.fontID2), sText2);
/* 32 */     this.iTextBonusW = (int)glyphLayout.width;
/*    */     
/* 34 */     int tWMax = 0;
/* 35 */     while (this.iTextWidth >= getWidth() - maxIconWidth + CFG.PADDING * 6 + this.iTextBonusW && getText().length() > 5 && ++tWMax < 100) {
/* 36 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*    */     }
/*    */     
/* 39 */     this.bonusColors = Colors.HOVER_POSITIVE;
/*    */   }
/*    */   
/*    */   public ButtonStatsRectIMG_Bonuses_Right_Color(String sText, String sText2, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, Color nColor) {
/* 43 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/* 44 */     this.sText_Orginal = sText;
/*    */     
/* 46 */     this.fontID2 = CFG.FONT_BOLD_SMALL;
/* 47 */     this.imageID = imageID;
/*    */     
/* 49 */     this.maxIconWidth = maxIconWidth;
/*    */     
/* 51 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 52 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 53 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */     
/* 55 */     this.sText2 = sText2;
/*    */     
/* 57 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 58 */     glyphLayout.setText(Renderer.fontMain.get(this.fontID2), sText2);
/* 59 */     this.iTextBonusW = (int)glyphLayout.width;
/*    */     
/* 61 */     int tWMax = 0;
/* 62 */     while (this.iTextWidth >= getWidth() - maxIconWidth + CFG.PADDING * 6 + this.iTextBonusW && getText().length() > 5 && ++tWMax < 100) {
/* 63 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*    */     }
/*    */     
/* 66 */     this.bonusColors = nColor;
/*    */   }
/*    */ 
/*    */   
/*    */   public Color getColorBonus() {
/* 71 */     return this.bonusColors;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsRectIMG_Bonuses_Right_Color.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */