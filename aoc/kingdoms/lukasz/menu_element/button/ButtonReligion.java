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
/*    */ public class ButtonReligion
/*    */   extends Button
/*    */ {
/*    */   public int religionID;
/*    */   
/*    */   public ButtonReligion(int religionID, int iPosX, int iPosY) {
/* 24 */     this.religionID = religionID;
/* 25 */     init((Game.religionManager.getReligion(religionID)).Name, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 31 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 32 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 33 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 38 */     ((Image)Game.religionManager.religionImages.get(this.religionID)).draw(oSB, getPosX() + getWidth() / 2 - ((Image)Game.religionManager.religionImages.get(this.religionID)).getWidth() / 2 + iTranslateX, getPosY() + getImageHeight() / 2 - ((Image)Game.religionManager.religionImages.get(this.religionID)).getHeight() / 2 + iTranslateY);
/*    */     
/* 40 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.TEXT_HEIGHT - CFG.PADDING + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 44 */     return clickable ? (isActive ? 0.9F : (isHovered ? 0.65F : 0.1F)) : 0.05F;
/*    */   }
/*    */   
/*    */   public static int getButtonWidth() {
/* 48 */     return Game.religionManager.maxWidth + CFG.PADDING * 4;
/*    */   }
/*    */   
/*    */   public static int getImageHeight() {
/* 52 */     return ButtonIdeology.maxHeight + CFG.PADDING * 4;
/*    */   }
/*    */   
/*    */   public static int getButtonHeight() {
/* 56 */     return getImageHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 61 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 62 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 64 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Religion") + ": ", CFG.FONT_BOLD));
/* 65 */     nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.religionManager.getReligion(this.religionID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 66 */     nElements.add(new MenuElement_HoverElement(nData));
/* 67 */     nData.clear();
/*    */     
/* 69 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */