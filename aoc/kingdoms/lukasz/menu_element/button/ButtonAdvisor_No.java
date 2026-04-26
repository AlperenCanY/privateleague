/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class ButtonAdvisor_No
/*    */   extends Button
/*    */ {
/*    */   public ButtonAdvisor_No(int iPosX, int iPosY) {
/* 26 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.generalFrame).getWidth(), getButtonHeight(), true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 31 */     if (getIsHovered() || isActive) {
/* 32 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/*    */     }
/*    */     
/* 35 */     ImageManager.getImage(Images.noAdvisor).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/* 36 */     ImageManager.getImage(Images.generalFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */ 
/*    */   
/*    */   public static int getButtonHeight() {
/* 45 */     return ImageManager.getImage(Images.generalFrame).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 50 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 51 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 53 */     if (InGame_Court.iActiveCivID == Game.player.iCivID) {
/* 54 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 55 */       nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 56 */       nElements.add(new MenuElement_HoverElement(nData));
/* 57 */       nData.clear();
/*    */       
/* 59 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 60 */       nElements.add(new MenuElement_HoverElement(nData));
/* 61 */       nData.clear();
/*    */       
/* 63 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToHireAnAdvisor"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 64 */       nElements.add(new MenuElement_HoverElement(nData));
/* 65 */       nData.clear();
/*    */       
/* 67 */       this.menuElementHover = new MenuElement_Hover(nElements, true);
/*    */     } else {
/*    */       
/* 70 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD));
/* 71 */       nData.add(new MenuElement_HoverElement_Type_FlagTitle(InGame_Court.iActiveCivID, CFG.PADDING, 0));
/* 72 */       nElements.add(new MenuElement_HoverElement(nData));
/* 73 */       nData.clear();
/*    */       
/* 75 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonAdvisor_No.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */