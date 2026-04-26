/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menusInGame.RecruitArmy.InGame_RecruitArmy;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Button_MilitaryAcademy
/*    */   extends Button
/*    */ {
/*    */   public Button_MilitaryAcademy(int iPosX, int iPosY) {
/* 14 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.armyMilitaryAcademy).getWidth(), getButtonHeight(), true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 19 */     if (getIsHovered() || isActive) {
/* 20 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.armyMilitaryAcademy).getWidth(), ImageManager.getImage(Images.armyMilitaryAcademy).getHeight());
/*    */     }
/*    */     
/* 23 */     ImageManager.getImage(Images.armyMilitaryAcademy).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */   
/*    */   public static int getButtonHeight() {
/* 32 */     return ImageManager.getImage(Images.armyMilitaryAcademy).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 37 */     this.menuElementHover = InGame_RecruitArmy.getHoverMilitaryAcademy();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_MilitaryAcademy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */