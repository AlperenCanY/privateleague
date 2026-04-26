/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ButtonIdeology
/*    */   extends Button
/*    */ {
/*    */   public int ideologyID;
/*    */   public static int maxHeight;
/*    */   
/*    */   public ButtonIdeology(int ideologyID, int iPosX, int iPosY) {
/* 25 */     this.ideologyID = ideologyID;
/*    */     
/* 27 */     init((Game.ideologiesManager.getIdeology(ideologyID)).Name, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 32 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 33 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 34 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 39 */     ((Image)Game.ideologiesManager.ideologiesImages.get(this.ideologyID)).draw(oSB, getPosX() + getWidth() / 2 - ((Image)Game.ideologiesManager.ideologiesImages.get(this.ideologyID)).getWidth() / 2 + iTranslateX, getPosY() + getImageHeight() / 2 - ((Image)Game.ideologiesManager.ideologiesImages.get(this.ideologyID)).getHeight() / 2 + iTranslateY);
/*    */     
/* 41 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.TEXT_HEIGHT - CFG.PADDING + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public static int getButtonWidth() {
/* 45 */     return Game.ideologiesManager.maxWidth + CFG.PADDING * 4;
/*    */   }
/*    */   
/*    */   public static int getImageHeight() {
/* 49 */     return maxHeight + CFG.PADDING * 4;
/*    */   }
/*    */   
/*    */   public static int getButtonHeight() {
/* 53 */     return getImageHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 58 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 59 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 61 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Government") + ": ", CFG.FONT_BOLD));
/* 62 */     nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.ideologiesManager.getIdeology(this.ideologyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 63 */     nElements.add(new MenuElement_HoverElement(nData));
/* 64 */     nData.clear();
/*    */     
/* 66 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonIdeology.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */