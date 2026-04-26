/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonCurrentSituation_Value_Mods
/*    */   extends ButtonCurrentSituation_Value
/*    */ {
/*    */   public ButtonCurrentSituation_Value_Mods(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight, int maxIconWidth, boolean row, int id, boolean checkbox) {
/* 15 */     super(sText, imageID, iPosX, iPosY, nWidth, nHeight, maxIconWidth, row, id);
/*    */     
/* 17 */     setCheckboxState(checkbox);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 22 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 23 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 25 */     if (getCheckboxState()) {
/* 26 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 27 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/*    */       
/* 29 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.75F));
/* 30 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight());
/*    */     } else {
/*    */       
/* 33 */       oSB.setColor(new Color(Colors.HOVER_NEGATIVE.r, Colors.HOVER_NEGATIVE.g, Colors.HOVER_NEGATIVE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 34 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight(), 1.0F);
/*    */       
/* 36 */       oSB.setColor(new Color(Colors.HOVER_NEGATIVE.r, Colors.HOVER_NEGATIVE.g, Colors.HOVER_NEGATIVE.b, 0.75F));
/* 37 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth + CFG.PADDING * 2, getHeight());
/*    */     } 
/*    */     
/* 40 */     oSB.setColor(Color.WHITE);
/*    */     
/* 42 */     if (this.row) {
/* 43 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/* 44 */       Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1);
/* 45 */       Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1, false, true);
/*    */       
/* 47 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_TITLE_BLUE.r, Colors.COLOR_GRADIENT_TITLE_BLUE.g, Colors.COLOR_GRADIENT_TITLE_BLUE.b, 0.35F));
/* 48 */       Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1);
/* 49 */       Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1, false, true);
/*    */     } else {
/*    */       
/* 52 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/* 53 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/* 54 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 59 */     if (isActive || getIsHovered()) {
/* 60 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.325F));
/* 61 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     } 
/*    */ 
/*    */     
/* 65 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 66 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2, getHeight());
/* 67 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + this.maxIconWidth + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2, getHeight(), true, false);
/*    */     
/* 69 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2, getHeight());
/*    */     
/* 71 */     oSB.setColor(new Color(Colors.COLOR_BOX_GOLD.r, Colors.COLOR_BOX_GOLD.g, Colors.COLOR_BOX_GOLD.b, 0.5F));
/* 72 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/* 73 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*    */     
/* 75 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 - 2 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/* 76 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 - 2 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*    */     
/* 78 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/* 79 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 2 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/* 80 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 2 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/*    */     
/* 82 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 - 3 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() / 2, false, true);
/* 83 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + this.maxIconWidth + CFG.PADDING * 2 - 3 + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, 1, getHeight() / 2);
/* 84 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonCurrentSituation_Value_Mods.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */