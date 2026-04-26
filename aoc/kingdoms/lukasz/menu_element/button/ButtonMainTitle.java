/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonMainTitle
/*    */   extends Button
/*    */ {
/* 15 */   private final int LOGO_PADDING = 30;
/*    */   
/*    */   private int logoWidth;
/*    */   
/*    */   private int logoHeight;
/*    */   
/*    */   public ButtonMainTitle(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/* 22 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, ImageManager.getImage(Images.mainTitle).getHeight(), isClickable, true, false, false);
/*    */     
/* 24 */     float fScale = (ImageManager.getImage(Images.mainTitle).getHeight() - 60.0F) / ImageManager.getImage(Images.logo).getHeight();
/* 25 */     this.logoWidth = (int)(ImageManager.getImage(Images.logo).getWidth() * fScale);
/* 26 */     this.logoHeight = (int)(ImageManager.getImage(Images.logo).getHeight() * fScale);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 31 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainTitle, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     
/* 33 */     oSB.setColor(new Color(DiplomacyManager.COLOR_WAR.r, DiplomacyManager.COLOR_WAR.g, DiplomacyManager.COLOR_WAR.b, 0.25F));
/* 34 */     MenuManager.sparksAnimationHover.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 35 */     oSB.setColor(Color.WHITE);
/*    */     
/* 37 */     oSB.setColor(new Color(0.57254905F, 0.49411765F, 0.29411766F, 1.0F));
/*    */     
/* 39 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 40 */     oSB.setColor(Color.WHITE);
/*    */     
/* 42 */     if (isActive) {
/* 43 */       oSB.setColor(COLOR_BUTTON_MENU_HOVER_BG);
/*    */     }
/* 45 */     else if (getIsHovered() && getClickable()) {
/* 46 */       oSB.setColor(COLOR_BUTTON_MENU_HOVER_BG);
/*    */     } 
/*    */     
/* 49 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (getIsHovered() || isActive) ? 0.9F : 1.0F));
/*    */     
/* 51 */     ImageManager.getImage(Images.logo).draw(oSB, getPosX() + (getWidth() - this.logoWidth) / 2 + iTranslateX, getPosY() + 30 + iTranslateY, this.logoWidth, this.logoHeight);
/*    */     
/* 53 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonMainTitle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */