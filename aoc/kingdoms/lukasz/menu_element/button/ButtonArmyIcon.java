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
/*    */ public class ButtonArmyIcon
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/* 15 */   public static int maxWidth = 1;
/*    */   
/*    */   public boolean checkbox = false;
/*    */   
/*    */   public String armyKey;
/*    */   
/*    */   public ButtonArmyIcon(int imageID, int iPosX, int iPosY) {
/* 22 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, 20, getButtonHeight(), true, true, false, false);
/* 23 */     this.imageID = imageID;
/*    */     
/* 25 */     setWidth(getButtonWidth());
/*    */   }
/*    */   
/*    */   public ButtonArmyIcon(int imageID, int iPosX, int iPosY, boolean checkbox) {
/* 29 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, 20, getButtonHeight(), true, true, false, false);
/* 30 */     this.imageID = imageID;
/* 31 */     this.checkbox = checkbox;
/*    */     
/* 33 */     setWidth(getButtonWidth());
/*    */   }
/*    */   
/*    */   public ButtonArmyIcon(int imageID, int iPosX, int iPosY, boolean checkbox, String armyKey) {
/* 37 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, 20, getButtonHeight(), true, true, false, false);
/* 38 */     this.imageID = imageID;
/* 39 */     this.checkbox = checkbox;
/* 40 */     this.armyKey = armyKey;
/*    */     
/* 42 */     setWidth(getButtonWidth());
/*    */   }
/*    */   
/*    */   public ButtonArmyIcon(int imageID, int iPosX, int iPosY, boolean checkbox, String armyKey, int buttonH) {
/* 46 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, 20, buttonH, true, true, false, false);
/* 47 */     this.imageID = imageID;
/* 48 */     this.checkbox = checkbox;
/* 49 */     this.armyKey = armyKey;
/*    */     
/* 51 */     setWidth(getButtonWidth());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 56 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, ButtonArmyID.getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 57 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 58 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 63 */     ImageManager.getImage(getImageID()).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(getImageID()).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(getImageID()).getHeight() / 2 + iTranslateY);
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 67 */     return this.imageID;
/*    */   }
/*    */   
/*    */   public static int getButtonHeight() {
/* 71 */     return CFG.BUTTON_HEIGHT / 2 + CFG.PADDING;
/*    */   }
/*    */   
/*    */   public static int getButtonWidth() {
/* 75 */     return maxWidth + CFG.PADDING * 5;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean getCheckboxState() {
/* 80 */     return this.checkbox;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setCheckboxState(boolean checkboxState) {
/* 85 */     this.checkbox = checkboxState;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyIcon.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */