/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Button_Capital
/*    */   extends Button
/*    */ {
/*    */   public Button_Capital(int iPosX, int iPosY) {
/* 16 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(((Integer)Images.buildingCapital.get(Math.min(Game.getCiv(Game.player.iCivID).getCapitalLevel(), GameValues.capital.CAPITAL_IMAGES - 1))).intValue()).getWidth(), getButtonHeight(), true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 21 */     if (getIsHovered() || isActive) {
/* 22 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.buildingCapital.get(Math.min(Game.getCiv(Game.player.iCivID).getCapitalLevel(), GameValues.capital.CAPITAL_IMAGES - 1))).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.buildingCapital.get(Math.min(Game.getCiv(Game.player.iCivID).getCapitalLevel(), GameValues.capital.CAPITAL_IMAGES - 1))).intValue()).getHeight());
/*    */     }
/*    */     
/* 25 */     ImageManager.getImage(((Integer)Images.buildingCapital.get(Math.min(Game.getCiv(Game.player.iCivID).getCapitalLevel(), GameValues.capital.CAPITAL_IMAGES - 1))).intValue()).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */   
/*    */   public static int getButtonHeight() {
/* 34 */     return ImageManager.getImage(((Integer)Images.buildingCapital.get(Math.min(Game.getCiv(Game.player.iCivID).getCapitalLevel(), GameValues.capital.CAPITAL_IMAGES - 1))).intValue()).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 39 */     this.menuElementHover = InGame_Court_Government.getHoverCapitalCity();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Capital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */