/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class ButtonBuild
/*    */   extends Button
/*    */ {
/*    */   public ButtonBuild(int iPosX, int iPosY, boolean isClickable) {
/* 22 */     init((String)null, 0, 0, iPosX, iPosY, ImageManager.getImage(Images.buildButton).getWidth(), ImageManager.getImage(Images.buildButton).getHeight(), isClickable, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 27 */     ImageManager.getImage(Images.buildButton).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*    */     
/* 29 */     if (getIsHovered() || isActive) {
/* 30 */       oSB.setColor(Colors.COLOR_GRAY);
/*    */       
/* 32 */       Images.gradientXY.draw(oSB, getPosX() + 2 + iTranslateX, getPosY() + 2 + iTranslateY, getWidth() - 4, CFG.PADDING * 2, false, true);
/* 33 */       Images.gradientXY.draw(oSB, getPosX() + 2 + iTranslateX, getPosY() + getHeight() - 2 - CFG.PADDING * 2 + iTranslateY, getWidth() - 4, CFG.PADDING * 2);
/*    */ 
/*    */       
/* 36 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 42 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 43 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 45 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ConstructNewBuilding"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 46 */     nElements.add(new MenuElement_HoverElement(nData));
/* 47 */     nData.clear();
/*    */     
/* 49 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonBuild.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */