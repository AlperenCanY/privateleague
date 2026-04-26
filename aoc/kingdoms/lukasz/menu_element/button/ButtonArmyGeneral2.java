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
/*    */ public class ButtonArmyGeneral2
/*    */   extends ButtonArmyGeneral
/*    */ {
/*    */   public ButtonArmyGeneral2(String sName, int iCivID, int iAttack, int iDefense, int iPosX, int iPosY, int imageID, int iDay, int iMonth, int iYear, String sIMG, int combatExperience) {
/* 15 */     super(sName, iCivID, iAttack, iDefense, iPosX, iPosY, imageID, iDay, iMonth, iYear, sIMG, combatExperience);
/*    */     
/* 17 */     setWidth(ImageManager.getImage(Images.generalFrameBattle).getWidth());
/* 18 */     setHeight(ImageManager.getImage(Images.generalFrameBattle).getHeight());
/*    */     
/* 20 */     int tWMax = 0;
/* 21 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/* 22 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 28 */     if (getIsHovered() || isActive) {
/* 29 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrameBattle).getWidth(), ImageManager.getImage(Images.generalFrameBattle).getHeight());
/*    */     }
/*    */     
/* 32 */     if (this.generalImage != null) {
/* 33 */       this.generalImage.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrameBattle).getWidth(), ImageManager.getImage(Images.generalFrameBattle).getHeight());
/*    */     }
/*    */     
/* 36 */     ImageManager.getImage(Images.generalFrameBattle).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*    */     
/* 38 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 39 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + iTranslateY, getWidth(), getStatsHeight());
/* 40 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + iTranslateY, getWidth(), getStatsHeight(), false, true);
/* 41 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + iTranslateY, 1, getStatsHeight());
/* 42 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - 1 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + iTranslateY, 1, getStatsHeight());
/* 43 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 48 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() + CFG.PADDING + iTranslateY, getColor(isActive));
/*    */     
/* 50 */     ImageManager.getImage(Images.attack).draw(oSB, 
/* 51 */         getPosX() + CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() - CFG.PADDING - attackIconHeight + iTranslateY, attackIconWidth, attackIconHeight);
/*    */ 
/*    */     
/* 54 */     ImageManager.getImage(Images.defense).draw(oSB, 
/* 55 */         getPosX() + getWidth() - defenseIconWidth - CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() - CFG.PADDING - defenseIconHeight + iTranslateY, defenseIconWidth, defenseIconHeight);
/*    */ 
/*    */     
/* 58 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sAttack, getPosX() + attackIconWidth + CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() - CFG.PADDING - CFG.TEXT_HEIGHT_SMALL + iTranslateY, Colors.BUTTON_TEXT_HOVERED);
/* 59 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sDefense, getPosX() + getWidth() - CFG.PADDING * 2 - defenseIconWidth - this.iDefenseWidth + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrameBattle).getHeight() - CFG.PADDING - CFG.TEXT_HEIGHT_SMALL + iTranslateY, Colors.BUTTON_TEXT_HOVERED);
/*    */   }
/*    */   
/*    */   public static int getStatsHeight() {
/* 63 */     return CFG.TEXT_HEIGHT_SMALL + CFG.PADDING * 2;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyGeneral2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */