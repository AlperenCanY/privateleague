/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class ButtonStatsBudget_Right2
/*    */   extends Button
/*    */ {
/* 22 */   public float lastValue = -997654.3F;
/*    */   
/* 24 */   public Color nColor = Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/* 25 */   public Color nColorH = Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/* 26 */   public Color nColorA = Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*    */   
/*    */   public int id;
/*    */   
/*    */   public ButtonStatsBudget_Right2(String sText, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 31 */     init(sText, CFG.FONT_BOLD_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */   }
/*    */   
/*    */   public ButtonStatsBudget_Right2(String sText, int iPosX, int iPosY, int nWidth, int nHeight, int id) {
/* 35 */     init(sText, CFG.FONT_BOLD_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 37 */     this.id = id;
/*    */   }
/*    */   
/*    */   public ButtonStatsBudget_Right2(String sText, int iPosX, int iPosY, int nWidth, int nHeight, float fValue) {
/* 41 */     init(sText, CFG.FONT_BOLD_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 43 */     if (fValue < 0.0F) {
/* 44 */       this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 45 */       this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 46 */       this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 52 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 53 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     
/* 55 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 56 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, CFG.PADDING * 2, getHeight(), true, false);
/*    */     
/* 58 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/* 59 */     Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1);
/* 60 */     Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1, false, true);
/*    */     
/* 62 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_TITLE_BLUE.r, Colors.COLOR_GRADIENT_TITLE_BLUE.g, Colors.COLOR_GRADIENT_TITLE_BLUE.b, 0.35F));
/* 63 */     Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1);
/* 64 */     Images.line_32_off1.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 - Images.line_32_off1.getHeight() + iTranslateY, getWidth(), 1, false, true);
/*    */     
/* 66 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 70 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 75 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() - CFG.PADDING * 2 - getTextWidth() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 80 */     if (isActive) {
/* 81 */       return this.nColorA;
/*    */     }
/* 83 */     if (getIsHovered()) {
/* 84 */       return this.nColorH;
/*    */     }
/*    */     
/* 87 */     return getClickable() ? this.nColor : Colors.BUTTON_TEXT_DISABLED;
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 92 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 93 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 95 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", getText(), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 96 */     nElements.add(new MenuElement_HoverElement(nData));
/* 97 */     nData.clear();
/*    */     
/* 99 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonStatsBudget_Right2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */