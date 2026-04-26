/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Button_MilitaryAcademyForGenerals
/*    */   extends Button
/*    */ {
/*    */   public Button_MilitaryAcademyForGenerals(int iPosX, int iPosY) {
/* 14 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.armyGeneralAcademy).getWidth(), getButtonHeight(), true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 19 */     if (getIsHovered() || isActive) {
/* 20 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.armyGeneralAcademy).getWidth(), ImageManager.getImage(Images.armyGeneralAcademy).getHeight());
/*    */     }
/*    */     
/* 23 */     ImageManager.getImage(Images.armyGeneralAcademy).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */   
/*    */   public static int getButtonHeight() {
/* 32 */     return ImageManager.getImage(Images.armyGeneralAcademy).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 37 */     this.menuElementHover = InGame_Generals.getHoverMilitaryAcademyForGenerals();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_MilitaryAcademyForGenerals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */